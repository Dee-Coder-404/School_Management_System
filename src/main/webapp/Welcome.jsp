<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="register.css">
    <title>Welcome to My School</title>
</head>
<body>
	<h1><%= "Welcome to Pioneer Concept School" %></h1>
    
    <div class="main">
        <div class="project">
            <h1>PIONEER CONCEPT SCHOOL</h1>
        </div>
        <div class="register">
            <form action="register.jsp" >
                <button type="submit" value="Register">Register</button>
            </form>
        
        <form action="display" >
                <button type="submit" value="Display">Display</button>
            </form>
        </div>
    </div>
</body>
</html>