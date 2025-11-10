// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodReference.java

package org.jf.dexlib2.immutable.reference;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.immutable.util.CharSequenceConverter;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable.reference:
//            ImmutableReference

public class ImmutableMethodReference extends BaseMethodReference
    implements ImmutableReference
{

    public ImmutableMethodReference(String definingClass, String name, Iterable parameters, String returnType)
    {
        this.definingClass = definingClass;
        this.name = name;
        this.parameters = CharSequenceConverter.immutableStringList(parameters);
        this.returnType = returnType;
    }

    public ImmutableMethodReference(String definingClass, String name, ImmutableList parameters, String returnType)
    {
        this.definingClass = definingClass;
        this.name = name;
        this.parameters = ImmutableUtils.nullToEmptyList(parameters);
        this.returnType = returnType;
    }

    public static ImmutableMethodReference of(MethodReference methodReference)
    {
        if(methodReference instanceof ImmutableMethodReference)
            return (ImmutableMethodReference)methodReference;
        else
            return new ImmutableMethodReference(methodReference.getDefiningClass(), methodReference.getName(), methodReference.getParameterTypes(), methodReference.getReturnType());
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

    public String getReturnType()
    {
        return returnType;
    }

    public volatile List getParameterTypes()
    {
        return getParameterTypes();
    }

    protected final String definingClass;
    protected final String name;
    protected final ImmutableList parameters;
    protected final String returnType;
}
