// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilIfInstruction.java

package soot.dotnet.instructions;

import java.util.HashMap;
import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.*;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.*;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilLeaveInstruction, CilInstruction, CilInstructionFactory, 
//            CilBlock, CilBlockContainer

public class CilIfInstruction extends AbstractCilnstruction
{

    public CilIfInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getCondition(), dotnetBody, cilBlock);
        Value condition = cilExpr.jimplifyExpr(jb);
        Value eqExpr;
        if(condition instanceof ConditionExpr)
        {
            eqExpr = condition;
        } else
        {
            soot.Local tmpLocalCond = dotnetBody.variableManager.localGenerator.generateLocal(condition.getType());
            jb.getUnits().add(Jimple.v().newAssignStmt(tmpLocalCond, condition));
            eqExpr = Jimple.v().newEqExpr(tmpLocalCond, IntConstant.v(1));
        }
        CilInstruction trueInstruction = CilInstructionFactory.fromInstructionMsg(instruction.getTrueInst(), dotnetBody, cilBlock);
        Unit trueInstruct = Jimple.v().newNopStmt();
        IfStmt ifStmt = Jimple.v().newIfStmt(eqExpr, trueInstruct);
        jb.getUnits().add(ifStmt);
        String target = (trueInstruction instanceof CilLeaveInstruction) ? "RETURNLEAVE" : instruction.getTrueInst().getTargetLabel();
        cilBlock.getDeclaredBlockContainer().blockEntryPointsManager.gotoTargetsInBody.put(trueInstruct, target);
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
