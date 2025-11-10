// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction21ih.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction21ih;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction21ih extends BuilderInstruction
    implements Instruction21ih
{

    public BuilderInstruction21ih(Opcode opcode, int registerA, int literal)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
        this.literal = Preconditions.checkIntegerHatLiteral(literal);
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

    public short getHatLiteral()
    {
        return (short)(literal >>> 16);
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
        FORMAT = Format.Format21ih;
    }
}
