// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanProp.scala

package scala.sys;

import scala.Serializable;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.sys:
//            BooleanProp

public final class BooleanProp$
{

    public BooleanProp valueIsTrue(String key)
    {
        return new BooleanProp.BooleanPropImpl(key, new Serializable() {

            public final boolean apply(String x$1)
            {
                String s = x$1.toLowerCase();
                s;
                if(s != null) goto _L2; else goto _L1
_L1:
                JVM INSTR pop ;
                if("true" == null) goto _L4; else goto _L3
_L2:
                "true";
                equals();
                JVM INSTR ifeq 29;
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
                return BoxesRunTime.boxToBoolean(apply((String)v1));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public BooleanProp keyExists(String key)
    {
        return new BooleanProp.BooleanPropImpl(key, new Serializable() {

            public final boolean apply(String x$2)
            {
                return true;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((String)v1));
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public BooleanProp constant(String key, boolean isOn)
    {
        return new BooleanProp.ConstantImpl(key, isOn);
    }

    public boolean booleanPropAsBoolean(BooleanProp b)
    {
        return b.value();
    }

    private BooleanProp$()
    {
    }

    public static final BooleanProp$ MODULE$ = this;

    static 
    {
        new BooleanProp$();
    }
}
