// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilStObjInstruction.java

package soot.dotnet.instructions;

import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.DotnetMethod;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.*;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, AbstractNewObjInstanceInstruction, CilInstruction, CilInstructionFactory, 
//            CilBlock

public class CilStObjInstruction extends AbstractCilnstruction
{

    public CilStObjInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        CilInstruction cilTargetExpr = CilInstructionFactory.fromInstructionMsg(instruction.getTarget(), dotnetBody, cilBlock);
        Value target = cilTargetExpr.jimplifyExpr(jb);
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getValueInstruction(), dotnetBody, cilBlock);
        Value value = cilExpr.jimplifyExpr(jb);
        if((value instanceof Local) && !target.getType().toString().equals(value.getType().toString()) && value.getType().toString().equals("System.Object") && !target.getType().toString().equals("System.Object"))
            value = Jimple.v().newCastExpr(value, target.getType());
        if((value instanceof CastExpr) && !(target instanceof Local))
        {
            Local generatedLocal = dotnetBody.variableManager.localGenerator.generateLocal(target.getType());
            AssignStmt assignStmt = Jimple.v().newAssignStmt(generatedLocal, value);
            jb.getUnits().add(assignStmt);
            value = generatedLocal;
        }
        AssignStmt astm = Jimple.v().newAssignStmt(target, value);
        jb.getUnits().add(astm);
        if(cilExpr instanceof AbstractNewObjInstanceInstruction)
        {
            if(!(target instanceof Local))
                throw new RuntimeException((new StringBuilder()).append("STOBJ: The given target is not a local! The value is: ").append(target.toString()).append(" of type ").append(target.getType()).append("! The resolving method body is: ").append(dotnetBody.getDotnetMethodSig().getSootMethodSignature().getSignature()).toString());
            ((AbstractNewObjInstanceInstruction)cilExpr).resolveCallConstructorBody(jb, (Local)target);
        }
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
