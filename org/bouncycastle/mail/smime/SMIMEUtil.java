// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.*;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import javax.mail.BodyPart;
import javax.mail.MessagingException;
import javax.mail.internet.*;
import org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import org.bouncycastle.cms.CMSTypedStream;
import org.bouncycastle.jce.PrincipalUtil;
import org.bouncycastle.mail.smime.util.CRLFOutputStream;
import org.bouncycastle.mail.smime.util.FileBackedMimeBodyPart;

// Referenced classes of package org.bouncycastle.mail.smime:
//            SMIMEException

public class SMIMEUtil
{
    private static class WriteOnceFileBackedMimeBodyPart extends FileBackedMimeBodyPart
    {

        public void writeTo(OutputStream outputstream)
            throws MessagingException, IOException
        {
            super.writeTo(outputstream);
            dispose();
        }

        public WriteOnceFileBackedMimeBodyPart(InputStream inputstream, File file)
            throws MessagingException, IOException
        {
            super(inputstream, file);
        }
    }

    static class LineOutputStream extends FilterOutputStream
    {

        public void writeln(String s)
            throws MessagingException
        {
            try
            {
                byte abyte0[] = getBytes(s);
                super.out.write(abyte0);
                super.out.write(newline);
            }
            catch(Exception exception)
            {
                throw new MessagingException("IOException", exception);
            }
        }

        public void writeln()
            throws MessagingException
        {
            try
            {
                super.out.write(newline);
            }
            catch(Exception exception)
            {
                throw new MessagingException("IOException", exception);
            }
        }

        private static byte[] getBytes(String s)
        {
            char ac[] = s.toCharArray();
            int i = ac.length;
            byte abyte0[] = new byte[i];
            for(int j = 0; j < i;)
                abyte0[j] = (byte)ac[j++];

            return abyte0;
        }

        private static byte newline[];

        static 
        {
            newline = new byte[2];
            newline[0] = 13;
            newline[1] = 10;
        }

        public LineOutputStream(OutputStream outputstream)
        {
            super(outputstream);
        }
    }


    public SMIMEUtil()
    {
    }

    static boolean isCanonicalisationRequired(MimeBodyPart mimebodypart, String s)
        throws MessagingException
    {
        String as[] = mimebodypart.getHeader("Content-Transfer-Encoding");
        String s1;
        if(as == null)
            s1 = s;
        else
            s1 = as[0];
        return !s1.equalsIgnoreCase("binary");
    }

    static void outputPreamble(LineOutputStream lineoutputstream, MimeBodyPart mimebodypart, String s)
        throws MessagingException, IOException
    {
        InputStream inputstream;
        try
        {
            inputstream = mimebodypart.getRawInputStream();
        }
        catch(MessagingException messagingexception)
        {
            return;
        }
        String s1;
        for(; (s1 = readLine(inputstream)) != null && !s1.equals(s); lineoutputstream.writeln(s1));
        inputstream.close();
        if(s1 == null)
            throw new MessagingException("no boundary found");
        else
            return;
    }

    private static String readLine(InputStream inputstream)
        throws IOException
    {
        StringBuffer stringbuffer = new StringBuffer();
        int i;
        do
        {
            if((i = inputstream.read()) < 0 || i == 10)
                break;
            if(i != 13)
                stringbuffer.append((char)i);
        } while(true);
        if(i < 0)
            return null;
        else
            return stringbuffer.toString();
    }

