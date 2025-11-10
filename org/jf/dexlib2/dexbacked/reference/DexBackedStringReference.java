// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedStringReference.java

package org.jf.dexlib2.dexbacked.reference;

import org.jf.dexlib2.base.reference.BaseStringReference;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.raw.StringIdItem;
import org.jf.dexlib2.iface.reference.Reference;

public class DexBackedStringReference extends BaseStringReference
{

    public DexBackedStringReference(DexBackedDexFile dexBuf, int stringIndex)
    {
        dexFile = dexBuf;
        this.stringIndex = stringIndex;
    }

    public String getString()
    {
        return (String)dexFile.getStringSection().get(stringIndex);
    }

    public int getSize()
    {
        int size = 4;
        int stringOffset = dexFile.getStringSection().getOffset(stringIndex);
        int stringDataOffset = dexFile.getBuffer().readSmallUint(stringOffset);
        DexReader reader = dexFile.getDataBuffer().readerAt(stringDataOffset);
        size += reader.peekSmallUleb128Size();
        int utf16Length = reader.readSmallUleb128();
        size += reader.peekStringLength(utf16Length);
        return size;
    }

    public void validateReference()
        throws org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException
    {
        if(stringIndex < 0 || stringIndex >= dexFile.getStringSection().size())
            throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException((new StringBuilder()).append("string@").append(stringIndex).toString());
        else
            return;
    }

    public final DexBackedDexFile dexFile;
    public final int stringIndex;
}
