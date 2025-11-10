// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinopLitInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.Instruction22b;
import org.jf.dexlib2.iface.instruction.formats.Instruction22s;
import soot.Local;
import soot.Value;
import soot.dexpler.DexBody;
import soot.dexpler.tags.IntOpTag;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            TaggedInstruction

public class BinopLitInstruction extends TaggedInstruction
{

    public BinopLitInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction22s) && !(instruction instanceof Instruction22b))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction22s or Instruction22b but got: ").append(instruction.getClass()).toString());
        } else
        {
            NarrowLiteralInstruction binOpLitInstr = (NarrowLiteralInstruction)instruction;
            int dest = ((TwoRegisterInstruction)instruction).getRegisterA();
            int source = ((TwoRegisterInstruction)instruction).getRegisterB();
            Local source1 = body.getRegisterLocal(source);
            IntConstant constant = IntConstant.v(binOpLitInstr.getNarrowLiteral());
            Value expr = getExpression(source1, constant);
            AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), expr);
            assign.addTag(getTag());
            setUnit(assign);
            addTags(assign);
            body.add(assign);
            return;
        }
    }

    private Value getExpression(Local source1, Value source2)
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
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT_LIT16.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT_LIT8.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RSUB_INT.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RSUB_INT_LIT8.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT_LIT16.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT_LIT8.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT_LIT16.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT_LIT8.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT_LIT16.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT_LIT8.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT_LIT8.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT_LIT16.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT_LIT16.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT_LIT8.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT_LIT16.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT_LIT8.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_INT_LIT8.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_INT_LIT8.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_INT_LIT8.ordinal()] = 19;
                }
                catch(NoSuchFieldError nosuchfielderror18) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[opcode.ordinal()])
        {
        case 1: // '\001'
            setTag(new IntOpTag());
            // fall through

        case 2: // '\002'
            setTag(new IntOpTag());
            return Jimple.v().newAddExpr(source1, source2);

        case 3: // '\003'
            setTag(new IntOpTag());
            // fall through

        case 4: // '\004'
            setTag(new IntOpTag());
            return Jimple.v().newSubExpr(source2, source1);

        case 5: // '\005'
            setTag(new IntOpTag());
            // fall through

        case 6: // '\006'
            setTag(new IntOpTag());
            return Jimple.v().newMulExpr(source1, source2);

        case 7: // '\007'
            setTag(new IntOpTag());
            // fall through

        case 8: // '\b'
            setTag(new IntOpTag());
            return Jimple.v().newDivExpr(source1, source2);

        case 9: // '\t'
            setTag(new IntOpTag());
            // fall through

        case 10: // '\n'
            setTag(new IntOpTag());
            return Jimple.v().newRemExpr(source1, source2);

        case 11: // '\013'
            setTag(new IntOpTag());
            // fall through

        case 12: // '\f'
            setTag(new IntOpTag());
            return Jimple.v().newAndExpr(source1, source2);

        case 13: // '\r'
            setTag(new IntOpTag());
            // fall through

        case 14: // '\016'
            setTag(new IntOpTag());
            return Jimple.v().newOrExpr(source1, source2);

        case 15: // '\017'
            setTag(new IntOpTag());
            // fall through

        case 16: // '\020'
            setTag(new IntOpTag());
            return Jimple.v().newXorExpr(source1, source2);

        case 17: // '\021'
            setTag(new IntOpTag());
            return Jimple.v().newShlExpr(source1, source2);

        case 18: // '\022'
            setTag(new IntOpTag());
            return Jimple.v().newShrExpr(source1, source2);

        case 19: // '\023'
            setTag(new IntOpTag());
            return Jimple.v().newUshrExpr(source1, source2);

        default:
            throw new RuntimeException((new StringBuilder()).append("Invalid Opcode: ").append(opcode).toString());
        }
    }

    boolean overridesRegister(int register)
    {
        TwoRegisterInstruction i = (TwoRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }
}
