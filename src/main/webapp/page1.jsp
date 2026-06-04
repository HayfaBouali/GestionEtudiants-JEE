<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
        <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>Liste des Groupes</h1>
<table border="1">
<c:forEach items="${liste }" var ="g">
<tr>
<td>${g.id }</td> <td>${g.titre} </td>
</tr>
</c:forEach>
</table>

</body>
</html>