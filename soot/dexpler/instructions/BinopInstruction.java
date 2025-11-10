// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinopInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ThreeRegisterInstruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction23x;
import soot.Local;
import soot.Value;
import soot.dexpler.DexBody;
import soot.dexpler.tags.*;
import soot.jimple.AssignStmt;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            TaggedInstruction

public class BinopInstruction extends TaggedInstruction
{

    public BinopInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction23x))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction23x but got: ").append(instruction.getClass()).toString());
        } else
        {
            Instruction23x binOpInstr = (Instruction23x)instruction;
            int dest = binOpInstr.getRegisterA();
            Local source1 = body.getRegisterLocal(binOpInstr.getRegisterB());
            Local source2 = body.getRegisterLocal(binOpInstr.getRegisterC());
            Value expr = getExpression(source1, source2);
            AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), expr);
            assign.addTag(getTag());
            setUnit(assign);
            addTags(assign);
            body.add(assign);
            return;
        }
    }

    private Value getExpression(Local source1, Local source2)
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
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_LONG.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_FLOAT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_DOUBLE.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_LONG.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_FLOAT.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_DOUBLE.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_INT.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_LONG.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_FLOAT.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_DOUBLE.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_LONG.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_FLOAT.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_DOUBLE.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_LONG.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_FLOAT.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_DOUBLE.ordinal()] = 19;
                }
                catch(NoSuchFieldError nosuchfielderror18) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT.ordinal()] = 20;
                }
                catch(NoSuchFieldError nosuchfielderror19) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_LONG.ordinal()] = 21;
                }
                catch(NoSuchFieldError nosuchfielderror20) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT.ordinal()] = 22;
                }
                catch(NoSuchFieldError nosuchfielderror21) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_LONG.ordinal()] = 23;
                }
                catch(NoSuchFieldError nosuchfielderror22) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT.ordinal()] = 24;
                }
                catch(NoSuchFieldError nosuchfielderror23) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_LONG.ordinal()] = 25;
                }
                catch(NoSuchFieldError nosuchfielderror24) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT.ordinal()] = 26;
                }
                catch(NoSuchFieldError nosuchfielderror25) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_LONG.ordinal()] = 27;
                }
                catch(NoSuchFieldError nosuchfielderror26) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_INT.ordinal()] = 28;
                }
                catch(NoSuchFieldError nosuchfielderror27) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_LONG.ordinal()] = 29;
                }
                catch(NoSuchFieldError nosuchfielderror28) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_INT.ordinal()] = 30;
                }
                catch(NoSuchFieldError nosuchfielderror29) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_LONG.ordinal()] = 31;
                }
                catch(NoSuchFieldError nosuchfielderror30) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_INT.ordinal()] = 32;
                }
                catch(NoSuchFieldError nosuchfielderror31) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[opcode.ordinal()])
        {
        case 1: // '\001'
            setTag(new LongOpTag());
            return Jimple.v().newAddExpr(source1, source2);

        case 2: // '\002'
            setTag(new FloatOpTag());
            return Jimple.v().newAddExpr(source1, source2);

        case 3: // '\003'
            setTag(new DoubleOpTag());
            return Jimple.v().newAddExpr(source1, source2);

        case 4: // '\004'
            setTag(new IntOpTag());
            return Jimple.v().newAddExpr(source1, source2);

        case 5: // '\005'
            setTag(new LongOpTag());
            return Jimple.v().newSubExpr(source1, source2);

        case 6: // '\006'
            setTag(new FloatOpTag());
            return Jimple.v().newSubExpr(source1, source2);

        case 7: // '\007'
            setTag(new DoubleOpTag());
            return Jimple.v().newSubExpr(source1, source2);

        case 8: // '\b'
            setTag(new IntOpTag());
            return Jimple.v().newSubExpr(source1, source2);

        case 9: // '\t'
            setTag(new LongOpTag());
            return Jimple.v().newMulExpr(source1, source2);

        case 10: // '\n'
            setTag(new FloatOpTag());
            return Jimple.v().newMulExpr(source1, source2);

        case 11: // '\013'
            setTag(new DoubleOpTag());
            return Jimple.v().newMulExpr(source1, source2);

        case 12: // '\f'
            setTag(new IntOpTag());
            return Jimple.v().newMulExpr(source1, source2);

        case 13: // '\r'
            setTag(new LongOpTag());
            return Jimple.v().newDivExpr(source1, source2);

        case 14: // '\016'
            setTag(new FloatOpTag());
            return Jimple.v().newDivExpr(source1, source2);

        case 15: // '\017'
            setTag(new DoubleOpTag());
            return Jimple.v().newDivExpr(source1, source2);

        case 16: // '\020'
            setTag(new IntOpTag());
            return Jimple.v().newDivExpr(source1, source2);

        case 17: // '\021'
            setTag(new LongOpTag());
            return Jimple.v().newRemExpr(source1, source2);

        case 18: // '\022'
            setTag(new FloatOpTag());
            return Jimple.v().newRemExpr(source1, source2);

        case 19: // '\023'
            setTag(new DoubleOpTag());
            return Jimple.v().newRemExpr(source1, source2);

        case 20: // '\024'
            setTag(new IntOpTag());
            return Jimple.v().newRemExpr(source1, source2);

        case 21: // '\025'
            setTag(new LongOpTag());
            return Jimple.v().newAndExpr(source1, source2);

        case 22: // '\026'
            setTag(new IntOpTag());
            return Jimple.v().newAndExpr(source1, source2);

        case 23: // '\027'
            setTag(new LongOpTag());
            return Jimple.v().newOrExpr(source1, source2);

        case 24: // '\030'
            setTag(new IntOpTag());
            return Jimple.v().newOrExpr(source1, source2);

        case 25: // '\031'
            setTag(new LongOpTag());
            return Jimple.v().newXorExpr(source1, source2);

        case 26: // '\032'
            setTag(new IntOpTag());
            return Jimple.v().newXorExpr(source1, source2);

        case 27: // '\033'
            setTag(new LongOpTag());
            return Jimple.v().newShlExpr(source1, source2);

        case 28: // '\034'
            setTag(new IntOpTag());
            return Jimple.v().newShlExpr(source1, source2);

        case 29: // '\035'
            setTag(new LongOpTag());
            return Jimple.v().newShrExpr(source1, source2);

        case 30: // '\036'
            setTag(new IntOpTag());
            return Jimple.v().newShrExpr(source1, source2);

        case 31: // '\037'
            setTag(new LongOpTag());
            return Jimple.v().newUshrExpr(source1, source2);

        case 32: // ' '
            setTag(new IntOpTag());
            return Jimple.v().newUshrExpr(source1, source2);
        }
        throw new RuntimeException((new StringBuilder()).append("Invalid Opcode: ").append(opcode).toString());
    }

    boolean overridesRegister(int register)
    {
        ThreeRegisterInstruction i = (ThreeRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }
}
