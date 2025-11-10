// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction45cc.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction45cc;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.immutable.reference.ImmutableReference;
import org.jf.dexlib2.immutable.reference.ImmutableReferenceFactory;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction45cc extends ImmutableInstruction
    implements Instruction45cc
{

    public ImmutableInstruction45cc(Opcode opcode, int registerCount, int registerC, int registerD, int registerE, int registerF, int registerG, 
            Reference reference, Reference reference2)
    {
        super(opcode);
        this.registerCount = Preconditions.check35cAnd45ccRegisterCount(registerCount);
        this.registerC = registerCount <= 0 ? 0 : Preconditions.checkNibbleRegister(registerC);
        this.registerD = registerCount <= 1 ? 0 : Preconditions.checkNibbleRegister(registerD);
        this.registerE = registerCount <= 2 ? 0 : Preconditions.checkNibbleRegister(registerE);
        this.registerF = registerCount <= 3 ? 0 : Preconditions.checkNibbleRegister(registerF);
        this.registerG = registerCount <= 4 ? 0 : Preconditions.checkNibbleRegister(registerG);
        this.reference = ImmutableReferenceFactory.of(reference);
        this.reference2 = ImmutableReferenceFactory.of(reference2);
    }

    public static ImmutableInstruction45cc of(Instruction45cc instruction)
    {
        if(instruction instanceof ImmutableInstruction45cc)
            return (ImmutableInstruction45cc)instruction;
        else
            return new ImmutableInstruction45cc(instruction.getOpcode(), instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), instruction.getReference(), instruction.getReference2());
    }

    public int getRegisterCount()
    {
        return registerCount;
    }

    public int getRegisterC()
    {
        return registerC;
    }

    public int getRegisterD()
    {
        return registerD;
    }

    public int getRegisterE()
    {
        return registerE;
    }

    public int getRegisterF()
    {
        return registerF;
    }

    public int getRegisterG()
    {
        return registerG;
    }

    public ImmutableReference getReference()
    {
        return reference;
    }

    public int getReferenceType()
    {
        return opcode.referenceType;
    }

    public ImmutableReference getReference2()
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

    public volatile Reference getReference2()
    {
        return getReference2();
    }

    public volatile Reference getReference()
    {
        return getReference();
    }

    public static final Format FORMAT;
    protected final int registerCount;
    protected final int registerC;
    protected final int registerD;
    protected final int registerE;
    protected final int registerF;
    protected final int registerG;
    protected final ImmutableReference reference;
    protected final ImmutableReference reference2;

    static 
    {
        FORMAT = Format.Format45cc;
    }
}
