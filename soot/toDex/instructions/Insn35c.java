// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn35c.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction35c;
import org.jf.dexlib2.iface.reference.Reference;
import soot.toDex.LabelAssigner;
import soot.toDex.Register;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn, FiveRegInsn

public class Insn35c extends AbstractInsn
    implements FiveRegInsn
{

    public Insn35c(Opcode opc, int regCount, Register regD, Register regE, Register regF, Register regG, Register regA, 
            Reference referencedItem)
    {
        super(opc);
        this.regCount = regCount;
        regs.add(regD);
        regs.add(regE);
        regs.add(regF);
        regs.add(regG);
        regs.add(regA);
        this.referencedItem = referencedItem;
    }

    public Register getRegD()
    {
        return (Register)regs.get(0);
    }

    public Register getRegE()
    {
        return (Register)regs.get(1);
    }

    public Register getRegF()
    {
        return (Register)regs.get(2);
    }

    public Register getRegG()
    {
        return (Register)regs.get(3);
    }

    public Register getRegA()
    {
        return (Register)regs.get(4);
    }

    private static boolean isImplicitWide(Register firstReg, Register secondReg)
    {
        return firstReg.isWide() && secondReg.isEmptyReg();
    }

    private static int getPossiblyWideNumber(Register reg, Register previousReg)
    {
        if(isImplicitWide(previousReg, reg))
            return previousReg.getNumber() + 1;
        else
            return reg.getNumber();
    }

    private int[] getRealRegNumbers()
    {
        int realRegNumbers[] = new int[5];
        Register regD = getRegD();
        Register regE = getRegE();
        Register regF = getRegF();
        Register regG = getRegG();
        Register regA = getRegA();
        realRegNumbers[0] = regD.getNumber();
        realRegNumbers[1] = getPossiblyWideNumber(regE, regD);
        realRegNumbers[2] = getPossiblyWideNumber(regF, regE);
        realRegNumbers[3] = getPossiblyWideNumber(regG, regF);
        realRegNumbers[4] = getPossiblyWideNumber(regA, regG);
        return realRegNumbers;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        int realRegNumbers[] = getRealRegNumbers();
        byte regDNumber = (byte)realRegNumbers[0];
        byte regENumber = (byte)realRegNumbers[1];
        byte regFNumber = (byte)realRegNumbers[2];
        byte regGNumber = (byte)realRegNumbers[3];
        byte regANumber = (byte)realRegNumbers[4];
        return new BuilderInstruction35c(opc, regCount, regDNumber, regENumber, regFNumber, regGNumber, regANumber, referencedItem);
    }

    public BitSet getIncompatibleRegs()
    {
        BitSet incompatRegs = new BitSet(5);
        int realRegNumbers[] = getRealRegNumbers();
        for(int i = 0; i < realRegNumbers.length; i++)
        {
            boolean isCompatible = Register.fitsByte(realRegNumbers[i], false);
            if(isCompatible)
                continue;
            incompatRegs.set(i);
            Register possibleSecondHalf = (Register)regs.get(i);
            if(!possibleSecondHalf.isEmptyReg() || i <= 0)
                continue;
            Register possibleFirstHalf = (Register)regs.get(i - 1);
            if(possibleFirstHalf.isWide())
                incompatRegs.set(i - 1);
        }

        return incompatRegs;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" (").append(regCount).append(" regs), ref: ").append(referencedItem).toString();
    }

    private int regCount;
    private final Reference referencedItem;
}
