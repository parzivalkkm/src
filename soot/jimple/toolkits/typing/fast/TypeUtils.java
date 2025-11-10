// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeUtils.java

package soot.jimple.toolkits.typing.fast;

import soot.*;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            Integer127Type, Integer32767Type, Integer1Type

public class TypeUtils
{

    public TypeUtils()
    {
    }

    public static int getValueBitSize(Type type)
    {
        if(type instanceof BooleanType)
            return 1;
        if(type instanceof ByteType)
            return 8;
        if(type instanceof ShortType)
            return 16;
        if(type instanceof IntType)
            return 32;
        if(type instanceof LongType)
            return 64;
        if(type instanceof FloatType)
            return 32;
        if(type instanceof DoubleType)
            return 64;
        if(type instanceof Integer127Type)
            return 8;
        if(type instanceof Integer32767Type)
            return 16;
        if(type instanceof Integer1Type)
            return 1;
        if(type instanceof RefType)
            return 64;
        else
            throw new IllegalArgumentException((new StringBuilder()).append(type).append(" not supported.").toString());
    }
}
