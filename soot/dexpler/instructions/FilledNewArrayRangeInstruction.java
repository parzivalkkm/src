// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilledNewArrayRangeInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction3rc;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.*;
import soot.dexpler.*;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            FilledArrayInstruction

public class FilledNewArrayRangeInstruction extends FilledArrayInstruction
{

    public FilledNewArrayRangeInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction3rc))
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction3rc but got: ").append(instruction.getClass()).toString());
        Instruction3rc filledNewArrayInstr = (Instruction3rc)instruction;
        int usedRegister = filledNewArrayInstr.getRegisterCount();
        Type t = DexType.toSoot((TypeReference)filledNewArrayInstr.getReference());
        Type arrayType = ((ArrayType)t).getElementType();
        NewArrayExpr arrayExpr = Jimple.v().newNewArrayExpr(arrayType, IntConstant.v(usedRegister));
        Local arrayLocal = body.getStoreResultLocal();
        AssignStmt assignStmt = Jimple.v().newAssignStmt(arrayLocal, arrayExpr);
        body.add(assignStmt);
        for(int i = 0; i < usedRegister; i++)
        {
            soot.jimple.ArrayRef arrayRef = Jimple.v().newArrayRef(arrayLocal, IntConstant.v(i));
            AssignStmt assign = Jimple.v().newAssignStmt(arrayRef, body.getRegisterLocal(i + filledNewArrayInstr.getStartRegister()));
            addTags(assign);
            body.add(assign);
        }

        setUnit(assignStmt);
    }

    boolean isUsedAsFloatingPoint(DexBody body, int register)
    {
        Instruction3rc i = (Instruction3rc)instruction;
        Type arrayType = DexType.toSoot((TypeReference)i.getReference());
        int startRegister = i.getStartRegister();
        int endRegister = startRegister + i.getRegisterCount();
        return register >= startRegister && register <= endRegister && Util.isFloatLike(arrayType);
    }
}
