// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.*;
import javax.crypto.KeyGenerator;
import javax.mail.*;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import org.bouncycastle.cms.CMSEnvelopedGenerator;
import org.bouncycastle.util.Strings;

// Referenced classes of package org.bouncycastle.mail.smime:
//            SMIMEException

public class SMIMEGenerator
{

    protected SMIMEGenerator()
    {
        useBase64 = true;
        encoding = "base64";
    }

    public void setContentTransferEncoding(String s)
    {
        encoding = s;
        useBase64 = Strings.toLowerCase(s).equals("base64");
    }

    protected MimeBodyPart makeContentBodyPart(MimeBodyPart mimebodypart)
        throws SMIMEException
    {
        try
        {
            MimeMessage mimemessage = new MimeMessage((Session)null);
            Enumeration enumeration = mimebodypart.getAllHeaders();
            mimemessage.setDataHandler(mimebodypart.getDataHandler());
            Header header;
            for(; enumeration.hasMoreElements(); mimemessage.setHeader(header.getName(), header.getValue()))
                header = (Header)enumeration.nextElement();

            mimemessage.saveChanges();
            enumeration = mimemessage.getAllHeaders();
            do
            {
                if(!enumeration.hasMoreElements())
                    break;
                Header header1 = (Header)enumeration.nextElement();
                if(Strings.toLowerCase(header1.getName()).startsWith("content-"))
                    mimebodypart.setHeader(header1.getName(), header1.getValue());
            } while(true);
        }
        catch(MessagingException messagingexception)
        {
            throw new SMIMEException("exception saving message state.", messagingexception);
        }
        return mimebodypart;
    }

    protected MimeBodyPart makeContentBodyPart(MimeMessage mimemessage)
        throws SMIMEException
    {
        MimeBodyPart mimebodypart = new MimeBodyPart();
        mimemessage.removeHeader("Message-Id");
        mimemessage.removeHeader("Mime-Version");
        if(!(mimemessage.getContent() instanceof Multipart))
            break MISSING_BLOCK_LABEL_54;
        mimebodypart.setContent(mimemessage.getRawInputStream(), mimemessage.getContentType());
        extractHeaders(mimebodypart, mimemessage);
        return mimebodypart;
        Object obj;
        obj;
        mimebodypart.setContent(mimemessage.getContent(), mimemessage.getContentType());
        extractHeaders(mimebodypart, mimemessage);
        break MISSING_BLOCK_LABEL_99;
        obj;
        throw new SMIMEException("exception saving message state.", ((Exception) (obj)));
        obj;
        throw new SMIMEException("exception getting message content.", ((Exception) (obj)));
        return mimebodypart;
    }

    private void extractHeaders(MimeBodyPart mimebodypart, MimeMessage mimemessage)
        throws MessagingException
    {
        Header header;
        for(Enumeration enumeration = mimemessage.getAllHeaders(); enumeration.hasMoreElements(); mimebodypart.setHeader(header.getName(), header.getValue()))
            header = (Header)enumeration.nextElement();

    }

    protected KeyGenerator createSymmetricKeyGenerator(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        return createKeyGenerator(s, s1);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        String s2 = (String)BASE_CIPHER_NAMES.get(s);
        if(s2 != null)
            return createKeyGenerator(s2, s1);
        break MISSING_BLOCK_LABEL_40;
        NoSuchAlgorithmException nosuchalgorithmexception1;
        nosuchalgorithmexception1;
        if(s1 != null)
            return createSymmetricKeyGenerator(s, null);
        else
            throw nosuchalgorithmexception;
    }

    private KeyGenerator createKeyGenerator(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        if(s1 != null)
            return KeyGenerator.getInstance(s, s1);
        else
            return KeyGenerator.getInstance(s);
    }

    private static Map BASE_CIPHER_NAMES;
    protected boolean useBase64;
    protected String encoding;

    static 
    {
        BASE_CIPHER_NAMES = new HashMap();
        BASE_CIPHER_NAMES.put(CMSEnvelopedGenerator.DES_EDE3_CBC, "DESEDE");
        BASE_CIPHER_NAMES.put(CMSEnvelopedGenerator.AES128_CBC, "AES");
        BASE_CIPHER_NAMES.put(CMSEnvelopedGenerator.AES192_CBC, "AES");
        BASE_CIPHER_NAMES.put(CMSEnvelopedGenerator.AES256_CBC, "AES");
    }
}
