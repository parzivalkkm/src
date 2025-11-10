// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.encoders;

import java.io.*;

// Referenced classes of package org.bouncycastle.util.encoders:
//            Base64Encoder, Encoder

public class Base64
{

    public Base64()
    {
    }

    public static byte[] encode(byte abyte0[])
    {
        int i = ((abyte0.length + 2) / 3) * 4;
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);
        try
        {
            encoder.encode(abyte0, 0, abyte0.length, bytearrayoutputstream);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException("exception encoding base64 string: " + ioexception);
        }
        return bytearrayoutputstream.toByteArray();
    }

    public static int encode(byte abyte0[], OutputStream outputstream)
        throws IOException
    {
        return encoder.encode(abyte0, 0, abyte0.length, outputstream);
    }

    public static int encode(byte abyte0[], int i, int j, OutputStream outputstream)
        throws IOException
    {
        return encoder.encode(abyte0, i, j, outputstream);
    }

    public static byte[] decode(byte abyte0[])
    {
        int i = (abyte0.length / 4) * 3;
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);
        try
        {
            encoder.decode(abyte0, 0, abyte0.length, bytearrayoutputstream);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException("exception decoding base64 string: " + ioexception);
        }
        return bytearrayoutputstream.toByteArray();
    }

    public static byte[] decode(String s)
    {
        int i = (s.length() / 4) * 3;
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);
        try
        {
            encoder.decode(s, bytearrayoutputstream);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException("exception decoding base64 string: " + ioexception);
        }
        return bytearrayoutputstream.toByteArray();
    }

    public static int decode(String s, OutputStream outputstream)
        throws IOException
    {
        return encoder.decode(s, outputstream);
    }

    private static final Encoder encoder = new Base64Encoder();

}
