// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommonPattern.java

package com.google.common.base;


// Referenced classes of package com.google.common.base:
//            Platform, CommonMatcher

abstract class CommonPattern
{

    CommonPattern()
    {
    }

    public abstract CommonMatcher matcher(CharSequence charsequence);

    public abstract String pattern();

    public abstract int flags();

    public abstract String toString();

    public static CommonPattern compile(String pattern)
    {
        return Platform.compilePattern(pattern);
    }

    public static boolean isPcreLike()
    {
        return Platform.patternCompilerIsPcreLike();
    }
}
