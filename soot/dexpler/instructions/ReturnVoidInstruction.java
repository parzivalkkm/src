// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReturnVoidInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import soot.dexpler.DexBody;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class ReturnVoidInstruction extends DexlibAbstractInstruction
{

    public ReturnVoidInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        soot.jimple.ReturnVoidStmt returnStmt = Jimple.v().newReturnVoidStmt();
        setUnit(returnStmt);
        addTags(returnStmt);
        body.add(returnStmt);
    }
}
