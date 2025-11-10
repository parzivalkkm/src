// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProxyPipe.java

package org.graphstream.stream;


// Referenced classes of package org.graphstream.stream:
//            Pipe

public interface ProxyPipe
    extends Pipe
{

    public abstract void pump();

    public abstract void blockingPump()
        throws InterruptedException;

    public abstract void blockingPump(long l)
        throws InterruptedException;
}
