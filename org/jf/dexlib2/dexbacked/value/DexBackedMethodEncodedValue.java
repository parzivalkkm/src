// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedMethodEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import org.jf.dexlib2.base.value.BaseMethodEncodedValue;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;
import org.jf.dexlib2.dexbacked.reference.DexBackedMethodReference;
import org.jf.dexlib2.iface.reference.MethodReference;

public class DexBackedMethodEncodedValue extends BaseMethodEncodedValue
{

    public DexBackedMethodEncodedValue(DexBackedDexFile dexFile, DexReader reader, int valueArg)
    {
        this.dexFile = dexFile;
        methodIndex = reader.readSizedSmallUint(valueArg + 1);
    }

    public MethodReference getValue()
    {
        return new DexBackedMethodReference(dexFile, methodIndex);
    }

    public final DexBackedDexFile dexFile;
    private final int methodIndex;
}
