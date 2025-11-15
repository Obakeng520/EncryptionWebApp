<%-- 
    Document   : start
    Created on : 24-Jun-2025, 15:09:50
    Author     : Obakeng
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Start Session Page</title>
    </head>
    <body>
        <h1>Start Session</h1>
        <%
            String computerName = pageContext.getServletContext().getInitParameter("computer_name");
        %>
        <p>
            Hi I'm <b><%=computerName%></b>, Please enter your name:
        </p>
        <form action="StartSessionServlet.do" method="POST">
            <table>
                <tr>
                    <td>Name:</td>
                    <td><input type="text" name="name"/></td>
                </tr>
                <tr>
                    <td>Unique ID:</td>
                    <td><input type="text" name="id"/></td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="START"/></td>
                </tr>
            </table>
        </form>
    </body>
</html>
