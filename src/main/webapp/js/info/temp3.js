
function translateRes(arr, r_no, idx){

    let tl_data = null;
    if(tl_all_data[r_no] !== undefined){
        tl_data = tl_all_data[r_no][idx];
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

let prevData = null;
let prevR_no;
let faultIdx = 0;

document.querySelectorAll(".sa_names").forEach((element) => {
    const sName = element.dataset.jpName;
    const sa_ba_no = element.dataset.sa_ba_no;
    const idx = Number(element.dataset.idx);
    fetch(`/api/restaurant?address=${sName}`).then(res => res.json()).then((data) => {
        // console.log(data.results.shop)
        let arr = translateRes(data.results.shop, sa_ba_no, idx);
        if( arr.length !== 0 ){
            prevData = arr;
            prevR_no = sa_ba_no;
        }
        renderRes(element, arr, sa_ba_no, faultIdx);
    })
})

function renderRes(element, data, r_no, idx) {
    if(data.length === 0 && prevData !== null){
        faultIdx++;
        renderRes(element, prevData, prevR_no, faultIdx);
        return;
    }
    faultIdx = 0;

    let content = "";
    let e = data[idx];
    content += `<div onclick="location.href='/info/restaurant?r_no=${r_no}'">
        <img src="${e.logo_image}">
       ${e.name}
    </div>`
    element.innerHTML = content;
}