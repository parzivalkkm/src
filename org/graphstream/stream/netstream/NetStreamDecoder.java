// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetStreamDecoder.java

package org.graphstream.stream.netstream;

import java.io.IOException;
import java.io.InputStream;
import org.graphstream.stream.thread.ThreadProxyPipe;

public interface NetStreamDecoder
{

    public abstract ThreadProxyPipe getStream(String s);

    public abstract ThreadProxyPipe getDefaultStream();

    public abstract void register(String s, ThreadProxyPipe threadproxypipe)
        throws Exception;

    public abstract void decodeMessage(InputStream inputstream)
        throws IOException;

    public abstract void setDebugOn(boolean flag);
}
