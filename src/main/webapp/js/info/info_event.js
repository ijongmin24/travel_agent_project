// 소도시 클릭 시 제품 목록 열기/닫기
console.log("info_event.js 파일 실행됨!");
const params = new URLSearchParams({
    action: "query",
    generator: "search",
    prop: "imageinfo",
    iiprop: "url",
    iiurlwidth: "500",
    gsrnamespace: "6",
    format: "json",
    origin: "*"
});



document.addEventListener("DOMContentLoaded", async function (event) {


// const items = document.querySelectorAll(".area-info");
//
// for (const item of items) {
//
//     const requestParams = new URLSearchParams(params);
//     // requestParams.set("gsrsearch", item.dataset.fesEn); //16
//     requestParams.set("gsrsearch", item.dataset.fes); //16
//     // requestParams.set("gsrsearch", "Hakodate Christmas Fantasy");
//
//
//     console.log("검색 시작:", requestParams.get("gsrsearch"));
//
//     const response = await fetch(
//         `https://commons.wikimedia.org/w/api.php?${requestParams}`
//     );
//
//     const data = await response.json();
//
//     console.log("검색 결과:", data);
//
//     const pages = data?.query?.pages;
//
//     if (!pages || Object.keys(pages).length === 0) {
//         console.log("검색 결과 없음");
//         continue;
//     }
//
//     const page = Object.values(pages)[0];
//     const imageUrl = page?.imageinfo?.[0]?.thumburl;
//
//     if (imageUrl) {
//         item.querySelector(".festival-img").src = imageUrl;
//     }
// }


// 1. Wikimedia 이미지 검색 함수
    async function searchImage(keyword) {

        const requestParams = new URLSearchParams(params);
        requestParams.set("gsrsearch", keyword);

        console.log("검색 시작:", keyword);

        const response = await fetch(
            `https://commons.wikimedia.org/w/api.php?${requestParams}`
        );

        if (!response.ok) {
            throw new Error(`HTTP 오류: ${response.status}`);
        }

        const data = await response.json();

        const pages = data?.query?.pages;

        if (!pages) {
            return null;
        }

        const page = Object.values(pages)[0];

        return page?.imageinfo?.[0]?.thumburl || null;
    }


// 2. 축제별 이미지 검색
    const items = document.querySelectorAll(".area-info");

    for (const item of items) {

        try {

            // 일본어 검색 먼저
            let imageUrl = await searchImage(item.dataset.fes);

            // 일본어 결과가 없으면 영어로 검색
            if (!imageUrl && item.dataset.fesEn) {

                console.log("일본어 검색 실패 → 영어 검색");

                imageUrl = await searchImage(item.dataset.fesEn);
            }

            // 이미지 적용
            if (imageUrl) {

                const img = item.querySelector(".festival-img");

                if (img) {
                    img.src = imageUrl;
                }

            } else {
                console.log("최종 이미지 검색 실패:", item.dataset.fes);
            }

        } catch (error) {

            console.error("이미지 검색 오류:", item.dataset.fes, error);

        }

    }
})








function clickSA(id, saName) {
    console.log("소도시 클릭됨:", id);

    const target = document.getElementById(id);

    if (!target) return;

    target.classList.toggle("active");
}