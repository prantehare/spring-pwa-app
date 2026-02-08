function getForecast() {
    const city = cityInput.value.trim();
    const days = daysInput.value;

    if (!city || !days) {
        alert("Please enter city and days");
        return;
    }

    const API_URL = `http://localhost:8080/Weather/forecast?city=${city}&days=${days}`;

    fetch(API_URL)
        .then(res => res.json())
        .then(data => {
            showCurrentWeather(data.weatherresponse);
            showForecast(data.dayTemp);
        })
        .catch(() => alert("Unable to fetch weather data"));
}

function showCurrentWeather(weather) {
    const card = document.getElementById("currentWeather");
    card.style.display = "flex";

    city.innerText = `${weather.city}, ${weather.country}`;
    condition.innerText = weather.condition;
    temp.innerText = `${weather.temperature} °C`;

    document.getElementById("weather-icon").innerHTML =
        getWeatherSVG(weather.condition);
}

function showForecast(days) {
    const container = document.getElementById("forecast");
    container.innerHTML = "";

    days.forEach((day, index) => {
        const div = document.createElement("div");
        div.className = "day-card";
        div.style.animationDelay = `${index * 0.1}s`;

        div.innerHTML = `
            <strong>${day.Date}</strong>
            <p>Avg: ${day.avgTemp}°C</p>
            <p>Max: ${day.maxTemp}°C</p>
            <p>Min: ${day.minTemp}°C</p>
        `;

        container.appendChild(div);
    });
}

function getWeatherSVG(condition) {
    condition = condition.toLowerCase();

    if (condition.includes("mist") || condition.includes("fog")) {
        return `
        <svg viewBox="0 0 64 64">
            <line x1="10" y1="22" x2="54" y2="22" stroke="white" stroke-width="4"/>
            <line x1="6" y1="32" x2="58" y2="32" stroke="white" stroke-width="4"/>
            <line x1="14" y1="42" x2="50" y2="42" stroke="white" stroke-width="4"/>
        </svg>`;
    }

    if (condition.includes("rain")) {
        return `
        <svg viewBox="0 0 64 64">
            <circle cx="32" cy="24" r="14" fill="#ccc"/>
            <line x1="20" y1="40" x2="20" y2="56" stroke="#00c6ff" stroke-width="4"/>
            <line x1="32" y1="40" x2="32" y2="56" stroke="#00c6ff" stroke-width="4"/>
            <line x1="44" y1="40" x2="44" y2="56" stroke="#00c6ff" stroke-width="4"/>
        </svg>`;
    }

    return `
    <svg viewBox="0 0 64 64">
        <circle cx="32" cy="32" r="14" fill="#ffce00"/>
        <line x1="32" y1="2" x2="32" y2="14" stroke="#ffce00" stroke-width="4"/>
        <line x1="32" y1="50" x2="32" y2="62" stroke="#ffce00" stroke-width="4"/>
        <line x1="2" y1="32" x2="14" y2="32" stroke="#ffce00" stroke-width="4"/>
        <line x1="50" y1="32" x2="62" y2="32" stroke="#ffce00" stroke-width="4"/>
    </svg>`;
}
