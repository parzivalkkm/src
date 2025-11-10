// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntUtils.java

package soot.jimple.toolkits.typing.fast;

import soot.*;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            Integer1Type, Integer127Type, Integer32767Type

public class IntUtils
{

    public IntUtils()
    {
    }

    public static IntegerType getTypeByWidth(int maxValue)
    {
        switch(maxValue)
        {
        case 1: // '\001'
            return Integer1Type.v();

        case 127: // '\177'
            return Integer127Type.v();

        case 32767: 
            return Integer32767Type.v();

        case 2147483647: 
            return IntType.v();
        }
        throw new RuntimeException((new StringBuilder()).append("Unsupported width: ").append(maxValue).toString());
    }

    public static int getMaxValue(IntegerType t)
    {
        if((t instanceof Integer1Type) || (t instanceof BooleanType))
            return 1;
        if((t instanceof Integer127Type) || (t instanceof ByteType))
            return 127;
        if((t instanceof Integer32767Type) || (t instanceof ShortType) || (t instanceof CharType))
            return 32767;
        if(t instanceof IntType)
            return 0x7fffffff;
        else
            throw new RuntimeException((new StringBuilder()).append("Unsupported type: ").append(t).toString());
    }
}
