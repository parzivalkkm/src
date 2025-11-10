// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilCompInstruction.java

package soot.dotnet.instructions;

import soot.Body;
import soot.Value;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.*;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstructionFactory, CilInstruction, CilBlock

public class CilCompInstruction extends AbstractCilnstruction
{

    public CilCompInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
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
        soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind comparisonKind = instruction.getComparisonKind();
        if((right instanceof BinopExpr) && (left instanceof Constant) && (comparisonKind == soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.Equality || comparisonKind == soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.Inequality))
        {
            Value tempRight = right;
            right = left;
            left = tempRight;
        }
        if((left instanceof BinopExpr) && (right instanceof IntConstant))
        {
            IntConstant c = (IntConstant)right;
            boolean expectedValueTrue;
            if(c.value == 0)
                expectedValueTrue = false;
            else
            if(c.value == 1)
                expectedValueTrue = true;
            else
                throw new RuntimeException("Missing case for c.value");
            if(comparisonKind == soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.Inequality)
                expectedValueTrue = !expectedValueTrue;
            if(expectedValueTrue)
                return left;
            BinopExpr binop = (BinopExpr)left;
            if(left instanceof EqExpr)
                return Jimple.v().newNeExpr(binop.getOp1(), binop.getOp2());
            if(left instanceof NeExpr)
                return Jimple.v().newEqExpr(binop.getOp1(), binop.getOp2());
            if(left instanceof LtExpr)
                return Jimple.v().newGeExpr(binop.getOp1(), binop.getOp2());
            if(left instanceof LeExpr)
                return Jimple.v().newGtExpr(binop.getOp1(), binop.getOp2());
            if(left instanceof GeExpr)
                return Jimple.v().newLtExpr(binop.getOp1(), binop.getOp2());
            if(left instanceof GtExpr)
                return Jimple.v().newLeExpr(binop.getOp1(), binop.getOp2());
            else
                return null;
        }
        static class _cls1
        {

            static final int $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlComparisonKind[];

            static 
            {
                $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlComparisonKind = new int[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.values().length];
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlComparisonKind[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.Equality.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlComparisonKind[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.Inequality.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlComparisonKind[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.LessThan.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlComparisonKind[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.LessThanOrEqual.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlComparisonKind[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.GreaterThan.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlComparisonKind[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind.GreaterThanOrEqual.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
            }
        }

        switch(_cls1..SwitchMap.soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlComparisonKind[comparisonKind.ordinal()])
        {
        case 1: // '\001'
            return Jimple.v().newEqExpr(left, right);

        case 2: // '\002'
            return Jimple.v().newNeExpr(left, right);

        case 3: // '\003'
            return Jimple.v().newLtExpr(left, right);

        case 4: // '\004'
            return Jimple.v().newLeExpr(left, right);

        case 5: // '\005'
            return Jimple.v().newGtExpr(left, right);

        case 6: // '\006'
            return Jimple.v().newGeExpr(left, right);
        }
        return null;
    }
}
