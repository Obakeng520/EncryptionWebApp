/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.entities;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;

/**
 *
 * @author Obakeng
 */
@Entity
public class Encryption implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
   
    private Long id;
    private String cipherText;
    private Integer lengthMessage;
    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    private Date creationDate;

    public Encryption() {
    }

    public Encryption(Long id, String cipherText, Integer lengthMessage) {
        this.id = id;
        this.cipherText = cipherText;
        this.lengthMessage = lengthMessage;
        this.creationDate = new Date();
    }

    public String getCipherText() {
        return cipherText;
    }

    public void setCipherText(String cipherText) {
        this.cipherText = cipherText;
    }

    public Integer getLengthMessage() {
        return lengthMessage;
    }

    public void setLengthMessage(Integer lengthMessage) {
        this.lengthMessage = lengthMessage;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }
    
    
    
    

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Encryption)) {
            return false;
        }
        Encryption other = (Encryption) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "za.ac.tut.entities.Encryption[ id=" + id + " ]";
    }
    
}
