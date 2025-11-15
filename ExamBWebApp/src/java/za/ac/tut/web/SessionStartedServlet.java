/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import za.ac.tut.ejb.bl.EncryptionFacadeLocal;

/**
 *
 * @author Obakeng
 */
public class SessionStartedServlet extends HttpServlet {
    @EJB EncryptionFacadeLocal bf1;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String plainText = request.getParameter("plainText").toLowerCase();
        
        String encryption = bf1.encryptText(plainText);
        updateSession(session,plainText,encryption);
        
        RequestDispatcher disp = request.getRequestDispatcher("output.jsp");
        disp.forward(request, response);
        
        
    }

    private void updateSession(HttpSession session, String plainText, String encryption) {
        String encrypted = (String)session.getAttribute("encrypted");
        Integer lengthMessage = (Integer)session.getAttribute("lengthMessage");
        
        encrypted = encryption;
        lengthMessage = encryption.length();
        
        session.setAttribute("encrypted", encrypted);
        session.setAttribute("lengthMessage", lengthMessage);
        session.setAttribute("plainText", plainText);
    }

 

}
