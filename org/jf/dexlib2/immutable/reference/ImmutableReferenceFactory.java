// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableReferenceFactory.java

package org.jf.dexlib2.immutable.reference;

import org.jf.dexlib2.iface.reference.*;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.immutable.reference:
//            ImmutableStringReference, ImmutableTypeReference, ImmutableFieldReference, ImmutableMethodReference, 
//            ImmutableMethodProtoReference, ImmutableCallSiteReference, ImmutableMethodHandleReference, ImmutableReference

public class ImmutableReferenceFactory
{

    public ImmutableReferenceFactory()
    {
    }

    public static ImmutableReference of(Reference reference)
    {
        if(reference instanceof StringReference)
            return ImmutableStringReference.of((StringReference)reference);
        if(reference instanceof TypeReference)
            return ImmutableTypeReference.of((TypeReference)reference);
        if(reference instanceof FieldReference)
            return ImmutableFieldReference.of((FieldReference)reference);
        if(reference instanceof MethodReference)
            return ImmutableMethodReference.of((MethodReference)reference);
        if(reference instanceof MethodProtoReference)
            return ImmutableMethodProtoReference.of((MethodProtoReference)reference);
        if(reference instanceof CallSiteReference)
            return ImmutableCallSiteReference.of((CallSiteReference)reference);
        if(reference instanceof MethodHandleReference)
            return ImmutableMethodHandleReference.of((MethodHandleReference)reference);
        else
            throw new ExceptionWithContext("Invalid reference type", new Object[0]);
    }

    public static ImmutableReference of(int referenceType, Reference reference)
    {
        switch(referenceType)
        {
        case 0: // '\0'
            return ImmutableStringReference.of((StringReference)reference);

        case 1: // '\001'
            return ImmutableTypeReference.of((TypeReference)reference);

        case 2: // '\002'
            return ImmutableFieldReference.of((FieldReference)reference);

        case 3: // '\003'
            return ImmutableMethodReference.of((MethodReference)reference);

        case 4: // '\004'
            return ImmutableMethodProtoReference.of((MethodProtoReference)reference);

        case 5: // '\005'
            return ImmutableCallSiteReference.of((CallSiteReference)reference);

        case 6: // '\006'
            return ImmutableMethodHandleReference.of((MethodHandleReference)reference);
        }
        throw new ExceptionWithContext("Invalid reference type: %d", new Object[] {
            Integer.valueOf(referenceType)
        });
    }
}
