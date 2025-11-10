// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction11x.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction11x;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction11x extends ImmutableInstruction
    implements Instruction11x
{

    public ImmutableInstruction11x(Opcode opcode, int registerA)
    {
        super(opcode);
        this.registerA = Preconditions.checkByteRegister(registerA);
    }

    public static ImmutableInstruction11x of(Instruction11x instruction)
    {
        if(instruction instanceof ImmutableInstruction11x)
            return (ImmutableInstruction11x)instruction;
        else
            return new ImmutableInstruction11x(instruction.getOpcode(), instruction.getRegisterA());
    }

    public int getRegisterA()
    {
        return registerA;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int registerA;

    static 
    {
        FORMAT = Format.Format11x;
    }
}
