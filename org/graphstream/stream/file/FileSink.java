// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSink.java

package org.graphstream.stream.file;

import java.io.*;
import org.graphstream.graph.Graph;
import org.graphstream.stream.Sink;

public interface FileSink
    extends Sink
{

    public abstract void writeAll(Graph graph, String s)
        throws IOException;

    public abstract void writeAll(Graph graph, OutputStream outputstream)
        throws IOException;

    public abstract void writeAll(Graph graph, Writer writer)
        throws IOException;

    public abstract void begin(String s)
        throws IOException;

    public abstract void begin(OutputStream outputstream)
        throws IOException;

    public abstract void begin(Writer writer)
        throws IOException;

    public abstract void flush()
        throws IOException;

    public abstract void end()
        throws IOException;
}
