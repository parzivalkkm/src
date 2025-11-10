// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction31c.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction31c;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.immutable.reference.ImmutableReference;
import org.jf.dexlib2.immutable.reference.ImmutableReferenceFactory;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction31c extends ImmutableInstruction
    implements Instruction31c
{

    public ImmutableInstruction31c(Opcode opcode, int registerA, Reference reference)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
        this.reference = ImmutableReferenceFactory.of(opcode.referenceType, reference);
    }

    public static ImmutableInstruction31c of(Instruction31c instruction)
    {
        if(instruction instanceof ImmutableInstruction31c)
            return (ImmutableInstruction31c)instruction;
        else
            return new ImmutableInstruction31c(instruction.getOpcode(), instruction.getRegisterA(), instruction.getReference());
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public ImmutableReference getReference()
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

    public volatile Reference getReference()
    {
        return getReference();
    }

    public static final Format FORMAT;
    protected final int registerA;
    protected final ImmutableReference reference;

    static 
    {
        FORMAT = Format.Format31c;
    }
}
