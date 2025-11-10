// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodHandlePool.java

package org.jf.dexlib2.writer.pool;

import java.util.Map;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.writer.MethodHandleSection;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.pool:
//            BaseIndexPool, FieldPool, MethodPool, DexPool

public class MethodHandlePool extends BaseIndexPool
    implements MethodHandleSection
{

    public MethodHandlePool(DexPool dexPool)
    {
        super(dexPool);
    }

    public void intern(MethodHandleReference methodHandleReference)
    {
        Integer prev = (Integer)internedItems.put(methodHandleReference, Integer.valueOf(0));
        if(prev == null)
            switch(methodHandleReference.getMethodHandleType())
            {
            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                ((FieldPool)dexPool.fieldSection).intern((FieldReference)methodHandleReference.getMemberReference());
                break;

            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
                ((MethodPool)dexPool.methodSection).intern((MethodReference)methodHandleReference.getMemberReference());
                break;

            default:
                throw new ExceptionWithContext("Invalid method handle type: %d", new Object[] {
                    Integer.valueOf(methodHandleReference.getMethodHandleType())
                });
            }
    }

    public FieldReference getFieldReference(MethodHandleReference methodHandleReference)
    {
        return (FieldReference)methodHandleReference.getMemberReference();
    }

    public MethodReference getMethodReference(MethodHandleReference methodHandleReference)
    {
        return (MethodReference)methodHandleReference.getMemberReference();
    }
}
