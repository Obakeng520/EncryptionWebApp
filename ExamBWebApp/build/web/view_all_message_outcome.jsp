<%-- 
    Document   : view_all_message_outcome
    Created on : 24-Jun-2025, 16:01:36
    Author     : Obakeng
--%>

<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>View All Message Outcome Page</title>
    </head>
    <body>
        <h1>View All Message Outcome</h1>
        <%
            List<String> readableMessages = (List<String>)session.getAttribute("readableMessages");
        %>
        <p>
            Below is the table:
        </p>
        <table>
            <%
                for(String list: readableMessages)
                {%>
                    <td><%=list%></td>
                
                    
                
            
            
            
            <%
                }
            %>
        </table>
    </body>
</html>
