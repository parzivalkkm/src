// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn20t.java

package soot.toDex.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderInstruction20t;
import soot.toDex.LabelAssigner;

// Referenced classes of package soot.toDex.instructions:
//            InsnWithOffset

public class Insn20t extends InsnWithOffset
{

    public Insn20t(Opcode opc)
    {
        super(opc);
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderInstruction20t(opc, assigner.getOrCreateLabel(target));
    }

    public int getMaxJumpOffset()
    {
        return 32767;
    }
}
