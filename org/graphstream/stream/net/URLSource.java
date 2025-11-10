// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   URLSource.java

package org.graphstream.stream.net;

import java.io.IOException;
import java.net.URL;
import org.graphstream.stream.Source;

public interface URLSource
    extends Source
{

    public abstract void fetchAll(URL url)
        throws IOException;

    public abstract void begin(URL url)
        throws IOException;

    public abstract boolean nextEvents()
        throws IOException;

    public abstract void end()
        throws IOException;
}
