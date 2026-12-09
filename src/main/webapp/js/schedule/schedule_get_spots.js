let INIT_PLACE_BOOL = false;

let IS_NOT_DETAIL = !window.location.pathname.includes("schedule/detail");

function initPlace(spot) {
    if (
        window.location.pathname.includes("schedule/detail") ||
        (window.location.pathname.includes("schedule/add/main") && url.searchParams.get("r_no") === null)
    ) {
        if(INIT_PLACE_BOOL){
            return;
        }
        // console.log("initPlace", spot.spot_latitude, spot.spot_longitude);
        // detail 페이지와 add/main에서 r_no 없을 때 실행
        map.setCenter({
            lat: spot.spot_latitude,
            lng: spot.spot_longitude
        });
        map.setZoom(16);
        INIT_PLACE_BOOL = true;
    }
}

function renderAddSpot(s_no, s_date) {
    if ( IS_NOT_DETAIL ) {
        return `<button class="add-spot" data-s_no="${s_no}" data-s_date="${s_date}">+</button>`
    }
    return "";
}

async function handleViewPlace(dom) {
    // detail db에서 가져오기
    console.log(dom);

    const s_date = $(dom).data("s_date");
    const s_no = $(dom).data("s_no");
    const s_p_no = $(dom).data("s_p_no");

    const spot_no = $(dom).data("spot_no");
    const spot_name = $(dom).data("spot_name");
    const spot_address = $(dom).data("spot_address");
    const spot_spotcode = $(dom).data("spot_spotcode");
    const spot_price = $(dom).data("spot_price");

    const latitude = $(dom).data("spot_latitude");
    const longitude = $(dom).data("spot_longitude");

    try {
        const location = {
            lat: Number(latitude),
            lng: Number(longitude)
        };
        map.panTo(location);
        map.setZoom(16);

        const [{AdvancedMarkerElement}] = await Promise.all([
            google.maps.importLibrary('marker'),
        ]);
        const marker = new AdvancedMarkerElement({
            map,
            position: location,
            title: spot_name,
            gmpClickable: true,
        });
        updateInfoWindow(spot_name, spot_address, marker);
    } catch (error) {
        console.warn("Google Maps 기능을 사용할 수 없습니다.", error);
    }

    // 오른쪽 창에 입력
    $('#date').val(s_date);
    $('#place').val(spot_name);
    $('#price').val(spot_price);

    if( $("#delete-spot-btn") ){
        $("#delete-spot-btn").data("s_no", s_no );
        $("#delete-spot-btn").data("spot_no", spot_no );
        $("#delete-spot-btn").data("s_p_no", s_p_no );
        console.log(s_p_no)
        $("#delete-spot-btn").prop("disabled", false);
        $("#add-spot-btn").prop("disabled", true);
    }

    if( $("#update-spot-btn") ){
        $("#update-spot-btn").data("s_no", s_no );
        $("#update-spot-btn").data("spot_no", spot_no );
        $("#update-spot-btn").prop("disabled", false);
    }
}

function renderButton(v){
    if ( IS_NOT_DETAIL ) {
        return `
            <span class="drag-handle">⠿</span>
            <span class="point-icon">${v.s_p_visit_order}</span>
            <span>${v.spot_name}</span>
        `;
    }
    return `
        <span class="point-icon">${v.s_p_visit_order}</span>
        <span>${v.spot_name}</span>
    `;
}

function getTransportIcon(type) {
    const icons = {
        "도보": "🚶",
        "전철": "🚃",
        "버스": "🚌",
        "택시": "🚕",
        "자동차": "🚗"
    };

    return icons[type] || "🚏";
}

