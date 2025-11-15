/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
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
public class ViewAllMessageServlet extends HttpServlet {
    @EJB EncryptionFacadeLocal bf1;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<String> readableMessages = new ArrayList<>();
        List<Encryption> list = bf1.findAll();
        
        for(Encryption mess: list)
        {
            readableMessages.add(bf1.decryptText(mess.getCipherText()));
        }
        session.setAttribute("readableMessages", readableMessages);
        
        RequestDispatcher disp = request.getRequestDispatcher("view_all_message_outcome.jsp");
        disp.forward(request, response);
    }


}
