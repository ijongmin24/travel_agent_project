const temp = {
    254 : 3,
    257 : 6,
    259 : 8,
    1 : 0,
    2 : 1,
    73 : 2,
    77 : 6,
    78 : 7,
    43 : 4,
    44 : 5
}

function translateRes(arr, r_no, sa_no){

    let tl_data = null;
    if(tl_all_data[r_no] !== undefined){
        tl_data = tl_all_data[r_no][temp[sa_no]];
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
    const sName = element.dataset.jpName;
    const sa_ba_no = element.dataset.sa_ba_no;
    const sa_no = element.dataset.sa_no;
    fetch(`/api/restaurant?address=${sName}`).then(res => res.json()).then((data) => {
        // console.log(data.results.shop)
        let arr = translateRes(data.results.shop, sa_ba_no, sa_no);
        renderRes(element, arr, sa_ba_no);
    })
})

function renderRes(element, data, r_no) {
    let content = "";
    let e = data[Math.floor(Math.random() * data.length)];
    content += `<div onclick="location.href='/info/restaurant?r_no=${r_no}'">
        <img src="${e.logo_image}">
       ${e.name}
    </div>`
    element.innerHTML = content;
}