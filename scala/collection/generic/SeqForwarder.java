// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqForwarder.scala

package scala.collection.generic;

import scala.Function1;
import scala.Function2;
import scala.collection.*;
import scala.collection.immutable.Range;

// Referenced classes of package scala.collection.generic:
//            IterableForwarder

public interface SeqForwarder
    extends Seq, IterableForwarder
{

    public abstract Seq underlying();

    public abstract int length();

    public abstract Object apply(int i);

    public abstract int lengthCompare(int i);

    public abstract boolean isDefinedAt(int i);

    public abstract int segmentLength(Function1 function1, int i);

    public abstract int prefixLength(Function1 function1);

    public abstract int indexWhere(Function1 function1);

    public abstract int indexWhere(Function1 function1, int i);

    public abstract int indexOf(Object obj);

    public abstract int indexOf(Object obj, int i);

    public abstract int lastIndexOf(Object obj);

    public abstract int lastIndexOf(Object obj, int i);

    public abstract int lastIndexWhere(Function1 function1);

    public abstract int lastIndexWhere(Function1 function1, int i);

    public abstract Iterator reverseIterator();

    public abstract boolean startsWith(GenSeq genseq, int i);

    public abstract boolean startsWith(GenSeq genseq);

    public abstract boolean endsWith(GenSeq genseq);

    public abstract int indexOfSlice(GenSeq genseq);

    public abstract int indexOfSlice(GenSeq genseq, int i);

    public abstract int lastIndexOfSlice(GenSeq genseq);

    public abstract int lastIndexOfSlice(GenSeq genseq, int i);

    public abstract boolean containsSlice(GenSeq genseq);

    public abstract boolean contains(Object obj);

    public abstract boolean corresponds(GenSeq genseq, Function2 function2);

    public abstract Range indices();
}
