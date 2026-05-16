function addStudent(){

    let name = document.getElementById("name").value;
    let roll = document.getElementById("roll").value;
    let department = document.getElementById("department").value;
    let marks = document.getElementById("marks").value;

    if(name === "" || roll === "" || department === "" || marks === ""){
        alert("Please fill all fields");
        return;
    }

    let table = document.getElementById("studentTable");

    let row = table.insertRow();

    row.insertCell(0).innerHTML = name;
    row.insertCell(1).innerHTML = roll;
    row.insertCell(2).innerHTML = department;
    row.insertCell(3).innerHTML = marks;

    let deleteBtn = document.createElement("button");

    deleteBtn.innerHTML = "Delete";

    deleteBtn.classList.add("btn","btn-danger","btn-sm");

    deleteBtn.onclick = function(){
        row.remove();
    };

    row.insertCell(4).appendChild(deleteBtn);

    document.getElementById("name").value = "";
    document.getElementById("roll").value = "";
    document.getElementById("department").value = "";
    document.getElementById("marks").value = "";
}