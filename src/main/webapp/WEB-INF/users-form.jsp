<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>User Management Application</title>
</head>
<body>

<h2>
    <c:if test="${user != null}">
        Edit User
    </c:if>
    <c:if test="${user == null}">
        Add New User
    </c:if>
</h2>

<c:if test="${user != null}">
<form action="update" method="post">
    <input type="hidden" name="id" value="${user.id}"/>
    </c:if>
    <c:if test="${user == null}">
    <form action="insert" method="post">
        </c:if>

        <label>User ID:</label>
        <input type="text" name="id" value="${user.name}" required/><br/><br/>

        <label>User Name:</label>
        <input type="text" name="name" value="${user.name}" required/><br/><br/>

        <label>User LastName:</label>
        <input type="text" name="lastName" value="${user.lastName}"/><br/><br/>

        <label>User BirthDate:</label>
        <input type="text" name="birthDate" value="${user.birthDate}"/><br/><br/>

        <input type="submit" value="Save"/>
    </form>

</body>
</html>



