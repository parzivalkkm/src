// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   List.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.Serializable;
import scala.collection.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            List

public final class Nil$ extends List
    implements Serializable
{

    public boolean isEmpty()
    {
        return true;
    }

    public Nothing$ head()
    {
        throw new NoSuchElementException("head of empty list");
    }

    public List tail()
    {
        throw new UnsupportedOperationException("tail of empty list");
    }

    public boolean equals(Object that)
    {
        boolean flag;
        if(that instanceof GenSeq)
        {
            GenSeq genseq = (GenSeq)that;
            flag = genseq.isEmpty();
        } else
        {
            flag = false;
        }
        return flag;
    }

    public String productPrefix()
    {
        return "Nil";
    }

    public int productArity()
    {
        return 0;
    }

    public Object productElement(int x$1)
    {
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile LinearSeqOptimized tail()
    {
        return tail();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile Object head()
    {
        throw head();
    }

    private Nil$()
    {
    }

    public static final Nil$ MODULE$ = this;
    public static final long serialVersionUID = 0x8d69e0f5398b4705L;

    static 
    {
        new Nil$();
    }
}
