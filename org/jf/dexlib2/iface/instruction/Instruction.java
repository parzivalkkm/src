// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction.java

package org.jf.dexlib2.iface.instruction;

import org.jf.dexlib2.Opcode;

public interface Instruction
{

    public abstract Opcode getOpcode();

    public abstract int getCodeUnits();
}
