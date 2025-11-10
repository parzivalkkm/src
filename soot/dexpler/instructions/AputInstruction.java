// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AputInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction23x;
import soot.*;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.dexpler.tags.ObjectOpTag;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            FieldInstruction

public class AputInstruction extends FieldInstruction
{

    public AputInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction23x))
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction23x but got: ").append(instruction.getClass()).toString());
        Instruction23x aPutInstr = (Instruction23x)instruction;
        int source = aPutInstr.getRegisterA();
        Local arrayBase = body.getRegisterLocal(aPutInstr.getRegisterB());
        Local index = body.getRegisterLocal(aPutInstr.getRegisterC());
        ArrayRef arrayRef = Jimple.v().newArrayRef(arrayBase, index);
        Local sourceValue = body.getRegisterLocal(source);
        AssignStmt assign = getAssignStmt(body, sourceValue, arrayRef);
        if(aPutInstr.getOpcode() == Opcode.APUT_OBJECT)
            assign.addTag(new ObjectOpTag());
        setUnit(assign);
        addTags(assign);
        body.add(assign);
    }

    protected Type getTargetType(DexBody body)
    {
        Instruction23x aPutInstr = (Instruction23x)instruction;
        Type t = body.getRegisterLocal(aPutInstr.getRegisterB()).getType();
        if(t instanceof ArrayType)
            return ((ArrayType)t).getElementType();
        else
            return UnknownType.v();
    }
}
