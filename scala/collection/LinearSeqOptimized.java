// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearSeqOptimized.scala

package scala.collection;

import scala.*;

// Referenced classes of package scala.collection:
//            LinearSeqLike, GenIterable

public interface LinearSeqOptimized
    extends LinearSeqLike
{

    public abstract boolean scala$collection$LinearSeqOptimized$$super$sameElements(GenIterable geniterable);

    public abstract boolean isEmpty();

    public abstract Object head();

    public abstract LinearSeqOptimized tail();

    public abstract int length();

    public abstract Object apply(int i);

    public abstract void foreach(Function1 function1);

    public abstract boolean forall(Function1 function1);

    public abstract boolean exists(Function1 function1);

    public abstract boolean contains(Object obj);

    public abstract Option find(Function1 function1);

    public abstract Object foldLeft(Object obj, Function2 function2);

    public abstract Object foldRight(Object obj, Function2 function2);

    public abstract Object reduceLeft(Function2 function2);

    public abstract Object reduceRight(Function2 function2);

    public abstract Object last();

    public abstract LinearSeqOptimized take(int i);

    public abstract LinearSeqOptimized drop(int i);

    public abstract LinearSeqOptimized dropRight(int i);

    public abstract LinearSeqOptimized slice(int i, int j);

    public abstract LinearSeqOptimized takeWhile(Function1 function1);

    public abstract Tuple2 span(Function1 function1);

    public abstract boolean sameElements(GenIterable geniterable);

    public abstract int lengthCompare(int i);

    public abstract boolean isDefinedAt(int i);

    public abstract int segmentLength(Function1 function1, int i);

    public abstract int indexWhere(Function1 function1, int i);

    public abstract int lastIndexWhere(Function1 function1, int i);
}
