// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntQueue.java

package gnu.trove.queue;

import gnu.trove.TIntCollection;

public interface TIntQueue
    extends TIntCollection
{

    public abstract int element();

    public abstract boolean offer(int i);

    public abstract int peek();

    public abstract int poll();
}
