// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JasminOutputStream.java

package soot.util;

import jasmin.Main;
import java.io.*;

public class JasminOutputStream extends ByteArrayOutputStream
{

    public JasminOutputStream(OutputStream out)
    {
        this.out = out;
    }

    public void flush()
    {
        ByteArrayInputStream bais = new ByteArrayInputStream(toByteArray());
        Main.assemble(bais, out, false);
    }

    public void close()
        throws IOException
    {
        out.close();
        super.close();
    }

    private final OutputStream out;
}
