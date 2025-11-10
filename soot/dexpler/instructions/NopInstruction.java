// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NopInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import soot.dexpler.DexBody;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class NopInstruction extends DexlibAbstractInstruction
{

    public NopInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
    }

    public void jimplify(DexBody body)
    {
        soot.jimple.NopStmt nop = Jimple.v().newNopStmt();
        setUnit(nop);
        addTags(nop);
        body.add(nop);
    }
}
