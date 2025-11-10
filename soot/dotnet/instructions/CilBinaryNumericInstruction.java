// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilBinaryNumericInstruction.java

package soot.dotnet.instructions;

import soot.Body;
import soot.Value;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstructionFactory, CilInstruction, CilBlock

public class CilBinaryNumericInstruction extends AbstractCilnstruction
{

    public CilBinaryNumericInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        Value left = CilInstructionFactory.fromInstructionMsg(instruction.getLeft(), dotnetBody, cilBlock).jimplifyExpr(jb);
        left = DotnetBody.inlineCastExpr(left);
        Value right = CilInstructionFactory.fromInstructionMsg(instruction.getRight(), dotnetBody, cilBlock).jimplifyExpr(jb);
        right = DotnetBody.inlineCastExpr(right);
        static class _cls1
        {

            static final int $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[];

            static 
            {
                $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator = new int[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.values().length];
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.Add.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.Sub.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.Mul.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.Div.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.Rem.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.BitAnd.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.BitOr.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.BitXor.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.ShiftLeft.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlBinaryNumericOperator[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator.ShiftRight.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
            }
        }

        switch(_cls1..SwitchMap.soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlBinaryNumericOperator[instruction.getOperator().ordinal()])
        {
        case 1: // '\001'
            return Jimple.v().newAddExpr(left, right);

        case 2: // '\002'
            return Jimple.v().newSubExpr(left, right);

        case 3: // '\003'
            return Jimple.v().newMulExpr(left, right);

        case 4: // '\004'
            return Jimple.v().newDivExpr(left, right);

        case 5: // '\005'
            return Jimple.v().newRemExpr(left, right);

        case 6: // '\006'
            return Jimple.v().newAndExpr(left, right);

        case 7: // '\007'
            return Jimple.v().newOrExpr(left, right);

        case 8: // '\b'
            return Jimple.v().newXorExpr(left, right);

        case 9: // '\t'
            return Jimple.v().newShlExpr(left, right);

        case 10: // '\n'
            if(instruction.getSign().equals(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlSign.Signed))
                return Jimple.v().newShrExpr(left, right);
            else
                return Jimple.v().newUshrExpr(left, right);
        }
        return null;
    }
}
