
function addSpot() {
    console.log('data : ', data);

    const s_no = $("#add-spot-btn").data("s_no");
    const spot_price = $("#price").val() ?? 0;
    if (s_no === "" || s_no === null || s_no === undefined) {
        console.log("error : no s_no");
        return;
    }

    $.ajax({
        url: '/spot/add',
        method: 'POST',
        data: {
            s_no: s_no,
            spot_price : spot_price,
            spot_name: data.spot_name ?? "",
            spot_address: data.spot_address ?? "",
            spot_latitude: data.spot_latitude ?? "",
            spot_longitude: data.spot_longitude ?? "",
            spot_spotcode: data.spot_spotcode ?? "",
            spot_phone: data.spot_phone ?? "",
            spot_postal: data.spot_postal ?? "",
            spot_category: data.spot_category ?? "",
            spot_subcategory: data.spot_subcategory ?? ""
        }
    }).done((res) => {
        console.log(res);

        getSpots();
    }).fail((err) => {
        console.error("error:", err);
    })
}

function deleteSpot(){
    const s_no = $("#delete-spot-btn").data("s_no");
    const spot_no = $("#delete-spot-btn").data("spot_no");
    const s_p_no = $("#delete-spot-btn").data("s_p_no");
    console.log(s_no, spot_no, s_p_no);
    if (s_no === "" || s_no === null || s_no === undefined) {
        console.log("error : no s_no");
        return;
    }

    $.ajax({
        url: '/spot/delete',
        method: 'POST',
        data: {
            s_no : s_no,
            spot_no : spot_no,
            s_p_no: s_p_no
        }
    }).done((res) => {
        console.log(res);

        getSpots();
    }).fail((err) => {
        console.error("error:", err);
    })
}

function updateSpot() {
    console.log('data : ', data);

    const s_no = $("#update-spot-btn").data("s_no");
    const spot_no = $("#update-spot-btn").data("spot_no");
    const spot_price = $("#price").val();
    if (s_no === "" || s_no === null || s_no === undefined) {
        console.log("error : no s_no");
        return;
    }

    $.ajax({
        url: '/spot/update',
        method: 'POST',
        data: {
            s_no: s_no,
            spot_no : spot_no,
            spot_price : spot_price,
        }
    }).done((res) => {
        console.log(res);

        getSpots();
    }).fail((err) => {
        console.error("error:", err);
    })
}