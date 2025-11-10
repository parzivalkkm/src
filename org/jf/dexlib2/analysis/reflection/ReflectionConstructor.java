// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionConstructor.java

package org.jf.dexlib2.analysis.reflection;

import com.google.common.collect.ImmutableSet;
import java.lang.reflect.Constructor;
import java.util.*;
import org.jf.dexlib2.analysis.reflection.util.ReflectionUtils;
import org.jf.dexlib2.base.BaseMethodParameter;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.*;

public class ReflectionConstructor extends BaseMethodReference
    implements Method
{

    public ReflectionConstructor(Constructor constructor)
    {
        this.constructor = constructor;
    }

    public List getParameters()
    {
        final Constructor method = constructor;
        return new AbstractList() {

            public MethodParameter get(final int index)
            {
                return new BaseMethodParameter() {

                    public Set getAnnotations()
                    {
                        return ImmutableSet.of();
                    }

                    public String getName()
                    {
                        return null;
                    }

                    public String getType()
                    {
                        return ReflectionUtils.javaToDexName(parameters[index].getName());
                    }

                    final int val$index;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        index = i;
                        super();
                    }
                }
;
            }

            public int size()
            {
                return parameters.length;
            }

            public volatile Object get(int i)
            {
                return get(i);
            }

            private final Class parameters[];
            final Constructor val$method;
            final ReflectionConstructor this$0;


            
            {
                this.this$0 = ReflectionConstructor.this;
                method = constructor1;
                super();
                parameters = method.getParameterTypes();
            }
        }
;
    }

    public int getAccessFlags()
    {
        return constructor.getModifiers();
    }

    public Set getAnnotations()
    {
        return ImmutableSet.of();
    }

    public MethodImplementation getImplementation()
    {
        return null;
    }

    public String getDefiningClass()
    {
        return ReflectionUtils.javaToDexName(constructor.getDeclaringClass().getName());
    }

    public String getName()
    {
        return constructor.getName();
    }

    public List getParameterTypes()
    {
        return new AbstractList() {

            public String get(int index)
            {
                return ((MethodParameter)parameters.get(index)).getType();
            }

            public int size()
            {
                return parameters.size();
            }

            public volatile Object get(int i)
            {
                return get(i);
            }

            private final List parameters;
            final ReflectionConstructor this$0;

            
            {
                this.this$0 = ReflectionConstructor.this;
                super();
                parameters = getParameters();
            }
        }
;
    }

    public String getReturnType()
    {
        return "V";
    }

    public Set getHiddenApiRestrictions()
    {
        return ImmutableSet.of();
    }

    private final Constructor constructor;
}
