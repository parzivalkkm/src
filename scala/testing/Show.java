// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Show.scala

package scala.testing;

import java.lang.reflect.Method;
import scala.*;
import scala.collection.Seq;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

/**
 * @deprecated Interface Show is deprecated
 */

public interface Show
{
    public class SymApply
    {

        public void apply(Seq args)
        {
            Predef$.MODULE$.println(scala$testing$Show$SymApply$$$outer().test(f, args));
        }

        public Show scala$testing$Show$SymApply$$$outer()
        {
            return $outer;
        }

        private final Symbol f;
        public final Show $outer;

        public SymApply(Symbol f)
        {
            this.f = f;
            if(Show.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Show.this;
                super();
                return;
            }
        }
    }


    public abstract SymApply SymApply(Symbol symbol);

    /**
     * @deprecated Method symApply is deprecated
     */

    public abstract SymApply symApply(Symbol symbol);

    public abstract String test(Symbol symbol, Seq seq);

    // Unreferenced inner class scala/testing/Show$$anonfun$1

/* anonymous class */
    public class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x$1)
        {
            return x$1;
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/testing/Show$$anonfun$2

/* anonymous class */
    public class .anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Method x$2)
        {
            String s;
            String s1 = x$2.getName();
            s1;
            s1;
            s = f$1.name();
            JVM INSTR ifnonnull 24;
               goto _L1 _L2
_L1:
            JVM INSTR pop ;
            if(s == null) goto _L4; else goto _L3
_L2:
            s;
            equals();
            JVM INSTR ifeq 35;
               goto _L4 _L3
_L4:
            true;
              goto _L5
_L3:
            false;
_L5:
            return;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Method)v1));
        }

        public static final long serialVersionUID = 0L;
        private final Symbol f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
    }


    // Unreferenced inner class scala/testing/Show$$anonfun$3

/* anonymous class */
    public class .anonfun._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Method x$3)
        {
            return x$3.getParameterTypes().length == args$1.length();
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Method)v1));
        }

        public static final long serialVersionUID = 0L;
        private final Seq args$1;

            public 
            {
                this.args$1 = args$1;
                super();
            }
    }

}
