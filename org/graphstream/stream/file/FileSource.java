// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSource.java

package org.graphstream.stream.file;

import java.io.*;
import java.net.URL;
import org.graphstream.stream.Source;

public interface FileSource
    extends Source
{

    public abstract void readAll(String s)
        throws IOException;

    public abstract void readAll(URL url)
        throws IOException;

    public abstract void readAll(InputStream inputstream)
        throws IOException;

    public abstract void readAll(Reader reader)
        throws IOException;

    public abstract void begin(String s)
        throws IOException;

    public abstract void begin(URL url)
        throws IOException;

    public abstract void begin(InputStream inputstream)
        throws IOException;

    public abstract void begin(Reader reader)
        throws IOException;

    public abstract boolean nextEvents()
        throws IOException;

    public abstract boolean nextStep()
        throws IOException;

    public abstract void end()
        throws IOException;
}
