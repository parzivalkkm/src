// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction10t.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction10t;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction10t extends ImmutableInstruction
    implements Instruction10t
{

    public ImmutableInstruction10t(Opcode opcode, int codeOffset)
    {
        super(opcode);
        this.codeOffset = Preconditions.checkByteCodeOffset(codeOffset);
    }

    public static ImmutableInstruction10t of(Instruction10t instruction)
    {
        if(instruction instanceof ImmutableInstruction10t)
            return (ImmutableInstruction10t)instruction;
        else
            return new ImmutableInstruction10t(instruction.getOpcode(), instruction.getCodeOffset());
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
        FORMAT = Format.Format10t;
    }
}
