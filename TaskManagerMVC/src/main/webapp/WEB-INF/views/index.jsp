<html>
<head><title>Task Manager</title></head>
<body>
<h2>Task List</h2>
<a href="add">Add New Task</a>
<ul>
<c:forEach var="t" items="${tasks}">
    <li>${t.name} - ${t.completed ? 'Completed' : 'Pending'}
        <a href="complete/${t.id}">Complete</a>
    </li>
</c:forEach>
</ul>
</body>
</html>
