
$(function () {
    const editor = document.getElementById("editor");
    const addImageBtn = document.getElementById("addImageBtn");
    const blockFile = document.getElementById("blockFile");

    let savedRange = null;
    let selectedFiles = [];

    // 처음 편집기에 빈 텍스트 영역 생성
    if (editor.children.length === 0) {
        createTextBlock();
    }

    function createTextBlock() {
        const textBlock = document.createElement("div");
        textBlock.className = "editor-text";
        textBlock.innerHTML = "<br>";
        editor.appendChild(textBlock);
        return textBlock;
    }

    // 현재 커서 위치 저장
    function saveCursor() {
        const selection = window.getSelection();

        if (!selection.rangeCount) return;

        const range = selection.getRangeAt(0);

        if (editor.contains(range.commonAncestorContainer)) {
            savedRange = range.cloneRange();
        }
    }

    editor.addEventListener("keyup", saveCursor);
    editor.addEventListener("mouseup", saveCursor);
    editor.addEventListener("input", saveCursor);

    // 사진 버튼을 눌러도 편집기 포커스가 사라지지 않도록 처리
    addImageBtn.addEventListener("mousedown", function (e) {
        e.preventDefault();
        saveCursor();
    });

    // 사진 선택창 열기
    addImageBtn.addEventListener("click", function () {
        blockFile.click();
    });

    // 사진 선택 후 편집기에 삽입
    blockFile.addEventListener("change", function () {
        const files = Array.from(blockFile.files);

        files.forEach(function (file) {
            if (!file.type.startsWith("image/")) return;

            const fileIndex = selectedFiles.length;
            selectedFiles.push(file);

            insertImage(file, fileIndex);
        });

        blockFile.value = "";
    });

    function insertImage(file, fileIndex) {
        let range = savedRange;

        // 저장된 커서가 없으면 편집기 끝에 삽입
        if (!range || !editor.contains(range.commonAncestorContainer)) {
            const textBlocks = editor.querySelectorAll(".editor-text");
            const lastBlock = textBlocks[textBlocks.length - 1];

            if (!lastBlock) {
                createTextBlock();
            }

            const target = editor.querySelector(".editor-text:last-of-type");
            range = document.createRange();
            range.selectNodeContents(target);
            range.collapse(false);
        }

        // 현재 커서가 위치한 텍스트 영역 찾기
        let node = range.startContainer;
        let textBlock = node.nodeType === 1
            ? node.closest(".editor-text")
            : node.parentElement.closest(".editor-text");

        // 텍스트 영역 밖이면 새 영역 생성
        if (!textBlock || !editor.contains(textBlock)) {
            textBlock = createTextBlock();
            range = document.createRange();
            range.selectNodeContents(textBlock);
            range.collapse(false);
        }

        // 커서 뒤쪽 텍스트를 분리
        const afterRange = range.cloneRange();
        afterRange.setEnd(textBlock, textBlock.childNodes.length);

        const afterContent = afterRange.extractContents();

        // 이미지 영역 생성
        const imageBlock = document.createElement("div");
        imageBlock.className = "editor-image";
        imageBlock.contentEditable = "false";
        imageBlock.dataset.fileIndex = fileIndex;

        const img = document.createElement("img");
        img.src = URL.createObjectURL(file);

        const deleteBtn = document.createElement("button");
        deleteBtn.type = "button";
        deleteBtn.className = "delete-image";
        deleteBtn.textContent = "×";

        deleteBtn.addEventListener("click", function () {
            selectedFiles[fileIndex] = null;
            URL.revokeObjectURL(img.src);
            imageBlock.remove();
            rebuildFileInput();
        });

        imageBlock.appendChild(img);
        imageBlock.appendChild(deleteBtn);

        // 이미지 뒤쪽 텍스트 영역 생성
        const nextTextBlock = document.createElement("div");
        nextTextBlock.className = "editor-text";

        if (afterContent.childNodes.length > 0) {
            nextTextBlock.appendChild(afterContent);
        } else {
            nextTextBlock.innerHTML = "<br>";
        }

        // 이미지와 텍스트를 현재 위치에 삽입
        textBlock.after(imageBlock);
        imageBlock.after(nextTextBlock);

        // 이미지 다음 위치로 커서 이동
        const selection = window.getSelection();
        const newRange = document.createRange();

        newRange.selectNodeContents(nextTextBlock);
        newRange.collapse(true);

        selection.removeAllRanges();
        selection.addRange(newRange);

        savedRange = newRange.cloneRange();
        editor.focus();

        rebuildFileInput();
    }

    // 실제 전송할 파일 목록 갱신
    function rebuildFileInput() {
        const uploadFiles = document.getElementById("uploadFiles");
        const dt = new DataTransfer();

        const fileMap = new Map();
        let newIndex = 0;

        selectedFiles.forEach(function (file, oldIndex) {
            if (file) {
                dt.items.add(file);
                fileMap.set(oldIndex, newIndex);
                newIndex++;
            }
        });

        uploadFiles.files = dt.files;

        // 이미지 블록의 파일 번호도 갱신
        editor.querySelectorAll(".editor-image").forEach(function (block) {
            const oldIndex = Number(block.dataset.fileIndex);

            if (fileMap.has(oldIndex)) {
                block.dataset.fileIndex = fileMap.get(oldIndex);
            }
        });

        selectedFiles = selectedFiles.filter(file => file !== null);
    }

    // 게시글 등록 시 텍스트와 이미지 순서를 JSON으로 변환
    const form = editor.closest("form");

    form.addEventListener("submit", function () {
        const contentData = [];

        Array.from(editor.children).forEach(function (block) {

            // 텍스트 블록
            if (block.classList.contains("editor-text")) {
                const text = block.innerText
                    .replace(/\u00a0/g, " ")
                    .replace(/\r\n/g, "\n")
                    .replace(/\n[ \t]*\n(\s*\n)*/g, "\n\n")
                    .trim();

                if (text) {
                    contentData.push({
                        type: "TEXT",
                        content: text
                    });
                }
            }

            // 이미지 블록
            else if (block.classList.contains("editor-image")) {
                contentData.push({
                    type: "IMAGE",
                    fileIndex: Number(block.dataset.fileIndex)
                });
            }
        });

        document.getElementById("contentData").value =
            JSON.stringify(contentData);

        console.log("전송할 본문 데이터:", contentData);
    });

});