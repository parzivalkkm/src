// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package pxb.android.axml;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Util
{

    public Util()
    {
    }

    public static byte[] readFile(File in)
        throws IOException
    {
        InputStream is = new FileInputStream(in);
        byte xml[] = new byte[is.available()];
        is.read(xml);
        is.close();
        return xml;
    }

    public static byte[] readIs(InputStream is)
        throws IOException
    {
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        copy(is, os);
        return os.toByteArray();
    }

    public static void writeFile(byte data[], File out)
        throws IOException
    {
        FileOutputStream fos = new FileOutputStream(out);
        fos.write(data);
        fos.close();
    }

    public static Map readProguardConfig(File config)
        throws IOException
    {
        Map clzMap;
        BufferedReader r;
        clzMap = new HashMap();
        r = new BufferedReader(new InputStreamReader(new FileInputStream(config), "utf8"));
        for(String ln = r.readLine(); ln != null; ln = r.readLine())
        {
            if(ln.startsWith("#") || ln.startsWith(" "))
                continue;
            int i = ln.indexOf("->");
            if(i > 0)
                clzMap.put(ln.substring(0, i).trim(), ln.substring(i + 2, ln.length() - 1).trim());
        }

        r.close();
        break MISSING_BLOCK_LABEL_134;
        Exception exception;
        exception;
        r.close();
        throw exception;
        return clzMap;
    }

    public static void copy(InputStream is, OutputStream os)
        throws IOException
    {
        byte xml[] = new byte[10240];
        for(int c = is.read(xml); c > 0; c = is.read(xml))
            os.write(xml, 0, c);

    }
}
