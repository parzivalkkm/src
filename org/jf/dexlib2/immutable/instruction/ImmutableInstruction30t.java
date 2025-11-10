// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction30t.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction30t;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction30t extends ImmutableInstruction
    implements Instruction30t
{

    public ImmutableInstruction30t(Opcode opcode, int codeOffset)
    {
        super(opcode);
        this.codeOffset = codeOffset;
    }

    public static ImmutableInstruction30t of(Instruction30t instruction)
    {
        if(instruction instanceof ImmutableInstruction30t)
            return (ImmutableInstruction30t)instruction;
        else
            return new ImmutableInstruction30t(instruction.getOpcode(), instruction.getCodeOffset());
    }

    public int getCodeOffset()
    {
        return codeOffset;
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;
    protected final int codeOffset;

    static 
    {
        FORMAT = Format.Format30t;
    }
}
