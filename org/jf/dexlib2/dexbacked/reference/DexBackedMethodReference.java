// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedMethodReference.java

package org.jf.dexlib2.dexbacked.reference;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.*;
import org.jf.dexlib2.dexbacked.util.FixedSizeList;
import org.jf.dexlib2.iface.reference.Reference;

public class DexBackedMethodReference extends BaseMethodReference
{

    public DexBackedMethodReference(DexBackedDexFile dexFile, int methodIndex)
    {
        this.dexFile = dexFile;
        this.methodIndex = methodIndex;
    }

    public String getDefiningClass()
    {
        return (String)dexFile.getTypeSection().get(dexFile.getBuffer().readUshort(dexFile.getMethodSection().getOffset(methodIndex) + 0));
    }

    public String getName()
    {
        return (String)dexFile.getStringSection().get(dexFile.getBuffer().readSmallUint(dexFile.getMethodSection().getOffset(methodIndex) + 4));
    }

    public List getParameterTypes()
    {
        int protoIdItemOffset = getProtoIdItemOffset();
        int parametersOffset = dexFile.getBuffer().readSmallUint(protoIdItemOffset + 8);
        if(parametersOffset > 0)
        {
            final int parameterCount = dexFile.getDataBuffer().readSmallUint(parametersOffset + 0);
            final int paramListStart = parametersOffset + 4;
            return new FixedSizeList() {

                public String readItem(int index)
                {
                    return (String)dexFile.getTypeSection().get(dexFile.getDataBuffer().readUshort(paramListStart + 2 * index));
                }

                public int size()
                {
                    return parameterCount;
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final int val$paramListStart;
                final int val$parameterCount;
                final DexBackedMethodReference this$0;

            
            {
                this.this$0 = DexBackedMethodReference.this;
                paramListStart = i;
                parameterCount = j;
                super();
            }
            }
;
        } else
        {
            return ImmutableList.of();
        }
    }

    public String getReturnType()
    {
        int protoIdItemOffset = getProtoIdItemOffset();
        return (String)dexFile.getTypeSection().get(dexFile.getBuffer().readSmallUint(protoIdItemOffset + 4));
    }

    private int getProtoIdItemOffset()
    {
        if(protoIdItemOffset == 0)
            protoIdItemOffset = dexFile.getProtoSection().getOffset(dexFile.getBuffer().readUshort(dexFile.getMethodSection().getOffset(methodIndex) + 2));
        return protoIdItemOffset;
    }

    public int getSize()
    {
        return 8;
    }

    public void validateReference()
        throws org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException
    {
        if(methodIndex < 0 || methodIndex >= dexFile.getMethodSection().size())
            throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException((new StringBuilder()).append("method@").append(methodIndex).toString());
        else
            return;
    }

    public final DexBackedDexFile dexFile;
    private final int methodIndex;
    private int protoIdItemOffset;
}
