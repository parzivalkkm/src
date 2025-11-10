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
 * @deprecated Class AnyHedgeRHS$ is deprecated
 */

public final class AnyHedgeRHS$ extends HedgeRHS
    implements Product, Serializable
{

    public String productPrefix()
    {
        return "AnyHedgeRHS";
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
        return x$1 instanceof AnyHedgeRHS$;
    }

    public int hashCode()
    {
        return 0xa0a1ae84;
    }

    public String toString()
    {
        return "AnyHedgeRHS";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private AnyHedgeRHS$()
    {
        scala.Product.class.$init$(this);
    }

    public static final AnyHedgeRHS$ MODULE$ = this;

    static 
    {
        new AnyHedgeRHS$();
    }
}
