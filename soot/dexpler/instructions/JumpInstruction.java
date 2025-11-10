// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JumpInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.OffsetInstruction;
import soot.Unit;
import soot.dexpler.DexBody;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public abstract class JumpInstruction extends DexlibAbstractInstruction
{

    public JumpInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    protected DexlibAbstractInstruction getTargetInstruction(DexBody body)
    {
        int offset = ((OffsetInstruction)instruction).getCodeOffset();
        int targetAddress = codeAddress + offset;
        targetInstruction = body.instructionAtAddress(targetAddress);
        return targetInstruction;
    }

    protected DexlibAbstractInstruction targetInstruction;
    protected Unit markerUnit;
}
