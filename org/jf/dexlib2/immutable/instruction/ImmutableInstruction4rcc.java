// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction4rcc.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction4rcc;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.immutable.reference.ImmutableReference;
import org.jf.dexlib2.immutable.reference.ImmutableReferenceFactory;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction4rcc extends ImmutableInstruction
    implements Instruction4rcc
{

    public ImmutableInstruction4rcc(Opcode opcode, int startRegister, int registerCount, Reference reference, Reference reference2)
    {
        super(opcode);
        this.startRegister = Preconditions.checkShortRegister(startRegister);
        this.registerCount = Preconditions.checkRegisterRangeCount(registerCount);
        this.reference = ImmutableReferenceFactory.of(reference);
        this.reference2 = ImmutableReferenceFactory.of(reference2);
    }

    public static ImmutableInstruction4rcc of(Instruction4rcc instruction)
    {
        if(instruction instanceof ImmutableInstruction4rcc)
            return (ImmutableInstruction4rcc)instruction;
        else
            return new ImmutableInstruction4rcc(instruction.getOpcode(), instruction.getStartRegister(), instruction.getRegisterCount(), instruction.getReference(), instruction.getReference2());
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

    private static final Format FORMAT;
    protected final int startRegister;
    protected final int registerCount;
    protected final ImmutableReference reference;
    protected final ImmutableReference reference2;

    static 
    {
        FORMAT = Format.Format4rcc;
    }
}
