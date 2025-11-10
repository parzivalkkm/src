// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedStack.scala

package scala.collection.mutable;

import scala.collection.*;
import scala.collection.immutable.List;

// Referenced classes of package scala.collection.mutable:
//            Stack

public class SynchronizedStack extends Stack
{

    public synchronized boolean isEmpty()
    {
        return super.isEmpty();
    }

    public synchronized SynchronizedStack push(Object elem)
    {
        return (SynchronizedStack)super.push(elem);
    }

    public synchronized SynchronizedStack push(Object elem1, Object elem2, Seq elems)
    {
        return (SynchronizedStack)super.push(elem1, elem2, elems);
    }

    public synchronized SynchronizedStack pushAll(TraversableOnce xs)
    {
        return (SynchronizedStack)super.pushAll(elems());
    }

    public synchronized Object top()
    {
        return super.top();
    }

    public synchronized Object pop()
    {
        return super.pop();
    }

    public synchronized void clear()
    {
        super.clear();
    }

    public synchronized Iterator iterator()
    {
        return super.iterator();
    }

    public synchronized List toList()
    {
        return super.toList();
    }

    public synchronized String toString()
    {
        return scala.collection.SeqLike.class.toString(this);
    }

    public synchronized volatile Stack pushAll(TraversableOnce xs)
    {
        return pushAll(xs);
    }

    public synchronized volatile Stack push(Object elem1, Object elem2, Seq elems)
    {
        return push(elem1, elem2, elems);
    }

    public synchronized volatile Stack push(Object elem)
    {
        return push(elem);
    }

    public SynchronizedStack()
    {
    }
}
