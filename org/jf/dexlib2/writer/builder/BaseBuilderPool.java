// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseBuilderPool.java

package org.jf.dexlib2.writer.builder;


// Referenced classes of package org.jf.dexlib2.writer.builder:
//            DexBuilder

public class BaseBuilderPool
{

    public BaseBuilderPool(DexBuilder dexBuilder)
    {
        this.dexBuilder = dexBuilder;
    }

    protected final DexBuilder dexBuilder;
}
