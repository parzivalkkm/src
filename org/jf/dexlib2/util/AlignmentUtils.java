// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AlignmentUtils.java

package org.jf.dexlib2.util;


public abstract class AlignmentUtils
{

    public AlignmentUtils()
    {
    }

    public static int alignOffset(int offset, int alignment)
    {
        int mask = alignment - 1;
        if(!$assertionsDisabled && (alignment < 0 || (mask & alignment) != 0))
            throw new AssertionError();
        else
            return offset + mask & ~mask;
    }

    public static boolean isAligned(int offset, int alignment)
    {
        return offset % alignment == 0;
    }

    static final boolean $assertionsDisabled = !org/jf/dexlib2/util/AlignmentUtils.desiredAssertionStatus();

}
