document.getElementById("loginForm").addEventListener("submit", function (event) {
  event.preventDefault();

  const email = document.getElementById("email").value;
 const password = document.getElementById("password").value;// password is int

  const data = { email: email, password: password };

  fetch("http://localhost:5501/login", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(data)
  })
  
    .then(response => response.text())
    .then(result => {
      alert(result);
      if (result === "Login successful") {
        localStorage.setItem("loggedInUser", email);
        window.location.href = "homepage.html";
      }
    })
    .catch(error => {
      console.error("Error:", error);
      alert("Something went wrong while logging in.");
    });
});

