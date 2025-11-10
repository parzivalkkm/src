// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilLdElemaInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.ArrayRef;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlock, CilInstruction, CilInstructionFactory

public class CilLdElemaInstruction extends AbstractCilnstruction
{

    public CilLdElemaInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
        isMultiArrayRef = false;
        if(instruction.getIndicesCount() > 1)
            isMultiArrayRef = true;
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getArray(), dotnetBody, cilBlock);
        baseArrayLocal = cilExpr.jimplifyExpr(jb);
        if(instruction.getIndicesCount() == 1)
        {
            Value ind = CilInstructionFactory.fromInstructionMsg(instruction.getIndices(0), dotnetBody, cilBlock).jimplifyExpr(jb);
            Value index = (ind instanceof Immediate) ? ind : DotnetBodyVariableManager.inlineLocals(ind, jb);
            return Jimple.v().newArrayRef(baseArrayLocal, index);
        }
        Value index;
        for(Iterator iterator = instruction.getIndicesList().iterator(); iterator.hasNext(); indices.add(index))
        {
            soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg ind = (soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg)iterator.next();
            Value indExpr = CilInstructionFactory.fromInstructionMsg(ind, dotnetBody, cilBlock).jimplifyExpr(jb);
            index = (indExpr instanceof Immediate) ? indExpr : DotnetBodyVariableManager.inlineLocals(indExpr, jb);
        }

        return Jimple.v().newArrayRef(baseArrayLocal, (Value)indices.get(0));
    }

    public boolean isMultiArrayRef()
    {
        return isMultiArrayRef;
    }

    public Value getBaseArrayLocal()
    {
        return baseArrayLocal;
    }

    public List getIndices()
    {
        return indices;
    }

    public Value resolveRewriteMultiArrAccess(Body jb)
    {
        int size = getIndices().size();
        Local rLocalVar = null;
        for(int z = 0; z < size; z++)
        {
            ArrayRef arrayRef;
            if(z == 0)
                arrayRef = Jimple.v().newArrayRef(getBaseArrayLocal(), (Value)getIndices().get(z));
            else
                arrayRef = Jimple.v().newArrayRef(rLocalVar, (Value)getIndices().get(z));
            soot.Type arrayType = arrayRef.getType();
            Local lLocalVar = dotnetBody.variableManager.localGenerator.generateLocal(arrayType);
            soot.jimple.AssignStmt assignStmt = Jimple.v().newAssignStmt(lLocalVar, arrayRef);
            jb.getUnits().add(assignStmt);
            rLocalVar = lLocalVar;
        }

        return rLocalVar;
    }

    private boolean isMultiArrayRef;
    private final List indices = new ArrayList();
    private Value baseArrayLocal;
}
