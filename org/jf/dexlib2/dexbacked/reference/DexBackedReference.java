// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedReference.java

package org.jf.dexlib2.dexbacked.reference;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.dexbacked.reference:
//            DexBackedStringReference, DexBackedTypeReference, DexBackedMethodReference, DexBackedFieldReference, 
//            DexBackedMethodProtoReference, DexBackedMethodHandleReference, DexBackedCallSiteReference

public abstract class DexBackedReference
{

    public DexBackedReference()
    {
    }

    public static Reference makeReference(DexBackedDexFile dexFile, int referenceType, int referenceIndex)
    {
        switch(referenceType)
        {
        case 0: // '\0'
            return new DexBackedStringReference(dexFile, referenceIndex);

        case 1: // '\001'
            return new DexBackedTypeReference(dexFile, referenceIndex);

        case 3: // '\003'
            return new DexBackedMethodReference(dexFile, referenceIndex);

        case 2: // '\002'
            return new DexBackedFieldReference(dexFile, referenceIndex);

        case 4: // '\004'
            return new DexBackedMethodProtoReference(dexFile, referenceIndex);

        case 6: // '\006'
            return new DexBackedMethodHandleReference(dexFile, referenceIndex);

        case 5: // '\005'
            return new DexBackedCallSiteReference(dexFile, referenceIndex);
        }
        throw new ExceptionWithContext("Invalid reference type: %d", new Object[] {
            Integer.valueOf(referenceType)
        });
    }
}
