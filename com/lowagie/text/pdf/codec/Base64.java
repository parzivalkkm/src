// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class Base64
{
    public static class OutputStream extends FilterOutputStream
    {

        public void write(int i)
            throws IOException
        {
            if(suspendEncoding)
            {
                super.out.write(i);
                return;
            }
            if(encode)
            {
                buffer[position++] = (byte)i;
                if(position >= bufferLength)
                {
                    out.write(Base64.encode3to4(b4, buffer, bufferLength, options));
                    lineLength += 4;
                    if(breakLines && lineLength >= 76)
                    {
                        out.write(10);
                        lineLength = 0;
                    }
                    position = 0;
                }
            } else
            if(decodabet[i & 0x7f] > -5)
            {
                buffer[position++] = (byte)i;
                if(position >= bufferLength)
                {
                    int j = Base64.decode4to3(buffer, 0, b4, 0, options);
                    out.write(b4, 0, j);
                    position = 0;
                }
            } else
            if(decodabet[i & 0x7f] != -5)
                throw new IOException("Invalid character in Base64 data.");
        }

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
            if(suspendEncoding)
            {
                super.out.write(abyte0, i, j);
                return;
            }
            for(int k = 0; k < j; k++)
                write(abyte0[i + k]);

        }

        public void flushBase64()
            throws IOException
        {
            if(position > 0)
                if(encode)
                {
                    out.write(Base64.encode3to4(b4, buffer, position, options));
                    position = 0;
                } else
                {
                    throw new IOException("Base64 input not properly padded.");
                }
        }

        public void close()
            throws IOException
        {
            flushBase64();
            super.close();
            buffer = null;
            out = null;
        }

        public void suspendEncoding()
            throws IOException
        {
            flushBase64();
            suspendEncoding = true;
        }

        public void resumeEncoding()
        {
            suspendEncoding = false;
        }

        private boolean encode;
        private int position;
        private byte buffer[];
        private int bufferLength;
        private int lineLength;
        private boolean breakLines;
        private byte b4[];
        private boolean suspendEncoding;
        private int options;
        private byte alphabet[];
        private byte decodabet[];

        public OutputStream(java.io.OutputStream outputstream)
        {
            this(outputstream, 1);
        }

        public OutputStream(java.io.OutputStream outputstream, int i)
        {
            super(outputstream);
            breakLines = (i & 8) != 8;
            encode = (i & 1) == 1;
            bufferLength = encode ? 3 : 4;
            buffer = new byte[bufferLength];
            position = 0;
            lineLength = 0;
            suspendEncoding = false;
            b4 = new byte[4];
            options = i;
            alphabet = Base64.getAlphabet(i);
            decodabet = Base64.getDecodabet(i);
        }
    }

    public static class InputStream extends FilterInputStream
    {

        public int read()
            throws IOException
        {
            if(position < 0)
                if(encode)
                {
                    byte abyte0[] = new byte[3];
                    int i = 0;
                    for(int k = 0; k < 3; k++)
                        try
                        {
                            int i1 = in.read();
                            if(i1 >= 0)
                            {
                                abyte0[k] = (byte)i1;
                                i++;
                            }
                            continue;
                        }
                        catch(IOException ioexception)
                        {
                            if(k == 0)
                                throw ioexception;
                        }

                    if(i > 0)
                    {
                        Base64.encode3to4(abyte0, 0, i, buffer, 0, options);
                        position = 0;
                        numSigBytes = 4;
                    } else
                    {
                        return -1;
                    }
                } else
                {
                    byte abyte1[] = new byte[4];
                    int j = 0;
                    j = 0;
                    do
                    {
                        if(j >= 4)
                            break;
                        int l = 0;
                        do
                            l = in.read();
                        while(l >= 0 && decodabet[l & 0x7f] <= -5);
                        if(l < 0)
                            break;
                        abyte1[j] = (byte)l;
                        j++;
                    } while(true);
                    if(j == 4)
                    {
                        numSigBytes = Base64.decode4to3(abyte1, 0, buffer, 0, options);
                        position = 0;
                    } else
                    if(j == 0)
                        return -1;
                    else
                        throw new IOException("Improperly padded Base64 input.");
                }
            if(position >= 0)
            {
                if(position >= numSigBytes)
                    return -1;
                if(encode && breakLines && lineLength >= 76)
                {
                    lineLength = 0;
                    return 10;
                }
                lineLength++;
                byte byte0 = buffer[position++];
                if(position >= bufferLength)
                    position = -1;
                return byte0 & 0xff;
            } else
            {
                throw new IOException("Error in Base64 code reading stream.");
            }
        }

        public int read(byte abyte0[], int i, int j)
            throws IOException
        {
            int k = 0;
            do
            {
                if(k >= j)
                    break;
                int l = read();
                if(l >= 0)
                {
                    abyte0[i + k] = (byte)l;
                } else
                {
                    if(k == 0)
                        return -1;
                    break;
                }
                k++;
            } while(true);
            return k;
        }

        private boolean encode;
        private int position;
        private byte buffer[];
        private int bufferLength;
        private int numSigBytes;
        private int lineLength;
        private boolean breakLines;
        private int options;
        private byte alphabet[];
        private byte decodabet[];

        public InputStream(java.io.InputStream inputstream)
        {
            this(inputstream, 0);
        }

        public InputStream(java.io.InputStream inputstream, int i)
        {
            super(inputstream);
            breakLines = (i & 8) != 8;
            encode = (i & 1) == 1;
            bufferLength = encode ? 4 : 3;
            buffer = new byte[bufferLength];
            position = -1;
            lineLength = 0;
            options = i;
            alphabet = Base64.getAlphabet(i);
            decodabet = Base64.getDecodabet(i);
        }
    }


    private static final byte[] getAlphabet(int i)
    {
        if((i & 0x10) == 16)
            return _URL_SAFE_ALPHABET;
        if((i & 0x20) == 32)
            return _ORDERED_ALPHABET;
        else
            return _STANDARD_ALPHABET;
    }

    private static final byte[] getDecodabet(int i)
    {
        if((i & 0x10) == 16)
            return _URL_SAFE_DECODABET;
        if((i & 0x20) == 32)
            return _ORDERED_DECODABET;
        else
            return _STANDARD_DECODABET;
    }

    private Base64()
    {
    }

    public static final void main(String args[])
    {
        if(args.length < 3)
        {
            usage("Not enough arguments.");
        } else
        {
            String s = args[0];
            String s1 = args[1];
            String s2 = args[2];
            if(s.equals("-e"))
                encodeFileToFile(s1, s2);
            else
            if(s.equals("-d"))
                decodeFileToFile(s1, s2);
            else
                usage("Unknown flag: " + s);
        }
    }

    private static final void usage(String s)
    {
        System.err.println(s);
        System.err.println("Usage: java Base64 -e|-d inputfile outputfile");
    }

    private static byte[] encode3to4(byte abyte0[], byte abyte1[], int i, int j)
    {
        encode3to4(abyte1, 0, i, abyte0, 0, j);
        return abyte0;
    }

    private static byte[] encode3to4(byte abyte0[], int i, int j, byte abyte1[], int k, int l)
    {
        byte abyte2[] = getAlphabet(l);
        int i1 = (j <= 0 ? 0 : (abyte0[i] << 24) >>> 8) | (j <= 1 ? 0 : (abyte0[i + 1] << 24) >>> 16) | (j <= 2 ? 0 : (abyte0[i + 2] << 24) >>> 24);
        switch(j)
        {
        case 3: // '\003'
            abyte1[k] = abyte2[i1 >>> 18];
            abyte1[k + 1] = abyte2[i1 >>> 12 & 0x3f];
            abyte1[k + 2] = abyte2[i1 >>> 6 & 0x3f];
            abyte1[k + 3] = abyte2[i1 & 0x3f];
            return abyte1;

        case 2: // '\002'
            abyte1[k] = abyte2[i1 >>> 18];
            abyte1[k + 1] = abyte2[i1 >>> 12 & 0x3f];
            abyte1[k + 2] = abyte2[i1 >>> 6 & 0x3f];
            abyte1[k + 3] = 61;
            return abyte1;

        case 1: // '\001'
            abyte1[k] = abyte2[i1 >>> 18];
            abyte1[k + 1] = abyte2[i1 >>> 12 & 0x3f];
            abyte1[k + 2] = 61;
            abyte1[k + 3] = 61;
            return abyte1;
        }
        return abyte1;
    }

    public static String encodeObject(Serializable serializable)
    {
        return encodeObject(serializable, 0);
    }

    public static String encodeObject(Serializable serializable, int i)
    {
        ByteArrayOutputStream bytearrayoutputstream;
        OutputStream outputstream;
        ObjectOutputStream objectoutputstream;
        GZIPOutputStream gzipoutputstream;
        int j;
        bytearrayoutputstream = null;
        outputstream = null;
        objectoutputstream = null;
        gzipoutputstream = null;
        j = i & 2;
        int k = i & 8;
        bytearrayoutputstream = new ByteArrayOutputStream();
        outputstream = new OutputStream(bytearrayoutputstream, 1 | i);
        if(j == 2)
        {
            gzipoutputstream = new GZIPOutputStream(outputstream);
            objectoutputstream = new ObjectOutputStream(gzipoutputstream);
        } else
        {
            objectoutputstream = new ObjectOutputStream(outputstream);
        }
        objectoutputstream.writeObject(serializable);
        break MISSING_BLOCK_LABEL_159;
        IOException ioexception;
        ioexception;
        String s;
        ioexception.printStackTrace();
        s = null;
        return s;
        local;
        try
        {
            objectoutputstream.close();
        }
        catch(Exception exception1) { }
        try
        {
            gzipoutputstream.close();
        }
        catch(Exception exception2) { }
        try
        {
            outputstream.close();
        }
        catch(Exception exception3) { }
        try
        {
            bytearrayoutputstream.close();
        }
        catch(Exception exception4) { }
        JVM INSTR ret 11;
        try
        {
            return new String(bytearrayoutputstream.toByteArray(), "UTF-8");
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            return new String(bytearrayoutputstream.toByteArray());
        }
    }

    public static String encodeBytes(byte abyte0[])
    {
        return encodeBytes(abyte0, 0, abyte0.length, 0);
    }

    public static String encodeBytes(byte abyte0[], int i)
    {
        return encodeBytes(abyte0, 0, abyte0.length, i);
    }

    public static String encodeBytes(byte abyte0[], int i, int j)
    {
        return encodeBytes(abyte0, i, j, 0);
    }

    public static String encodeBytes(byte abyte0[], int i, int j, int k)
    {
        int l;
        ByteArrayOutputStream bytearrayoutputstream;
        GZIPOutputStream gzipoutputstream;
        OutputStream outputstream;
        l = k & 8;
        int i1 = k & 2;
        if(i1 != 2)
            break MISSING_BLOCK_LABEL_167;
        bytearrayoutputstream = null;
        gzipoutputstream = null;
        outputstream = null;
        bytearrayoutputstream = new ByteArrayOutputStream();
        outputstream = new OutputStream(bytearrayoutputstream, 1 | k);
        gzipoutputstream = new GZIPOutputStream(outputstream);
        gzipoutputstream.write(abyte0, i, j);
        gzipoutputstream.close();
        break MISSING_BLOCK_LABEL_137;
        IOException ioexception;
        ioexception;
        String s;
        ioexception.printStackTrace();
        s = null;
        return s;
        local;
        try
        {
            gzipoutputstream.close();
        }
        catch(Exception exception1) { }
        try
        {
            outputstream.close();
        }
        catch(Exception exception2) { }
        try
        {
            bytearrayoutputstream.close();
        }
        catch(Exception exception3) { }
        JVM INSTR ret 12;
        try
        {
            return new String(bytearrayoutputstream.toByteArray(), "UTF-8");
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            return new String(bytearrayoutputstream.toByteArray());
        }
        boolean flag = l == 0;
        int j1 = (j * 4) / 3;
        byte abyte1[] = new byte[j1 + (j % 3 <= 0 ? 0 : 4) + (flag ? j1 / 76 : 0)];
        int k1 = 0;
        int l1 = 0;
        int i2 = j - 2;
        int j2 = 0;
        while(k1 < i2) 
        {
            encode3to4(abyte0, k1 + i, 3, abyte1, l1, k);
            j2 += 4;
            if(flag && j2 == 76)
            {
                abyte1[l1 + 4] = 10;
                l1++;
                j2 = 0;
            }
            k1 += 3;
            l1 += 4;
        }
        if(k1 < j)
        {
            encode3to4(abyte0, k1 + i, j - k1, abyte1, l1, k);
            l1 += 4;
        }
        try
        {
            return new String(abyte1, 0, l1, "UTF-8");
        }
        catch(UnsupportedEncodingException unsupportedencodingexception1)
        {
            return new String(abyte1, 0, l1);
        }
    }

    private static int decode4to3(byte abyte0[], int i, byte abyte1[], int j, int k)
    {
        byte abyte2[] = getDecodabet(k);
        if(abyte0[i + 2] == 61)
        {
            int l = (abyte2[abyte0[i]] & 0xff) << 18 | (abyte2[abyte0[i + 1]] & 0xff) << 12;
            abyte1[j] = (byte)(l >>> 16);
            return 1;
        }
        if(abyte0[i + 3] == 61)
        {
            int i1 = (abyte2[abyte0[i]] & 0xff) << 18 | (abyte2[abyte0[i + 1]] & 0xff) << 12 | (abyte2[abyte0[i + 2]] & 0xff) << 6;
            abyte1[j] = (byte)(i1 >>> 16);
            abyte1[j + 1] = (byte)(i1 >>> 8);
            return 2;
        }
        try
        {
            int j1 = (abyte2[abyte0[i]] & 0xff) << 18 | (abyte2[abyte0[i + 1]] & 0xff) << 12 | (abyte2[abyte0[i + 2]] & 0xff) << 6 | abyte2[abyte0[i + 3]] & 0xff;
            abyte1[j] = (byte)(j1 >> 16);
            abyte1[j + 1] = (byte)(j1 >> 8);
            abyte1[j + 2] = (byte)j1;
            return 3;
        }
        catch(Exception exception)
        {
            System.out.println("" + abyte0[i] + ": " + abyte2[abyte0[i]]);
        }
        System.out.println("" + abyte0[i + 1] + ": " + abyte2[abyte0[i + 1]]);
        System.out.println("" + abyte0[i + 2] + ": " + abyte2[abyte0[i + 2]]);
        System.out.println("" + abyte0[i + 3] + ": " + abyte2[abyte0[i + 3]]);
        return -1;
    }

    public static byte[] decode(byte abyte0[], int i, int j, int k)
    {
        byte abyte1[] = getDecodabet(k);
        int l = (j * 3) / 4;
        byte abyte2[] = new byte[l];
        int i1 = 0;
        byte abyte3[] = new byte[4];
        int j1 = 0;
        boolean flag = false;
        boolean flag1 = false;
        boolean flag2 = false;
        for(int k1 = i; k1 < i + j; k1++)
        {
            byte byte0 = (byte)(abyte0[k1] & 0x7f);
            byte byte1 = abyte1[byte0];
            if(byte1 >= -5)
            {
                if(byte1 < -1)
                    continue;
                abyte3[j1++] = byte0;
                if(j1 <= 3)
                    continue;
                i1 += decode4to3(abyte3, 0, abyte2, i1, k);
                j1 = 0;
                if(byte0 == 61)
                    break;
            } else
            {
                System.err.println("Bad Base64 input character at " + k1 + ": " + abyte0[k1] + "(decimal)");
                return null;
            }
        }

        byte abyte4[] = new byte[i1];
        System.arraycopy(abyte2, 0, abyte4, 0, i1);
        return abyte4;
    }

    public static byte[] decode(String s)
    {
        return decode(s, 0);
    }

    public static byte[] decode(String s, int i)
    {
        byte abyte0[];
        try
        {
            abyte0 = s.getBytes("UTF-8");
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            abyte0 = s.getBytes();
        }
        abyte0 = decode(abyte0, 0, abyte0.length, i);
        if(abyte0 != null && abyte0.length >= 4)
        {
            int j = abyte0[0] & 0xff | abyte0[1] << 8 & 0xff00;
            if(35615 == j)
            {
                ByteArrayInputStream bytearrayinputstream = null;
                GZIPInputStream gzipinputstream = null;
                ByteArrayOutputStream bytearrayoutputstream = null;
                byte abyte1[] = new byte[2048];
                boolean flag = false;
                try
                {
                    bytearrayoutputstream = new ByteArrayOutputStream();
                    bytearrayinputstream = new ByteArrayInputStream(abyte0);
                    gzipinputstream = new GZIPInputStream(bytearrayinputstream);
                    int k;
                    while((k = gzipinputstream.read(abyte1)) >= 0) 
                        bytearrayoutputstream.write(abyte1, 0, k);
                    abyte0 = bytearrayoutputstream.toByteArray();
                }
                catch(IOException ioexception) { }
                finally
                {
                    try
                    {
                        bytearrayoutputstream.close();
                    }
                    catch(Exception exception1) { }
                    try
                    {
                        gzipinputstream.close();
                    }
                    catch(Exception exception2) { }
                    try
                    {
                        bytearrayinputstream.close();
                    }
                    catch(Exception exception3) { }
                }
            }
        }
        return abyte0;
    }

    public static Object decodeToObject(String s)
    {
        byte abyte0[];
        ByteArrayInputStream bytearrayinputstream;
        ObjectInputStream objectinputstream;
        Object obj;
        abyte0 = decode(s);
        bytearrayinputstream = null;
        objectinputstream = null;
        obj = null;
        bytearrayinputstream = new ByteArrayInputStream(abyte0);
        objectinputstream = new ObjectInputStream(bytearrayinputstream);
        obj = objectinputstream.readObject();
        try
        {
            bytearrayinputstream.close();
        }
        catch(Exception exception) { }
        try
        {
            objectinputstream.close();
        }
        catch(Exception exception1) { }
        break MISSING_BLOCK_LABEL_136;
        Object obj1;
        obj1;
        ((IOException) (obj1)).printStackTrace();
        try
        {
            bytearrayinputstream.close();
        }
        // Misplaced declaration of an exception variable
        catch(Object obj1) { }
        try
        {
            objectinputstream.close();
        }
        // Misplaced declaration of an exception variable
        catch(Object obj1) { }
        break MISSING_BLOCK_LABEL_136;
        obj1;
        ((ClassNotFoundException) (obj1)).printStackTrace();
        try
        {
            bytearrayinputstream.close();
        }
        catch(Exception exception2) { }
        try
        {
            objectinputstream.close();
        }
        catch(Exception exception3) { }
        break MISSING_BLOCK_LABEL_136;
        Exception exception4;
        exception4;
        try
        {
            bytearrayinputstream.close();
        }
        catch(Exception exception5) { }
        try
        {
            objectinputstream.close();
        }
        catch(Exception exception6) { }
        throw exception4;
        return obj;
    }

    public static boolean encodeToFile(byte abyte0[], String s)
    {
        OutputStream outputstream;
        boolean flag = false;
        outputstream = null;
        boolean flag1;
        outputstream = new OutputStream(new FileOutputStream(s), 1);
        outputstream.write(abyte0);
        flag1 = true;
        try
        {
            outputstream.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_70;
        IOException ioexception;
        ioexception;
        flag1 = false;
        try
        {
            outputstream.close();
        }
        catch(Exception exception1) { }
        break MISSING_BLOCK_LABEL_70;
        Exception exception2;
        exception2;
        try
        {
            outputstream.close();
        }
        catch(Exception exception3) { }
        throw exception2;
        return flag1;
    }

    public static boolean decodeToFile(String s, String s1)
    {
        OutputStream outputstream;
        boolean flag = false;
        outputstream = null;
        boolean flag1;
        outputstream = new OutputStream(new FileOutputStream(s1), 0);
        outputstream.write(s.getBytes("UTF-8"));
        flag1 = true;
        try
        {
            outputstream.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_75;
        IOException ioexception;
        ioexception;
        flag1 = false;
        try
        {
            outputstream.close();
        }
        catch(Exception exception1) { }
        break MISSING_BLOCK_LABEL_75;
        Exception exception2;
        exception2;
        try
        {
            outputstream.close();
        }
        catch(Exception exception3) { }
        throw exception2;
        return flag1;
    }

    public static byte[] decodeFromFile(String s)
    {
        byte abyte0[];
        InputStream inputstream;
        abyte0 = null;
        inputstream = null;
        File file;
        int i;
        byte abyte2[];
        file = new File(s);
        Object obj = null;
        i = 0;
        boolean flag = false;
        if(file.length() <= 0x7fffffffL)
            break MISSING_BLOCK_LABEL_81;
        System.err.println("File is too big for this convenience method (" + file.length() + " bytes).");
        abyte2 = null;
        try
        {
            inputstream.close();
        }
        catch(Exception exception2) { }
        return abyte2;
        byte abyte1[] = new byte[(int)file.length()];
        inputstream = new InputStream(new BufferedInputStream(new FileInputStream(file)), 0);
        int j;
        while((j = inputstream.read(abyte1, i, 4096)) >= 0) 
            i += j;
        abyte0 = new byte[i];
        System.arraycopy(abyte1, 0, abyte0, 0, i);
        try
        {
            inputstream.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_218;
        IOException ioexception;
        ioexception;
        System.err.println("Error decoding from file " + s);
        try
        {
            inputstream.close();
        }
        catch(Exception exception1) { }
        break MISSING_BLOCK_LABEL_218;
        Exception exception3;
        exception3;
        try
        {
            inputstream.close();
        }
        catch(Exception exception4) { }
        throw exception3;
        return abyte0;
    }

    public static String encodeFromFile(String s)
    {
        String s1;
        InputStream inputstream;
        s1 = null;
        inputstream = null;
        File file = new File(s);
        byte abyte0[] = new byte[Math.max((int)((double)file.length() * 1.3999999999999999D), 40)];
        int i = 0;
        int j = 0;
        inputstream = new InputStream(new BufferedInputStream(new FileInputStream(file)), 1);
        while((j = inputstream.read(abyte0, i, 4096)) >= 0) 
            i += j;
        s1 = new String(abyte0, 0, i, "UTF-8");
        try
        {
            inputstream.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_166;
        IOException ioexception;
        ioexception;
        System.err.println("Error encoding from file " + s);
        try
        {
            inputstream.close();
        }
        catch(Exception exception1) { }
        break MISSING_BLOCK_LABEL_166;
        Exception exception2;
        exception2;
        try
        {
            inputstream.close();
        }
        catch(Exception exception3) { }
        throw exception2;
        return s1;
    }

    public static void encodeFileToFile(String s, String s1)
    {
        String s2;
        BufferedOutputStream bufferedoutputstream;
        s2 = encodeFromFile(s);
        bufferedoutputstream = null;
        bufferedoutputstream = new BufferedOutputStream(new FileOutputStream(s1));
        bufferedoutputstream.write(s2.getBytes("US-ASCII"));
        try
        {
            bufferedoutputstream.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_78;
        IOException ioexception;
        ioexception;
        ioexception.printStackTrace();
        try
        {
            bufferedoutputstream.close();
        }
        catch(Exception exception1) { }
        break MISSING_BLOCK_LABEL_78;
        Exception exception2;
        exception2;
        try
        {
            bufferedoutputstream.close();
        }
        catch(Exception exception3) { }
        throw exception2;
    }

    public static void decodeFileToFile(String s, String s1)
    {
        byte abyte0[];
        BufferedOutputStream bufferedoutputstream;
        abyte0 = decodeFromFile(s);
        bufferedoutputstream = null;
        bufferedoutputstream = new BufferedOutputStream(new FileOutputStream(s1));
        bufferedoutputstream.write(abyte0);
        try
        {
            bufferedoutputstream.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_73;
        IOException ioexception;
        ioexception;
        ioexception.printStackTrace();
        try
        {
            bufferedoutputstream.close();
        }
        catch(Exception exception1) { }
        break MISSING_BLOCK_LABEL_73;
        Exception exception2;
        exception2;
        try
        {
            bufferedoutputstream.close();
        }
        catch(Exception exception3) { }
        throw exception2;
    }

    public static final int NO_OPTIONS = 0;
    public static final int ENCODE = 1;
    public static final int DECODE = 0;
    public static final int GZIP = 2;
    public static final int DONT_BREAK_LINES = 8;
    public static final int URL_SAFE = 16;
    public static final int ORDERED = 32;
    private static final int MAX_LINE_LENGTH = 76;
    private static final byte EQUALS_SIGN = 61;
    private static final byte NEW_LINE = 10;
    private static final String PREFERRED_ENCODING = "UTF-8";
    private static final byte WHITE_SPACE_ENC = -5;
    private static final byte EQUALS_SIGN_ENC = -1;
    private static final byte _STANDARD_ALPHABET[] = {
        65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 
        75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 
        85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 
        101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 
        111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 
        121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 
        56, 57, 43, 47
    };
    private static final byte _STANDARD_DECODABET[] = {
        -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, 
        -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, 
        -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 
        -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, 
        -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 
        54, 55, 56, 57, 58, 59, 60, 61, -9, -9, 
        -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 
        5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 
        15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 
        25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 
        29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 
        39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 
        49, 50, 51, -9, -9, -9, -9
    };
    private static final byte _URL_SAFE_ALPHABET[] = {
        65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 
        75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 
        85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 
        101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 
        111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 
        121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 
        56, 57, 45, 95
    };
    private static final byte _URL_SAFE_DECODABET[] = {
        -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, 
        -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, 
        -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 
        -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, 
        -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 
        54, 55, 56, 57, 58, 59, 60, 61, -9, -9, 
        -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 
        5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 
        15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 
        25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 
        29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 
        39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 
        49, 50, 51, -9, -9, -9, -9
    };
    private static final byte _ORDERED_ALPHABET[] = {
        45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 
        57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 
        74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 
        84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 
        99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 
        109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 
        119, 120, 121, 122
    };
    private static final byte _ORDERED_DECODABET[] = {
        -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, 
        -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, 
        -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 
        -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, 
        -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 
        3, 4, 5, 6, 7, 8, 9, 10, -9, -9, 
        -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 
        16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 
        26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 
        36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 
        41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 
        51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 
        61, 62, 63, -9, -9, -9, -9
    };






}
