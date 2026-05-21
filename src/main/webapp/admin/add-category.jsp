<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Add Category</title>
</head>
<body>

<h1>Add Category</h1>

<form action="<%= request.getContextPath() %>/admin/add-category"
      method="post">

    <input type="text"
           name="name"
           placeholder="Category Name">

    <button type="submit">
        Add
    </button>

</form>

</body>
</html>