// 가게 사진 가져오기

document.querySelectorAll(".sa_names").forEach((element) => {
    element.addEventListener("click", (e) => {
        const sName = e.target.dataset.jpName;
        console.log(sName);
        fetch(`/api/restaurant?address=${sName}`).then(res => res.json()).then((data) => {
            console.log(data.results.shop)
            renderRes(data.results.shop);
        })
    })
})

const resWrap = document.querySelector(".restaurant-wrap");

function renderRes(data) {
    let content = "";
    data.forEach((e) => {
        content += `<div>
            <img src="${e.logo_image}">
            <div class="restaurant-name">${e.name}</div>
           <div class="restaurant-address">${e.address}</div>
           <div class="restaurant-access">${e.access}</div>
        </div>`
    })
    resWrap.innerHTML = content;


}