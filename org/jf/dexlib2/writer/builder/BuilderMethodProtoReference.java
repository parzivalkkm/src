// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderMethodProtoReference.java

package org.jf.dexlib2.writer.builder;

import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderReference, BuilderTypeReference, BuilderStringReference, BuilderTypeList

public class BuilderMethodProtoReference extends BaseMethodProtoReference
    implements MethodProtoReference, BuilderReference
{

    public BuilderMethodProtoReference(BuilderStringReference shorty, BuilderTypeList parameterTypes, BuilderTypeReference returnType)
    {
        index = -1;
        this.shorty = shorty;
        this.parameterTypes = parameterTypes;
        this.returnType = returnType;
    }

    public List getParameterTypes()
    {
        return parameterTypes;
    }

    public String getReturnType()
    {
        return returnType.getType();
    }

    public int getIndex()
    {
        return index;
    }

    public void setIndex(int index)
    {
        this.index = index;
    }

    final BuilderStringReference shorty;
    final BuilderTypeList parameterTypes;
    final BuilderTypeReference returnType;
    int index;
}
