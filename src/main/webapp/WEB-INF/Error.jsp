<%@ page contentType="text/html;charset=UTF-8" language="java"
         isErrorPage="true" pageEncoding="utf-8" %>
<html>
<head>
    <title>Error page</title>
</head>
<body style="width: 100vw; height: 100vh; display: flex; flex-direction: column; align-items: center; justify-content: center;">
<h1 style="width: 100%;text-align: center ">Error page</h1>
<h2> <%=exception.getMessage()%></h2>

</body>
</html>
