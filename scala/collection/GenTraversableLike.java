// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenTraversableLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;

// Referenced classes of package scala.collection:
//            GenTraversableOnce, Parallelizable, GenMap

public interface GenTraversableLike
    extends GenTraversableOnce, Parallelizable
{

    public abstract Object repr();

    public abstract int size();

    public abstract Object head();

    public abstract Option headOption();

    public abstract boolean isTraversableAgain();

    public abstract Object tail();

    public abstract Object last();

    public abstract Option lastOption();

    public abstract Object init();

    public abstract Object scan(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object scanLeft(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object scanRight(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract void foreach(Function1 function1);

    public abstract Object map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object collect(PartialFunction partialfunction, CanBuildFrom canbuildfrom);

    public abstract Object flatMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object $plus$plus(GenTraversableOnce gentraversableonce, CanBuildFrom canbuildfrom);

    public abstract Object filter(Function1 function1);

    public abstract Object filterNot(Function1 function1);

    public abstract Tuple2 partition(Function1 function1);

    public abstract GenMap groupBy(Function1 function1);

    public abstract Object take(int i);

    public abstract Object drop(int i);

    public abstract Object slice(int i, int j);

    public abstract Tuple2 splitAt(int i);

    public abstract Object takeWhile(Function1 function1);

    public abstract Tuple2 span(Function1 function1);

    public abstract Object dropWhile(Function1 function1);

    public abstract String stringPrefix();
}
