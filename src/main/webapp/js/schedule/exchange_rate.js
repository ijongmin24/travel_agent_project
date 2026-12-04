let exchangeRate = null;

// 페이지 로딩 시 환율 초기화
async function initExchangeRate() {
    try {
        const response = await fetch(
            "https://api.frankfurter.dev/v2/rate/JPY/KRW"
        );

        if (!response.ok) throw new Error("환율 조회 실패");

        const data = await response.json();

        console.log(data);

        exchangeRate = data.rate;

    } catch (error) {
        console.error(error);
    }
}

// 동기식 환산 함수
function convertToKRW(jpy) {
    if (exchangeRate === null) return null;

    return Math.round(Number(jpy) * exchangeRate);
}