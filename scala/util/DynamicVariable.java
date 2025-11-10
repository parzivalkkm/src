// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DynamicVariable.scala

package scala.util;

import scala.Function0;
import scala.collection.mutable.StringBuilder;

public class DynamicVariable
{

    private InheritableThreadLocal tl()
    {
        return tl;
    }

    public Object value()
    {
        return tl().get();
    }

    public Object withValue(Object newval, Function0 thunk)
    {
        Object oldval;
        oldval = value();
        tl().set(newval);
        tl().set(oldval);
        return thunk.apply();
        Exception exception;
        exception;
        tl().set(oldval);
        throw exception;
    }

    public void value_$eq(Object newval)
    {
        tl().set(newval);
    }

    public String toString()
    {
        return (new StringBuilder()).append("DynamicVariable(").append(value()).append(")").toString();
    }

    public DynamicVariable(Object init)
    {
        scala$util$DynamicVariable$$init = init;
        super();
    }

    public final Object scala$util$DynamicVariable$$init;
    private final InheritableThreadLocal tl = new InheritableThreadLocal() {

        public Object initialValue()
        {
            return $outer.scala$util$DynamicVariable$$init;
        }

        private final DynamicVariable $outer;

            public 
            {
                if(DynamicVariable.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DynamicVariable.this;
                    super();
                    return;
                }
            }
    }
;
}
