/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.ejb.bl;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import za.ac.tut.entities.Encryption;

/**
 *
 * @author Obakeng
 */
@Stateless
public class EncryptionFacade extends AbstractFacade<Encryption> implements EncryptionFacadeLocal {

    @PersistenceContext(unitName = "ExamBEJBModulePU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public EncryptionFacade() {
        super(Encryption.class);
    }

    @Override
    public String encryptText(String text) {
        String outcome = text.toLowerCase().replace('a', '1')
                .replace('e', '2')
                .replace('i', '3')
                .replace('o', '4')
                .replace('u', '5');
        
        return outcome;
    }

    @Override
    public String decryptText(String text) {
        String outcome = text.toLowerCase().replace('1', 'a')
                .replace('2', 'e')
                .replace('3', 'i')
                .replace('4', 'o')
                .replace('5', 'u');
        
        return outcome;
    }
    
}
