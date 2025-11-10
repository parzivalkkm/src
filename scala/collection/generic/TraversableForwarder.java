// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraversableForwarder.scala

package scala.collection.generic;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.*;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;

public interface TraversableForwarder
    extends Traversable
{

    public abstract Traversable underlying();

    public abstract void foreach(Function1 function1);

    public abstract boolean isEmpty();

    public abstract boolean nonEmpty();

    public abstract int size();

    public abstract boolean hasDefiniteSize();

    public abstract boolean forall(Function1 function1);

    public abstract boolean exists(Function1 function1);

    public abstract int count(Function1 function1);

    public abstract Option find(Function1 function1);

    public abstract Object foldLeft(Object obj, Function2 function2);

    public abstract Object $div$colon(Object obj, Function2 function2);

    public abstract Object foldRight(Object obj, Function2 function2);

    public abstract Object $colon$bslash(Object obj, Function2 function2);

    public abstract Object reduceLeft(Function2 function2);

    public abstract Option reduceLeftOption(Function2 function2);

    public abstract Object reduceRight(Function2 function2);

    public abstract Option reduceRightOption(Function2 function2);

    public abstract Object sum(Numeric numeric);

    public abstract Object product(Numeric numeric);

    public abstract Object min(Ordering ordering);

    public abstract Object max(Ordering ordering);

    public abstract Object head();

    public abstract Option headOption();

    public abstract Object last();

    public abstract Option lastOption();

    public abstract void copyToBuffer(Buffer buffer);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract void copyToArray(Object obj, int i);

    public abstract void copyToArray(Object obj);

    public abstract Object toArray(ClassTag classtag);

    public abstract List toList();

    public abstract Iterable toIterable();

    public abstract Seq toSeq();

    public abstract IndexedSeq toIndexedSeq();

    public abstract Buffer toBuffer();

    public abstract Stream toStream();

    public abstract Set toSet();

    public abstract Map toMap(scala.Predef..less.colon.less less1);

    public abstract String mkString(String s, String s1, String s2);

    public abstract String mkString(String s);

    public abstract String mkString();

    public abstract StringBuilder addString(StringBuilder stringbuilder, String s, String s1, String s2);

    public abstract StringBuilder addString(StringBuilder stringbuilder, String s);

    public abstract StringBuilder addString(StringBuilder stringbuilder);
}
