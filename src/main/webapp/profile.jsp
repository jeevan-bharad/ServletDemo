<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<%
String name =(String)session.getAttribute("name");
%>
<h1> welcome <%=name %></h1>

<a href="home.jsp">HOMEPAGE</a>
<a href="about.jsp">ABOUT</a>
<a href="logout">LOGOUT</a>

</body>
</html>