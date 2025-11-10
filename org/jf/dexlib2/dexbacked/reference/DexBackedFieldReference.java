// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedFieldReference.java

package org.jf.dexlib2.dexbacked.reference;

import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.FieldIdItem;
import org.jf.dexlib2.iface.reference.Reference;

public class DexBackedFieldReference extends BaseFieldReference
{

    public DexBackedFieldReference(DexBackedDexFile dexFile, int fieldIndex)
    {
        this.dexFile = dexFile;
        this.fieldIndex = fieldIndex;
    }

    public String getDefiningClass()
    {
        return (String)dexFile.getTypeSection().get(dexFile.getBuffer().readUshort(dexFile.getFieldSection().getOffset(fieldIndex) + 0));
    }

    public String getName()
    {
        return (String)dexFile.getStringSection().get(dexFile.getBuffer().readSmallUint(dexFile.getFieldSection().getOffset(fieldIndex) + 4));
    }

    public String getType()
    {
        return (String)dexFile.getTypeSection().get(dexFile.getBuffer().readUshort(dexFile.getFieldSection().getOffset(fieldIndex) + 2));
    }

    public int getSize()
    {
        return 8;
    }

    public void validateReference()
        throws org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException
    {
        if(fieldIndex < 0 || fieldIndex >= dexFile.getFieldSection().size())
            throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException((new StringBuilder()).append("field@").append(fieldIndex).toString());
        else
            return;
    }

    public final DexBackedDexFile dexFile;
    private final int fieldIndex;
}
