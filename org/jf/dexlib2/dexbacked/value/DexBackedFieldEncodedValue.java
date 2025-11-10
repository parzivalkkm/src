// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedFieldEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import org.jf.dexlib2.base.value.BaseFieldEncodedValue;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;
import org.jf.dexlib2.dexbacked.reference.DexBackedFieldReference;
import org.jf.dexlib2.iface.reference.FieldReference;

public class DexBackedFieldEncodedValue extends BaseFieldEncodedValue
{

    public DexBackedFieldEncodedValue(DexBackedDexFile dexFile, DexReader reader, int valueArg)
    {
        this.dexFile = dexFile;
        fieldIndex = reader.readSizedSmallUint(valueArg + 1);
    }

    public FieldReference getValue()
    {
        return new DexBackedFieldReference(dexFile, fieldIndex);
    }

    public final DexBackedDexFile dexFile;
    private final int fieldIndex;
}
