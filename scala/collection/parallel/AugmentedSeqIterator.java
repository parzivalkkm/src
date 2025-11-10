// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemainsIterator.scala

package scala.collection.parallel;

import scala.Function1;
import scala.Function2;
import scala.collection.Iterator;

// Referenced classes of package scala.collection.parallel:
//            AugmentedIterableIterator, Combiner

public interface AugmentedSeqIterator
    extends AugmentedIterableIterator
{

    public abstract int remaining();

    public abstract int prefixLength(Function1 function1);

    public abstract int indexWhere(Function1 function1);

    public abstract int lastIndexWhere(Function1 function1);

    public abstract boolean corresponds(Function2 function2, Iterator iterator);

    public abstract Combiner reverse2combiner(Combiner combiner);

    public abstract Combiner reverseMap2combiner(Function1 function1, Combiner combiner);

    public abstract Combiner updated2combiner(int i, Object obj, Combiner combiner);
}
