// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedMethodProtoReference.java

package org.jf.dexlib2.dexbacked.reference;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.reference.BaseMethodProtoReference;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.ProtoIdItem;
import org.jf.dexlib2.dexbacked.raw.TypeListItem;
import org.jf.dexlib2.dexbacked.util.FixedSizeList;
import org.jf.dexlib2.iface.reference.Reference;

public class DexBackedMethodProtoReference extends BaseMethodProtoReference
{

    public DexBackedMethodProtoReference(DexBackedDexFile dexFile, int protoIndex)
    {
        this.dexFile = dexFile;
        this.protoIndex = protoIndex;
    }

    public List getParameterTypes()
    {
        int parametersOffset = dexFile.getBuffer().readSmallUint(dexFile.getProtoSection().getOffset(protoIndex) + 8);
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
                final DexBackedMethodProtoReference this$0;

            
            {
                this.this$0 = DexBackedMethodProtoReference.this;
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
        return (String)dexFile.getTypeSection().get(dexFile.getBuffer().readSmallUint(dexFile.getProtoSection().getOffset(protoIndex) + 4));
    }

    public int getSize()
    {
        int size = 12;
        List parameters = getParameterTypes();
        if(!parameters.isEmpty())
            size += 4 + parameters.size() * 2;
        return size;
    }

    public void validateReference()
        throws org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException
    {
        if(protoIndex < 0 || protoIndex >= dexFile.getProtoSection().size())
            throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException((new StringBuilder()).append("proto@").append(protoIndex).toString());
        else
            return;
    }

    public final DexBackedDexFile dexFile;
    private final int protoIndex;
}
