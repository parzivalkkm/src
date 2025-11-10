// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.StringBuilder;
import scala.reflect.ClassTag$;
import scala.runtime.*;

public final class DebugUtils$
{

    public Nothing$ unsupported(String msg)
    {
        throw new UnsupportedOperationException(msg);
    }

    public Nothing$ noSuchElement(String msg)
    {
        throw new NoSuchElementException(msg);
    }

    public Nothing$ indexOutOfBounds(int index)
    {
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(index).toString());
    }

    public Nothing$ illegalArgument(String msg)
    {
        throw new IllegalArgumentException(msg);
    }

    public String buildString(Function1 closure)
    {
        ObjectRef output = new ObjectRef("");
        closure.apply(new Serializable(output) {

            public final void apply(Object x$1)
            {
                output$1.elem = (new StringBuilder()).append((String)output$1.elem).append(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(x$1), "\n")).toString();
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ObjectRef output$1;

            public 
            {
                this.output$1 = output$1;
                super();
            }
        }
);
        return (String)output.elem;
    }

    public String arrayString(Object array, int from, int until)
    {
        return Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.genericArrayOps(Predef$.MODULE$.genericArrayOps(array).slice(from, until)).map(new Serializable() {

            public final String apply(Object x0$1)
            {
                String s;
                if(x0$1 == null)
                    s = "n/a";
                else
                    s = String.valueOf(x0$1);
                return s;
            }

            public final volatile Object apply(Object v1)
            {
                return apply(v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(java/lang/String)))).mkString(" | ");
    }

    private DebugUtils$()
    {
    }

    public static final DebugUtils$ MODULE$ = this;

    static 
    {
        new DebugUtils$();
    }
}
