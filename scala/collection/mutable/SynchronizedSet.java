// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedSet.scala

package scala.collection.mutable;

import scala.Function1;
import scala.collection.GenSet;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import scala.collection.script.Message;

// Referenced classes of package scala.collection.mutable:
//            Set

public interface SynchronizedSet
    extends Set
{

    public abstract int scala$collection$mutable$SynchronizedSet$$super$size();

    public abstract boolean scala$collection$mutable$SynchronizedSet$$super$isEmpty();

    public abstract boolean scala$collection$mutable$SynchronizedSet$$super$contains(Object obj);

    public abstract SynchronizedSet scala$collection$mutable$SynchronizedSet$$super$$plus$eq(Object obj);

    public abstract SynchronizedSet scala$collection$mutable$SynchronizedSet$$super$$plus$plus$eq(TraversableOnce traversableonce);

    public abstract SynchronizedSet scala$collection$mutable$SynchronizedSet$$super$$minus$eq(Object obj);

    public abstract SynchronizedSet scala$collection$mutable$SynchronizedSet$$super$$minus$minus$eq(TraversableOnce traversableonce);

    public abstract void scala$collection$mutable$SynchronizedSet$$super$update(Object obj, boolean flag);

    public abstract boolean scala$collection$mutable$SynchronizedSet$$super$add(Object obj);

    public abstract boolean scala$collection$mutable$SynchronizedSet$$super$remove(Object obj);

    public abstract Set scala$collection$mutable$SynchronizedSet$$super$intersect(GenSet genset);

    public abstract void scala$collection$mutable$SynchronizedSet$$super$clear();

    public abstract boolean scala$collection$mutable$SynchronizedSet$$super$subsetOf(GenSet genset);

    public abstract void scala$collection$mutable$SynchronizedSet$$super$foreach(Function1 function1);

    public abstract void scala$collection$mutable$SynchronizedSet$$super$retain(Function1 function1);

    public abstract List scala$collection$mutable$SynchronizedSet$$super$toList();

    public abstract String scala$collection$mutable$SynchronizedSet$$super$toString();

    public abstract void scala$collection$mutable$SynchronizedSet$$super$$less$less(Message message);

    public abstract Set scala$collection$mutable$SynchronizedSet$$super$clone();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean contains(Object obj);

    public abstract SynchronizedSet $plus$eq(Object obj);

    public abstract SynchronizedSet $plus$plus$eq(TraversableOnce traversableonce);

    public abstract SynchronizedSet $minus$eq(Object obj);

    public abstract SynchronizedSet $minus$minus$eq(TraversableOnce traversableonce);

    public abstract void update(Object obj, boolean flag);

    public abstract boolean add(Object obj);

    public abstract boolean remove(Object obj);

    public abstract Set intersect(GenSet genset);

    public abstract void clear();

    public abstract boolean subsetOf(GenSet genset);

    public abstract void foreach(Function1 function1);

    public abstract void retain(Function1 function1);

    public abstract List toList();

    public abstract String toString();

    public abstract void $less$less(Message message);

    public abstract Set clone();
}
