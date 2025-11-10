// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstructionFactory.java

package org.jf.dexlib2.writer;

import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.reference.Reference;

public interface InstructionFactory
{

    public abstract Instruction makeInstruction10t(Opcode opcode, int i);

    public abstract Instruction makeInstruction10x(Opcode opcode);

    public abstract Instruction makeInstruction11n(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction11x(Opcode opcode, int i);

    public abstract Instruction makeInstruction12x(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction20bc(Opcode opcode, int i, Reference reference);

    public abstract Instruction makeInstruction20t(Opcode opcode, int i);

    public abstract Instruction makeInstruction21c(Opcode opcode, int i, Reference reference);

    public abstract Instruction makeInstruction21ih(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction21lh(Opcode opcode, int i, long l);

    public abstract Instruction makeInstruction21s(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction21t(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction22b(Opcode opcode, int i, int j, int k);

    public abstract Instruction makeInstruction22c(Opcode opcode, int i, int j, Reference reference);

    public abstract Instruction makeInstruction22s(Opcode opcode, int i, int j, int k);

    public abstract Instruction makeInstruction22t(Opcode opcode, int i, int j, int k);

    public abstract Instruction makeInstruction22x(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction23x(Opcode opcode, int i, int j, int k);

    public abstract Instruction makeInstruction30t(Opcode opcode, int i);

    public abstract Instruction makeInstruction31c(Opcode opcode, int i, Reference reference);

    public abstract Instruction makeInstruction31i(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction31t(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction32x(Opcode opcode, int i, int j);

    public abstract Instruction makeInstruction35c(Opcode opcode, int i, int j, int k, int l, int i1, int j1, 
            Reference reference);

    public abstract Instruction makeInstruction3rc(Opcode opcode, int i, int j, Reference reference);

    public abstract Instruction makeInstruction51l(Opcode opcode, int i, long l);

    public abstract Instruction makeSparseSwitchPayload(List list);

    public abstract Instruction makePackedSwitchPayload(List list);

    public abstract Instruction makeArrayPayload(int i, List list);
}