function renderRoute(routes, s_no, fromNo, toNo, fromName, toName) {

    // 현재 두 장소 사이의 활성 경로 검색
    const route = routes.find(r =>
        r.rt_spot_no_from === fromNo &&
        r.rt_spot_no_to === toNo &&
        r.rt_status === 'Y'
    );

    // 경로가 등록되지 않은 경우
    if (!route) {
        return IS_NOT_DETAIL ? `
                <div class="route-card route-empty"
                    data-from="${fromNo}"
                    data-to="${toNo}">
    
                    <div class="route-content" onclick="openRouteCreate(
                        ${s_no},
                        ${fromNo},
                        ${toNo},
                        '${fromName}',
                        '${toName}'
                    )">
                        <div class="route-header">
                            <span>＋ 이동 경로</span>
                        </div>
    
                        <div class="route-empty-message">
                            이동 정보를 등록해 보세요.
                        </div>
                    </div>
                </div>
            `
            : "";
    }

    // 경로가 등록된 경우
    return `
        <div class="route-card"
            data-route-no="${route.rt_no}">

            <div class="route-content">

                <div class="route-header">
                    <span>
                        ${getTransportIcon(route.rt_transport_type)}
                        ${route.rt_transport_type}
                    </span>
                    
                    ${  IS_NOT_DETAIL ? 
                        `<div>
                            <button type="button"
                                class="route-edit-btn"
                                data-route-no="${route.rt_no}"
                                data-s-no="${route.rt_s_no}"
                                data-from="${route.rt_spot_no_from}"
                                data-to="${route.rt_spot_no_to}"
                                data-transport="${route.rt_transport_type}"
                                data-distance="${route.rt_distance || ''}"
                                data-duration="${route.rt_duration || ''}"
                                data-price="${route.rt_price ?? 0}"
                            >
                                수정
                            </button>
    
                            <button type="button"
                                class="route-delete-btn"
                                onclick="deleteRoute(${route.rt_no})">
                                삭제
                            </button>
                        </div>` : ""
                    }                    
                </div>

                <div class="route-info">
                    <span>거리 ${route.rt_distance || '-'}</span>
                    <span>시간 ${route.rt_duration || '-'}</span>
                    <span>비용 ¥${route.rt_price ?? 0}</span>
                </div>

            </div>
        </div>
    `;
}

function renderSpot(spots, s_no, s_date, routes) {

    return spots.map((v, i) => {

        const nextSpot = spots[i + 1];

        return `
            <button class="route-point spot-item"
                data-s_date="${s_date}"
                data-s_no="${s_no}"
                data-s_p_no="${v.s_p_no}"
                data-spot_price="${v.s_p_price}"
                data-spot_no="${v.spot_no}"
                data-spot_name="${v.spot_name}"
                data-spot_address="${v.spot_address}"
                data-spot_latitude="${v.spot_latitude}"
                data-spot_longitude="${v.spot_longitude}"
                data-spot_spotcode="${v.spot_spotcode}"
                data-spot_phone="${v.spot_phone}"
                data-spot_postal="${v.spot_postal}"
                data-spot_category="${v.spot_category}"
                data-spot_subcategory="${v.spot_subcategory}"
            >
                ${renderButton(v)}
            </button>
            ${
                nextSpot
                    ? renderRoute(
                        routes,
                        s_no,
                        v.s_p_no,
                        nextSpot.s_p_no,
                        v.spot_name,
                        nextSpot.spot_name
                    )
                    : ""
            }
        `
    }).join('');
}

function getSpots() {
    const all_spot_list = $('#all-spot-list');

    let t_no = url.searchParams.get("t_no");

    $.ajax({
        url: '/spot/list',
        data: {
            t_no: t_no
        }
    }).done((res) => {
        all_spot_list.children().remove();

        // console.log("getSpots", res)

        res.spots.forEach((v) => {
            let first_spot;
            let last_spot;
            if (v.spotList.length >= 2) {
                first_spot = v.spotList[0].spot_name;
                last_spot = v.spotList[v.spotList.length - 1].spot_name;
            } else {
                first_spot = "없음";
                last_spot = "없음";
            }


            all_spot_list.append(`
                <div class="route-container">
                    <div>day ${v.s_day} ${formatDate(v.s_date)}</div>
                    <button class="route-point start" id="dep">
                        <span class="point-icon">S</span>
                        <span>${first_spot} → ${last_spot}</span>
                    </button>
        
                    <div class="spot-list">
                        ${renderSpot(v.spotList, v.s_no, formatDate(v.s_date), v.routeList)}
                    </div>
        
                    ${renderAddSpot(v.s_no, formatDate(v.s_date))}
        
                    <div class="route-line"></div>
        
                    <button class="route-point end" id="dest">
                        <span class="point-icon">E</span>
                        <span>${last_spot} → ${first_spot}</span>
                    </button>
                </div>
                `);
        })

        addEventSpotList();

        let isMoreDay = Number(res.isMoreDay);
        if (isMoreDay && !window.location.pathname.includes("schedule/detail")) {
            all_spot_list.append(`
                <button class="add-day-btn" onclick="addDay()">+</button>
            `);
        }

        $("#total-price-yen").text(res.totalPrice + "¥");
        let totalPrice = convertToKRW(Number(res.totalPrice));
        $("#total-price").text(totalPrice + "원")

        // 추후 날짜 별 비용 합계 구하고 싶으면 res.spots.s_price 참조

        initPlace(res.spots[0].spotList[0])

    }).fail((err) => {
        console.error("error:", err);
    })
}

