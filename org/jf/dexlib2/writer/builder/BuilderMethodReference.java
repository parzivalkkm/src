// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderMethodReference.java

package org.jf.dexlib2.writer.builder;

import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderReference, BuilderTypeReference, BuilderStringReference, BuilderMethodProtoReference, 
//            BuilderTypeList

public class BuilderMethodReference extends BaseMethodReference
    implements BuilderReference
{

    BuilderMethodReference(BuilderTypeReference definingClass, BuilderStringReference name, BuilderMethodProtoReference proto)
    {
        index = -1;
        this.definingClass = definingClass;
        this.name = name;
        this.proto = proto;
    }

    public String getDefiningClass()
    {
        return definingClass.getType();
    }

    public String getName()
    {
        return name.getString();
    }

    public BuilderTypeList getParameterTypes()
    {
        return proto.parameterTypes;
    }

    public String getReturnType()
    {
        return proto.returnType.getType();
    }

    public int getIndex()
    {
        return index;
    }

    public void setIndex(int index)
    {
        this.index = index;
    }

    public volatile List getParameterTypes()
    {
        return getParameterTypes();
    }

    final BuilderTypeReference definingClass;
    final BuilderStringReference name;
    final BuilderMethodProtoReference proto;
    int index;
}
