// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction21t.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction21t;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction21t extends ImmutableInstruction
    implements Instruction21t
{

    public ImmutableInstruction21t(Opcode opcode, int registerA, int codeOffset)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
        this.codeOffset = Preconditions.checkShortCodeOffset(codeOffset);
    }

    public static ImmutableInstruction21t of(Instruction21t instruction)
    {
        if(instruction instanceof ImmutableInstruction21t)
            return (ImmutableInstruction21t)instruction;
        else
            return new ImmutableInstruction21t(instruction.getOpcode(), instruction.getRegisterA(), instruction.getCodeOffset());
    }

    public int getRegisterA()
    {
        return registerA;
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
    protected final int codeOffset;

    static 
    {
        FORMAT = Format.Format21t;
    }
}
