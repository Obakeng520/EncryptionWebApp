package za.ac.tut.entities;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2025-06-24T15:28:45")
@StaticMetamodel(Encryption.class)
public class Encryption_ { 

    public static volatile SingularAttribute<Encryption, String> cipherText;
    public static volatile SingularAttribute<Encryption, Long> id;
    public static volatile SingularAttribute<Encryption, Date> creationDate;
    public static volatile SingularAttribute<Encryption, Integer> lengthMessage;

}