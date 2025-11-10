// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction21c.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction21c;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction21c extends BuilderInstruction
    implements Instruction21c
{

    public BuilderInstruction21c(Opcode opcode, int registerA, Reference reference)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
        this.reference = reference;
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public Reference getReference()
    {
        return reference;
    }

    public int getReferenceType()
    {
        return opcode.referenceType;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerA;
    protected final Reference reference;

    static 
    {
        FORMAT = Format.Format21c;
    }
}
