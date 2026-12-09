// 소도시 사진 가져오기

// 직접 지정할 고정 이미지
const fixedCityImages = {
    // 홋카이도
    "小樽": "https://hoshinoresorts.com/guide/wp-content/uploads/2022/08/hkdotrkk1-2.jpg",
    "函館": "https://rimage.gnst.jp/livejapan.com/public/article/detail/a/10/00/a1000306/img/ko/a1000306_parts_5ebd1f6286d88.jpg?20210417101700&q=80&rw=686&rh=490",
    "富良野": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSOEATzoygwJ4eUB5nTnJ7zxzrpaJHBwzUDBQmdxH6-CixFEKCQWfZmm4I&s=10",
    "美瑛": "https://file2.nocutnews.co.kr/newsroom/image/2017/02/02/20170202202844882065.jpg",
    "旭川": "https://res.klook.com/image/upload/fl_lossy.progressive,w_750,c_limit,q_60/Mobile/City/zm0vjsawxw6ffv1xnwtn.jpg",
    "登別": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTFABr9v8d7jK0eq3IdAKRzRwGUTSzI8-AG2ZwcJnvTAjmKxLT4c5oOr-s&s=10",
    "釧路": "https://img.activityjapan.com/wi/hokkaido_kushirogawa_canoe_001.jpg",
    "知床": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQRTTRw-M6fuxnH0BC24ey6m8EsmjEsxisdnD_yIkK40jO5uoCvcS5CAKc&s=10",
    "ニセコ": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTnkcX6OLZxpABXvgTkEYgdlsKsiQgMjiS-_V9E2NM5PQH6QjQIgo1kiLVV&s=10",
    "洞爺湖": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT6EBT7cxYD1EJjFZS4mqJgCjiqgTd0M8ImS089hMSfgcvkXLT-bC6oj1f1&s=10",

    // 도쿄
    "吉祥寺": "https://article-image.travel.navitime.jp/img/NTJtrv0964/12.jpg",
    "小笠原": "https://i.namu.wiki/i/n6O1jwkqUSHOAozlGpcXOHGQj-Hi2tKaVj27Jj6FhpcG5mCChA3jB_gmsyd6QnN6wWAgYbkxOb7t_SFIssgf-w.webp",
    "谷中": "https://www.gotokyo.org/kr/destinations/northern-tokyo/yanaka-and-nezu/images/area013_0996_12.jpg",
    "柴又": "https://www.gotokyo.org/kr/destinations/northern-tokyo/shibamata/images/33_0115_4.jpg",
    "八王子": "https://static.gltjp.com/glt/data/article/21000/20680/20240418_164213_ec426c25_w1920.webp",
    "高尾山": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRHKsu9gkCiLIrOXt-ay4Ao3fhCLOegNW843mEKZIPqtccmMqzmXOe8GLY&s=10",
    "青梅": "https://mblogthumb-phinf.pstatic.net/MjAxODExMDJfMjY0/MDAxNTQxMTQ0ODQ2OTUz.BgSnZ1Pl4-8KghGASGA9IYJ7lOXbo3MSbSc34J0esNgg.ENkIi7FGPZBR7ghX7VnqaLwvQjZDFaXPxrTjrZLsxX8g.JPEG.tnwjd2360/DSCF9290.jpg?type=w800",
    "伊豆大島": "https://img.activityjapan.com/wi/izuoshima-tourist-spot_19.jpg",
    "三鷹": "https://static.gltjp.com/glt/data/article/22000/21387/20260417_101806_cb64daf5_w1920.webp",
    "奥多摩": "https://www.gotokyo.org/kr/destinations/outlying-area/okutama-and-around/images/main.webp",

    // 오사카
    "豊能": "https://search.pstatic.net/common/?src=http%3A%2F%2Fblogfiles.naver.net%2FMjAxNzA0MTFfMTA1%2FMDAxNDkxODgyNzA5OTk1.RpztgszMm4Bw7nMINx9mVjlfhJ1DqNnT662iqzTxZQsg.welwCz1Ei1LTlv7FjvD9olXasbqbjlugDyw1BCAjqQMg.JPEG.hyun68%2FDSC_0316.JPG&type=sc960_832",
    "枚方": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS7lDU8Vdxbb64Dvtawfb-wkZtM0w9lyyVOdxtzGvmRLdDlXrThC1I_C6ce&s=10",
    "岸和田": "https://i.namu.wiki/i/GiBtNE09E6YQ2c7FS32_V5sc2l13Bctk8bH9Wg6EiDHFyECekfjoa9XfWxIpHauM-ZNSilkVqtrFXvWeBTj8sA.webp",
    "富田林": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTqFvFdjVrvjzs30BxA4MhkT8IcCU39yTRlozdVmzksEA&s=10",
    "和泉": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTQSUCjuBjOMnk-vgIPEZedhhrvXu-v_RwmT1q5-x3WoYzzLA7NAaDuUMc&s=10",
    "吹田": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQYF00m6CbgUlmHYkKrODolabrxYLHijWlJcfkSKuyvyYbNyoNneYIMXDQ&s=10",
    "高槻": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRrr7YfmcMHHeZM_4W2LBIaQRZ6DshmxItc_lX14kHmynsw19HCD-t8MtsP&s=10",
    "泉佐野": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQPPrGzyItH873g8gxzDKSTl9_NiuuWs8_oG4x-di9_7c_ehvsB-TUe_3U&s=10",
    "箕面": "https://img.enjoy-osaka-kyoto-kobe.com/wp-content/uploads/2023/09/15123747/10_minoh-1024x682.webp",
    "堺": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRyKjTctrUJoI-Oy4NsUE3tt0hgrquhm2obICeQAszCn4MLWfxMNICGaEw&s=10"
};

document.querySelectorAll(".area-eng-name").forEach(el => {

    const cityName = el.innerText.trim();

    // 1. 고정 이미지 확인
    const fixedImage = fixedCityImages[cityName];

    if (fixedImage) {

        console.log(cityName, "고정 이미지 적용");

        el.innerHTML = `<img src="${fixedImage}" alt="${cityName}">`;

        return;
    }

    // 2. 고정 이미지가 없으면 기존 API 실행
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

            console.log("도시 위키 내용 로드 ---");

            const pages = data.query?.pages;

            if (!pages) {
                console.log(cityName, "이미지 없음");
                return;
            }

            const firstImage = Object.values(pages)[0];
            const imageUrl = firstImage.imageinfo?.[0]?.thumburl;

            console.log(cityName, imageUrl);

            if (imageUrl) {
                el.innerHTML = `<img src="${imageUrl}" alt="${cityName}">`;
            }

        })
        .catch(error => console.error(cityName, error));

});