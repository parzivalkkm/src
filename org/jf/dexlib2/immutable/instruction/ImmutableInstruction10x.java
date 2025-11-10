// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction10x.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction10x;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction10x extends ImmutableInstruction
    implements Instruction10x
{

    public ImmutableInstruction10x(Opcode opcode)
    {
        super(opcode);
    }

    public static ImmutableInstruction10x of(Instruction10x instruction)
    {
        if(instruction instanceof ImmutableInstruction10x)
            return (ImmutableInstruction10x)instruction;
        else
            return new ImmutableInstruction10x(instruction.getOpcode());
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;

    static 
    {
        FORMAT = Format.Format10x;
    }
}
