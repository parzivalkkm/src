// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.collection.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

// Referenced classes of package scala.collection.concurrent:
//            BasicNode

abstract class MainNode extends BasicNode
{

    MainNode()
    {
        prev = null;
    }

    public abstract int cachedSize(Object obj);

    public boolean CAS_PREV(MainNode mainnode, MainNode mainnode1)
    {
        return updater.compareAndSet(this, mainnode, mainnode1);
    }

    public void WRITE_PREV(MainNode mainnode)
    {
        updater.set(this, mainnode);
    }

    public MainNode READ_PREV()
    {
        return (MainNode)updater.get(this);
    }

    public static final AtomicReferenceFieldUpdater updater = AtomicReferenceFieldUpdater.newUpdater(scala/collection/concurrent/MainNode, scala/collection/concurrent/MainNode, "prev");
    public volatile MainNode prev;

}
