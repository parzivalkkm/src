// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   List.scala

package scala.collection.immutable;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

public final class ListSerializeEnd$
    implements Product, Serializable
{

    public String productPrefix()
    {
        return "ListSerializeEnd";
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

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof ListSerializeEnd$;
    }

    public int hashCode()
    {
        return 0x996c09b9;
    }

    public String toString()
    {
        return "ListSerializeEnd";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ListSerializeEnd$()
    {
        scala.Product.class.$init$(this);
    }

    public static final ListSerializeEnd$ MODULE$ = this;
    public static final long serialVersionUID = 0x8a5c635bf7530b6dL;

    static 
    {
        new ListSerializeEnd$();
    }
}
