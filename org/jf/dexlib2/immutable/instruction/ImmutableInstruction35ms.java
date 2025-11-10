// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction35ms.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction35ms;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction35ms extends ImmutableInstruction
    implements Instruction35ms
{

    public ImmutableInstruction35ms(Opcode opcode, int registerCount, int registerC, int registerD, int registerE, int registerF, int registerG, 
            int vtableIndex)
    {
        super(opcode);
        this.registerCount = Preconditions.check35cAnd45ccRegisterCount(registerCount);
        this.registerC = registerCount <= 0 ? 0 : Preconditions.checkNibbleRegister(registerC);
        this.registerD = registerCount <= 1 ? 0 : Preconditions.checkNibbleRegister(registerD);
        this.registerE = registerCount <= 2 ? 0 : Preconditions.checkNibbleRegister(registerE);
        this.registerF = registerCount <= 3 ? 0 : Preconditions.checkNibbleRegister(registerF);
        this.registerG = registerCount <= 4 ? 0 : Preconditions.checkNibbleRegister(registerG);
        this.vtableIndex = Preconditions.checkVtableIndex(vtableIndex);
    }

    public static ImmutableInstruction35ms of(Instruction35ms instruction)
    {
        if(instruction instanceof ImmutableInstruction35ms)
            return (ImmutableInstruction35ms)instruction;
        else
            return new ImmutableInstruction35ms(instruction.getOpcode(), instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), instruction.getVtableIndex());
    }

    public int getRegisterCount()
    {
        return registerCount;
    }

    public int getRegisterC()
    {
        return registerC;
    }

    public int getRegisterD()
    {
        return registerD;
    }

    public int getRegisterE()
    {
        return registerE;
    }

    public int getRegisterF()
    {
        return registerF;
    }

    public int getRegisterG()
    {
        return registerG;
    }

    public int getVtableIndex()
    {
        return vtableIndex;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerCount;
    protected final int registerC;
    protected final int registerD;
    protected final int registerE;
    protected final int registerF;
    protected final int registerG;
    protected final int vtableIndex;

    static 
    {
        FORMAT = Format.Format35ms;
    }
}
