// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction3rc.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction3rc;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.immutable.reference.ImmutableReference;
import org.jf.dexlib2.immutable.reference.ImmutableReferenceFactory;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction3rc extends ImmutableInstruction
    implements Instruction3rc
{

    public ImmutableInstruction3rc(Opcode opcode, int startRegister, int registerCount, Reference reference)
    {
        super(opcode);
        this.startRegister = Preconditions.checkShortRegister(startRegister);
        this.registerCount = Preconditions.checkRegisterRangeCount(registerCount);
        this.reference = ImmutableReferenceFactory.of(opcode.referenceType, reference);
    }

    public static ImmutableInstruction3rc of(Instruction3rc instruction)
    {
        if(instruction instanceof ImmutableInstruction3rc)
            return (ImmutableInstruction3rc)instruction;
        else
            return new ImmutableInstruction3rc(instruction.getOpcode(), instruction.getStartRegister(), instruction.getRegisterCount(), instruction.getReference());
    }

    public int getStartRegister()
    {
        return startRegister;
    }

    public int getRegisterCount()
    {
        return registerCount;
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
    protected final int startRegister;
    protected final int registerCount;
    protected final ImmutableReference reference;

    static 
    {
        FORMAT = Format.Format3rc;
    }
}
