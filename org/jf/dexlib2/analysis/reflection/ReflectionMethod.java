// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionMethod.java

package org.jf.dexlib2.analysis.reflection;

import com.google.common.collect.ImmutableSet;
import java.util.AbstractList;
import java.util.List;
import java.util.Set;
import org.jf.dexlib2.analysis.reflection.util.ReflectionUtils;
import org.jf.dexlib2.base.BaseMethodParameter;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.dexlib2.iface.MethodParameter;

public class ReflectionMethod extends BaseMethodReference
    implements Method
{

    public ReflectionMethod(java.lang.reflect.Method method)
    {
        this.method = method;
    }

    public List getParameters()
    {
        final java.lang.reflect.Method method = this.method;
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
            final java.lang.reflect.Method val$method;
            final ReflectionMethod this$0;


            
            {
                this.this$0 = ReflectionMethod.this;
                method = method1;
                super();
                parameters = method.getParameterTypes();
            }
        }
;
    }

    public int getAccessFlags()
    {
        return method.getModifiers();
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
        return ReflectionUtils.javaToDexName(method.getDeclaringClass().getName());
    }

    public String getName()
    {
        return method.getName();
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
            final ReflectionMethod this$0;

            
            {
                this.this$0 = ReflectionMethod.this;
                super();
                parameters = getParameters();
            }
        }
;
    }

    public String getReturnType()
    {
        return ReflectionUtils.javaToDexName(method.getReturnType().getName());
    }

    public Set getHiddenApiRestrictions()
    {
        return ImmutableSet.of();
    }

    private final java.lang.reflect.Method method;
}
