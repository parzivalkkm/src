// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AddressInsn.java

package soot.toDex.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import soot.toDex.LabelAssigner;

// Referenced classes of package soot.toDex.instructions:
//            AbstractInsn

public class AddressInsn extends AbstractInsn
{

    public AddressInsn(Object originalSource)
    {
        super(Opcode.NOP);
        this.originalSource = originalSource;
    }

    public Object getOriginalSource()
    {
        return originalSource;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return null;
    }

    public int getSize()
    {
        return 0;
    }

    public String toString()
    {
        return (new StringBuilder()).append("address instruction for ").append(originalSource).toString();
    }

    private Object originalSource;
}
