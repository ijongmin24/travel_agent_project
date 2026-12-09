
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


// 소도시 클릭 함수
function clickSA(id, saName) {
    console.log("소도시 클릭됨:", id);

    const target = document.getElementById(id);

    if (!target) return;

    target.classList.toggle("active");
}


document.addEventListener("DOMContentLoaded", async function () {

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


    // 직접 지정할 이미지 목록 (일본어 축제명: 사진위치)
    const fixedImages = {
        // [ 홋카이도 ba_no 2]
        // 오타루
        "小樽雪あかりの路": "https://www.sapporo.travel/cms/wp-content/uploads/2020/10/otaruyukiakari_main03-1200x600-1.jpg",
        "おたる潮まつり": "https://www.visit-hokkaido.jp/lsc/upfile/spot/0001/1009/11009_1_l.jpg",
        "住吉神社例大祭": "https://assets.st-note.com/img/1786315036-6aoYVqwOmIWLlPMifJGX0TvH.jpg?width=1200",
        // 하코다테
        "函館港まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT0ZdiNCgioHCGse8VGa1PIYoi5YLDihbsYJqcHs1g14NROfUasUm16IoKp&s=10",
        "はこだてクリスマスファンタジー": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSxYF2T2DiS2pUO3uG4DITrJmrxkKcnaM7EnCEtb5_RQYlFaYPKK0Aun0EI&s=10",
        "箱館五稜郭祭": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRoQ-Zd41Axs5AlE24jWL8X9eQaws4qSUG1sr8sxmZ8BarqjF6vtLb4uQE&s=10",
        // 후라노
        "北海へそ祭り": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSNIErfWx5PGUwzKqHMSd30tjt2RuVqObknDoU7CaQOu02prmmyEAWGuNk&s=10",
        "ふらのワインぶどう祭り": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRZ1doen0JorPIVuxFWHp67UgsUPuxz1BGzr8PiYzW6c_Le0ubgy9ce-1zC&s=10",
        "ふらのチーズ祭り": "https://prcdn.freetls.fastly.net/release_image/165352/3/165352-3-abd777c5b39aec9ed41b26251ad6284f-1000x750.jpg?format=jpeg&auto=webp&fit=bounds&width=2400&height=1260",
        // 비에이
        "宮様国際スキーマラソン": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT9R1tmVAThaagfW-RmLiqsUDNwRtL3RI5V28y11KvXTA&s=10",
        "那智の扇祭り": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR-grsVvOzskM3F7n76Lmf0benBCrD-ukrnvoK1C7NpR67ZPVrNWC35odE&s=10",
        "常滑焼まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSJSm8SPWg9v-PfCLlglbs1TCegv1GbzLWK_-56-1muSOYHCQvru932a1qD&s=10",
        // 아사히카와
        "旭川冬まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSHSgc1QInxTvntY4hKnAuNcgLEJ6tKlOlq3yokzpFgEDVN1GDZY_4ABkA&s=10",
        "旭川夏まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ15eprs77bdnEwdreLx0ukbqad3bxWU817-ketZ8sWzg&s",
        "北の恵み 食べマルシェ": "https://www.visit-hokkaido.jp/lsc/upfile/spot/0001/1446/11446_8_l.jpg",
        // 노보리베쓰
        "能代役七夕": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcREONerl4z4IItt4HzpQQEA9SS8RhFNvyGSz4F-MI3BjcCGwMCmv7sU_kI&s=10",
        "登別地獄まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTie07rdktdpwzqUscBjcOIFql0Ts6s95roDfiWEWUA2Q&s=10",
        "地獄の谷の鬼花火": "https://img.cooljapan-videos.com/files/member_posts/image/cea399ff3b519a52a668658378acfacf93f21c28.jpg",
        // 구시로
        "くしろ冬まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQxVvJmbQeJJjJ1aMNAslt66G7G44DUGiDlhQihCtZG3RpjcIj3UyGUWK9_&s=10",
        "くしろ港まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSmTwne4z5qWaBpP0RATscb8yaz_xz_u_TGyj4lO7dX9jhpaCteiPHRdMA&s=10",
        "釧路大漁どんぱく": "https://oss.allway-japan.com/wp-content/uploads/2026/07/EV_26002236_12649-768x576.jpg",
        // 시레토코
        "しれとこ産業まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTj18iGtK14URuo0aDq6Y3k3TIayewbzEb03p32Vw28fQ&s=10",
        "しれとこ斜里ねぷた": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSYJbfauW0PDr2fgqnQKUrkGiIEPzZ6yikCjmSbauTlReOsBkHDoy3EGM8&s=10",
        "蓮華会・蛙飛び行事": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSCGQZRGq3UVsxscik08bs3qF1FZGcN3J7lmA-ClX_BSDmAF6HB3a94c2fM&s=10",
        // 니세코
        "ニセコマラソンフェスティバル": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRyUKK1w_7Z6C0tDvbtPE5CNKPAhP2NHETIdrEl5O1QFmQNOmnyxEwHr5k&s=10",
        "ニセコ七夕まつり": "https://res.cloudinary.com/parks-assets/image/upload/f_auto,fl_lossy,q_auto/v1/media_national_parks/filer_public/23/62/2362b388-ea07-402a-a4b6-f16ca79b09b6/nikko_contents-collection2022_33_2_g5eufi",
        "にし阿波の花火": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTg90JzwLoDcLRsVH_5aUwx-abz_mZBEUnI_Yo0MBTdSg&s=10",
        // 도야코
        "十和田市秋まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ7h0V7NTpr6UDQVM7cat8bACgM_YWYGDLwnM33mkQACYoQdaDrR366GRs&s=10",
        "TOYAKOマンガ・アニメフェスタ": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ94VXdPWHhiOa6KyzAGd16uzWEHZ4M8ycxajVvdl2voxag5tir9N4rgiQ&s=10",
        "洞爺湖ロングラン花火大会": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR4Ag_AoKdL_iDVthJlcC67OQHSrwIwNzcCWi0brOuZ_qLEOnL83sNh9AoU&s=10",

        // [ 도쿄 ba_no 14 ]
        // 기치조지
        "吉祥寺音楽祭": "https://www.gotokyo.org/kr/story/guide/the-best-festivals-in-tokyo-and-japan/images/matsuri_bon-odori_in_tokyo_pxfree_1_main_670.webp",
        "吉祥寺薪能": "https://res-1.cloudinary.com/jnto/image/upload/w_2064,h_1300,c_fill,f_auto,fl_lossy,q_auto/v1666783223/nara/Nara_t_id257_1",
        "吉祥寺秋まつり": "https://www.gotokyo.org/shared/site_gotokyo/images/story/guide/autumn-local-festival-guide/sub_003_gd10103.webp",
        // 오메
        "青梅だるま市": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSErlY8HFCnpodBVfhfiPTWnE0o3rBTFOcfGaj0nyVig3v9n3yRCtcA0dj5&s=10",
        "吉野梅郷梅まつり": "https://www.gotokyo.org/kr/spot/ev164/images/main_gd10084_670.webp",
        "青梅大祭": "https://img.cooljapan-videos.com/r/1000x666/files/article_images/55e712253e6763adc2e13a2438c6162284f40894.jpg.webp",
        // 다카오산
        "高岡御車山祭": "https://img0.yna.co.kr/photo/reuters/2022/03/13/PRU20220313316501009_P4.jpg",
        "高尾山春季大祭": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR0_QtGY1orqeEmvuUZQncUb-OMnKpsRZd7oVEGDTYKDMSoOhN09xZZThE&s=10",
        "高尾山火渡り祭": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRO6PR7O0f_Kf4hJ0N2607RwVw0QjE8n2CNVzNF8YUwZv4KJHmHKtnYEjLH&s=10",
        // 오쿠타마
        "川野車人形": "https://file.newswire.co.kr/data/datafile2/thumb_640/2024/11/2108788548_20241108205732_2022935339.png",
        "奥多摩ふれあいまつり": "https://www.ana.co.jp/japan-travel-planner/area/kanto/tokyo/0000021/img013.jpg",
        "奥多摩納涼花火大会": "https://cdn.liveen.co.kr/news/photo/201808/227909_278984_5149.jpg",
        // 하치오지
        "八王子まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRgpsgcrJuFnub6T2KXvEH313CF4xw6BWXv_gJPp6_0M11iERRcjs4i6jV8&s=10",
        "八王子花火大会": "https://de5c3ya1fcot1.cloudfront.net/uploads/cover_image/image/8157/normal_webp_cover_image20250613-50-y5d8sl.jpg.webp",
        "八王子いちょう祭り": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQfl6CKSoK2D3Xsd7ajB27-4IDIldghiS_zB2WlfgX4zGYxmOoSMB-87vwD&s=10",
        // 미타카
        "三鷹阿波おどり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQKy-IPmctdopmosgEHdq0TMq2ha7Fv0pPHU8DY_OR54Pc7bpTyENRAk1Du&s=10",
        "三鷹市民まつり": "https://www.gotokyo.org/en/spot/ev101/images/ev101_gd10086_main_450.webp",
        "三鷹八幡大神社例大祭": "https://japan47go.g.kuroco-img.app/v=1694488961/files/topics/180649_ext_30_0.jpg",
        // 시바마타
        "柴又庚申": "https://article-image.travel.navitime.jp/img/NTJjtg2606008/image1.jpg",
        "柴又八幡神社神獅子舞": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTJ83uBz6vkpCjeDRJpomsRZ3hyEJ27LDjaER4arbmBBw&s=10",
        "寅さんサミット": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQXUgN_0cjOvPpfmy7-NQG2mPt2_gFGyJVr2ysMEiZofw&s=10",
        // 야나카
        "谷中まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQg1zzZZNeEJSzUQL0ec8nBsUoaXg0YkAAlImmfs4dGg2tOQ6n89ecnk-I&s=10",
        "谷中七福神巡り": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRVXMTVxPDZgRCQA7XaNr5rf1mXlfIunRm4d_AAAXd_GGq5-SdYOmbwSoC0&s=10",
        "谷中ひゃっこい祭り": "https://static.gltjp.com/glt/data/directory/14000/13110/20220525_100131_b95abdc8_w1920.webp",
        // 이즈오시마
        "伊豆大島椿まつり": "https://www.ana.co.jp/japan-travel-planner/area/kanto/tokyo/0000010/img002.jpg",
        "伊豆大島夏まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTXHPb60iw_DNoFYeW6_8Id0H5Nt0y6iQNtBo3nValFoSWhp6VVrrVAyTc&s=10",
        "伊豆大島ジオパークロゲイニング大会": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTCyDS-nb5Fuhp-XJhGtEY4FDsrNIovhqTEmctcQ2PqTNNnwgv9fRPG7tg&s=10",
        // 오가사와라
        "小笠原海開き": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS4vKzVz21SUUrKKj2fWaY52oDYJp0U3gYBgHWTq3_B5Z7drwvjhyPO3uo&s=10",
        "小笠原返還祭": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSPsYYwmZ98l-4zXW24qBetFfTG_jjnm9hkoc7qOyFAXby2Hj01AYjD8gfe&s=10",
        "小笠原大神山神社例大祭": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSdPKI_gKHJH9M8_8vTFC_qmRjqGavPDX2GCoWoka6HATqVv8_qPGE4K2-a&s=10",

        // [ 오사카 ba_no 28 ]
        // 도요노
        "とよのクリスマスコンサート": "https://d3ed8zo3ba2djd.cloudfront.net/local_journey/toyono10.webp",
        "とよの文化祭": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRU3w9AzkSmnZBFppaQTVxrHx79MQTPw85ndkgntKq2jac4MOCf00wbVPc&s=10",
        "豊科福俵曳き": "https://assets.hldycdn.com/805b63dc-f3b9-45f5-922b-2e4f9e952b87.jpeg",
        // 사카이
        "堺まつり": "https://img1.kakaocdn.net/thumb/R1280x0.fjpg/?fname=https://t1.kakaocdn.net/brunch/service/user/hoXZ/image/rj9aIDfsa_y3rHmZ5Da2dklN1Zk.jpg",
        "堺えびす祭": "https://resources.matcha-jp.com/resize/720x2000/2025/11/23-250676.webp",
        "大とんど": "https://cdn.jk-daily.co.kr/news/photo/202605/39566_32576_3725.png",
        // 스이타
        "吹田まつり": "https://d3ed8zo3ba2djd.cloudfront.net/yao_kawachi_ondo.webp",
        "最上まつり": "https://hoshinoresorts.com/guide/wp-content/uploads/2025/03/P4065754.jpg",
        "すいたフェスタ": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRYoBr5e_U20d5tQcVch-dqIr82P3GMwfXmGFkEYNR88Ebigg_yBP0LUJvd&s=10",
        // 히라카타
        "枚方まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQGweR1IRfOIybCCXd1cbTJSxr6-J7OlNazCg50gWJOdw&s=10",
        "枚方・百済フェスティバル": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTVDaY0qjrxo9Jd6mVgr94ylAL5b_bW3gw5RZCpMzXxlFH0mj5DImp7skA&s=10",
        "枚方宿くらわんか五六市": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQjUiNM_GBLXYWHaArH1KmDba1WJt85W6LW3ofbRz18dY5mj82RFpHJkkA&s=10",
        // 다카쓰키
        "こいのぼりフェスタ1000": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ9pt6U56D81okXlWurjhbXaAsGYMw_1rOE4HN9CZFpCwo7lF56W16Olfxe&s=10",
        "市民フェスタ高槻まつり": "https://assets.hldycdn.com/cdn-cgi/image/format=webp,quality=75,width=600/ed3161eb-ad6b-4877-b90e-0e3680f02dca.jpeg",
        "高山春の朝市祭り": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRzfbBGnsOzRsbBusG2hA01qjqQA_G_MZzc8BjQfAbpcQZBQgBQyt0Fp9s&s=10",
        // 기시와다
        "岸和田城まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSTEGI4dPMHRRZ1GaelSvFng1dH7-KqtmPwTJa-QIeVtqoOr98WE1RwSVY&s=10",
        "岸和田だんじり祭 10月祭礼": "https://osaka-info.jp/event/images/5ef1e7a2f27520fd104de60c41e13c076f19a75d.jpg",
        "岸和田だんじり祭": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSFu8YGDZR5tKPekf4dThLEOW-wSGaQCgy4T9VY4rWKr8l9yZ_UPQILN2YT&s=10",
        // 이즈미사노
        "日根野荘 大木の里 コスモス祭り": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQu6S4COfdlxyidLdBHFsLaL2z3cJ_44XhnLdo2eEnpxw&s=10",
        "泉佐野秋祭り": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRIEXHTRH_KMer-SP23r59JCaB1Of_KsqY1DIvZTw84-vEk3xPA5fBDgCkw&s=10",
        "日根神社 枕祭": "https://de5c3ya1fcot1.cloudfront.net/uploads/content_image/image/68664/pc_show_webp_06.JPEG.webp",
        //지난마치
        "じないまち雛めぐり": "https://rimage.gnst.jp/livejapan.com/public/article/detail/a/00/00/a0000994/img/ko/a0000994_parts_602e2ac78ec7c.jpg?20250228121200&q=80&rw=686&rh=490",
        "じないまち四季物語 後の雛まつり": "https://rimage.gnst.jp/livejapan.com/public/article/detail/a/00/00/a0000994/img/ko/a0000994_parts_602e2c4ad3f41.jpg?20250228121200&q=80&rw=620&rw=443",
        "じないまち四季物語 寺内町燈路": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR3lI2PYpw49ZE_LkzgJOwf-3LWNRhNXrxGrQEh1-U0DR_cuP2-DJn7Scc&s=10",
        // 미노오
        "明治の森箕面国定公園 もみじまつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQKmuNHN2W6WTiUl4APAWeQn6R5ADf9F55i2UxNscR42uwD1qG1iU7T9ks&s=10",
        "箕面の森 音と光の夜さんぽ": "https://resources.matcha-jp.com/resize/720x2000/2024/03/31-175800.webp",
        "箕面まつり": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQvQpwUmHgdOOht6O7VA37DGf9n5PO4iPMjTx45rx1JRdUsbEp7_-T97gk&s=10",
        // 이즈미
        "和泉市だんじり・みこしまつり": "https://ak-d.tripcdn.com/images/1mi6a12000tce2osd1C7C.jpg?proc=source/trip",
        "いずみの国 太鼓クリエイション": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS0OwKdaUGMTI_ALn9slti0degbExlBDoJHxonKKQzzVShYYcfm2NqN-XA&s=10",
        "和泉市民文化祭": "https://enewsjapan.com/data/tmp/2206/20220620094039_utvmikiy.jpg"
    };


    // 3. 이미지 적용
    for (const item of items) {

        try {

            const img = item.querySelector(".festival-img");

            if (!img) continue;


            // 고정 이미지 확인
            const fixedImage = fixedImages[item.dataset.fes];

            if (fixedImage) {

                img.src = fixedImage;

                console.log("고정 이미지 적용:", item.dataset.fes);

                continue;
            }


            // 일본어 검색
            let imageUrl = await searchImage(item.dataset.fes);


            // 일본어 검색 실패 시 영어 검색
            if (!imageUrl && item.dataset.fesEn) {

                console.log("일본어 검색 실패 → 영어 검색");

                imageUrl = await searchImage(item.dataset.fesEn);
            }


            // 이미지 적용
            if (imageUrl) {

                img.src = imageUrl;

            } else {

                console.log("최종 이미지 검색 실패:", item.dataset.fes);

            }

        } catch (error) {

            console.error("이미지 검색 오류:", item.dataset.fes, error);

        }

    }

});
