<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
    <title>User Management Application</title>
</head>
<body>

<h3>لیست کاربران</h3>
<a href="<%=request.getContextPath()%>/users/v1/new">➕ افزودن کاربر جدید</a>
<br/><br/>

<table border="1" cellpadding="5" cellspacing="0">
    <thead>
    <tr>
        <th>کد ملی (ID)</th>
        <th>نام</th>
        <th>نام خانوادگی</th>
        <th>تاریخ تولد</th>
        <th>عملیات</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="user" items="${listUser}">
        <tr>
            <td><c:out value="${user.id}" /></td>
            <td><c:out value="${user.name}" /></td>
            <td><c:out value="${user.lastName}" /></td>
            <td><c:out value="${user.birthDate}" /></td>
            <td>
                <a href="<%=request.getContextPath()%>/users/v1/edit?id=<c:out value='${user.id}' />">ویرایش</a> |
                <a href="<%=request.getContextPath()%>/users/v1/delete?id=<c:out value='${user.id}' />">حذف</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>


