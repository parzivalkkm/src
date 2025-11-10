// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedTypeReference.java

package org.jf.dexlib2.dexbacked.reference;

import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.raw.TypeIdItem;
import org.jf.dexlib2.iface.reference.Reference;

public class DexBackedTypeReference extends BaseTypeReference
{

    public DexBackedTypeReference(DexBackedDexFile dexFile, int typeIndex)
    {
        this.dexFile = dexFile;
        this.typeIndex = typeIndex;
    }

    public String getType()
    {
        return (String)dexFile.getTypeSection().get(typeIndex);
    }

    public int getSize()
    {
        return 4;
    }

    public void validateReference()
        throws org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException
    {
        if(typeIndex < 0 || typeIndex >= dexFile.getTypeSection().size())
            throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException((new StringBuilder()).append("type@").append(typeIndex).toString());
        else
            return;
    }

    public final DexBackedDexFile dexFile;
    public final int typeIndex;
}
