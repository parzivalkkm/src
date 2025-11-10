// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction20bc.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.*;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction20bc;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.util.Preconditions;

public class BuilderInstruction20bc extends BuilderInstruction
    implements Instruction20bc
{

    public BuilderInstruction20bc(Opcode opcode, int verificationError, Reference reference)
    {
        super(opcode);
        this.verificationError = Preconditions.checkVerificationError(verificationError);
        this.reference = reference;
    }

    public int getVerificationError()
    {
        return verificationError;
    }

    public Reference getReference()
    {
        return reference;
    }

    public int getReferenceType()
    {
        return ReferenceType.getReferenceType(reference);
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int verificationError;
    protected final Reference reference;

    static 
    {
        FORMAT = Format.Format20bc;
    }
}
