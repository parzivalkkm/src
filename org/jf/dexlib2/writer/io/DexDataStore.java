// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexDataStore.java

package org.jf.dexlib2.writer.io;

import java.io.*;

public interface DexDataStore
{

    public abstract OutputStream outputAt(int i);

    public abstract InputStream readAt(int i);

    public abstract void close()
        throws IOException;
}
