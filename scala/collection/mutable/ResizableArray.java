// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResizableArray.scala

package scala.collection.mutable;

import scala.Function1;
import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection.mutable:
//            IndexedSeq, IndexedSeqOptimized

public interface ResizableArray
    extends IndexedSeq, IndexedSeqOptimized
{

    public abstract GenericCompanion companion();

    public abstract int initialSize();

    public abstract Object[] array();

    public abstract void array_$eq(Object aobj[]);

    public abstract int size0();

    public abstract void size0_$eq(int i);

    public abstract int length();

    public abstract Object apply(int i);

    public abstract void update(int i, Object obj);

    public abstract void foreach(Function1 function1);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract void reduceToSize(int i);

    public abstract void ensureSize(int i);

    public abstract void swap(int i, int j);

    public abstract void copy(int i, int j, int k);
}
