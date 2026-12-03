const routeModal = document.querySelector("#route-modal");
const routeForm = document.querySelector("#route-form");

// 등록 모달
function openRouteCreate(
    scheduleNo,
    fromNo,
    toNo,
    fromName,
    toName
) {
    routeForm.reset();

    routeForm.rt_no.value = "";
    routeForm.rt_s_no.value = scheduleNo;
    routeForm.rt_spot_no_from.value = fromNo;
    routeForm.rt_spot_no_to.value = toNo;

    document.querySelector("#route-from-name").textContent = fromName;
    document.querySelector("#route-to-name").textContent = toName;

    document.querySelector("#route-modal-title").textContent =
        "이동 경로 등록";

    routeModal.showModal();
}

// 수정 모달
function openRouteEdit(route) {
    routeForm.reset();

    routeForm.rt_no.value = route.routeNo;
    routeForm.rt_s_no.value = route.sNo;
    routeForm.rt_spot_no_from.value = route.from;
    routeForm.rt_spot_no_to.value = route.to;

    routeForm.rt_transport_type.value = route.transport;
    routeForm.rt_distance.value = route.distance;
    routeForm.rt_duration.value = route.duration;
    routeForm.rt_price.value = route.price;

    document.querySelector("#route-from-name").textContent =
        route.fromName;

    document.querySelector("#route-to-name").textContent =
        route.toName;

    document.querySelector("#route-modal-title").textContent =
        "이동 경로 수정";

    routeModal.showModal();
}

function closeRouteModal() {
    routeModal.close();
}

async function deleteRoute(rt_no){

    try {
        const response = await fetch(`/route/delete?rt_no=${rt_no}`);

        if (!response.ok) {
            throw new Error("경로 삭제 실패");
        }

        getSpots();

    } catch (error) {
        console.error(error);
        alert("경로 삭제 중 오류가 발생했습니다.");
    }
}

routeForm.addEventListener("submit", async (e) => {
    e.preventDefault();

    const formData = new FormData(routeForm);

    const routeNo = formData.get("rt_no");

    const data = Object.fromEntries(formData.entries());

    const url = routeNo
        ? "/route/update"
        : "/route/add";

    if(!routeNo){
        data.rt_no = "0"; // 그냥 가짜 데이터
    }

    try {
        const response = await fetch(url, {
            method : 'POST',
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(data)
        });

        if (!response.ok) {
            throw new Error("경로 저장 실패");
        }

        routeModal.close();

        // 해당 일정의 경로 카드 갱신
        // location.reload();
        getSpots();

    } catch (error) {
        console.error(error);
        alert("경로 저장 중 오류가 발생했습니다.");
    }
});

document.addEventListener("click", (e) => {
    const btn = e.target.closest(".route-edit-btn");

    if (!btn) return;

    const route = btn.dataset;

    openRouteEdit(route);
});