// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilLdLenInstruction.java

package soot.dotnet.instructions;

import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstruction, CilInstructionFactory, CilBlock

public class CilLdLenInstruction extends AbstractCilnstruction
{

    public CilLdLenInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getArray(), dotnetBody, cilBlock);
        Value arr = cilExpr.jimplifyExpr(jb);
        if(!(arr instanceof Immediate))
            throw new RuntimeException("LdLen: Given value is no Immediate!");
        else
            return Jimple.v().newLengthExpr(arr);
    }
}
