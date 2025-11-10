// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortQueue.java

package gnu.trove.queue;

import gnu.trove.TShortCollection;

public interface TShortQueue
    extends TShortCollection
{

    public abstract short element();

    public abstract boolean offer(short word0);

    public abstract short peek();

    public abstract short poll();
}
