// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilNewArrInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetTypeFactory;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstruction, CilInstructionFactory, CilBlock

public class CilNewArrInstruction extends AbstractCilnstruction
{

    public CilNewArrInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        Type type = DotnetTypeFactory.toSootType(instruction.getType().getFullname());
        List sizesOfArr = new ArrayList();
        Value val;
        for(Iterator iterator = instruction.getIndicesList().iterator(); iterator.hasNext(); sizesOfArr.add(val))
        {
            soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg index = (soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg)iterator.next();
            CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(index, dotnetBody, cilBlock);
            Value value = cilExpr.jimplifyExpr(jb);
            val = (value instanceof Immediate) ? value : DotnetBodyVariableManager.inlineLocals(value, jb);
        }

        if(sizesOfArr.size() == 1)
        {
            return Jimple.v().newNewArrayExpr(type, (Value)sizesOfArr.get(0));
        } else
        {
            ArrayType arrayType = ArrayType.v(type, sizesOfArr.size());
            return Jimple.v().newNewMultiArrayExpr(arrayType, sizesOfArr);
        }
    }
}
