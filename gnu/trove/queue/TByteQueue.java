// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteQueue.java

package gnu.trove.queue;

import gnu.trove.TByteCollection;

public interface TByteQueue
    extends TByteCollection
{

    public abstract byte element();

    public abstract boolean offer(byte byte0);

    public abstract byte peek();

    public abstract byte poll();
}
