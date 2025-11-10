// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PatternCompiler.java

package com.google.common.base;


// Referenced classes of package com.google.common.base:
//            CommonPattern

interface PatternCompiler
{

    public abstract CommonPattern compile(String s);

    public abstract boolean isPcreLike();
}
