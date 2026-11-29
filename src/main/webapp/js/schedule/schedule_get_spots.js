function initPlace(spot){
    if (
        window.location.pathname.includes("schedule/detail") ||
        (window.location.pathname.includes("schedule/add/main") && url.searchParams.get("r_no") === null )
    ) {
        // detail 페이지와 add/main에서 r_no 없을 때 실행
        map.setCenter({
            lat: spot.spot_latitude,
            lng: spot.spot_longitude
        });
    }
}

function renderAddSpot(s_no){
    if (!window.location.pathname.includes("schedule/detail")) {
        return `<button class="add-spot" data-s_no="${s_no}">+</button>`
    }
    return "";
}

async function handleViewPlace(dom) {
    // detail db에서 가져오기

    const spot_no = $(dom).data("spot_no");
    const spot_name = $(dom).data("spot_name");
    const spot_address = $(dom).data("spot_address");
    const spot_spotcode = $(dom).data("spot_spotcode");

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

    $('#place').val(spot_name);
    $('#memo').val(spot_address);
}

function renderSpot(spots) {

    return spots.map((v) => {
        return `
            <button class="route-point spot-item"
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
                <span class="point-icon">${v.s_p_visit_order}</span>
                <span>${v.spot_name}</span>
            </button>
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

        console.log("getSpots", res)

        if (res.spots.length > 0) {
            const grouped = res.spots.reduce((acc, curr) => {
                (acc[curr.s_no] ??= []).push(curr);
                return acc;
            }, {});

            initPlace(res.spots[0]);

            Object.entries(grouped).forEach(([k, v]) => {
                let first_spot = v[0];
                let last_spot = v[v.length - 1];

                all_spot_list.append(`
                    <div class="route-container">
                    <button class="route-point start" id="dep">
                        <span class="point-icon">S</span>
                        <span>${first_spot.spot_name} → ${last_spot.spot_name}</span>
                    </button>
        
                    <div class="spot-list">
                        ${renderSpot(v)}
                    </div>
        
                    ${renderAddSpot(k)}
        
                    <div class="route-line"></div>
        
                    <button class="route-point end" id="dest">
                        <span class="point-icon">E</span>
                        <span>${last_spot.spot_name} → ${first_spot.spot_name}</span>
                    </button>
                </div>
                `);
            })
        } else {
            all_spot_list.append(`
                <div class="route-container">
                    <button class="add-spot" data-s_no="${res.s_no}">+</button>
                </div>
            `);
        }

        addEventSpotList();

    }).fail((err) => {
        console.error("error:", err);
    })
}

function addEventSpotList() {
    if (document.querySelector(".spot-list")) {
        document.querySelector(".spot-list")
            .addEventListener("click", (e) => {

                const spot = e.target.closest(".spot-item");

                if (!spot) return;

                document.querySelectorAll(".spot-item")
                    .forEach(item => item.classList.remove("active"));

                spot.classList.add("active");

                handleViewPlace(spot);
            });
    }

    if (document.querySelector(".add-spot")) {
        document.querySelector(".add-spot")
            .addEventListener("click", (e) => {

                console.log($(e.currentTarget).data("s_no"));

                document.querySelectorAll(".spot-item")
                    .forEach(item => item.classList.remove("active"));

                $("#place").val("");
                $("#memo").val("");
                $("#add-spot-btn").data("s_no", $(e.currentTarget).data("s_no"));
            })
    }
}

$(() => {
    getSpots();
})