// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedMethodHandleEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import org.jf.dexlib2.base.value.BaseMethodHandleEncodedValue;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;
import org.jf.dexlib2.dexbacked.reference.DexBackedMethodHandleReference;
import org.jf.dexlib2.iface.reference.MethodHandleReference;

public class DexBackedMethodHandleEncodedValue extends BaseMethodHandleEncodedValue
{

    public DexBackedMethodHandleEncodedValue(DexBackedDexFile dexFile, DexReader reader, int valueArg)
    {
        this.dexFile = dexFile;
        methodHandleIndex = reader.readSizedSmallUint(valueArg + 1);
    }

    public MethodHandleReference getValue()
    {
        return new DexBackedMethodHandleReference(dexFile, methodHandleIndex);
    }

    public final DexBackedDexFile dexFile;
    private final int methodHandleIndex;
}
