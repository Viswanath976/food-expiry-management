console.log("JS LOADED");

function show(id) {
    document.querySelectorAll(".section").forEach(s => s.classList.remove("active"));
    document.getElementById(id).classList.add("active");

    if (id === "home") loadHome();
    if (id === "expired") loadExpired();
}

// LOAD ALL FOOD
function loadHome() {
    fetch("http://localhost:8080/food/all")
        .then(r => r.json())
        .then(data => {
            let rows = "";
            data.forEach(f => {
                rows += `<tr>
                    <td>${f.id}</td>
                    <td>${f.name}</td>
                    <td>${f.quantity}</td>
                    <td>${f.expiryDate}</td>
                </tr>`;
            });
            document.querySelector("#homeTable tbody").innerHTML = rows;
        });
}

// ADD FOOD
function addFood() {
    fetch("http://localhost:8080/food/add", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            name: document.getElementById("name").value,
            quantity: document.getElementById("qty").value,
            expiryDate: document.getElementById("date").value
        })
    })
    .then(() => {
        alert("Food Added");
        show("home");
    });
}

// LOAD EXPIRED
function loadExpired() {
    fetch("http://localhost:8080/food/expired")
        .then(r => r.json())
        .then(data => {
            let rows = "";
            if (data.length === 0) {
                rows = `<tr><td colspan="4">No expired food</td></tr>`;
            }
            data.forEach(f => {
                rows += `<tr>
                    <td>${f.id}</td>
                    <td>${f.name}</td>
                    <td>${f.quantity}</td>
                    <td>${f.expiryDate}</td>
                </tr>`;
            });
            document.querySelector("#expiredTable tbody").innerHTML = rows;
        });
}
