<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Management with Maven</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { border-collapse: collapse; width: 50%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        input { margin: 5px 0; }
    </style>
</head>
<body>

<h1>Student Management With Maven</h1>

<h2>All Students</h2>
<button onclick="loadStudents()">Refresh List</button>
<table id="studentTable">
    <thead>
        <tr><th>ID</th><th>Name</th><th>Actions</th></tr>
    </thead>
    <tbody></tbody>
</table>

<h2>Add Student</h2>
<form id="addStudentForm" onsubmit="addStudent(event)">
    <label>ID: <input type="number" name="id" required></label><br>
    <label>Name: <input type="text" name="name" required></label><br>
    <label>Age: <input type="number" name="age" required></label><br>
    <button type="submit">Add Student</button>
</form>

<script>
    const apiUrl = '<%= request.getContextPath() %>/students';

    function loadStudents() {
        fetch(apiUrl)
            .then(res => res.json())
            .then(data => {
                const tbody = document.querySelector("#studentTable tbody");
                tbody.innerHTML = '';
                data.forEach(s => {
                    const row = document.createElement('tr');

                    const idTd = document.createElement('td');
                    idTd.textContent = s.id;
                    const nameTd = document.createElement('td');
                    nameTd.textContent = s.name;

                    const actionTd = document.createElement('td');
                    const deleteBtn = document.createElement('button');
                    deleteBtn.textContent = "Delete";
                    deleteBtn.onclick = function() { deleteStudent(s.id); };
                    actionTd.appendChild(deleteBtn);

                    row.appendChild(idTd);
                    row.appendChild(nameTd);
                    row.appendChild(actionTd);
                    tbody.appendChild(row);
                });
            })
            .catch(err => alert('Error loading students: ' + err.message));
    }

    function addStudent(event) {
        event.preventDefault();
        const form = event.target;
        const formData = new FormData(form);
        const params = new URLSearchParams(formData);

        fetch(apiUrl, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: params.toString()
        })
        .then(res => res.json())
        .then(resp => {
            alert(resp.message || resp.error);
            form.reset();
            loadStudents();
        })
        .catch(err => alert('Error adding student: ' + err.message));
    }

    function deleteStudent(id) {
        if (!confirm("Are you sure you want to delete this student?")) return;
        fetch(apiUrl + '?id=' + id, { method: 'DELETE' })
            .then(res => res.json())
            .then(resp => {
                alert(resp.message || resp.error);
                loadStudents();
            })
            .catch(err => alert('Error deleting student: ' + err.message));
    }

    // Load students on page load
    loadStudents();
</script>

</body>
</html>