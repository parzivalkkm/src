// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResourceUtils.java

package soot.jimple.infoflow.util;

import java.io.*;

public class ResourceUtils
{

    public ResourceUtils()
    {
    }

    public static InputStream getResourceStream(Class clazz, String filename)
        throws IOException
    {
        File f = new File(filename);
        if(f.exists())
            return new FileInputStream(f);
        if(!filename.startsWith("/"))
            filename = (new StringBuilder()).append("/").append(filename).toString();
        InputStream inp = clazz.getResourceAsStream(filename);
        if(inp == null)
            throw new IOException(String.format("Resource %s was not found", new Object[] {
                filename
            }));
        else
            return inp;
    }

    public static InputStream getResourceStream(String filename)
        throws IOException
    {
        return getResourceStream(soot/jimple/infoflow/util/ResourceUtils, filename);
    }
}
