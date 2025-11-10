// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimType.java

package soot;


// Referenced classes of package soot:
//            Type, RefType

public abstract class PrimType extends Type
{

    public PrimType()
    {
    }

    public RefType boxedType()
    {
        return RefType.v(getTypeAsString());
    }

    public abstract Class getJavaBoxedType();

    public abstract Class getJavaPrimitiveType();

    public boolean isAllowedInFinalCode()
    {
        return true;
    }

    public abstract String getTypeAsString();
}
