// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnopInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.TwoRegisterInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction12x;
import soot.Local;
import soot.Value;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.dexpler.tags.*;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            TaggedInstruction

public class UnopInstruction extends TaggedInstruction
{

    public UnopInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction12x))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction12x but got: ").append(instruction.getClass()).toString());
        } else
        {
            Instruction12x cmpInstr = (Instruction12x)instruction;
            int dest = cmpInstr.getRegisterA();
            Local source = body.getRegisterLocal(cmpInstr.getRegisterB());
            Value expr = getExpression(source);
            AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), expr);
            assign.addTag(getTag());
            setUnit(assign);
            addTags(assign);
            body.add(assign);
            return;
        }
    }

    private Value getExpression(Local source)
    {
        Opcode opcode = instruction.getOpcode();
        static class _cls1
        {

            static final int $SwitchMap$org$jf$dexlib2$Opcode[];

            static 
            {
                $SwitchMap$org$jf$dexlib2$Opcode = new int[Opcode.values().length];
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_INT.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_LONG.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_FLOAT.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_DOUBLE.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NOT_LONG.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NOT_INT.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[opcode.ordinal()])
        {
        case 1: // '\001'
            setTag(new IntOpTag());
            return Jimple.v().newNegExpr(source);

        case 2: // '\002'
            setTag(new LongOpTag());
            return Jimple.v().newNegExpr(source);

        case 3: // '\003'
            setTag(new FloatOpTag());
            return Jimple.v().newNegExpr(source);

        case 4: // '\004'
            setTag(new DoubleOpTag());
            return Jimple.v().newNegExpr(source);

        case 5: // '\005'
            setTag(new LongOpTag());
            return getNotLongExpr(source);

        case 6: // '\006'
            setTag(new IntOpTag());
            return getNotIntExpr(source);
        }
        throw new RuntimeException((new StringBuilder()).append("Invalid Opcode: ").append(opcode).toString());
    }

    private Value getNotIntExpr(Local source)
    {
        return Jimple.v().newXorExpr(source, IntConstant.v(-1));
    }

    private Value getNotLongExpr(Local source)
    {
        return Jimple.v().newXorExpr(source, LongConstant.v(-1L));
    }

    boolean overridesRegister(int register)
    {
        TwoRegisterInstruction i = (TwoRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }

    boolean isUsedAsFloatingPoint(DexBody body, int register)
    {
        int source = ((TwoRegisterInstruction)instruction).getRegisterB();
        Opcode opcode = instruction.getOpcode();
        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[opcode.ordinal()])
        {
        case 3: // '\003'
        case 4: // '\004'
            return source == register;
        }
        return false;
    }
}
