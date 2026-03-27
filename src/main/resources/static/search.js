function searchEmp() {

    let name = document.getElementById("name").value;

    fetch("http://localhost:8080/emp/search?name=" + name)

    .then(res => res.json())

    .then(data => {

        let output = "";

        data.forEach(emp => {

            output += "<tr>"
                    + "<td>" + emp.id + "</td>"
                    + "<td>" + emp.name + "</td>"
                    + "<td>" + emp.email + "</td>"
                    + "<td>" + emp.salary + "</td>"
                    + "<td>" + emp.department + "</td>"

                    + "</tr>";

        });

        document.getElementById("result").innerHTML = output;

    });

}