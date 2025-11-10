// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stack.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.collection.TraversableOnce;
import scala.collection.generic.*;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Builder;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.collection.immutable:
//            Stack

public final class Stack$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return (new ArrayBuffer()).mapResult(new Serializable() {

            public final Stack apply(ArrayBuffer buf)
            {
                return new Stack(buf.toList());
            }

            public final volatile Object apply(Object v1)
            {
                return apply((ArrayBuffer)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Stack$()
    {
    }

    public static final Stack$ MODULE$ = this;

    static 
    {
        new Stack$();
    }

    // Unreferenced inner class scala/collection/immutable/Stack$$anonfun$pushAll$1

/* anonymous class */
    public class anonfun.pushAll._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Stack apply(Stack x$3, Object x$4)
        {
            return x$3.push(x$4);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Stack)v1, v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
