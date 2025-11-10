// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeferredOutputStream.java

package org.jf.dexlib2.writer.io;

import java.io.IOException;
import java.io.OutputStream;

public abstract class DeferredOutputStream extends OutputStream
{

    public DeferredOutputStream()
    {
    }

    public abstract void writeTo(OutputStream outputstream)
        throws IOException;
}
