// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedMethodHandleReference.java

package org.jf.dexlib2.dexbacked.reference;

import org.jf.dexlib2.base.reference.BaseMethodHandleReference;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.MethodHandleItem;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.dexbacked.reference:
//            DexBackedFieldReference, DexBackedMethodReference

public class DexBackedMethodHandleReference extends BaseMethodHandleReference
{

    public DexBackedMethodHandleReference(DexBackedDexFile dexFile, int methodHandleIndex)
    {
        this.dexFile = dexFile;
        this.methodHandleIndex = methodHandleIndex;
        methodHandleOffset = dexFile.getMethodHandleSection().getOffset(methodHandleIndex);
    }

    public int getMethodHandleType()
    {
        return dexFile.getBuffer().readUshort(methodHandleOffset + 0);
    }

    public Reference getMemberReference()
    {
        int memberIndex = dexFile.getBuffer().readUshort(methodHandleOffset + 4);
        switch(getMethodHandleType())
        {
        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
            return new DexBackedFieldReference(dexFile, memberIndex);

        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            return new DexBackedMethodReference(dexFile, memberIndex);
        }
        throw new ExceptionWithContext("Invalid method handle type: %d", new Object[] {
            Integer.valueOf(getMethodHandleType())
        });
    }

    public void validateReference()
        throws org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException
    {
        if(methodHandleIndex < 0 || methodHandleIndex >= dexFile.getMethodHandleSection().size())
            throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException((new StringBuilder()).append("methodhandle@").append(methodHandleIndex).toString());
        try
        {
            getMemberReference();
        }
        catch(ExceptionWithContext ex)
        {
            throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException((new StringBuilder()).append("methodhandle@").append(methodHandleIndex).toString(), ex);
        }
    }

    public final DexBackedDexFile dexFile;
    public final int methodHandleIndex;
    public final int methodHandleOffset;
}
