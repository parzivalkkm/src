// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedStringEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import org.jf.dexlib2.base.value.BaseStringEncodedValue;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;

public class DexBackedStringEncodedValue extends BaseStringEncodedValue
{

    public DexBackedStringEncodedValue(DexBackedDexFile dexFile, DexReader reader, int valueArg)
    {
        this.dexFile = dexFile;
        stringIndex = reader.readSizedSmallUint(valueArg + 1);
    }

    public String getValue()
    {
        return (String)dexFile.getStringSection().get(stringIndex);
    }

    public final DexBackedDexFile dexFile;
    private final int stringIndex;
}
