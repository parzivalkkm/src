// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalGenerator.java

package soot;


// Referenced classes of package soot:
//            Type, Local

public abstract class LocalGenerator
{

    public LocalGenerator()
    {
    }

    public abstract Local generateLocal(Type type);
}
