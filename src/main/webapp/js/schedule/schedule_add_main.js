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

function addSpot() {
    console.log('data : ', data);

    $.ajax({
        url: '/spot/add',
        method: 'POST',
        data: {
            spot_name: data.spot_name,
            spot_address: data.spot_address,
            spot_latitude: data.spot_latitude,
            spot_longitude: data.spot_longitude,
            spot_spotcode: data.spot_spotcode,
            spot_phone: data.spot_phone,
            spot_postal: data.spot_postal,
            spot_category: data.spot_category,
            spot_subcategory: data.spot_subcategory
        }
    }).done((res) => {
        console.log(res);

    }).fail((err) => {
        console.error("error:", err);
    })
}

function getSpots() {
    const spot_list = $('#spot-list');

    $.ajax({
        url: '/spot/list',
        data: {
            t_no: 1
        }
    }).done((res) => {
        spot_list.children().remove();

        let first_spot = res.spots[0];
        let last_spot = res.spots[res.spots.length - 1];

        // spot_list.remove();
        spot_list.html(res.spots.map((v) => {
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
        }).join(''))

        $("#dep").children("span").next("span").text(`${first_spot.spot_name} → ${last_spot.spot_name}`);
        $("#dest").children("span").next("span").text(`${last_spot.spot_name} → ${first_spot.spot_name}`);


    }).fail((err) => {
        console.error("error:", err);
    })
}

$(() => {
    getSpots();

    document.querySelector("#spot-list")
        .addEventListener("click", (e) => {

            const spot = e.target.closest(".spot-item");

            if (!spot) return;

            document.querySelectorAll(".spot-item")
                .forEach(item => item.classList.remove("active"));

            spot.classList.add("active");

            handleViewPlace(spot);
        });

    document.querySelector(".add-spot")
        .addEventListener("click", (e) => {
            document.querySelectorAll(".spot-item")
                .forEach(item => item.classList.remove("active"));

            $("#place").val("");
            $("#memo").val("");
        })
})