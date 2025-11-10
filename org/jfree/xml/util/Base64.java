// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Base64.java

package org.jfree.xml.util;

import java.io.*;

public class Base64
{

    private Base64()
    {
    }

    public static char[] encode(byte data[])
    {
        char out[] = new char[((data.length + 2) / 3) * 4];
        int i = 0;
        for(int index = 0; i < data.length; index += 4)
        {
            boolean quad = false;
            boolean trip = false;
            int val = 0xff & data[i];
            val <<= 8;
            if(i + 1 < data.length)
            {
                val |= 0xff & data[i + 1];
                trip = true;
            }
            val <<= 8;
            if(i + 2 < data.length)
            {
                val |= 0xff & data[i + 2];
                quad = true;
            }
            out[index + 3] = alphabet[quad ? val & 0x3f : 64];
            val >>= 6;
            out[index + 2] = alphabet[trip ? val & 0x3f : 64];
            val >>= 6;
            out[index + 1] = alphabet[val & 0x3f];
            val >>= 6;
            out[index + 0] = alphabet[val & 0x3f];
            i += 3;
        }

        return out;
    }

    public static byte[] decode(char data[])
    {
        int tempLen = data.length;
        for(int ix = 0; ix < data.length; ix++)
            if(data[ix] > '\377' || codes[data[ix]] < 0)
                tempLen--;

        int len = (tempLen / 4) * 3;
        if(tempLen % 4 == 3)
            len += 2;
        if(tempLen % 4 == 2)
            len++;
        byte out[] = new byte[len];
        int shift = 0;
        int accum = 0;
        int index = 0;
        for(int ix = 0; ix < data.length; ix++)
        {
            int value = data[ix] <= '\377' ? ((int) (codes[data[ix]])) : -1;
            if(value < 0)
                continue;
            accum <<= 6;
            shift += 6;
            accum |= value;
            if(shift >= 8)
            {
                shift -= 8;
                out[index++] = (byte)(accum >> shift & 0xff);
            }
        }

        if(index != out.length)
            throw new Error("Miscalculated data length (wrote " + index + " instead of " + out.length + ")");
        else
            return out;
    }

    public static void main(String args[])
    {
        boolean decode = false;
        if(args.length == 0)
        {
            System.out.println("usage:  java Base64 [-d[ecode]] filename");
            System.exit(0);
        }
        for(int i = 0; i < args.length; i++)
        {
            if("-decode".equalsIgnoreCase(args[i]))
            {
                decode = true;
                continue;
            }
            if("-d".equalsIgnoreCase(args[i]))
                decode = true;
        }

        String filename = args[args.length - 1];
        File file = new File(filename);
        if(!file.exists())
        {
            System.out.println("Error:  file '" + filename + "' doesn't exist!");
            System.exit(0);
        }
        if(decode)
        {
            char encoded[] = readChars(file);
            byte decoded[] = decode(encoded);
            writeBytes(file, decoded);
        } else
        {
            byte decoded[] = readBytes(file);
            char encoded[] = encode(decoded);
            writeChars(file, encoded);
        }
    }

    private static byte[] readBytes(File file)
    {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try
        {
            InputStream fis = new FileInputStream(file);
            InputStream is = new BufferedInputStream(fis);
            byte buf[] = new byte[16384];
            do
            {
                int count;
                if((count = is.read(buf)) == -1)
                    break;
                if(count > 0)
                    baos.write(buf, 0, count);
            } while(true);
            is.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return baos.toByteArray();
    }

    private static char[] readChars(File file)
    {
        CharArrayWriter caw = new CharArrayWriter();
        try
        {
            Reader fr = new FileReader(file);
            Reader in = new BufferedReader(fr);
            char buf[] = new char[16384];
            do
            {
                int count;
                if((count = in.read(buf)) == -1)
                    break;
                if(count > 0)
                    caw.write(buf, 0, count);
            } while(true);
            in.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return caw.toCharArray();
    }

    private static void writeBytes(File file, byte data[])
    {
        try
        {
            OutputStream fos = new FileOutputStream(file);
            OutputStream os = new BufferedOutputStream(fos);
            os.write(data);
            os.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    private static void writeChars(File file, char data[])
    {
        try
        {
            Writer fos = new FileWriter(file);
            Writer os = new BufferedWriter(fos);
            os.write(data);
            os.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    private static char alphabet[] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".toCharArray();
    private static byte codes[];

    static 
    {
        codes = new byte[256];
        for(int i = 0; i < 256; i++)
            codes[i] = -1;

        for(int i = 65; i <= 90; i++)
            codes[i] = (byte)(i - 65);

        for(int i = 97; i <= 122; i++)
            codes[i] = (byte)((26 + i) - 97);

        for(int i = 48; i <= 57; i++)
            codes[i] = (byte)((52 + i) - 48);

        codes[43] = 62;
        codes[47] = 63;
    }
}
