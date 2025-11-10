// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn31t.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction31t;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            InsnWithOffset, OneRegInsn, AbstractPayload

public class Insn31t extends InsnWithOffset
    implements OneRegInsn
{

    public Insn31t(Opcode opc, Register regA)
    {
        super(opc);
        payload = null;
        regs.add(regA);
    }

    public Register getRegA()
    {
        return (Register)regs.get(0);
    }

    public void setPayload(AbstractPayload payload)
    {
        this.payload = payload;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderInstruction31t(opc, (short)getRegA().getNumber(), assigner.getOrCreateLabel(payload));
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

    public AbstractPayload payload;
}
