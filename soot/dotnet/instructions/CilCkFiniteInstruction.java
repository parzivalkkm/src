// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilCkFiniteInstruction.java

package soot.dotnet.instructions;

import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.DoubleConstant;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstructionFactory, CilInstruction, CilBlock

public class CilCkFiniteInstruction extends AbstractCilnstruction
{

    public CilCkFiniteInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getArgument(), dotnetBody, cilBlock);
        Value argument = cilExpr.jimplifyExpr(jb);
        DoubleConstant posInfinity = DoubleConstant.v((1.0D / 0.0D));
        DoubleConstant negInfinity = DoubleConstant.v((-1.0D / 0.0D));
        soot.jimple.EqExpr eqPosInfExpr = Jimple.v().newEqExpr(argument, posInfinity);
        soot.jimple.EqExpr eqNegInfExpr = Jimple.v().newEqExpr(argument, negInfinity);
        soot.jimple.NeExpr eqNaNExpr = Jimple.v().newNeExpr(argument, argument);
        SootClass exceptionClass = Scene.v().getSootClass("System.ArithmeticException");
        soot.Local tmpLocalVar = dotnetBody.variableManager.localGenerator.generateLocal(exceptionClass.getType());
        soot.jimple.ThrowStmt throwStmt = Jimple.v().newThrowStmt(tmpLocalVar);
        jb.getUnits().add(Jimple.v().newIfStmt(eqPosInfExpr, throwStmt));
        jb.getUnits().add(Jimple.v().newIfStmt(eqNegInfExpr, throwStmt));
        jb.getUnits().add(Jimple.v().newIfStmt(eqNaNExpr, throwStmt));
        soot.jimple.NopStmt nopStmt = Jimple.v().newNopStmt();
        jb.getUnits().add(Jimple.v().newGotoStmt(nopStmt));
        jb.getUnits().add(throwStmt);
        jb.getUnits().add(nopStmt);
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
