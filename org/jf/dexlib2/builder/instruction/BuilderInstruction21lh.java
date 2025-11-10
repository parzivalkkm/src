// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction21lh.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction21lh;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction21lh extends BuilderInstruction
    implements Instruction21lh
{

    public BuilderInstruction21lh(Opcode opcode, int registerA, long literal)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
        this.literal = Preconditions.checkLongHatLiteral(literal);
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
