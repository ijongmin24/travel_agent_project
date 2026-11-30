const url = new URL(window.location.href);

// google place api 사용중

(g => {
    var h, a, k, p = "The Google Maps JavaScript API", c = "google", l = "importLibrary", q = "__ib__", m = document,
        b = window;
    b = b[c] || (b[c] = {});
    var d = b.maps || (b.maps = {}), r = new Set, e = new URLSearchParams,
        u = () => h || (h = new Promise(async (f, n) => {
            await (a = m.createElement("script"));
            e.set("libraries", [...r] + "");
            for (k in g) e.set(k.replace(/[A-Z]/g, t => "_" + t[0].toLowerCase()), g[k]);
            e.set("callback", c + ".maps." + q);
            a.src = `https://maps.${c}apis.com/maps/api/js?` + e;
            d[q] = f;
            a.onerror = () => h = n(Error(p + " could not load."));
            a.nonce = m.querySelector("script[nonce]")?.nonce || "";
            m.head.append(a)
        }));
    d[l] ? console.warn(p + " only loads once. Ignoring:", g) : d[l] = (f, ...n) => r.add(f) && u().then(() => d[l](f, ...n))
})({
    key: CONFIG.DEMO_KEY,
    v: "weekly",
});
const data = {};

let map;
// let center = initRegion();
// {lat: -34.397, lng: 150.644};

const regions = [
    // 1. 홋카이도
    {north: 45.56, south: 41.35, west: 139.33, east: 145.82},
    // 2. 아오모리
    {north: 41.55, south: 40.22, west: 139.80, east: 141.69},
    // 3. 이와테
    {north: 40.45, south: 38.75, west: 140.65, east: 142.07},
    // 4. 미야기
    {north: 38.95, south: 37.77, west: 140.27, east: 141.68},
    // 5. 아키타
    {north: 40.51, south: 38.87, west: 139.69, east: 140.98},
    // 6. 야마가타
    {north: 39.23, south: 37.73, west: 139.52, east: 140.63},
    // 7. 후쿠시마
    {north: 37.98, south: 36.79, west: 139.16, east: 141.05},
    // 8. 이바라키
    {north: 36.95, south: 35.74, west: 139.69, east: 140.85},
    // 9. 도치기
    {north: 37.16, south: 36.18, west: 139.33, east: 140.29},
    // 10. 군마
    {north: 37.06, south: 36.06, west: 138.39, east: 139.68},
    // 11. 사이타마
    {north: 36.28, south: 35.75, west: 138.71, east: 139.90},
    // 12. 지바
    {north: 36.10, south: 34.89, west: 139.73, east: 140.87},
    // 13. 도쿄
    {north: 35.90, south: 35.50, west: 138.92, east: 139.92},
    // 14. 가나가와
    {north: 35.68, south: 35.13, west: 138.92, east: 139.80},
    // 15. 니가타
    {north: 38.55, south: 36.73, west: 137.64, east: 139.88},
    // 16. 도야마
    {north: 36.98, south: 36.27, west: 136.77, east: 137.76},
    // 17. 이시카와
    {north: 37.85, south: 36.07, west: 136.23, east: 137.36},
    // 18. 후쿠이
    {north: 36.29, south: 35.34, west: 135.45, east: 136.83},
    // 19. 야마나시
    {north: 35.98, south: 35.17, west: 138.18, east: 139.13},
    // 20. 나가노
    {north: 37.05, south: 35.20, west: 137.33, east: 138.73},
    // 21. 기후
    {north: 36.46, south: 35.15, west: 136.27, east: 137.66},
    // 22. 시즈오카
    {north: 35.65, south: 34.57, west: 137.47, east: 139.18},
    // 23. 아이치
    {north: 35.42, south: 34.58, west: 136.67, east: 137.84},
    // 24. 미에
    {north: 35.25, south: 33.72, west: 135.85, east: 136.99},
    // 25. 시가
    {north: 35.71, south: 34.79, west: 135.76, east: 136.46},
    // 26. 교토
    {north: 35.78, south: 34.70, west: 134.85, east: 136.06},
    // 27. 오사카
    {north: 35.02, south: 34.27, west: 135.10, east: 135.75},
    // 28. 효고
    {north: 35.68, south: 34.16, west: 134.25, east: 135.47},
    // 29. 나라
    {north: 34.78, south: 33.85, west: 135.55, east: 136.22},
    // 30. 와카야마
    {north: 34.38, south: 33.43, west: 135.05, east: 136.00},
    // 31. 돗토리
    {north: 35.62, south: 35.00, west: 133.08, east: 134.52},
    // 32. 시마네
    {north: 36.32, south: 34.65, west: 131.67, east: 133.38},
    // 33. 오카야마
    {north: 35.36, south: 34.45, west: 133.26, east: 134.42},
    // 34. 히로시마
    {north: 35.11, south: 34.03, west: 132.04, east: 133.48},
    // 35. 야마구치
    {north: 34.80, south: 33.72, west: 130.78, east: 132.49},
    // 36. 도쿠시마
    {north: 34.25, south: 33.54, west: 133.66, east: 134.81},
    // 37. 가가와
    {north: 34.56, south: 34.01, west: 133.45, east: 134.45},
    // 38. 에히메
    {north: 34.32, south: 32.88, west: 132.01, east: 133.67},
    // 39. 고치
    {north: 33.88, south: 32.71, west: 132.47, east: 134.30},
    // 40. 후쿠오카
    {north: 34.03, south: 33.39, west: 130.03, east: 131.19},
    // 41. 사가
    {north: 33.60, south: 32.95, west: 129.73, east: 130.54},
    // 42. 나가사키
    {north: 34.71, south: 32.57, west: 128.10, east: 130.38},
    // 43. 구마모토
    {north: 33.20, south: 32.08, west: 130.00, east: 131.33},
    // 44. 오이타
    {north: 33.74, south: 32.72, west: 130.82, east: 131.96},
    // 45. 미야자키
    {north: 32.85, south: 31.36, west: 130.70, east: 131.89},
    // 46. 가고시마
    {north: 32.17, south: 27.00, west: 128.40, east: 131.20},
    // 47. 오키나와
    {north: 27.90, south: 24.00, west: 122.93, east: 131.33}
];

