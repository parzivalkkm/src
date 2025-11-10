// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag$;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel:
//            CompositeThrowable$

public final class CompositeThrowable extends Exception
    implements Product, Serializable
{

    public static Function1 andThen(Function1 function1)
    {
        return CompositeThrowable$.MODULE$.andThen(function1);
    }

    public static Function1 compose(Function1 function1)
    {
        return CompositeThrowable$.MODULE$.compose(function1);
    }

    public Set throwables()
    {
        return throwables;
    }

    public CompositeThrowable copy(Set throwables)
    {
        return new CompositeThrowable(throwables);
    }

    public Set copy$default$1()
    {
        return throwables();
    }

    public String productPrefix()
    {
        return "CompositeThrowable";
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
            return throwables();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof CompositeThrowable;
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
        if(x$1 instanceof CompositeThrowable)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        Set set;
        Set set1;
        CompositeThrowable compositethrowable = (CompositeThrowable)x$1;
        set1 = throwables();
        set1;
        set1;
        set = compositethrowable.throwables();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(set == null) goto _L8; else goto _L7
_L6:
        set;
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

    public CompositeThrowable(Set throwables)
    {
        this.throwables = throwables;
        super((new StringBuilder()).append("Multiple exceptions thrown during a parallel computation: ").append(((TraversableOnce)throwables.map(new Serializable() {

            public final String apply(Throwable t)
            {
                Predef$ predef$ = Predef$.MODULE$;
                return (new StringBuilder()).append(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(t), "\n")).append(Predef$.MODULE$.genericArrayOps(Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])t.getStackTrace()).take(10)).$plus$plus(new StringOps("..."), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.Any()))).mkString("\n")).toString();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Throwable)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Set$.MODULE$.canBuildFrom())).mkString("\n\n")).toString());
        scala.Product.class.$init$(this);
    }

    private final Set throwables;
}
