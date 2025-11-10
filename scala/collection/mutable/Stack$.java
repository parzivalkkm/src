// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stack.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.generic.*;
import scala.collection.immutable.Nil$;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.mutable:
//            Stack, Builder

public final class Stack$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new Stack.StackBuilder();
    }

    public Stack empty()
    {
        return empty;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Stack$()
    {
        empty = new Stack(Nil$.MODULE$);
    }

    public static final Stack$ MODULE$ = this;
    private final Stack empty;

    static 
    {
        new Stack$();
    }

    // Unreferenced inner class scala/collection/mutable/Stack$$anonfun$pushAll$1

/* anonymous class */
    public class anonfun.pushAll._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Stack apply(Object elem)
        {
            return $outer.push(elem);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Stack $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