function initRegion() {

    let r_no = url.searchParams.get("r_no");

    if( r_no !== null ){
        const bounds = regions[r_no - 1];

        map.fitBounds(bounds, 40);
    }
}

const textInput = document.getElementById('text-input');
const suggestions = document.getElementById('suggestions');

async function suggestAutoComplete() {
    const keyword = textInput.value.trim();

    suggestions.innerHTML = '';

    if (keyword.length < 2) return;

    try {
        const {AutocompleteSuggestion} =
            await google.maps.importLibrary('places');

        const {suggestions: results} =
            await AutocompleteSuggestion.fetchAutocompleteSuggestions({
                input: keyword,
                includedRegionCodes: ['jp'],
            });

        results.forEach(item => {
            const prediction = item.placePrediction;

            if (!prediction) return;

            const div = document.createElement('div');
            div.className = 'suggestion-item';

            const mainText = document.createElement('div');
            mainText.className = 'suggestion-main';
            mainText.textContent = prediction.mainText?.text
                || prediction.text.toString();

            const secondaryText = document.createElement('div');
            secondaryText.className = 'suggestion-secondary';
            secondaryText.textContent = prediction.secondaryText?.text || '';

            div.append(mainText, secondaryText);

            div.addEventListener('click', async () => {
                const place = prediction.toPlace();

                await place.fetchFields({
                    fields: [
                        'displayName',
                        'location',
                        'formattedAddress',
                        'id',
                        'nationalPhoneNumber',
                        'primaryType', 'types'
                    ]
                });

                suggestions.innerHTML = '';

                selectPlace(place);

                map.panTo(place.location);
                map.setZoom(16);

                $('#place').val(place.displayName);
                $('#memo').val(place.formattedAddress);
            });

            suggestions.appendChild(div);
        });
    } catch (error) {
        console.warn("Google Maps 기능을 사용할 수 없습니다.", error);
    }
}

