// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameTransformer.scala

package scala.reflect;

import scala.Serializable;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.reflect:
//            NameTransformer$

public final class NameTransformer
{
    public static class OpCodes
    {

        public char op()
        {
            return op;
        }

        public String code()
        {
            return code;
        }

        public OpCodes next()
        {
            return next;
        }

        private final char op;
        private final String code;
        private final OpCodes next;

        public OpCodes(char op, String code, OpCodes next)
        {
            this.op = op;
            this.code = code;
            this.next = next;
            super();
        }
    }


    public static String decode(String s)
    {
        return NameTransformer$.MODULE$.decode(s);
    }

    public static String encode(String s)
    {
        return NameTransformer$.MODULE$.encode(s);
    }

    public static String MODULE_INSTANCE_NAME()
    {
        return NameTransformer$.MODULE$.MODULE_INSTANCE_NAME();
    }

    public static String NAME_JOIN_STRING()
    {
        return NameTransformer$.MODULE$.NAME_JOIN_STRING();
    }

    public static String MODULE_SUFFIX_STRING()
    {
        return NameTransformer$.MODULE$.MODULE_SUFFIX_STRING();
    }

    // Unreferenced inner class scala/reflect/NameTransformer$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final String apply()
        {
            return "$";
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/reflect/NameTransformer$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final String apply()
        {
            return "$";
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }

}
