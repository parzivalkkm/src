// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethod.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.*;
import java.util.List;
import java.util.Set;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.util.ImmutableConverter;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableMethodParameter, ImmutableAnnotation, ImmutableMethodImplementation

public class ImmutableMethod extends BaseMethodReference
    implements Method
{

    public ImmutableMethod(String definingClass, String name, Iterable parameters, String returnType, int accessFlags, Set annotations, Set hiddenApiRestrictions, 
            MethodImplementation methodImplementation)
    {
        this.definingClass = definingClass;
        this.name = name;
        this.parameters = ImmutableMethodParameter.immutableListOf(parameters);
        this.returnType = returnType;
        this.accessFlags = accessFlags;
        this.annotations = ImmutableAnnotation.immutableSetOf(annotations);
        this.hiddenApiRestrictions = hiddenApiRestrictions != null ? ImmutableSet.copyOf(hiddenApiRestrictions) : ImmutableSet.of();
        this.methodImplementation = ImmutableMethodImplementation.of(methodImplementation);
    }

    public ImmutableMethod(String definingClass, String name, ImmutableList parameters, String returnType, int accessFlags, ImmutableSet annotations, ImmutableSet hiddenApiRestrictions, 
            ImmutableMethodImplementation methodImplementation)
    {
        this.definingClass = definingClass;
        this.name = name;
        this.parameters = ImmutableUtils.nullToEmptyList(parameters);
        this.returnType = returnType;
        this.accessFlags = accessFlags;
        this.annotations = ImmutableUtils.nullToEmptySet(annotations);
        this.hiddenApiRestrictions = ImmutableUtils.nullToEmptySet(hiddenApiRestrictions);
        this.methodImplementation = methodImplementation;
    }

    public static ImmutableMethod of(Method method)
    {
        if(method instanceof ImmutableMethod)
            return (ImmutableMethod)method;
        else
            return new ImmutableMethod(method.getDefiningClass(), method.getName(), method.getParameters(), method.getReturnType(), method.getAccessFlags(), method.getAnnotations(), method.getHiddenApiRestrictions(), method.getImplementation());
    }

    public String getDefiningClass()
    {
        return definingClass;
    }

    public String getName()
    {
        return name;
    }

    public ImmutableList getParameterTypes()
    {
        return parameters;
    }

    public ImmutableList getParameters()
    {
        return parameters;
    }

    public String getReturnType()
    {
        return returnType;
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public ImmutableSet getAnnotations()
    {
        return annotations;
    }

    public Set getHiddenApiRestrictions()
    {
        return hiddenApiRestrictions;
    }

    public ImmutableMethodImplementation getImplementation()
    {
        return methodImplementation;
    }

    public static ImmutableSortedSet immutableSetOf(Iterable list)
    {
        return CONVERTER.toSortedSet(Ordering.natural(), list);
    }

    public volatile List getParameterTypes()
    {
        return getParameterTypes();
    }

    public volatile MethodImplementation getImplementation()
    {
        return getImplementation();
    }

    public volatile Set getAnnotations()
    {
        return getAnnotations();
    }

    public volatile List getParameters()
    {
        return getParameters();
    }

    protected final String definingClass;
    protected final String name;
    protected final ImmutableList parameters;
    protected final String returnType;
    protected final int accessFlags;
    protected final ImmutableSet annotations;
    protected final ImmutableSet hiddenApiRestrictions;
    protected final ImmutableMethodImplementation methodImplementation;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(Method item)
        {
            return item instanceof ImmutableMethod;
        }

        protected ImmutableMethod makeImmutable(Method item)
        {
            return ImmutableMethod.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((Method)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((Method)obj);
        }

    }
;

}
