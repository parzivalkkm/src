// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

public final class TrieMapSerializationEnd$
    implements Product, Serializable
{

    public String productPrefix()
    {
        return "TrieMapSerializationEnd";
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
        return x$1 instanceof TrieMapSerializationEnd$;
    }

    public int hashCode()
    {
        return 0x114681ad;
    }

    public String toString()
    {
        return "TrieMapSerializationEnd";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private TrieMapSerializationEnd$()
    {
        scala.Product.class.$init$(this);
    }

    public static final TrieMapSerializationEnd$ MODULE$ = this;
    public static final long serialVersionUID = 0x9b8dd81b6c60addaL;

    static 
    {
        new TrieMapSerializationEnd$();
    }
}
