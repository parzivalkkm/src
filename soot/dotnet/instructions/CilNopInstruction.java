// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilNopInstruction.java

package soot.dotnet.instructions;

import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlock

public class CilNopInstruction extends AbstractCilnstruction
{

    public CilNopInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        soot.jimple.NopStmt nopStmt = Jimple.v().newNopStmt();
        jb.getUnits().add(nopStmt);
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
