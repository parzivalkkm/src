// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction51l.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction51l;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction51l extends ImmutableInstruction
    implements Instruction51l
{

    public ImmutableInstruction51l(Opcode opcode, int registerA, long literal)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
        this.literal = literal;
    }

    public static ImmutableInstruction51l of(Instruction51l instruction)
    {
        if(instruction instanceof ImmutableInstruction51l)
            return (ImmutableInstruction51l)instruction;
        else
            return new ImmutableInstruction51l(instruction.getOpcode(), instruction.getRegisterA(), instruction.getWideLiteral());
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public long getWideLiteral()
    {
        return literal;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerA;
    protected final long literal;

    static 
    {
        FORMAT = Format.Format51l;
    }
}
