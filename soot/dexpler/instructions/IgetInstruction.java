// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IgetInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.reference.FieldReference;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            FieldInstruction

public class IgetInstruction extends FieldInstruction
{

    public IgetInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        TwoRegisterInstruction i = (TwoRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        int object = i.getRegisterB();
        FieldReference f = (FieldReference)((ReferenceInstruction)instruction).getReference();
        Jimple jimple = Jimple.v();
        soot.jimple.InstanceFieldRef r = jimple.newInstanceFieldRef(body.getRegisterLocal(object), getSootFieldRef(f));
        soot.jimple.AssignStmt assign = jimple.newAssignStmt(body.getRegisterLocal(dest), r);
        setUnit(assign);
        addTags(assign);
        body.add(assign);
    }

    boolean overridesRegister(int register)
    {
        TwoRegisterInstruction i = (TwoRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }
}
