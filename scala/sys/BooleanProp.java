// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanProp.scala

package scala.sys;

import scala.*;
import scala.runtime.*;

// Referenced classes of package scala.sys:
//            Prop, PropImpl, BooleanProp$

public interface BooleanProp
    extends Prop
{
    public static class ConstantImpl
        implements BooleanProp
    {

        public String key()
        {
            return key;
        }

        public boolean value()
        {
            return value;
        }

        public boolean isSet()
        {
            return isSet;
        }

        public String set(String newValue)
        {
            return String.valueOf(BoxesRunTime.boxToBoolean(value()));
        }

        public boolean setValue(Object newValue)
        {
            return value();
        }

        public String get()
        {
            return String.valueOf(BoxesRunTime.boxToBoolean(value()));
        }

        public void clear()
        {
        }

        public void enable()
        {
        }

        public void disable()
        {
        }

        public void toggle()
        {
        }

        public Option option()
        {
            return ((Option) (isSet() ? new Some(BoxesRunTime.boxToBoolean(value())) : None$.MODULE$));
        }

        public boolean zero()
        {
            return false;
        }

        public volatile Object zero()
        {
            return BoxesRunTime.boxToBoolean(zero());
        }

        public volatile Object setValue(Object value)
        {
            return BoxesRunTime.boxToBoolean(setValue(value));
        }

        public volatile Object value()
        {
            return BoxesRunTime.boxToBoolean(value());
        }

        private final String key;
        private final boolean value;
        private final boolean isSet;
        private final BoxedUnit clear;
        private final BoxedUnit enable;
        private final BoxedUnit disable;
        private final BoxedUnit toggle;

        public ConstantImpl(String key, boolean value)
        {
            this.key = key;
            this.value = value;
            super();
            isSet = value;
            clear = BoxedUnit.UNIT;
            enable = BoxedUnit.UNIT;
            disable = BoxedUnit.UNIT;
            toggle = BoxedUnit.UNIT;
        }
    }

    public static class BooleanPropImpl extends PropImpl
        implements BooleanProp
    {

        public boolean setValue(Object newValue)
        {
            boolean flag1;
label0:
            {
                if(newValue instanceof Boolean)
                {
                    boolean flag = BoxesRunTime.unboxToBoolean(newValue);
                    if(!flag)
                    {
                        boolean old = BoxesRunTime.unboxToBoolean(value());
                        clear();
                        flag1 = old;
                        break label0;
                    }
                }
                flag1 = BoxesRunTime.unboxToBoolean(super.setValue(newValue));
            }
            return flag1;
        }

        public void enable()
        {
            setValue(BoxesRunTime.boxToBoolean(true));
        }

        public void disable()
        {
            clear();
        }

        public void toggle()
        {
            if(BoxesRunTime.unboxToBoolean(value()))
                disable();
            else
                enable();
        }

        public volatile boolean value()
        {
            return BoxesRunTime.unboxToBoolean(value());
        }

        public volatile Object setValue(Object newValue)
        {
            return BoxesRunTime.boxToBoolean(setValue(newValue));
        }

        public BooleanPropImpl(String key, Function1 valueFn)
        {
            super(key, valueFn);
        }
    }


    public abstract boolean value();

    public abstract void enable();

    public abstract void disable();

    public abstract void toggle();

    // Unreferenced inner class scala/sys/BooleanProp$$anonfun$keyExists$1

/* anonymous class */
    public static class .anonfun.keyExists._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/sys/BooleanProp$$anonfun$valueIsTrue$1

/* anonymous class */
    public static class .anonfun.valueIsTrue._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}
