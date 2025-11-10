// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction3rmi.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction3rmi;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction3rmi extends ImmutableInstruction
    implements Instruction3rmi
{

    public ImmutableInstruction3rmi(Opcode opcode, int startRegister, int registerCount, int inlineIndex)
    {
        super(opcode);
        this.startRegister = Preconditions.checkShortRegister(startRegister);
        this.registerCount = Preconditions.checkRegisterRangeCount(registerCount);
        this.inlineIndex = Preconditions.checkInlineIndex(inlineIndex);
    }

    public static ImmutableInstruction3rmi of(Instruction3rmi instruction)
    {
        if(instruction instanceof ImmutableInstruction3rmi)
            return (ImmutableInstruction3rmi)instruction;
        else
            return new ImmutableInstruction3rmi(instruction.getOpcode(), instruction.getStartRegister(), instruction.getRegisterCount(), instruction.getInlineIndex());
    }

    public int getStartRegister()
    {
        return startRegister;
    }

    public int getRegisterCount()
    {
        return registerCount;
    }

    public int getInlineIndex()
    {
        return inlineIndex;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int startRegister;
    protected final int registerCount;
    protected final int inlineIndex;

    static 
    {
        FORMAT = Format.Format3rmi;
    }
}
