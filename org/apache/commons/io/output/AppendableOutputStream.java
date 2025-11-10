// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AppendableOutputStream.java

package org.apache.commons.io.output;

import java.io.IOException;
import java.io.OutputStream;

public class AppendableOutputStream extends OutputStream
{

    public AppendableOutputStream(Appendable appendable)
    {
        this.appendable = appendable;
    }

    public void write(int b)
        throws IOException
    {
        appendable.append((char)b);
    }

    public Appendable getAppendable()
    {
        return appendable;
    }

    private final Appendable appendable;
}
