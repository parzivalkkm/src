// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnresolvedOdexInstruction.java

package org.jf.dexlib2.analysis;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;

public class UnresolvedOdexInstruction
    implements Instruction
{

    public UnresolvedOdexInstruction(Instruction originalInstruction, int objectRegisterNumber)
    {
        this.originalInstruction = originalInstruction;
        objectRegisterNum = objectRegisterNumber;
    }

    public Opcode getOpcode()
    {
        return originalInstruction.getOpcode();
    }

    public int getCodeUnits()
    {
        return originalInstruction.getCodeUnits();
    }

    public final Instruction originalInstruction;
    public final int objectRegisterNum;
}
