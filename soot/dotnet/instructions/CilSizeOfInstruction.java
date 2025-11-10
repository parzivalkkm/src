// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilSizeOfInstruction.java

package soot.dotnet.instructions;

import java.util.Collections;
import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.soot.DotnetClassConstant;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlock

public class CilSizeOfInstruction extends AbstractCilnstruction
{

    public CilSizeOfInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        String typeName = instruction.getType().getFullname();
        soot.SootClass clazz = Scene.v().getSootClass("System.Runtime.InteropServices.Marshal");
        soot.SootMethodRef methodRef = Scene.v().makeMethodRef(clazz, "SizeOf", Collections.singletonList(Scene.v().getRefType("System.Object")), IntType.v(), true);
        return Jimple.v().newStaticInvokeExpr(methodRef, DotnetClassConstant.v(typeName));
    }
}
