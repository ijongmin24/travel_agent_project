$(function () {
    const t_no = new URLSearchParams(location.search).get("t_no");

    const imgWrapper = $("#schedule-img-wrapper");
    const uploadWrapper = $("#schedule-upload-wrapper");

    let selectedFile = null;
    let previewUrl = null;

    // 1. 파일 선택
    $(document).on("change", "#b_file", function () {

        const preview = $("#preview");
        const uploadBtn = $("#uploadBtn");

        const file = this.files[0];

        if (previewUrl) {
            URL.revokeObjectURL(previewUrl);
            previewUrl = null;
        }

        preview.empty();
        selectedFile = null;
        uploadBtn.prop("disabled", true);

        if (!file) return;

        if (!file.type.startsWith("image/")) {
            alert("이미지 파일만 선택할 수 있습니다.");
            this.value = "";
            return;
        }

        selectedFile = file;
        previewUrl = URL.createObjectURL(file);

        const img = $("<img>").attr({
            src: previewUrl,
            alt: file.name
        });

        preview.append(img);
        uploadBtn.prop("disabled", false);
    });


    // 2. 이미지 업로드
    $(document).on("click", "#uploadBtn", function () {

        const preview = $("#preview");
        const fileInput = $("#b_file");
        const uploadBtn = $("#uploadBtn");

        if (!selectedFile) return;

        const formData = new FormData();
        formData.append("b_file", selectedFile);
        formData.append("t_no", t_no);

        $.ajax({
            url: "/schedule/add/image",
            type: "POST",
            data: formData,
            processData: false,
            contentType: false,

            success: function (res) {

                alert("이미지 업로드 완료!");

                // 선택 파일 초기화
                fileInput.val("");
                selectedFile = null;

                if (previewUrl) {
                    URL.revokeObjectURL(previewUrl);
                    previewUrl = null;
                }

                preview.empty();
                uploadBtn.prop("disabled", true);

                // 서버에서 이미지 목록 다시 가져오기
                loadImages();
            },

            error: function (xhr) {
                alert("이미지 업로드 실패: " +
                    (xhr.responseJSON?.message || xhr.status));
            }
        });
    });


    // 3. 서버 이미지 목록 불러오기
    function loadImages() {

        const url = new URL(window.location.href);

        $.ajax({
            url: `/schedule/add/image?t_no=${t_no}`,
            type: "GET",
            dataType: "json",

            success: function (res) {

                console.log(res);

                imgWrapper.empty();
                uploadWrapper.empty();

                if (!res.img) {
                    if (window.location.pathname.includes("schedule/add/main")) {
                        uploadWrapper.append(`
                        <div class="write-section">
                            <label>이미지 첨부</label>

                            <div class="file-upload-box">

                                <label for="b_file" class="upload-label">
                                    <span class="upload-icon">+</span>
                                    <strong>여행 사진을 추가해 보세요</strong>
                                    <span>클릭하여 이미지를 선택하세요.</span>
                                    <small>JPG, PNG 등 이미지 파일 (최대 1장)</small>
                                </label>

                                <input type="file" id="b_file" accept="image/*">
                                
                                <div id="preview"></div>

                                <button type="button" id="uploadBtn" disabled>
                                    이미지 업로드
                                </button>

                                <div id="uploadedImages"></div>

                            </div>
                        </div>
                    `)
                    }
                } else {
                    const img = $("<img>").attr({
                        // 서버가 반환한 context path 포함 URL을 그대로 사용한다.
                        // 임의로 /uploads를 덧붙이면 배포 context에 따라 중복 경로가 된다.
                        src: res.img.url,
                        alt: res.img.name
                    });

                    const div = $("<div>")
                        .addClass("uploaded-image")
                        .append(img);

                    imgWrapper.append(div);
                }
            },

            error: function () {
                console.error("이미지 목록을 불러오지 못했습니다.");
            }
        });
    }

    // 최초 이미지 목록 로딩
    loadImages();

});
