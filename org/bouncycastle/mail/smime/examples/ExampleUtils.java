// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.*;
import java.security.KeyStore;
import java.util.Enumeration;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;

public class ExampleUtils
{

    public ExampleUtils()
    {
    }

    public static void dumpContent(MimeBodyPart mimebodypart, String s)
        throws MessagingException, IOException
    {
        System.out.println("content type: " + mimebodypart.getContentType());
        FileOutputStream fileoutputstream = new FileOutputStream(s);
        InputStream inputstream = mimebodypart.getInputStream();
        byte abyte0[] = new byte[10000];
        int i;
        while((i = inputstream.read(abyte0, 0, abyte0.length)) > 0) 
            fileoutputstream.write(abyte0, 0, i);
        fileoutputstream.close();
    }

    public static String findKeyAlias(KeyStore keystore, String s, char ac[])
        throws Exception
    {
        keystore.load(new FileInputStream(s), ac);
        Enumeration enumeration = keystore.aliases();
        String s1 = null;
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            String s2 = (String)enumeration.nextElement();
            if(keystore.isKeyEntry(s2))
                s1 = s2;
        } while(true);
        if(s1 == null)
            throw new IllegalArgumentException("can't find a private key in keyStore: " + s);
        else
            return s1;
    }
}
