// 소도시 클릭 시 제품 목록 열기/닫기
console.log("info_event.js 파일 실행됨!");

function clickSA(id) {
    console.log("소도시 클릭됨:", id);

    const target = document.getElementById(id);

    if (!target) return;

    target.classList.toggle("active");
}