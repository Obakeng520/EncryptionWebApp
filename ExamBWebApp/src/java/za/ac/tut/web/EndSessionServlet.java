/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import za.ac.tut.ejb.bl.EncryptionFacadeLocal;
import za.ac.tut.entities.Encryption;

/**
 *
 * @author Obakeng
 */
public class EndSessionServlet extends HttpServlet {
    @EJB EncryptionFacadeLocal bf1;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Long id = (Long)session.getAttribute("id");
        String encrypted = (String)session.getAttribute("encrypted");
        Integer lengthMessage = (Integer)session.getAttribute("lengthMessage");
        
        Encryption encryption = createMessage(id,encrypted,lengthMessage);
        bf1.create(encryption);
        
        PrintWriter ou = response.getWriter();
        ou.print(id);
        ou.print(encrypted);
        ou.print(lengthMessage);
        
        RequestDispatcher disp = request.getRequestDispatcher("index.html");
        disp.forward(request, response);
        
    }

    private Encryption createMessage(Long id, String encrypted, Integer lengthMessage) {
        Encryption en = new Encryption();
        en.setCipherText(encrypted);
        en.setId(id);
        en.setLengthMessage(lengthMessage);
        en.setCreationDate(new Date());
        return en;
    }

 

}
