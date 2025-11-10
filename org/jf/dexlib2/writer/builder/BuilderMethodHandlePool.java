// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderMethodHandlePool.java

package org.jf.dexlib2.writer.builder;

import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.writer.MethodHandleSection;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BaseBuilderPool, BuilderMethodHandleReference, BuilderFieldReference, BuilderMethodReference, 
//            BuilderReference, DexBuilder, BuilderMapEntryCollection

public class BuilderMethodHandlePool extends BaseBuilderPool
    implements MethodHandleSection
{

    public BuilderMethodHandlePool(DexBuilder dexBuilder)
    {
        super(dexBuilder);
    }

    public BuilderMethodHandleReference internMethodHandle(MethodHandleReference methodHandleReference)
    {
        BuilderMethodHandleReference internedMethodHandle = (BuilderMethodHandleReference)internedItems.get(methodHandleReference);
        if(internedMethodHandle != null)
            return internedMethodHandle;
        BuilderReference memberReference;
        switch(methodHandleReference.getMethodHandleType())
        {
        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
            memberReference = dexBuilder.internFieldReference((FieldReference)methodHandleReference.getMemberReference());
            break;

        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            memberReference = dexBuilder.internMethodReference((MethodReference)methodHandleReference.getMemberReference());
            break;

        default:
            throw new ExceptionWithContext("Invalid method handle type: %d", new Object[] {
                Integer.valueOf(methodHandleReference.getMethodHandleType())
            });
        }
        internedMethodHandle = new BuilderMethodHandleReference(methodHandleReference.getMethodHandleType(), memberReference);
        BuilderMethodHandleReference prev = (BuilderMethodHandleReference)internedItems.putIfAbsent(internedMethodHandle, internedMethodHandle);
        return prev != null ? prev : internedMethodHandle;
    }

    public BuilderFieldReference getFieldReference(BuilderMethodHandleReference methodHandleReference)
    {
        return (BuilderFieldReference)methodHandleReference.getMemberReference();
    }

    public BuilderMethodReference getMethodReference(BuilderMethodHandleReference methodHandleReference)
    {
        return (BuilderMethodReference)methodHandleReference.getMemberReference();
    }

    public int getItemIndex(BuilderMethodHandleReference builderMethodHandleReference)
    {
        return builderMethodHandleReference.index;
    }

    public Collection getItems()
    {
        return new BuilderMapEntryCollection(internedItems.values()) {

            protected int getValue(BuilderMethodHandleReference builderMethodHandleReference)
            {
                return builderMethodHandleReference.index;
            }

            protected int setValue(BuilderMethodHandleReference builderMethodHandleReference, int value)
            {
                int prev = builderMethodHandleReference.index;
                builderMethodHandleReference.index = value;
                return prev;
            }

            protected volatile int setValue(Object obj, int i)
            {
                return setValue((BuilderMethodHandleReference)obj, i);
            }

            protected volatile int getValue(Object obj)
            {
                return getValue((BuilderMethodHandleReference)obj);
            }

            final BuilderMethodHandlePool this$0;

            
            {
                this.this$0 = BuilderMethodHandlePool.this;
                super(keys);
            }
        }
;
    }

    public int getItemCount()
    {
        return internedItems.size();
    }

    public volatile MethodReference getMethodReference(MethodHandleReference methodhandlereference)
    {
        return getMethodReference((BuilderMethodHandleReference)methodhandlereference);
    }

    public volatile FieldReference getFieldReference(MethodHandleReference methodhandlereference)
    {
        return getFieldReference((BuilderMethodHandleReference)methodhandlereference);
    }

    public volatile int getItemIndex(Object obj)
    {
        return getItemIndex((BuilderMethodHandleReference)obj);
    }

    private final ConcurrentMap internedItems = Maps.newConcurrentMap();
}
