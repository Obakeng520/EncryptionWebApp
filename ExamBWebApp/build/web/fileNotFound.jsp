<%-- 
    Document   : fileNotFound
    Created on : 24-Jun-2025, 15:42:29
    Author     : Obakeng
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>File not Found Page</title>
    </head>
    <body>
        <h1>File not Found</h1>
        <%
            String errorMsg = exception.getMessage();
        %>
        <p>
            ------> <b><%=errorMsg%></b>
        </p>
        
    </body>
</html>
