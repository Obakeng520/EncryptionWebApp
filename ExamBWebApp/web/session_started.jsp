<%-- 
    Document   : session_started
    Created on : 24-Jun-2025, 15:19:17
    Author     : Obakeng
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Session Started Page</title>
    </head>
    <body>
        <h1>Session Started</h1>
        <%
            String computerName = pageContext.getServletContext().getInitParameter("computer_name");
            String name = (String)session.getAttribute("name");
        %>
        <p>
            Hi <b><%=name%></b>, My name is <b><%=computerName%></b> enter a text.
        </p>
        <form action="SessionStartedServlet.do" method="POST">
            <table>
                <tr>
                    <td>Enter a text:</td>
                    <td><input type="text" name="plainText"/></td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="ENCRYPT"/></td>
                </tr>
            </table>
        </form>
    </body>
</html>
