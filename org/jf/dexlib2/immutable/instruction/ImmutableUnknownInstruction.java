// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableUnknownInstruction.java

package org.jf.dexlib2.immutable.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.UnknownInstruction;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction

public class ImmutableUnknownInstruction extends ImmutableInstruction
    implements UnknownInstruction
{

    public ImmutableUnknownInstruction(int originalOpcode)
    {
        super(Opcode.NOP);
        this.originalOpcode = originalOpcode;
    }

    public static ImmutableUnknownInstruction of(UnknownInstruction instruction)
    {
        if(instruction instanceof ImmutableUnknownInstruction)
            return (ImmutableUnknownInstruction)instruction;
        else
            return new ImmutableUnknownInstruction(instruction.getOriginalOpcode());
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public int getOriginalOpcode()
    {
        return originalOpcode;
    }

    public static final Format FORMAT;
    protected final int originalOpcode;

    static 
    {
        FORMAT = Format.Format10x;
    }
}
