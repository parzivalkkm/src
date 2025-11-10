// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodParameter.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import org.jf.dexlib2.base.BaseMethodParameter;
import org.jf.dexlib2.iface.MethodParameter;
import org.jf.util.ImmutableConverter;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableAnnotation

public class ImmutableMethodParameter extends BaseMethodParameter
{

    public ImmutableMethodParameter(String type, Set annotations, String name)
    {
        this.type = type;
        this.annotations = ImmutableAnnotation.immutableSetOf(annotations);
        this.name = name;
    }

    public ImmutableMethodParameter(String type, ImmutableSet annotations, String name)
    {
        this.type = type;
        this.annotations = ImmutableUtils.nullToEmptySet(annotations);
        this.name = name;
    }

    public static ImmutableMethodParameter of(MethodParameter methodParameter)
    {
        if(methodParameter instanceof ImmutableMethodParameter)
            return (ImmutableMethodParameter)methodParameter;
        else
            return new ImmutableMethodParameter(methodParameter.getType(), methodParameter.getAnnotations(), methodParameter.getName());
    }

    public String getType()
    {
        return type;
    }

    public Set getAnnotations()
    {
        return annotations;
    }

    public String getName()
    {
        return name;
    }

    public String getSignature()
    {
        return null;
    }

    public static ImmutableList immutableListOf(Iterable list)
    {
        return CONVERTER.toList(list);
    }

    protected final String type;
    protected final ImmutableSet annotations;
    protected final String name;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(MethodParameter item)
        {
            return item instanceof ImmutableMethodParameter;
        }

        protected ImmutableMethodParameter makeImmutable(MethodParameter item)
        {
            return ImmutableMethodParameter.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((MethodParameter)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((MethodParameter)obj);
        }

    }
;

}
