// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderOffsetInstruction.java

package org.jf.dexlib2.builder;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.OffsetInstruction;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.builder:
//            BuilderInstruction, Label, MethodLocation

public abstract class BuilderOffsetInstruction extends BuilderInstruction
    implements OffsetInstruction
{

    public BuilderOffsetInstruction(Opcode opcode, Label target)
    {
        super(opcode);
        this.target = target;
    }

    public int getCodeOffset()
    {
        int codeOffset = internalGetCodeOffset();
        if(getCodeUnits() == 1)
        {
            if(codeOffset < -128 || codeOffset > 127)
                throw new ExceptionWithContext("Invalid instruction offset: %d. Offset must be in [-128, 127]", new Object[] {
                    Integer.valueOf(codeOffset)
                });
        } else
        if(getCodeUnits() == 2 && (codeOffset < -32768 || codeOffset > 32767))
            throw new ExceptionWithContext("Invalid instruction offset: %d. Offset must be in [-32768, 32767]", new Object[] {
                Integer.valueOf(codeOffset)
            });
        return codeOffset;
    }

    int internalGetCodeOffset()
    {
        return target.getCodeAddress() - getLocation().getCodeAddress();
    }

    public Label getTarget()
    {
        return target;
    }

    protected final Label target;
}
