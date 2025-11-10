// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstStringInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.OneRegisterInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction21c;
import org.jf.dexlib2.iface.instruction.formats.Instruction31c;
import org.jf.dexlib2.iface.reference.StringReference;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.Jimple;
import soot.jimple.StringConstant;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class ConstStringInstruction extends DexlibAbstractInstruction
{

    public ConstStringInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        int dest = ((OneRegisterInstruction)instruction).getRegisterA();
        String s;
        if(instruction instanceof Instruction21c)
        {
            Instruction21c i = (Instruction21c)instruction;
            s = ((StringReference)(StringReference)i.getReference()).getString();
        } else
        if(instruction instanceof Instruction31c)
        {
            Instruction31c i = (Instruction31c)instruction;
            s = ((StringReference)(StringReference)i.getReference()).getString();
        } else
        {
            throw new IllegalArgumentException("Expected Instruction21c or Instruction31c but got neither.");
        }
        StringConstant sc = StringConstant.v(s);
        soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), sc);
        setUnit(assign);
        addTags(assign);
        body.add(assign);
    }

    boolean overridesRegister(int register)
    {
        OneRegisterInstruction i = (OneRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }
}
