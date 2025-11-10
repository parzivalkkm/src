// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckCastInstruction.java

package soot.dexpler.instructions;

import java.util.HashSet;
import java.util.Set;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction21c;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.dexpler.*;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class CheckCastInstruction extends DexlibAbstractInstruction
{

    public CheckCastInstruction(Instruction instruction, int codeAdress)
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
            Instruction21c checkCastInstr = (Instruction21c)instruction;
            soot.Local castValue = body.getRegisterLocal(checkCastInstr.getRegisterA());
            soot.Type checkCastType = DexType.toSoot((TypeReference)checkCastInstr.getReference());
            soot.jimple.CastExpr castExpr = Jimple.v().newCastExpr(castValue, checkCastType);
            soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(castValue, castExpr);
            setUnit(assign);
            addTags(assign);
            body.add(assign);
            return;
        }
    }

    public Set introducedTypes()
    {
        ReferenceInstruction i = (ReferenceInstruction)instruction;
        Set types = new HashSet();
        types.add(DexType.toSoot((TypeReference)i.getReference()));
        return types;
    }
}
