// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CastInstruction.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.TwoRegisterInstruction;
import soot.*;
import soot.dexpler.DexBody;
import soot.dexpler.IDalvikTyper;
import soot.dexpler.tags.*;
import soot.jimple.AssignStmt;
import soot.jimple.Jimple;

// Referenced classes of package soot.dexpler.instructions:
//            TaggedInstruction

public class CastInstruction extends TaggedInstruction
{

    public CastInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
    }

    public void jimplify(DexBody body)
    {
        TwoRegisterInstruction i = (TwoRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        int source = i.getRegisterB();
        Type targetType = getTargetType();
        soot.jimple.CastExpr cast = Jimple.v().newCastExpr(body.getRegisterLocal(source), targetType);
        AssignStmt assign = Jimple.v().newAssignStmt(body.getRegisterLocal(dest), cast);
        assign.addTag(getTag());
        setUnit(assign);
        addTags(assign);
        body.add(assign);
    }

    private Type getTargetType()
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
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_BYTE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_CHAR.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_SHORT.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_INT.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_INT.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FLOAT_TO_INT.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_LONG.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_LONG.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FLOAT_TO_LONG.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_FLOAT.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_FLOAT.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_FLOAT.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_DOUBLE.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FLOAT_TO_DOUBLE.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_DOUBLE.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[opcode.ordinal()])
        {
        case 1: // '\001'
            setTag(new IntOpTag());
            return ByteType.v();

        case 2: // '\002'
            setTag(new IntOpTag());
            return CharType.v();

        case 3: // '\003'
            setTag(new IntOpTag());
            return ShortType.v();

        case 4: // '\004'
            setTag(new LongOpTag());
            return IntType.v();

        case 5: // '\005'
            setTag(new DoubleOpTag());
            return IntType.v();

        case 6: // '\006'
            setTag(new FloatOpTag());
            return IntType.v();

        case 7: // '\007'
            setTag(new IntOpTag());
            return LongType.v();

        case 8: // '\b'
            setTag(new DoubleOpTag());
            return LongType.v();

        case 9: // '\t'
            setTag(new FloatOpTag());
            return LongType.v();

        case 10: // '\n'
            setTag(new LongOpTag());
            return FloatType.v();

        case 11: // '\013'
            setTag(new DoubleOpTag());
            return FloatType.v();

        case 12: // '\f'
            setTag(new IntOpTag());
            return FloatType.v();

        case 13: // '\r'
            setTag(new IntOpTag());
            return DoubleType.v();

        case 14: // '\016'
            setTag(new FloatOpTag());
            return DoubleType.v();

        case 15: // '\017'
            setTag(new LongOpTag());
            return DoubleType.v();
        }
        throw new RuntimeException((new StringBuilder()).append("Invalid Opcode: ").append(opcode).toString());
    }

    boolean overridesRegister(int register)
    {
        TwoRegisterInstruction i = (TwoRegisterInstruction)instruction;
        int dest = i.getRegisterA();
        return register == dest;
    }
}
