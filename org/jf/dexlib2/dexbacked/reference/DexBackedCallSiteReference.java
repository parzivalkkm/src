// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedCallSiteReference.java

package org.jf.dexlib2.dexbacked.reference;

import com.google.common.collect.Lists;
import java.util.List;
import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.base.reference.BaseCallSiteReference;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.util.EncodedArrayItemIterator;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.*;
import org.jf.util.ExceptionWithContext;

public class DexBackedCallSiteReference extends BaseCallSiteReference
{

    public DexBackedCallSiteReference(DexBackedDexFile dexFile, int callSiteIndex)
    {
        callSiteOffset = -1;
        this.dexFile = dexFile;
        this.callSiteIndex = callSiteIndex;
        callSiteIdOffset = dexFile.getCallSiteSection().getOffset(callSiteIndex);
    }

    public String getName()
    {
        return String.format("call_site_%d", new Object[] {
            Integer.valueOf(callSiteIndex)
        });
    }

    public MethodHandleReference getMethodHandle()
    {
        EncodedArrayItemIterator iter = getCallSiteIterator();
        if(iter.getItemCount() < 3)
            throw new ExceptionWithContext("Invalid call site item: must contain at least 3 entries.", new Object[0]);
        EncodedValue encodedValue = getCallSiteIterator().getNextOrNull();
        if(!$assertionsDisabled && encodedValue == null)
            throw new AssertionError();
        if(encodedValue.getValueType() != 22)
            throw new ExceptionWithContext("Invalid encoded value type (%d) for the first item in call site %d", new Object[] {
                Integer.valueOf(encodedValue.getValueType()), Integer.valueOf(callSiteIndex)
            });
        else
            return ((MethodHandleEncodedValue)encodedValue).getValue();
    }

    public String getMethodName()
    {
        EncodedArrayItemIterator iter = getCallSiteIterator();
        if(iter.getItemCount() < 3)
            throw new ExceptionWithContext("Invalid call site item: must contain at least 3 entries.", new Object[0]);
        iter.skipNext();
        EncodedValue encodedValue = iter.getNextOrNull();
        if(!$assertionsDisabled && encodedValue == null)
            throw new AssertionError();
        if(encodedValue.getValueType() != 23)
            throw new ExceptionWithContext("Invalid encoded value type (%d) for the second item in call site %d", new Object[] {
                Integer.valueOf(encodedValue.getValueType()), Integer.valueOf(callSiteIndex)
            });
        else
            return ((StringEncodedValue)encodedValue).getValue();
    }

    public MethodProtoReference getMethodProto()
    {
        EncodedArrayItemIterator iter = getCallSiteIterator();
        if(iter.getItemCount() < 3)
            throw new ExceptionWithContext("Invalid call site item: must contain at least 3 entries.", new Object[0]);
        iter.skipNext();
        iter.skipNext();
        EncodedValue encodedValue = iter.getNextOrNull();
        if(!$assertionsDisabled && encodedValue == null)
            throw new AssertionError();
        if(encodedValue.getValueType() != 21)
            throw new ExceptionWithContext("Invalid encoded value type (%d) for the second item in call site %d", new Object[] {
                Integer.valueOf(encodedValue.getValueType()), Integer.valueOf(callSiteIndex)
            });
        else
            return ((MethodTypeEncodedValue)encodedValue).getValue();
    }

    public List getExtraArguments()
    {
        List values = Lists.newArrayList();
        EncodedArrayItemIterator iter = getCallSiteIterator();
        if(iter.getItemCount() < 3)
            throw new ExceptionWithContext("Invalid call site item: must contain at least 3 entries.", new Object[0]);
        if(iter.getItemCount() == 3)
            return values;
        iter.skipNext();
        iter.skipNext();
        iter.skipNext();
        for(EncodedValue item = iter.getNextOrNull(); item != null; item = iter.getNextOrNull())
            values.add(item);

        return values;
    }

    private EncodedArrayItemIterator getCallSiteIterator()
    {
        return EncodedArrayItemIterator.newOrEmpty(dexFile, getCallSiteOffset());
    }

    private int getCallSiteOffset()
    {
        if(callSiteOffset < 0)
            callSiteOffset = dexFile.getBuffer().readSmallUint(callSiteIdOffset);
        return callSiteOffset;
    }

    public void validateReference()
        throws org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException
    {
        if(callSiteIndex < 0 || callSiteIndex >= dexFile.getCallSiteSection().size())
            throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException((new StringBuilder()).append("callsite@").append(callSiteIndex).toString());
        else
            return;
    }

    public final DexBackedDexFile dexFile;
    public final int callSiteIndex;
    public final int callSiteIdOffset;
    private int callSiteOffset;
    static final boolean $assertionsDisabled = !org/jf/dexlib2/dexbacked/reference/DexBackedCallSiteReference.desiredAssertionStatus();

}
