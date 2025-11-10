// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Integer1Type.java

package soot.jimple.toolkits.typing.fast;

import soot.*;

public class Integer1Type extends PrimType
    implements IntegerType
{

    public static Integer1Type v()
    {
        return G.v().soot_jimple_toolkits_typing_fast_Integer1Type();
    }

    public Integer1Type(soot.Singletons.Global g)
    {
    }

    public String toString()
    {
        return "[0..1]";
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public boolean isAllowedInFinalCode()
    {
        return false;
    }

    public String getTypeAsString()
    {
        return "java.lang.Integer";
    }

    public Type getDefaultFinalType()
    {
        return BooleanType.v();
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Integer;
    }

    public Class getJavaPrimitiveType()
    {
        return Integer.TYPE;
    }
}
