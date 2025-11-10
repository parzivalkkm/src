// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.handlers;

import java.awt.datatransfer.DataFlavor;
import java.io.*;
import java.util.Enumeration;
import javax.activation.*;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.internet.*;
import org.bouncycastle.mail.smime.SMIMEStreamingProcessor;

public class multipart_signed
    implements DataContentHandler
{
    private static class LineOutputStream extends FilterOutputStream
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


    public multipart_signed()
    {
    }

    public Object getContent(DataSource datasource)
        throws IOException
    {
        return new MimeMultipart(datasource);
        MessagingException messagingexception;
        messagingexception;
        return null;
    }

    public Object getTransferData(DataFlavor dataflavor, DataSource datasource)
        throws IOException
    {
        if(ADF.equals(dataflavor))
            return getContent(datasource);
        else
            return null;
    }

    public DataFlavor[] getTransferDataFlavors()
    {
        return DFS;
    }

    public void writeTo(Object obj, String s, OutputStream outputstream)
        throws IOException
    {
        if(obj instanceof MimeMultipart)
            try
            {
                outputBodyPart(outputstream, obj);
            }
            catch(MessagingException messagingexception)
            {
                throw new IOException(messagingexception.getMessage());
            }
        else
        if(obj instanceof byte[])
            outputstream.write((byte[])obj);
        else
        if(obj instanceof InputStream)
        {
            Object obj1 = (InputStream)obj;
            if(!(obj1 instanceof BufferedInputStream))
                obj1 = new BufferedInputStream(((InputStream) (obj1)));
            int i;
            while((i = ((InputStream) (obj1)).read()) >= 0) 
                outputstream.write(i);
        } else
        if(obj instanceof SMIMEStreamingProcessor)
        {
            SMIMEStreamingProcessor smimestreamingprocessor = (SMIMEStreamingProcessor)obj;
            smimestreamingprocessor.write(outputstream);
        } else
        {
            throw new IOException("unknown object in writeTo " + obj);
        }
    }

    private void outputBodyPart(OutputStream outputstream, Object obj)
        throws MessagingException, IOException
    {
        if(obj instanceof Multipart)
        {
            Multipart multipart = (Multipart)obj;
            ContentType contenttype = new ContentType(multipart.getContentType());
            String s = "--" + contenttype.getParameter("boundary");
            LineOutputStream lineoutputstream = new LineOutputStream(outputstream);
            for(int i = 0; i < multipart.getCount(); i++)
            {
                lineoutputstream.writeln(s);
                outputBodyPart(outputstream, multipart.getBodyPart(i));
                lineoutputstream.writeln();
            }

            lineoutputstream.writeln(s + "--");
            return;
        }
        MimeBodyPart mimebodypart = (MimeBodyPart)obj;
        if(mimebodypart.getContent() instanceof Multipart)
        {
            Multipart multipart1 = (Multipart)mimebodypart.getContent();
            ContentType contenttype1 = new ContentType(multipart1.getContentType());
            String s1 = "--" + contenttype1.getParameter("boundary");
            LineOutputStream lineoutputstream1 = new LineOutputStream(outputstream);
            for(Enumeration enumeration = mimebodypart.getAllHeaderLines(); enumeration.hasMoreElements(); lineoutputstream1.writeln((String)enumeration.nextElement()));
            lineoutputstream1.writeln();
            outputPreamble(lineoutputstream1, mimebodypart, s1);
            outputBodyPart(outputstream, multipart1);
            return;
        } else
        {
            mimebodypart.writeTo(outputstream);
            return;
        }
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
        ADF = new ActivationDataFlavor(javax.mail.internet.MimeMultipart.class, "multipart/signed", "Multipart Signed");
        DFS = (new DataFlavor[] {
            ADF
        });
    }
}
