// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilConvInstruction.java

package soot.dotnet.instructions;

import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstruction, CilInstructionFactory, CilBlock

public class CilConvInstruction extends AbstractCilnstruction
{

    public CilConvInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlSign inputSign = instruction.getSign();
        soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlStackType inputType = instruction.getInputType();
        soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType targetType = instruction.getTargetType();
        soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlStackType resultType = instruction.getResultType();
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getArgument(), dotnetBody, cilBlock);
        Value argument = cilExpr.jimplifyExpr(jb);
        static class _cls1
        {

            static final int $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[];

            static 
            {
                $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType = new int[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.values().length];
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.I1.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.U1.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.I2.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.U2.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.I4.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.U4.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.I.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.U.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.Ref.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.I8.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.U8.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.R4.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.R.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlPrimitiveType[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType.R8.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
            }
        }

        Type convType;
        switch(_cls1..SwitchMap.soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlPrimitiveType[targetType.ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
            convType = ByteType.v();
            break;

        case 3: // '\003'
        case 4: // '\004'
            convType = ShortType.v();
            break;

        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
            convType = IntType.v();
            break;

        case 10: // '\n'
        case 11: // '\013'
            convType = LongType.v();
            break;

        case 12: // '\f'
            convType = FloatType.v();
            break;

        case 13: // '\r'
        case 14: // '\016'
            convType = DoubleType.v();
            break;

        default:
            convType = UnknownType.v();
            break;
        }
        return Jimple.v().newCastExpr(argument, convType);
    }
}
