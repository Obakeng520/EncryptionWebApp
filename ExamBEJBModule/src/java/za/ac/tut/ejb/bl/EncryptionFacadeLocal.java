/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.ejb.bl;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.entities.Encryption;

/**
 *
 * @author Obakeng
 */
@Local
public interface EncryptionFacadeLocal {

    void create(Encryption encryption);

    void edit(Encryption encryption);

    void remove(Encryption encryption);

    Encryption find(Object id);

    List<Encryption> findAll();

    List<Encryption> findRange(int[] range);
    String encryptText(String text);
    String decryptText(String text);

    int count();
    
}
