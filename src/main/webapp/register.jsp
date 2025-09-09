<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>REGISTER</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <style>
        input {
            margin-bottom: -16px;
        }
    </style>
</head>
<body>
    <div id="box_signup" style="width:30%;margin-top:120px;">
        <h1 id="tip">SIGN UP</h1>
        <hr>
        <form action="Register" method="POST">
            <div class="inputGroup">
                <input type="text" id="name" name="name" placeholder=" " required>
                <label for="name">Name:</label>
            </div>
            <br>
            <div class="inputGroup">
                <input type="number" id="rollno" name="rollno" placeholder=" " required>
                <label for="rollno">Roll_no:</label>
            </div>
            <br>
            <div class="inputGroup">
                <input type="number" id="year" name="year" placeholder=" " required>
                <label for="year">Year:</label>
            </div>
            <br>
            <div class="inputGroup">
                <input type="text" id="phno" name="phno" placeholder=" " required>
                <label for="phno">phone_no:</label>
            </div>
            <br>
            <div class="inputGroup">
                <input type="password" id="password" name="password" required placeholder=" ">
                <label for="password">Password:</label>
            </div>
            <br>
            <div class="inputGroup">
                <input type="password" id="confirm-password" name="confirm-password" required placeholder=" ">
                <label for="confirm-password">Confirm Password:</label>
            </div>
            <br>
            <button type="submit" class="button-71" id="continue" value="register" style="margin-bottom: -5px;">Continue</button>
            <br>
        </form>
        <br>
        <p>Already have an account? <a href="login.jsp">Login here</a></p>
    </div>
    <script src="script.js"></script>
</body>
</html>
