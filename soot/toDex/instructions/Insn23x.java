// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn23x.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction23x;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn, OneRegInsn, TwoRegInsn, ThreeRegInsn

public class Insn23x extends AbstractInsn
    implements ThreeRegInsn
{

    public Insn23x(Opcode opc, Register regA, Register regB, Register regC)
    {
        super(opc);
        regs.add(regA);
        regs.add(regB);
        regs.add(regC);
    }

    public Register getRegA()
    {
        return (Register)regs.get(0);
    }

    public Register getRegB()
    {
        return (Register)regs.get(1);
    }

    public Register getRegC()
    {
        return (Register)regs.get(2);
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderInstruction23x(opc, (short)getRegA().getNumber(), (short)getRegB().getNumber(), (short)getRegC().getNumber());
    }

    public BitSet getIncompatibleRegs()
    {
        BitSet incompatRegs = new BitSet(3);
        if(!getRegA().fitsShort())
            incompatRegs.set(0);
        if(!getRegB().fitsShort())
            incompatRegs.set(1);
        if(!getRegC().fitsShort())
            incompatRegs.set(2);
        return incompatRegs;
    }
}
