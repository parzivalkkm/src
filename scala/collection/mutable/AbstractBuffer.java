// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Buffer.scala

package scala.collection.mutable;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.script.Message;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractSeq, Buffer, Seq, BufferLike

public abstract class AbstractBuffer extends AbstractSeq
    implements Buffer
{

    public GenericCompanion companion()
    {
        return Buffer.class.companion(this);
    }

    public void remove(int n, int count)
    {
        BufferLike.class.remove(this, n, count);
    }

    public Buffer $minus$eq(Object x)
    {
        return BufferLike.class.$minus$eq(this, x);
    }

    public Buffer $plus$plus$eq$colon(TraversableOnce xs)
    {
        return BufferLike.class.$plus$plus$eq$colon(this, xs);
    }

    public void append(Seq elems)
    {
        BufferLike.class.append(this, elems);
    }

    public void appendAll(TraversableOnce xs)
    {
        BufferLike.class.appendAll(this, xs);
    }

    public void prepend(Seq elems)
    {
        BufferLike.class.prepend(this, elems);
    }

    public void prependAll(TraversableOnce xs)
    {
        BufferLike.class.prependAll(this, xs);
    }

    public void insert(int n, Seq elems)
    {
        BufferLike.class.insert(this, n, elems);
    }

    public void trimStart(int n)
    {
        BufferLike.class.trimStart(this, n);
    }

    public void trimEnd(int n)
    {
        BufferLike.class.trimEnd(this, n);
    }

    public void $less$less(Message cmd)
    {
        BufferLike.class.$less$less(this, cmd);
    }

    public String stringPrefix()
    {
        return BufferLike.class.stringPrefix(this);
    }

    public Seq readOnly()
    {
        return BufferLike.class.readOnly(this);
    }

    public Buffer $plus$plus(GenTraversableOnce xs)
    {
        return BufferLike.class.$plus$plus(this, xs);
    }

    public Buffer $minus(Object elem)
    {
        return BufferLike.class.$minus(this, elem);
    }

    public Buffer $minus(Object elem1, Object elem2, Seq elems)
    {
        return BufferLike.class.$minus(this, elem1, elem2, elems);
    }

    public Buffer $minus$minus(GenTraversableOnce xs)
    {
        return BufferLike.class.$minus$minus(this, xs);
    }

    public Buffer clone()
    {
        return BufferLike.class.clone(this);
    }

    public Shrinkable $minus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Shrinkable.class.$minus$eq(this, elem1, elem2, elems);
    }

    public Shrinkable $minus$minus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Shrinkable.class.$minus$minus$eq(this, xs);
    }

    public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
    }

    public Growable $plus$plus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Subtractable repr()
    {
        return (Subtractable)repr();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile IterableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile IterableView view()
    {
        return view();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Iterable thisCollection()
    {
        return thisCollection();
    }

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public AbstractBuffer()
    {
        scala.collection.generic.Growable.class.$init$(this);
        scala.collection.generic.Shrinkable.class.$init$(this);
        scala.collection.generic.Subtractable.class.$init$(this);
        BufferLike.class.$init$(this);
        Buffer.class.$init$(this);
    }
}
