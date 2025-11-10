// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction3rc.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction3rc;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction3rc extends BuilderInstruction
    implements Instruction3rc
{

    public BuilderInstruction3rc(Opcode opcode, int startRegister, int registerCount, Reference reference)
    {
        super(opcode);
        this.startRegister = Preconditions.checkShortRegister(startRegister);
        this.registerCount = Preconditions.checkRegisterRangeCount(registerCount);
        this.reference = reference;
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

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int startRegister;
    protected final int registerCount;
    protected final Reference reference;

    static 
    {
        FORMAT = Format.Format3rc;
    }
}
