// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IfTestzInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction21t;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.IfStmt;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            ConditionalJumpInstruction, DexlibAbstractInstruction

public class IfTestzInstruction extends ConditionalJumpInstruction
{

    public IfTestzInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    protected IfStmt ifStatement(DexBody body)
    {
        Instruction21t i = (Instruction21t)instruction;
        soot.jimple.BinopExpr condition = getComparisonExpr(body, i.getRegisterA());
        IfStmt jif = Jimple.v().newIfStmt(condition, targetInstruction.getUnit());
        addTags(jif);
        return jif;
    }
}
