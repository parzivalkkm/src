// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction22s.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction22s;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction22s extends ImmutableInstruction
    implements Instruction22s
{

    public ImmutableInstruction22s(Opcode opcode, int registerA, int registerB, int literal)
    {
        super(opcode);
        this.registerA = Preconditions.checkNibbleRegister(registerA);
        this.registerB = Preconditions.checkNibbleRegister(registerB);
        this.literal = Preconditions.checkShortLiteral(literal);
    }

    public static ImmutableInstruction22s of(Instruction22s instruction)
    {
        if(instruction instanceof ImmutableInstruction22s)
            return (ImmutableInstruction22s)instruction;
        else
            return new ImmutableInstruction22s(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), instruction.getNarrowLiteral());
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public int getRegisterB()
    {
        return registerB;
    }

    public int getNarrowLiteral()
    {
        return literal;
    }

    public long getWideLiteral()
    {
        return (long)literal;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerA;
    protected final int registerB;
    protected final int literal;

    static 
    {
        FORMAT = Format.Format22s;
    }
}
