
$(function () {
    const editor = document.getElementById("editor");
    const addImageBtn = document.getElementById("addImageBtn");
    const blockFile = document.getElementById("blockFile");
    const uploadFiles = document.getElementById("uploadFiles");
    const form = editor.closest("form");

    let savedRange = null;
    let selectedFiles = [];

    // 커서 위치 저장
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

    // 사진 버튼 클릭 시 커서 위치 유지
    addImageBtn.addEventListener("mousedown", function (e) {
        e.preventDefault();
        saveCursor();
    });

    addImageBtn.addEventListener("click", function () {
        blockFile.click();
    });

    // 이미지 선택
    blockFile.addEventListener("change", function () {
        Array.from(blockFile.files).forEach(function (file) {
            if (!file.type.startsWith("image/")) return;

            const fileIndex = selectedFiles.length;
            selectedFiles.push(file);

            insertImage(file, fileIndex);
        });

        blockFile.value = "";
    });

    // 텍스트 블록 생성
    function createTextBlock() {
        const textBlock = document.createElement("div");
        textBlock.className = "editor-text";
        textBlock.innerHTML = "<br>";

        editor.appendChild(textBlock);

        return textBlock;
    }

    // 이미지 삽입
    function insertImage(file, fileIndex) {
        let range = savedRange;

        if (!range || !editor.contains(range.commonAncestorContainer)) {
            const textBlocks = editor.querySelectorAll(".editor-text");
            const lastBlock = textBlocks[textBlocks.length - 1];

            if (lastBlock) {
                range = document.createRange();
                range.selectNodeContents(lastBlock);
                range.collapse(false);
            } else {
                const textBlock = createTextBlock();
                range = document.createRange();
                range.selectNodeContents(textBlock);
                range.collapse(false);
            }
        }

        let node = range.startContainer;

        let textBlock = node.nodeType === 1
            ? node.closest(".editor-text")
            : node.parentElement.closest(".editor-text");

        if (!textBlock || !editor.contains(textBlock)) {
            textBlock = createTextBlock();
            range = document.createRange();
            range.selectNodeContents(textBlock);
            range.collapse(false);
        }

        // 커서 뒤쪽 텍스트 분리
        const afterRange = range.cloneRange();
        afterRange.setEnd(textBlock, textBlock.childNodes.length);

        const afterContent = afterRange.extractContents();

        // 이미지 블록 생성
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

        imageBlock.appendChild(img);
        imageBlock.appendChild(deleteBtn);

        // 이미지 뒤쪽 텍스트 블록
        const nextTextBlock = document.createElement("div");
        nextTextBlock.className = "editor-text";

        if (afterContent.childNodes.length > 0) {
            nextTextBlock.appendChild(afterContent);
        } else {
            nextTextBlock.innerHTML = "<br>";
        }

        textBlock.after(imageBlock);
        imageBlock.after(nextTextBlock);

        // 커서를 이미지 뒤쪽으로 이동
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

    // 파일 input과 이미지 인덱스 동기화
    function rebuildFileInput() {
        const dt = new DataTransfer();
        const fileMap = new Map();

        let newIndex = 0;

        selectedFiles.forEach(function (file, oldIndex) {
            if (file !== null) {
                dt.items.add(file);
                fileMap.set(oldIndex, newIndex);
                newIndex++;
            }
        });

        // 업로드 파일 목록 갱신
        uploadFiles.files = dt.files;

        // 이미지 블록 인덱스 갱신
        editor.querySelectorAll(".editor-image").forEach(function (block) {
            if (block.dataset.fileIndex !== undefined) {
                const oldIndex = Number(block.dataset.fileIndex);

                if (fileMap.has(oldIndex)) {
                    block.dataset.fileIndex = fileMap.get(oldIndex);
                }
            }
        });

        // 삭제된 파일 제거
        selectedFiles = selectedFiles.filter(function (file) {
            return file !== null;
        });
    }

    // 이미지 삭제
    editor.addEventListener("click", function (e) {
        if (!e.target.classList.contains("delete-image")) return;

        const imageBlock = e.target.closest(".editor-image");

        if (!imageBlock) return;

        // 새 이미지라면 업로드 목록에서도 제거
        if (imageBlock.dataset.fileIndex !== undefined) {
            const fileIndex = Number(imageBlock.dataset.fileIndex);
            selectedFiles[fileIndex] = null;
        }

        imageBlock.remove();

        rebuildFileInput();
    });

    // 수정 완료 시 본문 데이터 생성
    form.addEventListener("submit", function () {
        const contentData = [];
        const plainText = [];

        Array.from(editor.children).forEach(function (block) {

            // 텍스트 블록
            if (block.classList.contains("editor-text")) {
                const text = block.innerText
                    .replace(/\u00a0/g, " ")
                    .trim();

                if (text) {
                    contentData.push({
                        type: "TEXT",
                        content: text
                    });

                    plainText.push(text);
                }
            }

            // 이미지 블록
            else if (block.classList.contains("editor-image")) {

                // 기존 이미지
                if (block.dataset.existingImage) {
                    contentData.push({
                        type: "IMAGE",
                        content: block.dataset.existingImage
                    });
                }

                // 새 이미지
                else if (block.dataset.fileIndex !== undefined) {
                    contentData.push({
                        type: "IMAGE",
                        fileIndex: Number(block.dataset.fileIndex)
                    });
                }
            }
        });

        document.getElementById("contentData").value =
            JSON.stringify(contentData);

        document.getElementById("b_content").value =
            plainText.join("\n\n");

        console.log("수정 전송 데이터:", contentData);
    });
});
