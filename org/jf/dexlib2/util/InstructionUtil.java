// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstructionUtil.java

package org.jf.dexlib2.util;

import org.jf.dexlib2.Opcode;

public final class InstructionUtil
{

    public static boolean isInvokeStatic(Opcode opcode)
    {
        return opcode == Opcode.INVOKE_STATIC || opcode == Opcode.INVOKE_STATIC_RANGE;
    }

    public static boolean isInvokePolymorphic(Opcode opcode)
    {
        return opcode == Opcode.INVOKE_POLYMORPHIC || opcode == Opcode.INVOKE_POLYMORPHIC_RANGE;
    }

    private InstructionUtil()
    {
    }
}
