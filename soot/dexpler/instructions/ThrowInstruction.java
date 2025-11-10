// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction11x;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class ThrowInstruction extends DexlibAbstractInstruction
{

    public ThrowInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        Instruction11x throwInstruction = (Instruction11x)instruction;
        soot.jimple.ThrowStmt throwStmt = Jimple.v().newThrowStmt(body.getRegisterLocal(throwInstruction.getRegisterA()));
        setUnit(throwStmt);
        addTags(throwStmt);
        body.add(throwStmt);
    }
}
