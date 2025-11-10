// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewArrayInstruction.java

package soot.dexpler.instructions;

import java.util.HashSet;
import java.util.Set;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.Instruction22c;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.ArrayType;
import soot.dexpler.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class NewArrayInstruction extends DexlibAbstractInstruction
{

    public NewArrayInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction22c))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction22c but got: ").append(instruction.getClass()).toString());
        } else
        {
            Instruction22c newArray = (Instruction22c)instruction;
            int dest = newArray.getRegisterA();
            soot.Value size = body.getRegisterLocal(newArray.getRegisterB());
            soot.Type t = DexType.toSoot((TypeReference)newArray.getReference());
            soot.Type arrayType = ((ArrayType)t).getElementType();
            soot.jimple.NewArrayExpr newArrayExpr = Jimple.v().newNewArrayExpr(arrayType, size);
            soot.Local l = body.getRegisterLocal(dest);
            soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(l, newArrayExpr);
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

    public Set introducedTypes()
    {
        ReferenceInstruction i = (ReferenceInstruction)instruction;
        Set types = new HashSet();
        types.add(DexType.toSoot((TypeReference)i.getReference()));
        return types;
    }
}
