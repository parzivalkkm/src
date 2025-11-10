// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction22cs.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction22cs;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction22cs extends ImmutableInstruction
    implements Instruction22cs
{

    public ImmutableInstruction22cs(Opcode opcode, int registerA, int registerB, int fieldOffset)
    {
        super(opcode);
        this.registerA = Preconditions.checkNibbleRegister(registerA);
        this.registerB = Preconditions.checkNibbleRegister(registerB);
        this.fieldOffset = Preconditions.checkFieldOffset(fieldOffset);
    }

    public static ImmutableInstruction22cs of(Instruction22cs instruction)
    {
        if(instruction instanceof ImmutableInstruction22cs)
            return (ImmutableInstruction22cs)instruction;
        else
            return new ImmutableInstruction22cs(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), instruction.getFieldOffset());
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public int getRegisterB()
    {
        return registerB;
    }

    public int getFieldOffset()
    {
        return fieldOffset;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerA;
    protected final int registerB;
    protected final int fieldOffset;

    static 
    {
        FORMAT = Format.Format22cs;
    }
}
