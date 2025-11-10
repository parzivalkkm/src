// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableCallSiteReference.java

package org.jf.dexlib2.immutable.reference;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseCallSiteReference;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.immutable.value.ImmutableEncodedValueFactory;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable.reference:
//            ImmutableReference, ImmutableMethodHandleReference, ImmutableMethodProtoReference

public class ImmutableCallSiteReference extends BaseCallSiteReference
    implements ImmutableReference
{

    public ImmutableCallSiteReference(String name, MethodHandleReference methodHandle, String methodName, MethodProtoReference methodProto, Iterable extraArguments)
    {
        this.name = name;
        this.methodHandle = ImmutableMethodHandleReference.of(methodHandle);
        this.methodName = methodName;
        this.methodProto = ImmutableMethodProtoReference.of(methodProto);
        this.extraArguments = ImmutableEncodedValueFactory.immutableListOf(extraArguments);
    }

    public ImmutableCallSiteReference(String name, ImmutableMethodHandleReference methodHandle, String methodName, ImmutableMethodProtoReference methodProto, ImmutableList extraArguments)
    {
        this.name = name;
        this.methodHandle = methodHandle;
        this.methodName = methodName;
        this.methodProto = methodProto;
        this.extraArguments = ImmutableUtils.nullToEmptyList(extraArguments);
    }

    public static ImmutableCallSiteReference of(CallSiteReference callSiteReference)
    {
        if(callSiteReference instanceof ImmutableCallSiteReference)
            return (ImmutableCallSiteReference)callSiteReference;
        else
            return new ImmutableCallSiteReference(callSiteReference.getName(), ImmutableMethodHandleReference.of(callSiteReference.getMethodHandle()), callSiteReference.getMethodName(), ImmutableMethodProtoReference.of(callSiteReference.getMethodProto()), ImmutableEncodedValueFactory.immutableListOf(callSiteReference.getExtraArguments()));
    }

    public String getName()
    {
        return name;
    }

    public MethodHandleReference getMethodHandle()
    {
        return methodHandle;
    }

    public String getMethodName()
    {
        return methodName;
    }

    public MethodProtoReference getMethodProto()
    {
        return methodProto;
    }

    public List getExtraArguments()
    {
        return extraArguments;
    }

    protected final String name;
    protected final ImmutableMethodHandleReference methodHandle;
    protected final String methodName;
    protected final ImmutableMethodProtoReference methodProto;
    protected final ImmutableList extraArguments;
}
