// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedAnnotationElement.java

package org.jf.dexlib2.dexbacked;

import org.jf.dexlib2.base.BaseAnnotationElement;
import org.jf.dexlib2.dexbacked.value.DexBackedEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexReader, DexBackedDexFile

public class DexBackedAnnotationElement extends BaseAnnotationElement
{

    public DexBackedAnnotationElement(DexBackedDexFile dexFile, DexReader reader)
    {
        this.dexFile = dexFile;
        nameIndex = reader.readSmallUleb128();
        value = DexBackedEncodedValue.readFrom(dexFile, reader);
    }

    public String getName()
    {
        return (String)dexFile.getStringSection().get(nameIndex);
    }

    public EncodedValue getValue()
    {
        return value;
    }

    private final DexBackedDexFile dexFile;
    public final int nameIndex;
    public final EncodedValue value;
}
