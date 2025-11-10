// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenTraversableOnce.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.Buffer;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;

// Referenced classes of package scala.collection:
//            TraversableOnce, Iterator, GenTraversable, GenIterable, 
//            GenSeq, GenSet, GenMap

public interface GenTraversableOnce
{

    public abstract void foreach(Function1 function1);

    public abstract boolean hasDefiniteSize();

    public abstract TraversableOnce seq();

    public abstract int size();

    public abstract boolean isEmpty();

    public abstract boolean nonEmpty();

    public abstract boolean isTraversableAgain();

    public abstract Object reduce(Function2 function2);

    public abstract Option reduceOption(Function2 function2);

    public abstract Object fold(Object obj, Function2 function2);

    /**
     * @deprecated Method $div$colon$bslash is deprecated
     */

    public abstract Object $div$colon$bslash(Object obj, Function2 function2);

    public abstract Object $div$colon(Object obj, Function2 function2);

    public abstract Object $colon$bslash(Object obj, Function2 function2);

    public abstract Object foldLeft(Object obj, Function2 function2);

    public abstract Object foldRight(Object obj, Function2 function2);

    public abstract Object aggregate(Object obj, Function2 function2, Function2 function2_1);

    public abstract Object reduceRight(Function2 function2);

    public abstract Option reduceLeftOption(Function2 function2);

    public abstract Option reduceRightOption(Function2 function2);

    public abstract int count(Function1 function1);

    public abstract Object sum(Numeric numeric);

    public abstract Object product(Numeric numeric);

    public abstract Object min(Ordering ordering);

    public abstract Object max(Ordering ordering);

    public abstract Object maxBy(Function1 function1, Ordering ordering);

    public abstract Object minBy(Function1 function1, Ordering ordering);

    public abstract boolean forall(Function1 function1);

    public abstract boolean exists(Function1 function1);

    public abstract Option find(Function1 function1);

    public abstract void copyToArray(Object obj);

    public abstract void copyToArray(Object obj, int i);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract String mkString(String s, String s1, String s2);

    public abstract String mkString(String s);

    public abstract String mkString();

    public abstract Object toArray(ClassTag classtag);

    public abstract List toList();

    public abstract IndexedSeq toIndexedSeq();

    public abstract Stream toStream();

    public abstract Iterator toIterator();

    public abstract Buffer toBuffer();

    public abstract GenTraversable toTraversable();

    public abstract GenIterable toIterable();

    public abstract GenSeq toSeq();

    public abstract GenSet toSet();

    public abstract GenMap toMap(scala.Predef..less.colon.less less1);

    public abstract Vector toVector();

    public abstract Object to(CanBuildFrom canbuildfrom);
}
