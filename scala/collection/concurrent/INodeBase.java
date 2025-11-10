// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.collection.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

// Referenced classes of package scala.collection.concurrent:
//            BasicNode, MainNode, Gen

abstract class INodeBase extends BasicNode
{

    public INodeBase(Gen gen1)
    {
        mainnode = null;
        gen = gen1;
    }

    public BasicNode prev()
    {
        return null;
    }

    public static final AtomicReferenceFieldUpdater updater = AtomicReferenceFieldUpdater.newUpdater(scala/collection/concurrent/INodeBase, scala/collection/concurrent/MainNode, "mainnode");
    public static final Object RESTART = new Object();
    public volatile MainNode mainnode;
    public final Gen gen;

}
