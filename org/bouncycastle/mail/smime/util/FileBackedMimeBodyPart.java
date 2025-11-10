// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.util;

import java.io.*;
import java.util.Enumeration;
import javax.mail.MessagingException;
import javax.mail.internet.InternetHeaders;
import javax.mail.internet.MimeBodyPart;

// Referenced classes of package org.bouncycastle.mail.smime.util:
//            SharedFileInputStream

public class FileBackedMimeBodyPart extends MimeBodyPart
{

    public FileBackedMimeBodyPart(File file)
        throws MessagingException, IOException
    {
        super(new SharedFileInputStream(file));
        _file = file;
    }

    public FileBackedMimeBodyPart(InputStream inputstream, File file)
        throws MessagingException, IOException
    {
        this(saveStreamToFile(inputstream, file));
    }

    public FileBackedMimeBodyPart(InternetHeaders internetheaders, InputStream inputstream, File file)
        throws MessagingException, IOException
    {
        this(saveStreamToFile(internetheaders, inputstream, file));
    }

    public void writeTo(OutputStream outputstream)
        throws IOException, MessagingException
    {
        if(!_file.exists())
        {
            throw new IOException("file " + _file.getCanonicalPath() + " no longer exists.");
        } else
        {
            super.writeTo(outputstream);
            return;
        }
    }

    public void dispose()
        throws IOException
    {
        ((SharedFileInputStream)contentStream).getRoot().dispose();
        if(_file.exists() && !_file.delete())
            throw new IOException("deletion of underlying file <" + _file.getCanonicalPath() + "> failed.");
        else
            return;
    }

    private static File saveStreamToFile(InputStream inputstream, File file)
        throws IOException
    {
        saveContentToStream(new FileOutputStream(file), inputstream);
        return file;
    }

    private static File saveStreamToFile(InternetHeaders internetheaders, InputStream inputstream, File file)
        throws IOException
    {
        FileOutputStream fileoutputstream = new FileOutputStream(file);
        for(Enumeration enumeration = internetheaders.getAllHeaderLines(); enumeration.hasMoreElements(); writeHeader(fileoutputstream, (String)enumeration.nextElement()));
        writeSeperator(fileoutputstream);
        saveContentToStream(fileoutputstream, inputstream);
        return file;
    }

    private static void writeHeader(OutputStream outputstream, String s)
        throws IOException
    {
        for(int i = 0; i != s.length(); i++)
            outputstream.write(s.charAt(i));

        writeSeperator(outputstream);
    }

    private static void writeSeperator(OutputStream outputstream)
        throws IOException
    {
        outputstream.write(13);
        outputstream.write(10);
    }

    private static void saveContentToStream(OutputStream outputstream, InputStream inputstream)
        throws IOException
    {
        byte abyte0[] = new byte[32760];
        int i;
        while((i = inputstream.read(abyte0, 0, abyte0.length)) > 0) 
            outputstream.write(abyte0, 0, i);
        outputstream.close();
        inputstream.close();
    }

    private static final int BUF_SIZE = 32760;
    private final File _file;
}
