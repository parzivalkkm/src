// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction22t.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction22t;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction22t extends ImmutableInstruction
    implements Instruction22t
{

    public ImmutableInstruction22t(Opcode opcode, int registerA, int registerB, int codeOffset)
    {
        super(opcode);
        this.registerA = Preconditions.checkNibbleRegister(registerA);
        this.registerB = Preconditions.checkNibbleRegister(registerB);
        this.codeOffset = Preconditions.checkShortCodeOffset(codeOffset);
    }

    public static ImmutableInstruction22t of(Instruction22t instruction)
    {
        if(instruction instanceof ImmutableInstruction22t)
            return (ImmutableInstruction22t)instruction;
        else
            return new ImmutableInstruction22t(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), instruction.getCodeOffset());
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public int getRegisterB()
    {
        return registerB;
    }

    public int getCodeOffset()
    {
        return codeOffset;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerA;
    protected final int registerB;
    protected final int codeOffset;

    static 
    {
        FORMAT = Format.Format22t;
    }
}
