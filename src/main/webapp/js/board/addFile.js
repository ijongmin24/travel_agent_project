
let selectedFiles = [];

$(function () {

    const fileInput = document.getElementById("b_file");
    const uploadFiles = document.getElementById("uploadFiles");
    const preview = document.getElementById("preview");

    let previewUrls = [];

    // ★ 추가: 현재 드래그 중인 이미지의 인덱스
    let dragIndex = null;

    // 파일 선택
    fileInput.addEventListener("change", function () {

        let newFiles = Array.from(this.files);

        selectedFiles.push(...newFiles);

        updateFiles();

        this.value = "";
    });

    // 파일 목록 갱신
    function updateFiles() {

        let dataTransfer = new DataTransfer();

        selectedFiles.forEach(file => {
            dataTransfer.items.add(file);
        });

        // 서버로 전송할 파일 목록 설정
        uploadFiles.files = dataTransfer.files;

        // 기존 미리보기 URL 정리
        previewUrls.forEach(url => URL.revokeObjectURL(url));
        previewUrls = [];

        preview.innerHTML = "";

        selectedFiles.forEach((file, index) => {

            let div = document.createElement("div");
            div.className = "preview-item";

            // ★ 추가: 드래그 가능하도록 설정
            div.draggable = true;

            let img = document.createElement("img");

            let imageUrl = URL.createObjectURL(file);
            previewUrls.push(imageUrl);

            img.src = imageUrl;
            img.alt = file.name;

            div.appendChild(img);

            // 삭제 버튼
            let button = document.createElement("button");
            button.type = "button";
            button.textContent = "×";
            button.className = "preview-delete";

            button.addEventListener("click", function () {
                selectedFiles.splice(index, 1);
                updateFiles();
            });

            div.appendChild(button);

            // ★ 추가: 드래그 시작
            div.addEventListener("dragstart", function (e) {
                dragIndex = index;
                div.classList.add("dragging");
                e.dataTransfer.effectAllowed = "move";
            });

            // ★ 추가: 드래그 중인 이미지를 놓을 수 있도록 설정
            div.addEventListener("dragover", function (e) {
                e.preventDefault();
                e.dataTransfer.dropEffect = "move";
            });

            // ★ 추가: 이미지 순서 변경
            div.addEventListener("drop", function (e) {
                e.preventDefault();

                let targetIndex = index;

                if (dragIndex === null || dragIndex === targetIndex) {
                    return;
                }

                // 기존 위치에서 파일 꺼내기
                let movedFile = selectedFiles.splice(dragIndex, 1)[0];

                // 새로운 위치에 삽입
                selectedFiles.splice(targetIndex, 0, movedFile);

                dragIndex = null;

                updateFiles();
            });

            // ★ 추가: 드래그 종료
            div.addEventListener("dragend", function () {
                dragIndex = null;
                div.classList.remove("dragging");
            });

            preview.appendChild(div);
        });
    }

});
