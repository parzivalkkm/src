// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilledNewArrayInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction35c;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.*;
import soot.dexpler.*;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            FilledArrayInstruction

public class FilledNewArrayInstruction extends FilledArrayInstruction
{

    public FilledNewArrayInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction35c))
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction35c but got: ").append(instruction.getClass()).toString());
        Instruction35c filledNewArrayInstr = (Instruction35c)instruction;
        int regs[] = {
            filledNewArrayInstr.getRegisterC(), filledNewArrayInstr.getRegisterD(), filledNewArrayInstr.getRegisterE(), filledNewArrayInstr.getRegisterF(), filledNewArrayInstr.getRegisterG()
        };
        int usedRegister = filledNewArrayInstr.getRegisterCount();
        Type t = DexType.toSoot((TypeReference)filledNewArrayInstr.getReference());
        Type arrayType = ((ArrayType)t).getElementType();
        NewArrayExpr arrayExpr = Jimple.v().newNewArrayExpr(arrayType, IntConstant.v(usedRegister));
        Local arrayLocal = body.getStoreResultLocal();
        AssignStmt assign = Jimple.v().newAssignStmt(arrayLocal, arrayExpr);
        body.add(assign);
        for(int i = 0; i < usedRegister; i++)
        {
            soot.jimple.ArrayRef arrayRef = Jimple.v().newArrayRef(arrayLocal, IntConstant.v(i));
            AssignStmt assign2 = Jimple.v().newAssignStmt(arrayRef, body.getRegisterLocal(regs[i]));
            addTags(assign2);
            body.add(assign2);
        }

        setUnit(assign);
    }

    boolean isUsedAsFloatingPoint(DexBody body, int register)
    {
        Instruction35c i = (Instruction35c)instruction;
        Type arrayType = DexType.toSoot((TypeReference)i.getReference());
        return isRegisterUsed(register) && Util.isFloatLike(arrayType);
    }

    private boolean isRegisterUsed(int register)
    {
        Instruction35c i = (Instruction35c)instruction;
        return register == i.getRegisterD() || register == i.getRegisterE() || register == i.getRegisterF() || register == i.getRegisterG() || register == i.getRegisterC();
    }
}
