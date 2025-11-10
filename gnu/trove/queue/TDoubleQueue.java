// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleQueue.java

package gnu.trove.queue;

import gnu.trove.TDoubleCollection;

public interface TDoubleQueue
    extends TDoubleCollection
{

    public abstract double element();

    public abstract boolean offer(double d);

    public abstract double peek();

    public abstract double poll();
}
