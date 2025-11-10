// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodProtoReference.java

package org.jf.dexlib2.immutable.reference;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.immutable.util.CharSequenceConverter;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable.reference:
//            ImmutableReference

public class ImmutableMethodProtoReference extends BaseMethodProtoReference
    implements ImmutableReference
{

    public ImmutableMethodProtoReference(ImmutableList parameters, String returnType)
    {
        this.parameters = ImmutableUtils.nullToEmptyList(parameters);
        this.returnType = returnType;
    }

    public ImmutableMethodProtoReference(Iterable parameters, String returnType)
    {
        this.parameters = CharSequenceConverter.immutableStringList(parameters);
        this.returnType = returnType;
    }

    public static ImmutableMethodProtoReference of(MethodProtoReference methodProtoReference)
    {
        if(methodProtoReference instanceof ImmutableMethodProtoReference)
            return (ImmutableMethodProtoReference)methodProtoReference;
        else
            return new ImmutableMethodProtoReference(methodProtoReference.getParameterTypes(), methodProtoReference.getReturnType());
    }

    public List getParameterTypes()
    {
        return parameters;
    }

    public String getReturnType()
    {
        return returnType;
    }

    protected final ImmutableList parameters;
    protected final String returnType;
}
