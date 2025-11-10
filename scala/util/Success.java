// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try.scala

package scala.util;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.util.control.NonFatal$;

// Referenced classes of package scala.util:
//            Try, Failure, Try$

public final class Success extends Try
    implements Product, Serializable
{

    public Object value()
    {
        return value;
    }

    public boolean isFailure()
    {
        return false;
    }

    public boolean isSuccess()
    {
        return true;
    }

    public Try recoverWith(PartialFunction f)
    {
        return this;
    }

    public Object get()
    {
        return value();
    }

    public Try flatMap(Function1 f)
    {
        (Try)f.apply(value());
          goto _L1
        Exception exception;
        exception;
        Option option;
        option = NonFatal$.MODULE$.unapply(exception);
        if(option.isEmpty())
            throw exception;
        new Failure((Throwable)option.get());
_L1:
        return;
    }

    public Try flatten(scala.Predef..less.colon.less ev)
    {
        return (Try)ev.apply(value());
    }

    public void foreach(Function1 f)
    {
        f.apply(value());
    }

    public Try map(Function1 f)
    {
        return Try$.MODULE$.apply(new Serializable(f) {

            public final Object apply()
            {
                return f$1.apply($outer.value());
            }

            public static final long serialVersionUID = 0L;
            private final Success $outer;
            private final Function1 f$1;

            public 
            {
                if(Success.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Success.this;
                    this.f$1 = f$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public Try filter(Function1 p)
    {
        BoxesRunTime.unboxToBoolean(p.apply(value())) ? this : new Failure(new NoSuchElementException((new StringBuilder()).append("Predicate does not hold for ").append(value()).toString()));
          goto _L1
        Exception exception;
        exception;
        Option option;
        option = NonFatal$.MODULE$.unapply(exception);
        if(option.isEmpty())
            throw exception;
        new Failure((Throwable)option.get());
_L1:
        return;
    }

    public Try recover(PartialFunction rescueException)
    {
        return this;
    }

    public Try failed()
    {
        return new Failure(new UnsupportedOperationException("Success.failed"));
    }

    public Success copy(Object value)
    {
        return new Success(value);
    }

    public Object copy$default$1()
    {
        return value();
    }

    public String productPrefix()
    {
        return "Success";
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
            return value();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof Success;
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
        if(x$1 instanceof Success)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        Object obj2;
        Success success = (Success)x$1;
        obj2 = value();
        obj1 = success.value();
        obj = obj2;
        if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L4; else goto _L2
_L2:
        true;
          goto _L5
_L4:
        false;
_L5:
        return;
    }

    public Success(Object value)
    {
        this.value = value;
        super();
        scala.Product.class.$init$(this);
    }

    private final Object value;
}
