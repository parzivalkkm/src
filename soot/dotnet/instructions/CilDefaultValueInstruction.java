// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilDefaultValueInstruction.java

package soot.dotnet.instructions;

import java.util.ArrayList;
import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractNewObjInstanceInstruction, CilBlock

public class CilDefaultValueInstruction extends AbstractNewObjInstanceInstruction
{

    public CilDefaultValueInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        SootClass clazz = Scene.v().getSootClass(instruction.getType().getFullname());
        soot.jimple.NewExpr newExpr = Jimple.v().newNewExpr(clazz.getType());
        methodRef = Scene.v().makeConstructorRef(clazz, new ArrayList());
        listOfArgs = new ArrayList();
        return newExpr;
    }
}
