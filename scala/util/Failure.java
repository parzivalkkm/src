// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try.scala

package scala.util;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.*;
import scala.util.control.NonFatal$;

// Referenced classes of package scala.util:
//            Try, Try$, Success

public final class Failure extends Try
    implements Product, Serializable
{

    public Throwable exception()
    {
        return exception;
    }

    public boolean isFailure()
    {
        return true;
    }

    public boolean isSuccess()
    {
        return false;
    }

    public Try recoverWith(PartialFunction f)
    {
        f.isDefinedAt(exception()) ? (Try)f.apply(exception()) : this;
          goto _L1
        Exception exception1;
        exception1;
        Option option;
        option = NonFatal$.MODULE$.unapply(exception1);
        if(option.isEmpty())
            throw exception1;
        new Failure((Throwable)option.get());
_L1:
        return;
    }

    public Object get()
    {
        throw exception();
    }

    public Try flatMap(Function1 f)
    {
        return this;
    }

    public Try flatten(scala.Predef..less.colon.less ev)
    {
        return this;
    }

    public void foreach(Function1 function1)
    {
    }

    public Try map(Function1 f)
    {
        return this;
    }

    public Try filter(Function1 p)
    {
        return this;
    }

    public Try recover(PartialFunction rescueException)
    {
        rescueException.isDefinedAt(exception()) ? Try$.MODULE$.apply(new Serializable(rescueException) {

            public final Object apply()
            {
                return rescueException$1.apply($outer.exception());
            }

            public static final long serialVersionUID = 0L;
            private final Failure $outer;
            private final PartialFunction rescueException$1;

            public 
            {
                if(Failure.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Failure.this;
                    this.rescueException$1 = rescueException$1;
                    super();
                    return;
                }
            }
        }
) : this;
          goto _L1
        Exception exception1;
        exception1;
        Option option;
        option = NonFatal$.MODULE$.unapply(exception1);
        if(option.isEmpty())
            throw exception1;
        new Failure((Throwable)option.get());
_L1:
        return;
    }

    public Try failed()
    {
        return new Success(exception());
    }

    public Failure copy(Throwable exception)
    {
        return new Failure(exception);
    }

    public Throwable copy$default$1()
    {
        return exception();
    }

    public String productPrefix()
    {
        return "Failure";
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
            return exception();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Failure;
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
        if(x$1 instanceof Failure)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Throwable throwable;
        Throwable throwable1;
        Failure failure = (Failure)x$1;
        throwable1 = exception();
        throwable1;
        throwable1;
        throwable = failure.exception();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(throwable == null) goto _L8; else goto _L7
_L6:
        throwable;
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

    public Failure(Throwable exception)
    {
        this.exception = exception;
        super();
        scala.Product.class.$init$(this);
    }

    private final Throwable exception;
}
