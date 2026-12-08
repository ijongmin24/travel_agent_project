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
        content += `<div><img src="${e.logo_image}">
           ${e.name}
           ${e.address}
           ${e.budget}
           ${e.access}
    </div>`
    })
    resWrap.innerHTML = content;


}