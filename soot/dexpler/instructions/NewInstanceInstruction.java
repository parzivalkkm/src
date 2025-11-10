// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewInstanceInstruction.java

package soot.dexpler.instructions;

import java.util.HashSet;
import java.util.Set;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.Instruction21c;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.RefType;
import soot.dexpler.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class NewInstanceInstruction extends DexlibAbstractInstruction
{

    public NewInstanceInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        Instruction21c i = (Instruction21c)instruction;
        int dest = i.getRegisterA();
        String className = Util.dottedClassName(((TypeReference)(TypeReference)i.getReference()).toString());
        RefType type = RefType.v(className);
        soot.jimple.NewExpr n = Jimple.v().newNewExpr(type);
        soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), n);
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

    public Set introducedTypes()
    {
        ReferenceInstruction i = (ReferenceInstruction)instruction;
        Set types = new HashSet();
        types.add(DexType.toSoot((TypeReference)i.getReference()));
        return types;
    }
}
