// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongQueue.java

package gnu.trove.queue;

import gnu.trove.TLongCollection;

public interface TLongQueue
    extends TLongCollection
{

    public abstract long element();

    public abstract boolean offer(long l);

    public abstract long peek();

    public abstract long poll();
}
