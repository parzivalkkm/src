// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction30t.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderOffsetInstruction;
import org.jf.dexlib2.builder.Label;
import org.jf.dexlib2.iface.instruction.formats.Instruction30t;

public class BuilderInstruction30t extends BuilderOffsetInstruction
    implements Instruction30t
{

    public BuilderInstruction30t(Opcode opcode, Label target)
    {
        super(opcode, target);
    }

    public Format getFormat()
    {
        return FORMAT;
    }

    public static final Format FORMAT;

    static 
    {
        FORMAT = Format.Format30t;
    }
}
