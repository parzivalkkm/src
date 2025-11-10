// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn11x.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction11x;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn, OneRegInsn

public class Insn11x extends AbstractInsn
    implements OneRegInsn
{

    public Insn11x(Opcode opc, Register regA)
    {
        super(opc);
        regs.add(regA);
    }

    public Register getRegA()
    {
        return (Register)regs.get(0);
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderInstruction11x(opc, (short)getRegA().getNumber());
    }

    public BitSet getIncompatibleRegs()
    {
        BitSet incompatRegs = new BitSet(1);
        if(!getRegA().fitsShort())
            incompatRegs.set(0);
        return incompatRegs;
    }
}
