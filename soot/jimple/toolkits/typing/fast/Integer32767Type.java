// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Integer32767Type.java

package soot.jimple.toolkits.typing.fast;

import soot.*;

public class Integer32767Type extends PrimType
    implements IntegerType
{

    public static Integer32767Type v()
    {
        return G.v().soot_jimple_toolkits_typing_fast_Integer32767Type();
    }

    public Integer32767Type(soot.Singletons.Global g)
    {
    }

    public String toString()
    {
        return "[0..32767]";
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
        return ShortType.v();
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
