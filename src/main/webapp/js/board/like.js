$(function () {

    $("#likeBtn").click(function () {

        let btn = $(this);

        // 중복 클릭 방지
        if (btn.prop("disabled")) return;

        btn.prop("disabled", true);

        $.ajax({
            url: "/board/like",
            type: "POST",
            data: {
                b_no: btn.data("no")
            }
        }).done(function (count) {

            // 좋아요 숫자 변경
            $("#likeCount").text(count);

            // 현재 좋아요 상태 확인
            let isLiked = btn.attr("data-liked") === "1";

            if (isLiked) {
                // 좋아요 취소
                btn.attr("data-liked", "0");
                $("#heartIcon").attr("src", btn.data("empty"));

            } else {
                // 좋아요 등록
                btn.attr("data-liked", "1");
                $("#heartIcon").attr("src", btn.data("filled"));
            }

        }).fail(function (xhr) {

            if (xhr.status === 401) {
                alert("로그인 후 이용해주세요");
            } else {
                alert("좋아요 처리에 실패했습니다.");
            }

        }).always(function () {
            btn.prop("disabled", false);
        });

    });

});