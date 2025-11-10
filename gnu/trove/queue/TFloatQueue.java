// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatQueue.java

package gnu.trove.queue;

import gnu.trove.TFloatCollection;

public interface TFloatQueue
    extends TFloatCollection
{

    public abstract float element();

    public abstract boolean offer(float f);

    public abstract float peek();

    public abstract float poll();
}
