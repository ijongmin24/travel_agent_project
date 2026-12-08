document.querySelectorAll(".sa_names").forEach((element) => {
    const sName = element.dataset.jpName;
    const sa_ba_no = element.dataset.sa_ba_no;
    // console.log(sa_ba_no);
    fetch(`/api/restaurant?address=${sName}`).then(res => res.json()).then((data) => {
        // console.log(data.results.shop)
        renderRes(element, data.results.shop, sa_ba_no);
    })
})

function renderRes(element, data, r_no) {
    let content = "";
    let e = data[0];
    content += `<div onclick="location.href='/info/restaurant?r_no=${r_no}'">
        <img src="${e.logo_image}">
       ${e.name}
    </div>`
    element.innerHTML = content;
}