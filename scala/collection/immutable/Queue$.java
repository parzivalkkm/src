// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Queue.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.collection.GenTraversable;
import scala.collection.Seq;
import scala.collection.generic.*;
import scala.collection.mutable.Builder;
import scala.collection.mutable.ListBuffer;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.immutable:
//            Queue, Nil$, List

public final class Queue$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return scala.collection.mutable.Builder.class.mapResult(new ListBuffer(), new Serializable() {

            public final Queue apply(List x)
            {
                return new Queue(Nil$.MODULE$, x.toList());
            }

            public final volatile Object apply(Object v1)
            {
                return apply((List)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public Queue empty()
    {
        return Queue.EmptyQueue..MODULE$;
    }

    public Queue apply(Seq xs)
    {
        return new Queue(Nil$.MODULE$, xs.toList());
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenTraversable apply(Seq elems)
    {
        return apply(elems);
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private Queue$()
    {
    }

    public static final Queue$ MODULE$ = this;

    static 
    {
        new Queue$();
    }
}
