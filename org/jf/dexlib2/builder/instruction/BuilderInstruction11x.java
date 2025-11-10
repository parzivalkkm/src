// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction11x.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction11x;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction11x extends BuilderInstruction
    implements Instruction11x
{

    public BuilderInstruction11x(Opcode opcode, int registerA)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerA;

    static 
    {
        FORMAT = Format.Format11x;
    }
}
