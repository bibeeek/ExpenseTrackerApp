const apiUrl = 'http://localhost:8080'; // Change if your Spring Boot runs on a different port

// ---- REGISTER ----
const registerForm = document.getElementById('registerForm');
if(registerForm){
  registerForm.addEventListener('submit', async e => {
    e.preventDefault();
    const username = document.getElementById('username').value.trim();
    const email = document.getElementById('email').value.trim();
    const password = document.getElementById('password').value;

    try {
      const res = await fetch(`${apiUrl}/register`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({username, email, password})
      });
      const data = await res.json();
      if(res.ok){
        alert('Registered successfully! Please login.');
        window.location.href = 'index.html';
      } else {
        document.getElementById('registerError').innerText = data.message || 'Registration failed';
      }
    } catch(err){
      document.getElementById('registerError').innerText = 'Server error';
    }
  });
}

// ---- LOGIN ----
const loginForm = document.getElementById('loginForm');
if(loginForm){
  loginForm.addEventListener('submit', async e => {
    e.preventDefault();
    const email = document.getElementById('email').value.trim();
    const password = document.getElementById('password').value;

    try {
      const res = await fetch(`${apiUrl}/login`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({email, password})
      });
      const data = await res.json();
      if(res.ok){
        localStorage.setItem('token', data.token); // JWT token
        localStorage.setItem('username', data.username);
        window.location.href = 'dashboard.html';
      } else {
        document.getElementById('loginError').innerText = data.message || 'Login failed';
      }
    } catch(err){
      document.getElementById('loginError').innerText = 'Server error';
    }
  });
}

// ---- DASHBOARD ----
const welcome = document.getElementById('welcome');
if(welcome){
  const username = localStorage.getItem('username');
  welcome.innerText = `Welcome, ${username}!`;

  document.getElementById('logoutBtn').addEventListener('click', () => {
    localStorage.clear();
    window.location.href = 'index.html';
  });

  const expenseForm = document.getElementById('expenseForm');
  const expenseList = document.getElementById('expenseList');

  expenseForm.addEventListener('submit', e => {
    e.preventDefault();
    const desc = document.getElementById('desc').value;
    const amount = document.getElementById('amount').value;

    const li = document.createElement('li');
    li.textContent = `${desc} - $${amount}`;
    expenseList.appendChild(li);

    expenseForm.reset();
  });
}
