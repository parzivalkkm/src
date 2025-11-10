// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn22s.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22s;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn, OneRegInsn, TwoRegInsn

public class Insn22s extends AbstractInsn
    implements TwoRegInsn
{

    public Insn22s(Opcode opc, Register regA, Register regB, short litC)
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

    public short getLitC()
    {
        return litC;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderInstruction22s(opc, (byte)getRegA().getNumber(), (byte)getRegB().getNumber(), getLitC());
    }

    public BitSet getIncompatibleRegs()
    {
        BitSet incompatRegs = new BitSet(2);
        if(!getRegA().fitsByte())
            incompatRegs.set(0);
        if(!getRegB().fitsByte())
            incompatRegs.set(1);
        return incompatRegs;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" lit: ").append(getLitC()).toString();
    }

    private short litC;
}