async function initMap() {
    try {
        const [{InfoWindow}] = await Promise.all([
            google.maps.importLibrary("maps"),
        ]);

        map = new google.maps.Map(document.getElementById("map-container"), {
            zoom: 8,
            mapId: "DEMO_MAP_ID",
        });

        initRegion();

        const textInput = document.getElementById('text-input');
        const textInputButton = document.getElementById('text-input-button');

        textInputButton.addEventListener('click', () => {
            void findPlaces(textInput.value);
        });

        textInput.addEventListener('keydown', (event) => {
            if (event.key === 'Enter') {
                void findPlaces(textInput.value);
            }
        });

        infoWindow = new InfoWindow();
    } catch (error) {
        console.warn("Google Maps 기능을 사용할 수 없습니다.", error);
    }
}

let markers = {};
let infoWindow;

async function findPlaces(query) {
    const [{Place}, {AdvancedMarkerElement}] = await Promise.all([
        google.maps.importLibrary('places'),
        google.maps.importLibrary('marker'),
    ]);

    const request = {
        textQuery: query,
        fields: [
            'displayName',
            'location',
            'formattedAddress',
            'id',
            'nationalPhoneNumber',
            'primaryType', 'types'
        ],
        language: 'ko',
        maxResultCount: 8,
        minRating: 1, // Specify a minimum rating.
        region: 'jp',
    };

    const {places} = await Place.searchByText(request);

    if (places.length) {
        const {LatLngBounds} = await google.maps.importLibrary('core');
        const bounds = new LatLngBounds();

        // First remove all existing markers.
        for (const id in markers) {
            markers[id].map = null;
        }
        markers = {};

        // Loop through and get all the results.
        let firstPlace = places[0];
        selectPlace(firstPlace);
        $('#place').val(firstPlace.displayName);
        let memo = `
            id : ${firstPlace.id}\n
            latitude : ${firstPlace.location.toJSON().lat}\n
            longitude : ${firstPlace.location.toJSON().lng}\n
            주소 : ${firstPlace.formattedAddress}\n
            전화 번호 : ${firstPlace.nationalPhoneNumber}\n
            카테고리 (영어) : ${firstPlace.primaryType}\n
            type : ${firstPlace.types.join(', ')}\n
        `
        $('#memo').val(memo);

        places.forEach((place) => {

            const marker = new AdvancedMarkerElement({
                map,
                position: place.location,
                title: place.displayName,
                gmpClickable: true,
            });
            markers[place.id] = marker;

            marker.addEventListener('gmp-click', () => {
                selectPlace(place);

                map.panTo(place.location);
                updateInfoWindow(place.displayName, place.formattedAddress, marker);

                $('#place').val(place.displayName);
                $('#memo').val(place.formattedAddress);
            });

            if (place.location != null) {
                bounds.extend(place.location);
            }
        });

        map.fitBounds(bounds);
    } else {
        console.log('No results');
    }
}

// Helper function to create an info window.
function updateInfoWindow(title, address, anchor) {
    infoWindow.setContent(address);
    infoWindow.setHeaderContent(title);
    infoWindow.open({
        map,
        anchor,
        shouldFocus: false,
    });
}

function selectPlace(place) {
    let locationJson = place.location.toJSON();

    data.spot_name = place.displayName;
    data.spot_address = place.formattedAddress;
    data.spot_latitude = locationJson.lat;
    data.spot_longitude = locationJson.lng;
    data.spot_spotcode = place.id;
    data.spot_phone = place.nationalPhoneNumber;
    data.spot_postal = place.formattedAddress.match(/\d+-\d+/)?.[0] || "";
    data.spot_category = place.primaryType;
    data.spot_subcategory = "";
    if (place.types) {
        data.spot_subcategory = place.types.join(', ');
    }

    console.log(data);
}

$(() => {
    initMap();

    if (textInput) {
        textInput.addEventListener('input', debounce(suggestAutoComplete, 400));
    }
})