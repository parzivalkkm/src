// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegexTest.scala

package scala.util.parsing.combinator.testing;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.util.parsing.combinator.testing:
//            Ident$

/**
 * @deprecated Class Ident is deprecated
 */

public class Ident
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return Ident$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return Ident$.MODULE$.compose(function1);
    }

    public String s()
    {
        return s;
    }

    public Ident copy(String s)
    {
        return new Ident(s);
    }

    public String copy$default$1()
    {
        return s();
    }

    public String productPrefix()
    {
        return "Ident";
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
            return s();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Ident;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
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
        if(x$1 instanceof Ident)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s1;
        Ident ident;
        String s2;
        ident = (Ident)x$1;
        s2 = s();
        s2;
        s2;
        s1 = ident.s();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s1 == null) goto _L8; else goto _L7
_L6:
        s1;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!ident.canEqual(this)) goto _L7; else goto _L9
_L9:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L10
_L4:
        false;
_L10:
        return;
    }

    public Ident(String s)
    {
        this.s = s;
        super();
        scala.Product.class.$init$(this);
    }

    private final String s;
}
