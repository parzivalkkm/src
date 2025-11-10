// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedTypeEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import org.jf.dexlib2.base.value.BaseTypeEncodedValue;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;

public class DexBackedTypeEncodedValue extends BaseTypeEncodedValue
{

    public DexBackedTypeEncodedValue(DexBackedDexFile dexFile, DexReader reader, int valueArg)
    {
        this.dexFile = dexFile;
        typeIndex = reader.readSizedSmallUint(valueArg + 1);
    }

    public String getValue()
    {
        return (String)dexFile.getTypeSection().get(typeIndex);
    }

    public final DexBackedDexFile dexFile;
    private final int typeIndex;
}
