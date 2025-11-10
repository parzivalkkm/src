// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Queue.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.generic.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.mutable:
//            MutableList, Builder, Queue

public final class Queue$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return (new MutableList()).mapResult(new Serializable() {

            public final Queue apply(MutableList x$1)
            {
                return x$1.toQueue();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((MutableList)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    private Object readResolve()
    {
        return MODULE$;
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