function addDay() {
    let t_no = url.searchParams.get("t_no");

    $.ajax({
        url: '/schedule/add/day',
        method: "post",
        data: {
            t_no: t_no
        }
    }).done((res) => {
        getSpots();
    }).fail((err) => {
        console.error("error:", err);
    })
}

function updateSpotOrder(order) {

    fetch("/spot/order", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(order)
    })
        .then(res => {
            if (!res.ok) {
                throw new Error("순서 변경 실패");
            }
            return res.json();
        })
        .then(data => {
            getSpots();
        })
        .catch(error => {
            console.error(error);
            alert("일정 순서 변경에 실패했습니다.");
        });
}

function addEventSpotList() {
    if (document.querySelector(".spot-list")) {
        document.querySelectorAll(".spot-list").forEach((btn) => {
            btn.addEventListener("click", (e) => {

                const spot = e.target.closest(".spot-item");

                if (!spot) return;

                document.querySelectorAll(".spot-item")
                    .forEach(item => item.classList.remove("active"));
                document.querySelectorAll(".add-spot")
                    .forEach(item => item.classList.remove("active"));

                spot.classList.add("active");

                handleViewPlace(spot);
            });
        })
    }

    if (!window.location.pathname.includes("schedule/detail")) {
        document.querySelectorAll(".spot-list").forEach(list => {

            new Sortable(list, {
                animation: 150,

                // 핸들을 잡았을 때만 드래그 가능
                handle: ".drag-handle",

                // 드래그 중 CSS 클래스
                ghostClass: "sortable-ghost",

                // 드래그 시작 시
                onStart: function (evt) {
                    // console.log("드래그 시작");
                },

                // 드래그 종료 시
                onEnd: function (evt) {

                    const items = [...evt.to.querySelectorAll(":scope > .spot-item")];

                    // console.log("드래그 종료", items[0].dataset);
                    const order = items.map((item, index) => ({
                        spotNo: item.dataset.spot_no,
                        s_no: item.dataset.s_no,
                        order: index + 1
                    }));

                    // console.log("order", order);

                    // 서버에 변경된 순서 전달
                    updateSpotOrder(order);
                }
            });

        });
    }

    if (document.querySelectorAll(".add-spot")) {
        document.querySelectorAll(".add-spot").forEach(btn => {
            btn.addEventListener("click", (e) => {

                // console.log($(e.currentTarget).data("s_no"));
                // console.log($(e.currentTarget).data("s_date"));

                document.querySelectorAll(".spot-item")
                    .forEach(item => item.classList.remove("active"));
                document.querySelectorAll(".add-spot")
                    .forEach(item => item.classList.remove("active"));

                const btn = e.target.closest(".add-spot");
                btn.classList.add("active");

                // 오른쪽 창에 입력
                $("#place").val("");
                $("#date").val($(e.currentTarget).data("s_date"));
                $("#price").val(0);

                $("#add-spot-btn").data("s_no", $(e.currentTarget).data("s_no"));
                $("#add-spot-btn").prop("disabled", false);
                $("#delete-spot-btn").prop("disabled", true);
                $("#update-spot-btn").prop("disabled", true);
            })
        })
    }
}

$(async () => {

    await initExchangeRate();

    getSpots();
})