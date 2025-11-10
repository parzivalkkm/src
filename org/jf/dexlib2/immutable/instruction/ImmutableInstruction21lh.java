// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction21lh.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction21lh;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction21lh extends ImmutableInstruction
    implements Instruction21lh
{

    public ImmutableInstruction21lh(Opcode opcode, int registerA, long literal)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
        this.literal = Preconditions.checkLongHatLiteral(literal);
    }

    public static ImmutableInstruction21lh of(Instruction21lh instruction)
    {
        if(instruction instanceof ImmutableInstruction21lh)
            return (ImmutableInstruction21lh)instruction;
        else
            return new ImmutableInstruction21lh(instruction.getOpcode(), instruction.getRegisterA(), instruction.getWideLiteral());
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public long getWideLiteral()
    {
        return literal;
    }

    public short getHatLiteral()
    {
        return (short)(int)(literal >>> 48);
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
        FORMAT = Format.Format21lh;
    }
}
