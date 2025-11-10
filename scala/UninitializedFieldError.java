// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UninitializedFieldError.scala

package scala;

import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Product, Serializable, UninitializedFieldError$, Function1

public final class UninitializedFieldError extends RuntimeException
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return UninitializedFieldError$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return UninitializedFieldError$.MODULE$.compose(function1);
    }

    public String msg()
    {
        return msg;
    }

    public UninitializedFieldError copy(String msg)
    {
        return new UninitializedFieldError(msg);
    }

    public String copy$default$1()
    {
        return msg();
    }

    public String productPrefix()
    {
        return "UninitializedFieldError";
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
        return x$1 instanceof UninitializedFieldError;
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
        if(x$1 instanceof UninitializedFieldError)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        String s1;
        UninitializedFieldError uninitializedfielderror = (UninitializedFieldError)x$1;
        s1 = msg();
        s1;
        s1;
        s = uninitializedfielderror.msg();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(s == null) goto _L8; else goto _L7
_L6:
        s;
        equals();
        JVM INSTR ifeq 63;
           goto _L8 _L7
_L8:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L9
_L4:
        false;
_L9:
        return;
    }

    public UninitializedFieldError(String msg)
    {
        this.msg = msg;
        super(msg);
        Product.class.$init$(this);
    }

    public UninitializedFieldError(Object obj)
    {
        this(obj != null ? obj.toString() : "null");
    }

    private final String msg;
}
