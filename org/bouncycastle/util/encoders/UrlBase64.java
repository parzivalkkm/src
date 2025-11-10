// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.encoders;

import java.io.*;

// Referenced classes of package org.bouncycastle.util.encoders:
//            UrlBase64Encoder, Encoder

public class UrlBase64
{

    public UrlBase64()
    {
    }

    public static byte[] encode(byte abyte0[])
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        try
        {
            encoder.encode(abyte0, 0, abyte0.length, bytearrayoutputstream);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException("exception encoding URL safe base64 string: " + ioexception);
        }
        return bytearrayoutputstream.toByteArray();
    }

    public static int encode(byte abyte0[], OutputStream outputstream)
        throws IOException
    {
        return encoder.encode(abyte0, 0, abyte0.length, outputstream);
    }

    public static byte[] decode(byte abyte0[])
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        try
        {
            encoder.decode(abyte0, 0, abyte0.length, bytearrayoutputstream);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException("exception decoding URL safe base64 string: " + ioexception);
        }
        return bytearrayoutputstream.toByteArray();
    }

    public static int decode(byte abyte0[], OutputStream outputstream)
        throws IOException
    {
        return encoder.decode(abyte0, 0, abyte0.length, outputstream);
    }

    public static byte[] decode(String s)
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        try
        {
            encoder.decode(s, bytearrayoutputstream);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException("exception decoding URL safe base64 string: " + ioexception);
        }
        return bytearrayoutputstream.toByteArray();
    }

    public static int decode(String s, OutputStream outputstream)
        throws IOException
    {
        return encoder.decode(s, outputstream);
    }

    private static final Encoder encoder = new UrlBase64Encoder();

}
