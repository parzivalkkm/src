// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstClassInstruction.java

package soot.dexpler.instructions;

import java.util.HashSet;
import java.util.Set;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.Instruction21c;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.dexpler.*;
import soot.jimple.ClassConstant;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class ConstClassInstruction extends DexlibAbstractInstruction
{

    public ConstClassInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction21c))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction21c but got: ").append(instruction.getClass()).toString());
        } else
        {
            ReferenceInstruction constClass = (ReferenceInstruction)instruction;
            TypeReference tidi = (TypeReference)(TypeReference)constClass.getReference();
            soot.jimple.Constant cst = ClassConstant.v(tidi.getType());
            int dest = ((OneRegisterInstruction)instruction).getRegisterA();
            soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), cst);
            setUnit(assign);
            addTags(assign);
            body.add(assign);
            return;
        }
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
