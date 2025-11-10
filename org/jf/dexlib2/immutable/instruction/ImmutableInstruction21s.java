// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction21s.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction21s;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction21s extends ImmutableInstruction
    implements Instruction21s
{

    public ImmutableInstruction21s(Opcode opcode, int registerA, int literal)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
        this.literal = Preconditions.checkShortLiteral(literal);
    }

    public static ImmutableInstruction21s of(Instruction21s instruction)
    {
        if(instruction instanceof ImmutableInstruction21s)
            return (ImmutableInstruction21s)instruction;
        else
            return new ImmutableInstruction21s(instruction.getOpcode(), instruction.getRegisterA(), instruction.getNarrowLiteral());
    }

    public int getRegisterA()
    {
        return registerA;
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
    protected final int literal;

    static 
    {
        FORMAT = Format.Format21s;
    }
}
