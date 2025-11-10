// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base64EncoderStream.java

package org.jvnet.staxex;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

public class Base64EncoderStream extends FilterOutputStream
{

    public Base64EncoderStream(OutputStream out)
    {
        super(out);
        bufsize = 0;
        buffer = new byte[3];
    }

    public Base64EncoderStream(XMLStreamWriter outWriter, OutputStream out)
    {
        super(out);
        bufsize = 0;
        buffer = new byte[3];
        this.outWriter = outWriter;
    }

    public void write(byte b[], int off, int len)
        throws IOException
    {
        for(int i = 0; i < len; i++)
            write(b[off + i]);

    }

    public void write(byte b[])
        throws IOException
    {
        write(b, 0, b.length);
    }

    public void write(int c)
        throws IOException
    {
        buffer[bufsize++] = (byte)c;
        if(bufsize == 3)
        {
            encode();
            bufsize = 0;
        }
    }

    public void flush()
        throws IOException
    {
        if(bufsize > 0)
        {
            encode();
            bufsize = 0;
        }
        out.flush();
        try
        {
            outWriter.flush();
        }
        catch(XMLStreamException ex)
        {
            Logger.getLogger(org/jvnet/staxex/Base64EncoderStream.getName()).log(Level.SEVERE, null, ex);
            throw new IOException(ex);
        }
    }

    public void close()
        throws IOException
    {
        flush();
        out.close();
    }

    private void encode()
        throws IOException
    {
        char buf[] = new char[4];
        if(bufsize == 1)
        {
            byte a = buffer[0];
            byte b = 0;
            byte c = 0;
            buf[0] = pem_array[a >>> 2 & 0x3f];
            buf[1] = pem_array[(a << 4 & 0x30) + (b >>> 4 & 0xf)];
            buf[2] = '=';
            buf[3] = '=';
        } else
        if(bufsize == 2)
        {
            byte a = buffer[0];
            byte b = buffer[1];
            byte c = 0;
            buf[0] = pem_array[a >>> 2 & 0x3f];
            buf[1] = pem_array[(a << 4 & 0x30) + (b >>> 4 & 0xf)];
            buf[2] = pem_array[(b << 2 & 0x3c) + (c >>> 6 & 3)];
            buf[3] = '=';
        } else
        {
            byte a = buffer[0];
            byte b = buffer[1];
            byte c = buffer[2];
            buf[0] = pem_array[a >>> 2 & 0x3f];
            buf[1] = pem_array[(a << 4 & 0x30) + (b >>> 4 & 0xf)];
            buf[2] = pem_array[(b << 2 & 0x3c) + (c >>> 6 & 3)];
            buf[3] = pem_array[c & 0x3f];
        }
        try
        {
            outWriter.writeCharacters(buf, 0, 4);
        }
        catch(XMLStreamException ex)
        {
            Logger.getLogger(org/jvnet/staxex/Base64EncoderStream.getName()).log(Level.SEVERE, null, ex);
            throw new IOException(ex);
        }
    }

    private byte buffer[];
    private int bufsize;
    private XMLStreamWriter outWriter;
    private static final char pem_array[] = {
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 
        'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 
        'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 
        'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 
        'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 
        'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', 
        '8', '9', '+', '/'
    };

}
