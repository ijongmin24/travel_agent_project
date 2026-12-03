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
function renderRes(data){
    let content = "";
    data.forEach((e) => {
       content += `<img src=${e.logo_image} >`;
       content += `${e.name}`;
       content += `${e.address}`;
       content += `${e.budget}`;
       content += `${e.access}`;
    })
    resWrap.innerHTML = content;

}