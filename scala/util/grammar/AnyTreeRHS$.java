// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeRHS.scala

package scala.util.grammar;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.util.grammar:
//            TreeRHS

/**
 * @deprecated Class AnyTreeRHS$ is deprecated
 */

public final class AnyTreeRHS$ extends TreeRHS
    implements Product, Serializable
{

    public String productPrefix()
    {
        return "AnyTreeRHS";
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
        return x$1 instanceof AnyTreeRHS$;
    }

    public int hashCode()
    {
        return 0xf94df513;
    }

    public String toString()
    {
        return "AnyTreeRHS";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private AnyTreeRHS$()
    {
        scala.Product.class.$init$(this);
    }

    public static final AnyTreeRHS$ MODULE$ = this;

    static 
    {
        new AnyTreeRHS$();
    }
}
