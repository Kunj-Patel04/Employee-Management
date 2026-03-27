function getEmployees() {

    fetch("http://localhost:8080/emp/show")
    .then(res => res.json())
    .then(data => {

        let output = "";

        data.forEach(emp => {

            output += "<tr>";

            output += "<td>" + emp.id + "</td>";
            output += "<td>" + emp.name + "</td>";
            output += "<td>" + emp.email + "</td>";
            output += "<td>" + emp.salary + "</td>";
            output += "<td>" + emp.department + "</td>";

            output += "</tr>";

        });

        document.getElementById("result").innerHTML = output;

    })
    .catch(err => console.log(err));
}