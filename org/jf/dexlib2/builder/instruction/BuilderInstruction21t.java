// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction21t.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderOffsetInstruction;
import org.jf.dexlib2.builder.Label;
import org.jf.dexlib2.iface.instruction.formats.Instruction21t;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction21t extends BuilderOffsetInstruction
    implements Instruction21t
{

    public BuilderInstruction21t(Opcode opcode, int registerA, Label target)
    {
        super(opcode, target);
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
        FORMAT = Format.Format21t;
    }
}
