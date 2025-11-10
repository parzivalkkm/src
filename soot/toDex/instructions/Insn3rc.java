// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn3rc.java

package soot.toDex.instructions;

import java.util.*;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction3rc;
import org.jf.dexlib2.iface.reference.Reference;
import soot.toDex.*;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn

public class Insn3rc extends AbstractInsn
{

    public Insn3rc(Opcode opc, List regs, short regCount, Reference referencedItem)
    {
        super(opc);
        this.regs = regs;
        this.regCount = regCount;
        this.referencedItem = referencedItem;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        Register startReg = (Register)regs.get(0);
        return new BuilderInstruction3rc(opc, startReg.getNumber(), regCount, referencedItem);
    }

    public BitSet getIncompatibleRegs()
    {
        int regCount = SootToDexUtils.getRealRegCount(regs);
        if(hasHoleInRange())
            return getAllIncompatible(regCount);
        for(Iterator iterator = regs.iterator(); iterator.hasNext();)
        {
            Register r = (Register)iterator.next();
            if(!r.fitsUnconstrained())
                return getAllIncompatible(regCount);
            if(r.isWide())
            {
                boolean secondWideHalfFits = Register.fitsUnconstrained(r.getNumber() + 1, false);
                if(!secondWideHalfFits)
                    return getAllIncompatible(regCount);
            }
        }

        return new BitSet(regCount);
    }

    private static BitSet getAllIncompatible(int regCount)
    {
        BitSet incompatRegs = new BitSet(regCount);
        incompatRegs.flip(0, regCount);
        return incompatRegs;
    }

    private boolean hasHoleInRange()
    {
        Register startReg = (Register)regs.get(0);
        int nextExpectedRegNum = startReg.getNumber() + 1;
        if(startReg.isWide())
            nextExpectedRegNum++;
        for(int i = 1; i < regs.size(); i++)
        {
            Register r = (Register)regs.get(i);
            int regNum = r.getNumber();
            if(regNum != nextExpectedRegNum)
                return true;
            nextExpectedRegNum++;
            if(r.isWide())
                nextExpectedRegNum++;
        }

        return false;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" ref: ").append(referencedItem).toString();
    }

    private short regCount;
    private Reference referencedItem;
}
