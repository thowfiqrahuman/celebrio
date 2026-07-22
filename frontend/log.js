document.getElementById("form").addEventListener("submit",getdata);
function getdata(event){
 
let us=document.getElementById("user").value
let pas=document.getElementById("pass").value
let nam=document.getElementById("name").value
let mob=document.getElementById("mobile").value


let js={

email:us,
password:pas,
name:nam,
mobile:mob

}
fetch ('http://localhost:5501/insert',{
method:'post',
headers:{

  'content-type':'application/json'

},
body: JSON.stringify(js)
})
.then(response => response.json())
    .then(result => {
        console.log('Success:', result);
        alert("Signup Sucessfully");
         window.location.href = "homepage.html";
    })
    .catch(error => {
        console.error('Error:', error);
        alert("There was an error Signup.");
    });



}

