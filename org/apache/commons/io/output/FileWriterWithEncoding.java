// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileWriterWithEncoding.java

package org.apache.commons.io.output;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Objects;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

public class FileWriterWithEncoding extends Writer
{

    public FileWriterWithEncoding(String fileName, String charsetName)
        throws IOException
    {
        this(new File(fileName), charsetName, false);
    }

    public FileWriterWithEncoding(String fileName, String charsetName, boolean append)
        throws IOException
    {
        this(new File(fileName), charsetName, append);
    }

    public FileWriterWithEncoding(String fileName, Charset charset)
        throws IOException
    {
        this(new File(fileName), charset, false);
    }

    public FileWriterWithEncoding(String fileName, Charset charset, boolean append)
        throws IOException
    {
        this(new File(fileName), charset, append);
    }

    public FileWriterWithEncoding(String fileName, CharsetEncoder encoding)
        throws IOException
    {
        this(new File(fileName), encoding, false);
    }

    public FileWriterWithEncoding(String fileName, CharsetEncoder charsetEncoder, boolean append)
        throws IOException
    {
        this(new File(fileName), charsetEncoder, append);
    }

    public FileWriterWithEncoding(File file, String charsetName)
        throws IOException
    {
        this(file, charsetName, false);
    }

    public FileWriterWithEncoding(File file, String charsetName, boolean append)
        throws IOException
    {
        out = initWriter(file, charsetName, append);
    }

    public FileWriterWithEncoding(File file, Charset charset)
        throws IOException
    {
        this(file, charset, false);
    }

    public FileWriterWithEncoding(File file, Charset encoding, boolean append)
        throws IOException
    {
        out = initWriter(file, encoding, append);
    }

    public FileWriterWithEncoding(File file, CharsetEncoder charsetEncoder)
        throws IOException
    {
        this(file, charsetEncoder, false);
    }

    public FileWriterWithEncoding(File file, CharsetEncoder charsetEncoder, boolean append)
        throws IOException
    {
        out = initWriter(file, charsetEncoder, append);
    }

    private static Writer initWriter(File file, Object encoding, boolean append)
        throws IOException
    {
        OutputStream stream;
        boolean fileExistedAlready;
        Objects.requireNonNull(file, "file");
        Objects.requireNonNull(encoding, "encoding");
        stream = null;
        fileExistedAlready = file.exists();
        try
        {
            stream = new FileOutputStream(file, append);
            if(encoding instanceof Charset)
                return new OutputStreamWriter(stream, (Charset)encoding);
        }
        catch(Exception ex)
        {
            try
            {
                IOUtils.close(stream);
            }
            catch(IOException e)
            {
                ex.addSuppressed(e);
            }
            if(!fileExistedAlready)
                FileUtils.deleteQuietly(file);
            throw ex;
        }
        if(encoding instanceof CharsetEncoder)
            return new OutputStreamWriter(stream, (CharsetEncoder)encoding);
        return new OutputStreamWriter(stream, (String)encoding);
    }

    public void write(int idx)
        throws IOException
    {
        out.write(idx);
    }

    public void write(char chr[])
        throws IOException
    {
        out.write(chr);
    }

    public void write(char chr[], int st, int end)
        throws IOException
    {
        out.write(chr, st, end);
    }

    public void write(String str)
        throws IOException
    {
        out.write(str);
    }

    public void write(String str, int st, int end)
        throws IOException
    {
        out.write(str, st, end);
    }

    public void flush()
        throws IOException
    {
        out.flush();
    }

    public void close()
        throws IOException
    {
        out.close();
    }

    private final Writer out;
}
