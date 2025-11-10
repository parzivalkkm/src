// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RefLikeType.java

package soot;


// Referenced classes of package soot:
//            Type

public abstract class RefLikeType extends Type
{

    public RefLikeType()
    {
    }

    public abstract Type getArrayElementType();
}
