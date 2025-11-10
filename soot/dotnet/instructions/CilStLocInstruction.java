// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilStLocInstruction.java

package soot.dotnet.instructions;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.AssignStmt;
import soot.jimple.Jimple;
import soot.toolkits.scalar.Pair;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilIsInstInstruction, CilLdElemaInstruction, CilCallVirtInstruction, 
//            AbstractNewObjInstanceInstruction, CilInstruction, CilInstructionFactory, CilBlock

public class CilStLocInstruction extends AbstractCilnstruction
{

    public CilStLocInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getValueInstruction(), dotnetBody, cilBlock);
        Value value = cilExpr.jimplifyExpr(jb);
        if(cilExpr instanceof CilIsInstInstruction)
        {
            CilIsInstInstruction isInst = (CilIsInstInstruction)cilExpr;
            Local variable = dotnetBody.variableManager.addOrGetVariable(instruction.getVariable(), jb);
            isInst.resolveRewritingIsInst(jb, variable, value);
            return;
        }
        if((cilExpr instanceof CilLdElemaInstruction) && ((CilLdElemaInstruction)cilExpr).isMultiArrayRef())
        {
            CilLdElemaInstruction newArrInstruction = (CilLdElemaInstruction)cilExpr;
            value = newArrInstruction.resolveRewriteMultiArrAccess(jb);
        }
        Local variable = dotnetBody.variableManager.addOrGetVariable(instruction.getVariable(), value.getType(), jb);
        if(cilExpr instanceof CilCallVirtInstruction)
        {
            List locals = ((CilCallVirtInstruction)cilExpr).getLocalsToCastForCall();
            if(locals.size() != 0)
            {
                AssignStmt assignStmt;
                for(Iterator iterator = locals.iterator(); iterator.hasNext(); jb.getUnits().add(assignStmt))
                {
                    Pair pair = (Pair)iterator.next();
                    soot.jimple.CastExpr castExpr = Jimple.v().newCastExpr((Value)pair.getO1(), ((Local)pair.getO2()).getType());
                    assignStmt = Jimple.v().newAssignStmt((Value)pair.getO2(), castExpr);
                }

            }
        }
        if((value instanceof Local) && !variable.getType().toString().equals(value.getType().toString()) && dotnetBody.variableManager.localsToCastContains(((Local)value).getName()))
            value = Jimple.v().newCastExpr(value, variable.getType());
        if((value instanceof Local) && value.getType().toString().equals("System.Object") && !variable.getType().toString().equals("System.Object"))
            value = Jimple.v().newCastExpr(value, variable.getType());
        AssignStmt astm = Jimple.v().newAssignStmt(variable, value);
        jb.getUnits().add(astm);
        if(cilExpr instanceof AbstractNewObjInstanceInstruction)
            ((AbstractNewObjInstanceInstruction)cilExpr).resolveCallConstructorBody(jb, variable);
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
