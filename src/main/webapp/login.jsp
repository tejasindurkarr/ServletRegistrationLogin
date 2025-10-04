<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Form</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f5f7fa;
        margin: 0;
        padding: 0;
    }

    /* Navbar */
    .navbar {
        background-color: #ffffff;
        padding: 15px 30px;
        box-shadow: 0px 2px 5px rgba(0,0,0,0.1);
        display: flex;
        justify-content: flex-end;
        align-items: center;
    }

    .navbar a {
        text-decoration: none;
        color: white;
        background-color: #4CAF50;
        padding: 8px 15px;
        border-radius: 5px;
        font-size: 14px;
        transition: background-color 0.3s;
    }

    .navbar a:hover {
        background-color: #45a049;
    }

    h2 {
        text-align: center;
        margin-top: 30px;
        color: #333;
    }

    form {
        width: 350px;
        margin: 20px auto 40px auto;
        padding: 20px;
        background-color: #ffffff;
        border-radius: 8px;
        box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
    }

    table {
        width: 100%;
    }

    td {
        padding: 8px;
        color: #444;
    }

    input[type="email"],
    input[type="password"] {
        width: 95%;
        padding: 8px;
        margin: 5px 0;
        border: 1px solid #ccc;
        border-radius: 5px;
        font-size: 14px;
    }

    input[type="submit"] {
        background-color: #4CAF50;
        color: white;
        padding: 10px 20px;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
        margin-top: 15px;
    }

    input[type="submit"]:hover {
        background-color: #45a049;
    }
</style>
</head>
<body>

<!-- Top Navigation -->
<div class="navbar">
    <a href="save">Register</a>
</div>

<h2>Login Here...</h2>

<p style='color:red; text-align: center;'>${message}</p>

<form action="login" method="post">
  <table border="0" cellpadding="8">

    <!-- Email -->
    <tr>
      <td><label for="email">Email:</label></td>
      <td><input type="email" id="email" name="email" required></td>
    </tr>

    <!-- Password -->
    <tr>
      <td><label for="password">Password:</label></td>
      <td><input type="password" id="password" name="password" required></td>
    </tr>

    <!-- Submit Button -->
    <tr>
      <td colspan="2" align="center">
        <input type="submit" value="Login">
      </td>
    </tr>

  </table>
</form>

</body>
</html>
