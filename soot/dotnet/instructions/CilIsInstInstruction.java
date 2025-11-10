// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilIsInstInstruction.java

package soot.dotnet.instructions;

import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetBasicTypes;
import soot.dotnet.types.DotnetTypeFactory;
import soot.jimple.*;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstructionFactory, CilInstruction, CilBlock

public class CilIsInstInstruction extends AbstractCilnstruction
{

    public CilIsInstInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        String type = instruction.getType().getFullname();
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getArgument(), dotnetBody, cilBlock);
        Value argument = cilExpr.jimplifyExpr(jb);
        return Jimple.v().newInstanceOfExpr(argument, DotnetTypeFactory.toSootType(type));
    }

    public void resolveRewritingIsInst(Body jb, Local variable, Value instanceOfExpr)
    {
        Local local = dotnetBody.variableManager.localGenerator.generateLocal(DotnetTypeFactory.toSootType("System.Boolean"));
        soot.jimple.AssignStmt assignInstanceOfStmt = Jimple.v().newAssignStmt(local, instanceOfExpr);
        soot.jimple.NopStmt nopStmt = Jimple.v().newNopStmt();
        soot.jimple.AssignStmt assignIfTrueStmt = Jimple.v().newAssignStmt(variable, ((InstanceOfExpr)instanceOfExpr).getOp());
        soot.jimple.AssignStmt assignIfFalseStmt = Jimple.v().newAssignStmt(variable, NullConstant.v());
        soot.jimple.IfStmt ifStmt = Jimple.v().newIfStmt(Jimple.v().newEqExpr(local, IntConstant.v(1)), assignIfTrueStmt);
        soot.jimple.GotoStmt gotoStmt = Jimple.v().newGotoStmt(nopStmt);
        jb.getUnits().add(assignInstanceOfStmt);
        jb.getUnits().add(ifStmt);
        jb.getUnits().add(assignIfFalseStmt);
        jb.getUnits().add(gotoStmt);
        jb.getUnits().add(assignIfTrueStmt);
        jb.getUnits().add(nopStmt);
        dotnetBody.variableManager.addLocalsToCast(variable.getName());
    }
}
