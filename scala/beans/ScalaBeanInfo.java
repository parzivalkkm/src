// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalaBeanInfo.scala

package scala.beans;

import java.beans.*;
import java.lang.reflect.Method;
import scala.*;
import scala.collection.generic.FilterMonadic;
import scala.collection.mutable.ArrayOps;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

public abstract class ScalaBeanInfo extends SimpleBeanInfo
{

    private PropertyDescriptor[] pd()
    {
        return pd;
    }

    private MethodDescriptor[] md()
    {
        return md;
    }

    public PropertyDescriptor[] getPropertyDescriptors()
    {
        return pd();
    }

    public MethodDescriptor[] getMethodDescriptors()
    {
        return md();
    }

    private void init()
    {
        for(int i = 0; i < props.length; i += 3)
            pd()[i / 3] = new PropertyDescriptor(props[i], clazz, props[i + 1], props[i + 2]);

    }

    public ScalaBeanInfo(Class clazz, String props[], String methods[])
    {
        this.clazz = clazz;
        this.props = props;
        scala$beans$ScalaBeanInfo$$methods = methods;
        super();
        pd = new PropertyDescriptor[props.length / 3];
        md = (MethodDescriptor[])Predef$.MODULE$.refArrayOps((Object[])clazz.getMethods()).withFilter(new Serializable() {

            public final boolean apply(Method m)
            {
                return Predef$.MODULE$.refArrayOps((Object[])$outer.scala$beans$ScalaBeanInfo$$methods).exists(new Serializable(m) {

                    public final boolean apply(String x$1)
                    {
                        x$1;
                        String s = m$1.getName();
                        if(x$1 != null) goto _L2; else goto _L1
_L1:
                        JVM INSTR pop ;
                        if(s == null) goto _L4; else goto _L3
_L2:
                        s;
                        equals();
                        JVM INSTR ifeq 32;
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
                    private final Method m$1;

                    public 
                    {
                        this.m$1 = m$1;
                        super();
                    }
                }
);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Method)v1));
            }

            public static final long serialVersionUID = 0L;
            private final ScalaBeanInfo $outer;

            public 
            {
                if(ScalaBeanInfo.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ScalaBeanInfo.this;
                    super();
                    return;
                }
            }
        }
).map(new Serializable() {

            public final MethodDescriptor apply(Method m)
            {
                return new MethodDescriptor(m);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Method)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(java/beans/MethodDescriptor)));
        init();
    }

    private final Class clazz;
    private final String props[];
    public final String scala$beans$ScalaBeanInfo$$methods[];
    private final PropertyDescriptor pd[];
    private final MethodDescriptor md[];
}
