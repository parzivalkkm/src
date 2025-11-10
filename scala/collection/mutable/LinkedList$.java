// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedList.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.GenTraversable;
import scala.collection.generic.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.mutable:
//            LinkedList, MutableList, Builder

public final class LinkedList$ extends SeqFactory
    implements Serializable
{

    public LinkedList empty()
    {
        return new LinkedList();
    }

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return (new MutableList()).mapResult(new Serializable() {

            public final LinkedList apply(MutableList l)
            {
                return l.toLinkedList();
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

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private LinkedList$()
    {
    }

    public static final LinkedList$ MODULE$ = this;

    static 
    {
        new LinkedList$();
    }
}
