// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn22b.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22b;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn, OneRegInsn, TwoRegInsn

public class Insn22b extends AbstractInsn
    implements TwoRegInsn
{

    public Insn22b(Opcode opc, Register regA, Register regB, byte litC)
    {
        super(opc);
        regs.add(regA);
        regs.add(regB);
        this.litC = litC;
    }

    public Register getRegA()
    {
        return (Register)regs.get(0);
    }

    public Register getRegB()
    {
        return (Register)regs.get(1);
    }

    public byte getLitC()
    {
        return litC;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderInstruction22b(opc, (short)getRegA().getNumber(), (short)getRegB().getNumber(), getLitC());
    }

    public BitSet getIncompatibleRegs()
    {
        BitSet incompatRegs = new BitSet(2);
        if(!getRegA().fitsShort())
            incompatRegs.set(0);
        if(!getRegB().fitsShort())
            incompatRegs.set(1);
        return incompatRegs;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" lit: ").append(getLitC()).toString();
    }

    private byte litC;
}
