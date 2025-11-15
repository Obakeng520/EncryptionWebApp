<%-- 
    Document   : output
    Created on : 24-Jun-2025, 15:35:15
    Author     : Obakeng
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Output Page</title>
    </head>
    <body>
        <h1>Output</h1>
        <%
            String computerName = pageContext.getServletContext().getInitParameter("computer_name");
            String name = (String)session.getAttribute("name");
            String plainText = (String)session.getAttribute("plainText");
            String encrypted = (String)session.getAttribute("encrypted");
            Integer lengthMessage = (Integer)session.getAttribute("lengthMessage");
        %>
        <p>
            Hi <b><%=name%></b> this is <b><%=computerName%></b>
        </p>
        <table>
            <tr>
                <td>Plain text:</td>
                <td><b><%=plainText%></b></td>
            </tr>
            <tr>
                <td>Encrypted text:</td>
                <td><b><%=encrypted%></b></td>
            </tr>
            <tr>
                <td>Length:</td>
                <td><b><%=lengthMessage%></b></td>
            </tr>
        </table>
            <p>
                Please click <a href="EndSessionServlet.do">here</a> to end session.
            </p>
    </body>
</html>
