// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderInstruction.java

package org.jf.dexlib2.builder;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.util.Preconditions;

// Referenced classes of package org.jf.dexlib2.builder:
//            MethodLocation

public abstract class BuilderInstruction
    implements Instruction
{

    protected BuilderInstruction(Opcode opcode)
    {
        Preconditions.checkFormat(opcode, getFormat());
        this.opcode = opcode;
    }

    public Opcode getOpcode()
    {
        return opcode;
    }

    public abstract Format getFormat();

    public int getCodeUnits()
    {
        return getFormat().size / 2;
    }

    public MethodLocation getLocation()
    {
        if(location == null)
            throw new IllegalStateException("Cannot get the location of an instruction that hasn't been added to a method.");
        else
            return location;
    }

    protected final Opcode opcode;
    MethodLocation location;
}
