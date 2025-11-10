// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction4rcc.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction4rcc;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction4rcc extends BuilderInstruction
    implements Instruction4rcc
{

    public BuilderInstruction4rcc(Opcode opcode, int startRegister, int registerCount, Reference reference, Reference reference2)
    {
        super(opcode);
        this.startRegister = Preconditions.checkShortRegister(startRegister);
        this.registerCount = Preconditions.checkRegisterRangeCount(registerCount);
        this.reference = reference;
        this.reference2 = reference2;
    }

    public int getStartRegister()
    {
        return startRegister;
    }

    public int getRegisterCount()
    {
        return registerCount;
    }

    public Reference getReference()
    {
        return reference;
    }

    public int getReferenceType()
    {
        return opcode.referenceType;
    }

    public Reference getReference2()
    {
        return reference2;
    }

    public int getReferenceType2()
    {
        return opcode.referenceType2;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int startRegister;
    protected final int registerCount;
    protected final Reference reference;
    protected final Reference reference2;

    static 
    {
        FORMAT = Format.Format4rcc;
    }
}
