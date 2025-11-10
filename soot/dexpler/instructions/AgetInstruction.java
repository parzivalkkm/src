// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AgetInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.OneRegisterInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction23x;
import soot.Local;
import soot.dexpler.*;
import soot.dexpler.tags.ObjectOpTag;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public class AgetInstruction extends DexlibAbstractInstruction
{

    public AgetInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
        throws InvalidDalvikBytecodeException
    {
        if(!(instruction instanceof Instruction23x))
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction23x but got: ").append(instruction.getClass()).toString());
        Instruction23x aGetInstr = (Instruction23x)instruction;
        int dest = aGetInstr.getRegisterA();
        Local arrayBase = body.getRegisterLocal(aGetInstr.getRegisterB());
        Local index = body.getRegisterLocal(aGetInstr.getRegisterC());
        ArrayRef arrayRef = Jimple.v().newArrayRef(arrayBase, index);
        Local l = body.getRegisterLocal(dest);
        AssignStmt assign = Jimple.v().newAssignStmt(l, arrayRef);
        if(aGetInstr.getOpcode() == Opcode.AGET_OBJECT)
            assign.addTag(new ObjectOpTag());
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
