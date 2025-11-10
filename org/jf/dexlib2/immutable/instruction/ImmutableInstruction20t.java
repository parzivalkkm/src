// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableInstruction20t.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.Instruction20t;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableInstruction20t extends ImmutableInstruction
    implements Instruction20t
{

    public ImmutableInstruction20t(Opcode opcode, int codeOffset)
    {
        super(opcode);
        this.codeOffset = Preconditions.checkShortCodeOffset(codeOffset);
    }

    public static ImmutableInstruction20t of(Instruction20t instruction)
    {
        if(instruction instanceof ImmutableInstruction20t)
            return (ImmutableInstruction20t)instruction;
        else
            return new ImmutableInstruction20t(instruction.getOpcode(), instruction.getCodeOffset());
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
        FORMAT = Format.Format20t;
    }
}
