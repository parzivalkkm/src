// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.handlers;

import java.awt.datatransfer.DataFlavor;
import javax.activation.ActivationDataFlavor;

// Referenced classes of package org.bouncycastle.mail.smime.handlers:
//            PKCS7ContentHandler

public class pkcs7_mime extends PKCS7ContentHandler
{

    public pkcs7_mime()
    {
        super(ADF, DFS);
    }

    static Class _mthclass$(String s)
    {
        return Class.forName(s);
        ClassNotFoundException classnotfoundexception;
        classnotfoundexception;
        throw new NoClassDefFoundError(classnotfoundexception.getMessage());
    }

    private static final ActivationDataFlavor ADF;
    private static final DataFlavor DFS[];

    static 
    {
        ADF = new ActivationDataFlavor(javax.mail.internet.MimeBodyPart.class, "application/pkcs7-mime", "Encrypted Data");
        DFS = (new DataFlavor[] {
            ADF
        });
    }
}
