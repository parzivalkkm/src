// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaggedInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import soot.tagkit.Tag;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public abstract class TaggedInstruction extends DexlibAbstractInstruction
{

    public TaggedInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
        instructionTag = null;
    }

    public void setTag(Tag t)
    {
        instructionTag = t;
    }

    public Tag getTag()
    {
        if(instructionTag == null)
            throw new RuntimeException((new StringBuilder()).append("Must tag instruction first! (0x").append(Integer.toHexString(codeAddress)).append(": ").append(instruction).append(")").toString());
        else
            return instructionTag;
    }

    private Tag instructionTag;
}
