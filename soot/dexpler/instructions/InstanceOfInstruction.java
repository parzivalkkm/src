// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceOfInstruction.java

package soot.dexpler.instructions;

import java.util.HashSet;
import java.util.Set;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.Instruction22c;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.dexpler.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class InstanceOfInstruction extends DexlibAbstractInstruction
{

    public InstanceOfInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        Instruction22c i = (Instruction22c)instruction;
        int dest = i.getRegisterA();
        int source = i.getRegisterB();
        soot.Type t = DexType.toSoot((TypeReference)(TypeReference)i.getReference());
        soot.jimple.InstanceOfExpr e = Jimple.v().newInstanceOfExpr(body.getRegisterLocal(source), t);
        soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), e);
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

    public Set introducedTypes()
    {
        ReferenceInstruction i = (ReferenceInstruction)instruction;
        Set types = new HashSet();
        types.add(DexType.toSoot((TypeReference)i.getReference()));
        return types;
    }
}
