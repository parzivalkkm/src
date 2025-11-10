// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationException.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.xml.dtd:
//            ValidationException$

public class ValidationException extends Exception
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return ValidationException$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return ValidationException$.MODULE$.compose(function1);
    }

    public String e()
    {
        return e;
    }

    public ValidationException copy(String e)
    {
        return new ValidationException(e);
    }

    public String copy$default$1()
    {
        return e();
    }

    public String productPrefix()
    {
        return "ValidationException";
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
            return e();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof ValidationException;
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
        if(x$1 instanceof ValidationException)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        String s;
        ValidationException validationexception;
        String s1;
        validationexception = (ValidationException)x$1;
        s1 = e();
        s1;
        s1;
        s = validationexception.e();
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
        if(!validationexception.canEqual(this)) goto _L7; else goto _L9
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

    public ValidationException(String e)
    {
        this.e = e;
        super(e);
        scala.Product.class.$init$(this);
    }

    private final String e;
}
