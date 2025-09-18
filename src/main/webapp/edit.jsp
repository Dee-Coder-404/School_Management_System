<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="register.css">
    <title>Register</title>
</head>
<body>
    
    <div class="main">
        <div class="project">
            <h1>PIONEER CONCEPT SCHOOL</h1>
        </div>
        <div class="register">
            <form action="update" method="post">
                <label>Edit Details</label>
                
                <input type="text" name="id" placeholder="Enter the ID" required>
                
                <input type="text" name="name" placeholder="Enter the Name" required>

                <input type="text" name="age" placeholder="Enter the Age" required>

                <button type="submit" value="update">Update</button>

            </form>
        
        </div>
    </div>
</body>
</html>