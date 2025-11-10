// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction10x.java

package org.jf.dexlib2.builder.instruction;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction10x;

public class BuilderInstruction10x extends BuilderInstruction
    implements Instruction10x
{

    public BuilderInstruction10x(Opcode opcode)
    {
        super(opcode);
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
