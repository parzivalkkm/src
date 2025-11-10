// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn21c.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction21c;
import org.jf.dexlib2.iface.reference.Reference;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn, OneRegInsn

public class Insn21c extends AbstractInsn
    implements OneRegInsn
{

    public Insn21c(Opcode opc, Register regA, Reference referencedItem)
    {
        super(opc);
        regs.add(regA);
        this.referencedItem = referencedItem;
    }

    public Register getRegA()
    {
        return (Register)regs.get(0);
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderInstruction21c(opc, (short)getRegA().getNumber(), referencedItem);
    }

    public BitSet getIncompatibleRegs()
    {
        BitSet incompatRegs = new BitSet(1);
        if(!getRegA().fitsShort())
            incompatRegs.set(0);
        return incompatRegs;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" ref: ").append(referencedItem).toString();
    }

    private Reference referencedItem;
}
