// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Location.scala

package scala.collection.script;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.collection.script:
//            Location

public final class NoLo$ extends Location
    implements Product, Serializable
{

    public String productPrefix()
    {
        return "NoLo";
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
        return x$1 instanceof NoLo$;
    }

    public int hashCode()
    {
        return 0x251f44;
    }

    public String toString()
    {
        return "NoLo";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private NoLo$()
    {
        scala.Product.class.$init$(this);
    }

    public static final NoLo$ MODULE$ = this;

    static 
    {
        new NoLo$();
    }
}
