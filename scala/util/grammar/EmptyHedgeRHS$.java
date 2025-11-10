// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HedgeRHS.scala

package scala.util.grammar;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.util.grammar:
//            HedgeRHS

/**
 * @deprecated Class EmptyHedgeRHS$ is deprecated
 */

public final class EmptyHedgeRHS$ extends HedgeRHS
    implements Product, Serializable
{

    public String productPrefix()
    {
        return "EmptyHedgeRHS";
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
        return x$1 instanceof EmptyHedgeRHS$;
    }

    public int hashCode()
    {
        return 0x404b50e5;
    }

    public String toString()
    {
        return "EmptyHedgeRHS";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private EmptyHedgeRHS$()
    {
        scala.Product.class.$init$(this);
    }

    public static final EmptyHedgeRHS$ MODULE$ = this;

    static 
    {
        new EmptyHedgeRHS$();
    }
}
