// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.collection.concurrent;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

// Referenced classes of package scala.collection.concurrent:
//            MainNode

abstract class CNodeBase extends MainNode
{

    CNodeBase()
    {
        csize = -1;
    }

    public boolean CAS_SIZE(int i, int j)
    {
        return updater.compareAndSet(this, i, j);
    }

    public void WRITE_SIZE(int i)
    {
        updater.set(this, i);
    }

    public int READ_SIZE()
    {
        return updater.get(this);
    }

    public static final AtomicIntegerFieldUpdater updater = AtomicIntegerFieldUpdater.newUpdater(scala/collection/concurrent/CNodeBase, "csize");
    public volatile int csize;

}
