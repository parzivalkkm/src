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

public final class Start$ extends Location
    implements Product, Serializable
{

    public String productPrefix()
    {
        return "Start";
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
        return x$1 instanceof Start$;
    }

    public int hashCode()
    {
        return 0x4c7d442;
    }

    public String toString()
    {
        return "Start";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Start$()
    {
        scala.Product.class.$init$(this);
    }

    public static final Start$ MODULE$ = this;

    static 
    {
        new Start$();
    }
}
