document.getElementById("form").addEventListener("submit",getdata);
function getdata(event){
   event.preventDefault();
    const loggedUser = localStorage.getItem("loggedInUser");
  if (!loggedUser) {
    alert("You must be logged in to book an event.");
    window.location.href = "logg.html"; 
    return;
  }
let nam=document.getElementById("name").value
let us=document.getElementById("user").value
let ph=document.getElementById("phone").value
let da=document.getElementById("date").value
let ve=document.getElementById("venue").value
let ca=document.getElementById("category").value
let note=document.getElementById("notes").value
let js={
name:nam,
email:us,
mobileno:ph,
thedi:da,
venue:ve,
category:ca,
additionalnotes:note

}

fetch ('http://localhost:5501/inst',{
method:'post',
headers:{

  'content-type':'application/json'

},
body: JSON.stringify(js)







})
.then(response => response.json())
    .then(result => {
        console.log('Success:', result);
        alert("BOOKING SUCESSFULLY ");
         alert("OUR TEAM CONTACT YOU");
          window.location.href = "homepage.html";
    })
    .catch(error => {
        console.error('Error:', error);
        alert("There was an error in booking.");
    });



}

