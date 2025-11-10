// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedMethodTypeEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import org.jf.dexlib2.base.value.BaseMethodTypeEncodedValue;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;
import org.jf.dexlib2.dexbacked.reference.DexBackedMethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodProtoReference;

public class DexBackedMethodTypeEncodedValue extends BaseMethodTypeEncodedValue
{

    public DexBackedMethodTypeEncodedValue(DexBackedDexFile dexFile, DexReader reader, int valueArg)
    {
        this.dexFile = dexFile;
        methodProtoIndex = reader.readSizedSmallUint(valueArg + 1);
    }

    public MethodProtoReference getValue()
    {
        return new DexBackedMethodProtoReference(dexFile, methodProtoIndex);
    }

    public final DexBackedDexFile dexFile;
    private final int methodProtoIndex;
}
