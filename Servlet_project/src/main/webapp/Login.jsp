<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
<div  style="text-aligin:center;">
<h2>User Login</h2>
<form action="LoginServlet" method="post">
 <table>
 <tr>
 <td>Enter name:</td>
 <td ><input  type="text" name ="txtname"></td>
 </tr>
 
 <tr>
 <td>Enter Password:</td>
 <td ><input  type="password" name ="txtpwd"></td>
 </tr>
 
 <tr><td><input type ="submit" value ="Login">	</td>
 <td><input type ="reset" value ="Reset">	</td>
 
 </tr>
 
 </table>
</form>

 </div>


</body>
</html>