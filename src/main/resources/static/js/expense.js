const API_URL = "http://localhost:8080";
const token = localStorage.getItem("token");

function addExpense() {
    fetch(API_URL + "/expense", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token
        },
        body: JSON.stringify({
            amount: document.getElementById("amount").value,
            description: document.getElementById("description").value,
            category: document.getElementById("category").value
        })
    })
    .then(() => loadExpenses());
}

function loadExpenses() {
    fetch(API_URL + "/expense", {
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(res => res.json())
    .then(data => {
        const list = document.getElementById("expenseList");
        list.innerHTML = "";
        data.forEach(e => {
            const li = document.createElement("li");
            li.innerText = `${e.amount} - ${e.category} - ${e.description}`;
            list.appendChild(li);
        });
    });
}

loadExpenses();
