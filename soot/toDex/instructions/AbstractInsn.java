// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInsn.java

package soot.toDex.instructions;

import java.util.*;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import soot.toDex.*;

// Referenced classes of package soot.toDex.instructions:
//            Insn

public abstract class AbstractInsn
    implements Insn
{

    public AbstractInsn(Opcode opc)
    {
        if(opc == null)
        {
            throw new IllegalArgumentException("opcode must not be null");
        } else
        {
            this.opc = opc;
            regs = new ArrayList();
            return;
        }
    }

    public Opcode getOpcode()
    {
        return opc;
    }

    public List getRegs()
    {
        return regs;
    }

    public BitSet getIncompatibleRegs()
    {
        return new BitSet(0);
    }

    public boolean hasIncompatibleRegs()
    {
        return getIncompatibleRegs().cardinality() > 0;
    }

    public int getMinimumRegsNeeded()
    {
        BitSet incompatRegs = getIncompatibleRegs();
        int resultNeed = 0;
        int miscRegsNeed = 0;
        boolean hasResult = opc.setsRegister();
        if(hasResult && incompatRegs.get(0))
            resultNeed = SootToDexUtils.getDexWords(((Register)regs.get(0)).getType());
        for(int i = hasResult ? 1 : 0; i < regs.size(); i++)
            if(incompatRegs.get(i))
                miscRegsNeed += SootToDexUtils.getDexWords(((Register)regs.get(i)).getType());

        if(opc.name.endsWith("/2addr"))
            return resultNeed + miscRegsNeed;
        else
            return Math.max(resultNeed, miscRegsNeed);
    }

    public BuilderInstruction getRealInsn(LabelAssigner assigner)
    {
        if(hasIncompatibleRegs())
            throw new RuntimeException((new StringBuilder()).append("the instruction still has incompatible registers: ").append(getIncompatibleRegs()).toString());
        else
            return getRealInsn0(assigner);
    }

    protected abstract BuilderInstruction getRealInsn0(LabelAssigner labelassigner);

    public String toString()
    {
        return (new StringBuilder()).append(opc.toString()).append(" ").append(regs).toString();
    }

    public int getSize()
    {
        return opc.format.size / 2;
    }

    protected Opcode opc;
    protected List regs;
}
