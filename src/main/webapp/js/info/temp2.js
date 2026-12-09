
function translateRes(arr, index){
    let url = new URL(window.location.href);
    let r_no = url.searchParams.get("r_no");

    let tl_data = null;
    if(tl_all_data[r_no] !== undefined){
        tl_data = tl_all_data[r_no][index];
    }

    if( tl_data !== null ){
        return arr.map( (v, i) => {
            return {
                ...v,
                name : tl_data[i].name,
                address : tl_data[i].address,
                access: tl_data[i].access,
            }
        })
    }

    return arr;
}

document.querySelectorAll(".sa_names").forEach((element) => {
    element.addEventListener("click", (e) => {
        const sName = e.target.dataset.jpName;
        const index = e.target.dataset.index;
        fetch(`/api/restaurant?address=${sName}`).then(res => res.json()).then((data) => {
            console.log(data.results.shop);
            let translated = translateRes(data.results.shop, index);

            renderRes(translated);

            // json_data.push( data.results.shop.map( (v) => {
            //     return {
            //         name : v.name,
            //         address : v.address,
            //         access : v.access,
            //     }
            // }) );
            //
            // console.log(json_data);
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