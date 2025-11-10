// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilLeaveInstruction.java

package soot.dotnet.instructions;

import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, AbstractNewObjInstanceInstruction, CilInstruction, CilInstructionFactory, 
//            CilBlock

public class CilLeaveInstruction extends AbstractCilnstruction
{

    public CilLeaveInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        if(instruction.getValueInstruction().getOpCode().equals(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.NOP))
        {
            jb.getUnits().add(Jimple.v().newReturnVoidStmt());
        } else
        {
            CilInstruction cilValueExpr = CilInstructionFactory.fromInstructionMsg(instruction.getValueInstruction(), dotnetBody, cilBlock);
            Value value = cilValueExpr.jimplifyExpr(jb);
            if(cilValueExpr instanceof AbstractNewObjInstanceInstruction)
            {
                soot.Local tmpVariable = dotnetBody.variableManager.localGenerator.generateLocal(value.getType());
                soot.jimple.AssignStmt assignStmt = Jimple.v().newAssignStmt(tmpVariable, value);
                jb.getUnits().add(assignStmt);
                ((AbstractNewObjInstanceInstruction)cilValueExpr).resolveCallConstructorBody(jb, tmpVariable);
                soot.jimple.ReturnStmt ret = Jimple.v().newReturnStmt(tmpVariable);
                jb.getUnits().add(ret);
                return;
            }
            if(!(value instanceof Immediate))
            {
                soot.Local tmpVariable = dotnetBody.variableManager.localGenerator.generateLocal(value.getType());
                soot.jimple.AssignStmt assignStmt = Jimple.v().newAssignStmt(tmpVariable, value);
                jb.getUnits().add(assignStmt);
                soot.jimple.ReturnStmt ret = Jimple.v().newReturnStmt(tmpVariable);
                jb.getUnits().add(ret);
                return;
            }
            soot.jimple.ReturnStmt ret = Jimple.v().newReturnStmt(value);
            jb.getUnits().add(ret);
        }
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
