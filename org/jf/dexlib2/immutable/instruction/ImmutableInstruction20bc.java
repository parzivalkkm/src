// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction20bc.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.*;
import org.jf.dexlib2.iface.instruction.formats.Instruction20bc;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.immutable.reference.ImmutableReference;
import org.jf.dexlib2.immutable.reference.ImmutableReferenceFactory;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction20bc extends ImmutableInstruction
    implements Instruction20bc
{

    public ImmutableInstruction20bc(Opcode opcode, int verificationError, Reference reference)
    {
        super(opcode);
        this.verificationError = Preconditions.checkVerificationError(verificationError);
        this.reference = ImmutableReferenceFactory.of(opcode.referenceType, reference);
    }

    public static ImmutableInstruction20bc of(Instruction20bc instruction)
    {
        if(instruction instanceof ImmutableInstruction20bc)
            return (ImmutableInstruction20bc)instruction;
        else
            return new ImmutableInstruction20bc(instruction.getOpcode(), instruction.getVerificationError(), instruction.getReference());
    }

    public int getVerificationError()
    {
        return verificationError;
    }

    public ImmutableReference getReference()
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

    public volatile Reference getReference()
    {
        return getReference();
    }

    public static final Format FORMAT;
    protected final int verificationError;
    protected final ImmutableReference reference;

    static 
    {
        FORMAT = Format.Format20bc;
    }
}
