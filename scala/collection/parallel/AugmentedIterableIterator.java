// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemainsIterator.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.mutable.Builder;
import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.collection.parallel:
//            RemainsIterator, Combiner

public interface AugmentedIterableIterator
    extends RemainsIterator
{

    public abstract int count(Function1 function1);

    public abstract Object reduce(Function2 function2);

    public abstract Object fold(Object obj, Function2 function2);

    public abstract Object sum(Numeric numeric);

    public abstract Object product(Numeric numeric);

    public abstract Object min(Ordering ordering);

    public abstract Object max(Ordering ordering);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract Object reduceLeft(int i, Function2 function2);

    public abstract Combiner map2combiner(Function1 function1, Combiner combiner);

    public abstract Combiner collect2combiner(PartialFunction partialfunction, Combiner combiner);

    public abstract Combiner flatmap2combiner(Function1 function1, Combiner combiner);

    public abstract Builder copy2builder(Builder builder);

    public abstract Combiner filter2combiner(Function1 function1, Combiner combiner);

    public abstract Combiner filterNot2combiner(Function1 function1, Combiner combiner);

    public abstract Tuple2 partition2combiners(Function1 function1, Combiner combiner, Combiner combiner1);

    public abstract Combiner take2combiner(int i, Combiner combiner);

    public abstract Combiner drop2combiner(int i, Combiner combiner);

    public abstract Combiner slice2combiner(int i, int j, Combiner combiner);

    public abstract Tuple2 splitAt2combiners(int i, Combiner combiner, Combiner combiner1);

    public abstract Tuple2 takeWhile2combiner(Function1 function1, Combiner combiner);

    public abstract Tuple2 span2combiners(Function1 function1, Combiner combiner, Combiner combiner1);

    public abstract void scanToArray(Object obj, Function2 function2, Object obj1, int i);

    public abstract Combiner scanToCombiner(Object obj, Function2 function2, Combiner combiner);

    public abstract Combiner scanToCombiner(int i, Object obj, Function2 function2, Combiner combiner);

    public abstract Combiner zip2combiner(RemainsIterator remainsiterator, Combiner combiner);

    public abstract Combiner zipAll2combiner(RemainsIterator remainsiterator, Object obj, Object obj1, Combiner combiner);
}
