// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterIterator.java

package org.jf.dexlib2.dexbacked.util;

import com.google.common.collect.ImmutableSet;
import java.util.*;
import org.jf.dexlib2.base.BaseMethodParameter;
import org.jf.dexlib2.iface.MethodParameter;

public class ParameterIterator
    implements Iterator
{

    public ParameterIterator(List parameterTypes, List parameterAnnotations, Iterator parameterNames)
    {
        this.parameterTypes = parameterTypes.iterator();
        this.parameterAnnotations = parameterAnnotations.iterator();
        this.parameterNames = parameterNames;
    }

    public boolean hasNext()
    {
        return parameterTypes.hasNext();
    }

    public MethodParameter next()
    {
        final String type = ((CharSequence)parameterTypes.next()).toString();
        final Set annotations;
        if(parameterAnnotations.hasNext())
            annotations = (Set)parameterAnnotations.next();
        else
            annotations = ImmutableSet.of();
        final String name;
        if(parameterNames.hasNext())
            name = (String)parameterNames.next();
        else
            name = null;
        return new BaseMethodParameter() {

            public Set getAnnotations()
            {
                return annotations;
            }

            public String getName()
            {
                return name;
            }

            public String getType()
            {
                return type;
            }

            final Set val$annotations;
            final String val$name;
            final String val$type;
            final ParameterIterator this$0;

            
            {
                this.this$0 = ParameterIterator.this;
                annotations = set;
                name = s;
                type = s1;
                super();
            }
        }
;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public volatile Object next()
    {
        return next();
    }

    private final Iterator parameterTypes;
    private final Iterator parameterAnnotations;
    private final Iterator parameterNames;
}
