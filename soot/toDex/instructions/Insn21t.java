// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn21t.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction21t;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            InsnWithOffset, OneRegInsn

public class Insn21t extends InsnWithOffset
    implements OneRegInsn
{

    public Insn21t(Opcode opc, Register regA)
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
        return new BuilderInstruction21t(opc, (short)getRegA().getNumber(), assigner.getOrCreateLabel(target));
    }

    public BitSet getIncompatibleRegs()
    {
        BitSet incompatRegs = new BitSet(1);
        if(!getRegA().fitsShort())
            incompatRegs.set(0);
        return incompatRegs;
    }

    public int getMaxJumpOffset()
    {
        return 32767;
    }
}
