$(function () {

    $("#infoLikeBtn").click(function () {

        let sa_no = $(this).data("no");

        $.ajax({
            url: "/info/like",
            type: "POST",
            data: {
                sa_no: sa_no
            }
        }).done(function (count) {

            $("#likeCount").text(count);

            // 하트 이미지 가져오기
            let heart = $("#heartIcon");

            if (heart.attr("src").includes("heart_filled")) {
                heart.attr("src", "/img/board/heart_empty.jpg");
            } else {
                heart.attr("src", "/img/board/heart_filled.jpg");
            }
        });
    });

});