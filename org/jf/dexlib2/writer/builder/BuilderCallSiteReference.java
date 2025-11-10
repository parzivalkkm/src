// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderCallSiteReference.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseCallSiteReference;
import org.jf.dexlib2.iface.reference.MethodHandleReference;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.iface.value.StringEncodedValue;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderReference, BuilderEncodedValues, BuilderMethodHandleReference, BuilderMethodProtoReference

public class BuilderCallSiteReference extends BaseCallSiteReference
    implements BuilderReference
{

    public BuilderCallSiteReference(String name, BuilderEncodedValues.BuilderArrayEncodedValue encodedCallSite)
    {
        index = -1;
        this.name = name;
        this.encodedCallSite = encodedCallSite;
    }

    public String getName()
    {
        return name;
    }

    public BuilderMethodHandleReference getMethodHandle()
    {
        return ((BuilderEncodedValues.BuilderMethodHandleEncodedValue)encodedCallSite.elements.get(0)).getValue();
    }

    public String getMethodName()
    {
        return ((StringEncodedValue)encodedCallSite.elements.get(1)).getValue();
    }

    public BuilderMethodProtoReference getMethodProto()
    {
        return ((BuilderEncodedValues.BuilderMethodTypeEncodedValue)encodedCallSite.elements.get(2)).getValue();
    }

    public List getExtraArguments()
    {
        if(encodedCallSite.elements.size() <= 3)
            return ImmutableList.of();
        else
            return encodedCallSite.elements.subList(3, encodedCallSite.elements.size());
    }

    public int getIndex()
    {
        return index;
    }

    public void setIndex(int index)
    {
        this.index = index;
    }

    public volatile MethodProtoReference getMethodProto()
    {
        return getMethodProto();
    }

    public volatile MethodHandleReference getMethodHandle()
    {
        return getMethodHandle();
    }

    final String name;
    final BuilderEncodedValues.BuilderArrayEncodedValue encodedCallSite;
    int index;
}
