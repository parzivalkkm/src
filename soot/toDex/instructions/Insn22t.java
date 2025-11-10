// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn22t.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22t;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            InsnWithOffset, OneRegInsn, TwoRegInsn

public class Insn22t extends InsnWithOffset
    implements TwoRegInsn
{

    public Insn22t(Opcode opc, Register regA, Register regB)
    {
        super(opc);
        regs.add(regA);
        regs.add(regB);
    }

    public Register getRegA()
    {
        return (Register)regs.get(0);
    }

    public Register getRegB()
    {
        return (Register)regs.get(1);
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderInstruction22t(opc, (byte)getRegA().getNumber(), (byte)getRegB().getNumber(), assigner.getOrCreateLabel(target));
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

    public int getMaxJumpOffset()
    {
        return 32767;
    }
}