    static void outputBodyPart(OutputStream outputstream, BodyPart bodypart, String s)
        throws MessagingException, IOException
    {
        if(bodypart instanceof MimeBodyPart)
        {
            MimeBodyPart mimebodypart = (MimeBodyPart)bodypart;
            String as[] = mimebodypart.getHeader("Content-Transfer-Encoding");
            if(mimebodypart.getContent() instanceof MimeMultipart)
            {
                MimeMultipart mimemultipart = (MimeMultipart)bodypart.getContent();
                ContentType contenttype = new ContentType(mimemultipart.getContentType());
                String s2 = "--" + contenttype.getParameter("boundary");
                LineOutputStream lineoutputstream1 = new LineOutputStream(outputstream);
                for(Enumeration enumeration1 = mimebodypart.getAllHeaderLines(); enumeration1.hasMoreElements(); lineoutputstream1.writeln((String)enumeration1.nextElement()));
                lineoutputstream1.writeln();
                outputPreamble(lineoutputstream1, mimebodypart, s2);
                for(int j = 0; j < mimemultipart.getCount(); j++)
                {
                    lineoutputstream1.writeln(s2);
                    outputBodyPart(outputstream, mimemultipart.getBodyPart(j), s);
                    lineoutputstream1.writeln();
                }

                lineoutputstream1.writeln(s2 + "--");
                return;
            }
            String s1;
            if(as == null)
                s1 = s;
            else
                s1 = as[0];
            if(!s1.equalsIgnoreCase("base64") && !s1.equalsIgnoreCase("quoted-printable"))
            {
                if(!s1.equalsIgnoreCase("binary"))
                    outputstream = new CRLFOutputStream(outputstream);
                bodypart.writeTo(outputstream);
                outputstream.flush();
                return;
            }
            LineOutputStream lineoutputstream = new LineOutputStream(outputstream);
            for(Enumeration enumeration = mimebodypart.getAllHeaderLines(); enumeration.hasMoreElements(); lineoutputstream.writeln((String)enumeration.nextElement()));
            lineoutputstream.writeln();
            lineoutputstream.flush();
            InputStream inputstream = mimebodypart.getRawInputStream();
            CRLFOutputStream crlfoutputstream = new CRLFOutputStream(outputstream);
            byte abyte0[] = new byte[32760];
            int i;
            while((i = inputstream.read(abyte0, 0, abyte0.length)) > 0) 
                crlfoutputstream.write(abyte0, 0, i);
            crlfoutputstream.flush();
        } else
        {
            if(!s.equalsIgnoreCase("binary"))
                outputstream = new CRLFOutputStream(outputstream);
            bodypart.writeTo(new CRLFOutputStream(outputstream));
        }
    }

    public static MimeBodyPart toMimeBodyPart(byte abyte0[])
        throws SMIMEException
    {
        return toMimeBodyPart(((InputStream) (new ByteArrayInputStream(abyte0))));
    }

    public static MimeBodyPart toMimeBodyPart(InputStream inputstream)
        throws SMIMEException
    {
        return new MimeBodyPart(inputstream);
        MessagingException messagingexception;
        messagingexception;
        throw new SMIMEException("exception creating body part.", messagingexception);
    }

    static FileBackedMimeBodyPart toWriteOnceBodyPart(CMSTypedStream cmstypedstream)
        throws SMIMEException
    {
        return new WriteOnceFileBackedMimeBodyPart(cmstypedstream.getContentStream(), File.createTempFile("bcMail", ".mime"));
        Object obj;
        obj;
        throw new SMIMEException("IOException creating tmp file:" + ((IOException) (obj)).getMessage(), ((Exception) (obj)));
        obj;
        throw new SMIMEException("can't create part: " + obj, ((Exception) (obj)));
    }

    public static FileBackedMimeBodyPart toMimeBodyPart(CMSTypedStream cmstypedstream)
        throws SMIMEException
    {
        return toMimeBodyPart(cmstypedstream, File.createTempFile("bcMail", ".mime"));
        IOException ioexception;
        ioexception;
        throw new SMIMEException("IOException creating tmp file:" + ioexception.getMessage(), ioexception);
    }

    public static FileBackedMimeBodyPart toMimeBodyPart(CMSTypedStream cmstypedstream, File file)
        throws SMIMEException
    {
        return new FileBackedMimeBodyPart(cmstypedstream.getContentStream(), file);
        Object obj;
        obj;
        throw new SMIMEException("can't save content to file: " + obj, ((Exception) (obj)));
        obj;
        throw new SMIMEException("can't create part: " + obj, ((Exception) (obj)));
    }

    public static IssuerAndSerialNumber createIssuerAndSerialNumberFor(X509Certificate x509certificate)
        throws CertificateParsingException
    {
        return new IssuerAndSerialNumber(PrincipalUtil.getIssuerX509Principal(x509certificate), x509certificate.getSerialNumber());
        Exception exception;
        exception;
        throw new CertificateParsingException("exception extracting issuer and serial number: " + exception);
    }

    private static final int BUF_SIZE = 32760;
}
