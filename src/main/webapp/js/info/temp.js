// 소도시 사진 가져오기

document.querySelectorAll(".area-eng-name").forEach(el => {
    const cityName = el.innerText;
    const params = new URLSearchParams({
        action: "query",
        generator: "search",
        gsrsearch: `${cityName} Japan`,
        gsrnamespace: "6",
        gsrlimit: "10",
        prop: "imageinfo",
        iiprop: "url",
        iiurlwidth: "500",
        format: "json",
        origin: "*"
    });

    fetch(`https://commons.wikimedia.org/w/api.php?${params}`)
        .then(response => response.json())
        .then(data => {
            console.log('도시 위키 내용 로드 ---')
            const pages = data.query?.pages;

            if (!pages) {
                console.log(cityName, "이미지 없음");
                return;
            }

            const firstImage = Object.values(pages)[0];
            const imageUrl = firstImage.imageinfo?.[0]?.thumburl;

            console.log(cityName, imageUrl);
            el.innerHTML = `<img src='${imageUrl}'>`;

        })
        .catch(error => console.error(cityName, error));
})