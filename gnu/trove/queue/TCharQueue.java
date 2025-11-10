// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharQueue.java

package gnu.trove.queue;

import gnu.trove.TCharCollection;

public interface TCharQueue
    extends TCharCollection
{

    public abstract char element();

    public abstract boolean offer(char c);

    public abstract char peek();

    public abstract char poll();
}
