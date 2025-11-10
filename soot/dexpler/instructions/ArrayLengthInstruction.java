// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayLengthInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.TwoRegisterInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction12x;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class ArrayLengthInstruction extends DexlibAbstractInstruction
{

    public ArrayLengthInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction12x))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction12x but got: ").append(instruction.getClass()).toString());
        } else
        {
            Instruction12x lengthOfArrayInstruction = (Instruction12x)instruction;
            int dest = lengthOfArrayInstruction.getRegisterA();
            soot.Local arrayReference = body.getRegisterLocal(lengthOfArrayInstruction.getRegisterB());
            soot.jimple.LengthExpr lengthExpr = Jimple.v().newLengthExpr(arrayReference);
            soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), lengthExpr);
            setUnit(assign);
            addTags(assign);
            body.add(assign);
            return;
        }
    }

    boolean overridesRegister(int register)
    {
        TwoRegisterInstruction i = (TwoRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }
}
