// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AugHierarchy.java

package soot.jimple.toolkits.typing.fast;

import java.util.Collection;
import java.util.Collections;
import soot.*;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            BottomType, WeakObjectType, Integer1Type, Integer32767Type, 
//            Integer127Type, IHierarchy, TypeResolver, BytecodeHierarchy, 
//            IntUtils

public class AugHierarchy
    implements IHierarchy
{

    public AugHierarchy()
    {
    }

    public static Collection lcas_(Type a, Type b, boolean useWeakObjectType)
    {
        if(TypeResolver.typesEqual(a, b))
            return Collections.singletonList(a);
        if(a instanceof BottomType)
            return Collections.singletonList(b);
        if(b instanceof BottomType)
            return Collections.singletonList(a);
        if(a instanceof WeakObjectType)
            return Collections.singletonList(b);
        if(b instanceof WeakObjectType)
            return Collections.singletonList(a);
        if((a instanceof IntegerType) && (b instanceof IntegerType))
        {
            if(a instanceof Integer1Type)
                return Collections.singletonList(b);
            if(b instanceof Integer1Type)
                return Collections.singletonList(a);
            if((a instanceof BooleanType) || (b instanceof BooleanType))
                return Collections.emptyList();
            if((a instanceof ByteType) && (b instanceof Integer32767Type) || (b instanceof ByteType) && (a instanceof Integer32767Type))
                return Collections.singletonList(ShortType.v());
            if((a instanceof CharType) && ((b instanceof ShortType) || (b instanceof ByteType)) || (b instanceof CharType) && ((a instanceof ShortType) || (a instanceof ByteType)))
                return Collections.singletonList(IntType.v());
            if(ancestor_(a, b))
                return Collections.singletonList(a);
            else
                return Collections.singletonList(b);
        }
        if((a instanceof IntegerType) || (b instanceof IntegerType))
            return Collections.emptyList();
        else
            return BytecodeHierarchy.lcas_(a, b, useWeakObjectType);
    }

    public static boolean ancestor_(Type ancestor, Type child)
    {
        if(TypeResolver.typesEqual(ancestor, child))
            return true;
        if((ancestor instanceof ArrayType) && (child instanceof ArrayType))
        {
            Type at = ((ArrayType)ancestor).getElementType();
            Type ct = ((ArrayType)child).getElementType();
            if(at instanceof Integer1Type)
                return ct instanceof BottomType;
            if(at instanceof BooleanType)
                return (ct instanceof BottomType) || (ct instanceof Integer1Type);
            if(at instanceof Integer127Type)
                return (ct instanceof BottomType) || (ct instanceof Integer1Type);
            if((at instanceof ByteType) || (at instanceof Integer32767Type))
                return (ct instanceof BottomType) || (ct instanceof Integer1Type) || (ct instanceof Integer127Type);
            if(at instanceof CharType)
                return (ct instanceof BottomType) || (ct instanceof Integer1Type) || (ct instanceof Integer127Type) || (ct instanceof Integer32767Type);
            if(ancestor instanceof ShortType)
                return (ct instanceof BottomType) || (ct instanceof Integer1Type) || (ct instanceof Integer127Type) || (ct instanceof Integer32767Type);
            if(at instanceof IntType)
                return (ct instanceof BottomType) || (ct instanceof Integer1Type) || (ct instanceof Integer127Type) || (ct instanceof Integer32767Type);
            if(ct instanceof IntegerType)
                return false;
            else
                return BytecodeHierarchy.ancestor_(ancestor, child);
        }
        if((ancestor instanceof IntegerType) && (child instanceof IntegerType))
            return IntUtils.getMaxValue((IntegerType)ancestor) >= IntUtils.getMaxValue((IntegerType)child);
        if(ancestor instanceof Integer1Type)
            return child instanceof BottomType;
        if(ancestor instanceof BooleanType)
            return (child instanceof BottomType) || (child instanceof Integer1Type);
        if(ancestor instanceof Integer127Type)
            return (child instanceof BottomType) || (child instanceof Integer1Type);
        if((ancestor instanceof ByteType) || (ancestor instanceof Integer32767Type))
            return (child instanceof BottomType) || (child instanceof Integer1Type) || (child instanceof Integer127Type);
        if(ancestor instanceof CharType)
            return (child instanceof BottomType) || (child instanceof Integer1Type) || (child instanceof Integer127Type) || (child instanceof Integer32767Type);
        if(ancestor instanceof ShortType)
            return (child instanceof BottomType) || (child instanceof Integer1Type) || (child instanceof Integer127Type) || (child instanceof Integer32767Type) || (child instanceof ByteType);
        if(ancestor instanceof IntType)
            return (child instanceof BottomType) || (child instanceof Integer1Type) || (child instanceof Integer127Type) || (child instanceof Integer32767Type) || (child instanceof ByteType) || (child instanceof CharType) || (child instanceof ShortType);
        if(child instanceof IntegerType)
            return false;
        else
            return BytecodeHierarchy.ancestor_(ancestor, child);
    }

    public Collection lcas(Type a, Type b, boolean useWeakObjectType)
    {
        return lcas_(a, b, useWeakObjectType);
    }

    public boolean ancestor(Type ancestor, Type child)
    {
        return ancestor_(ancestor, child);
    }
}
