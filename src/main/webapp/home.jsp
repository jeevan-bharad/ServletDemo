<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>Home page</h1>
<%
String name =(String)session.getAttribute("name");
%>
<h1> welcome <%=name %></h1>

<a href="profile.jsp">PROFILE</a>
<a href="about.jsp">ABOUT</a>
<a href="logout">LOGOUT</a>
</body>
</html>