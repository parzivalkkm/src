// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodHandleReference.java

package org.jf.dexlib2.immutable.reference;

import org.jf.dexlib2.base.reference.BaseMethodHandleReference;
import org.jf.dexlib2.iface.reference.*;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.immutable.reference:
//            ImmutableReference, ImmutableReferenceFactory, ImmutableFieldReference, ImmutableMethodReference

public class ImmutableMethodHandleReference extends BaseMethodHandleReference
    implements ImmutableReference
{

    public ImmutableMethodHandleReference(int methodHandleType, ImmutableReference memberReference)
    {
        this.methodHandleType = methodHandleType;
        this.memberReference = memberReference;
    }

    public ImmutableMethodHandleReference(int methodHandleType, Reference memberReference)
    {
        this.methodHandleType = methodHandleType;
        this.memberReference = ImmutableReferenceFactory.of(memberReference);
    }

    public static ImmutableMethodHandleReference of(MethodHandleReference methodHandleReference)
    {
        if(methodHandleReference instanceof ImmutableMethodHandleReference)
            return (ImmutableMethodHandleReference)methodHandleReference;
        int methodHandleType = methodHandleReference.getMethodHandleType();
        ImmutableReference memberReference;
        switch(methodHandleType)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
            memberReference = ImmutableFieldReference.of((FieldReference)methodHandleReference.getMemberReference());
            break;

        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            memberReference = ImmutableMethodReference.of((MethodReference)methodHandleReference.getMemberReference());
            break;

        default:
            throw new ExceptionWithContext("Invalid method handle type: %d", new Object[] {
                Integer.valueOf(methodHandleType)
            });
        }
        return new ImmutableMethodHandleReference(methodHandleType, memberReference);
    }

    public int getMethodHandleType()
    {
        return methodHandleType;
    }

    public Reference getMemberReference()
    {
        return memberReference;
    }

    protected final int methodHandleType;
    protected final ImmutableReference memberReference;
}
