// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction12x.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction12x;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction12x extends BuilderInstruction
    implements Instruction12x
{

    public BuilderInstruction12x(Opcode opcode, int registerA, int registerB)
    {
        super(opcode);
        this.registerA = Preconditions.checkNibbleRegister(registerA);
        this.registerB = Preconditions.checkNibbleRegister(registerB);
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public int getRegisterB()
    {
        return registerB;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerA;
    protected final int registerB;

    static 
    {
        FORMAT = Format.Format12x;
    }
}
