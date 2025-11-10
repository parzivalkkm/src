// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala;

import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product, Serializable, ScalaReflectionException$, Function1

public class ScalaReflectionException extends Exception
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return ScalaReflectionException$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return ScalaReflectionException$.MODULE$.compose(function1);
    }

    public String msg()
    {
        return msg;
    }

    public ScalaReflectionException copy(String msg)
    {
        return new ScalaReflectionException(msg);
    }

    public String copy$default$1()
    {
        return msg();
    }

    public String productPrefix()
    {
        return "ScalaReflectionException";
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
            return msg();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof ScalaReflectionException;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof ScalaReflectionException)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        ScalaReflectionException scalareflectionexception;
        String s1;
        scalareflectionexception = (ScalaReflectionException)x$1;
        s1 = msg();
        s1;
        s1;
        s = scalareflectionexception.msg();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 71;
           goto _L8 _L7
_L8:
        if(!scalareflectionexception.canEqual(this)) goto _L7; else goto _L9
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

    public ScalaReflectionException(String msg)
    {
        this.msg = msg;
        super(msg);
        Product.class.$init$(this);
    }

    private final String msg;
}
