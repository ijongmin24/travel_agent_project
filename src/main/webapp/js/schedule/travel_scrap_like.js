// const url = new URL(window.location.href)

function getScraped(){
    let t_no = url.searchParams.get("t_no");

    $.ajax({
        url: "/schedule/scrap",
        data: {
            t_no: t_no
        },
        dataType : "json"
    }).done((res) => {

        let heart = $("#scrapIcon"); // 아이콘 변경 예정
        if(res.check){
            heart.attr("src", "/img/board/heart_filled.jpg");
        }
        else{
            heart.attr("src", "/img/board/heart_empty.jpg");
        }
        $("#scrap-count").text(res.count)
    });
}

function getLiked(){
    let t_no = url.searchParams.get("t_no");

    $.ajax({
        url: "/schedule/like",
        data: {
            t_no: t_no
        },
        dataType : "json"
    }).done((res) => {

        let heart = $("#heartIcon");
        if(res.check){
            heart.attr("src", "/img/board/heart_filled.jpg");
        }
        else{
            heart.attr("src", "/img/board/heart_empty.jpg");
        }
        $("#like-count").text(res.count)
    });
}

$(function () {
    getScraped();
    getLiked();

    $("#scrap-button").click(function () {

        //detail 페이지
        let t_no = url.searchParams.get("t_no");

        $.ajax({
            url: "/schedule/scrap",
            type: "POST",
            data: {
                t_no: t_no
            }
        }).done((res)=> {

            getScraped();
        });
    });

    $("#like-button").click(function () {

        //detail 페이지
        let t_no = url.searchParams.get("t_no");

        $.ajax({
            url: "/schedule/like",
            type: "POST",
            data: {
                t_no: t_no
            }
        }).done((res)=> {

            getLiked();
        });
    });

});