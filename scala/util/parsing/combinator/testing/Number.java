// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexTest.scala

package scala.util.parsing.combinator.testing;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.*;

// Referenced classes of package scala.util.parsing.combinator.testing:
//            Number$

/**
 * @deprecated Class Number is deprecated
 */

public class Number
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return Number$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return Number$.MODULE$.compose(function1);
    }

    public int n()
    {
        return n;
    }

    public Number copy(int n)
    {
        return new Number(n);
    }

    public int copy$default$1()
    {
        return n();
    }

    public String productPrefix()
    {
        return "Number";
    }

    public int productArity()
    {
        return 1;
    }

    public Object productElement(int x$1)
    {
        switch(x$1)
        {
        default:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

        case 0: // '\0'
            return BoxesRunTime.boxToInteger(n());
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Number;
    }

    public int hashCode()
    {
        return Statics.finalizeHash(Statics.mix(0xcafebabe, n()), 1);
    }

    public String toString()
    {
        return ScalaRunTime$.MODULE$._toString(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof Number)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Number number = (Number)x$1;
        if(n() != number.n() || !number.canEqual(this)) goto _L4; else goto _L2
_L2:
        true;
          goto _L5
_L4:
        false;
_L5:
        return;
    }

    public Number(int n)
    {
        this.n = n;
        super();
        scala.Product.class.$init$(this);
    }

    private final int n;
}
