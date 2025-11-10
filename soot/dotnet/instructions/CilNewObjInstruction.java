// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilNewObjInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetTypeFactory;
import soot.jimple.Jimple;
import soot.jimple.NewExpr;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractNewObjInstanceInstruction, CilBlock

public class CilNewObjInstruction extends AbstractNewObjInstanceInstruction
{

    public CilNewObjInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body body)
    {
    }

    public Value jimplifyExpr(Body jb)
    {
        if(!instruction.hasMethod())
            throw new RuntimeException("NewObj: There is no method information in the method definiton!");
        SootClass clazz = Scene.v().getSootClass(instruction.getMethod().getDeclaringType().getFullname());
        NewExpr newExpr = Jimple.v().newNewExpr(clazz.getType());
        ArrayList argsVariables = new ArrayList();
        ArrayList argsTypes = new ArrayList();
        soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg a;
        for(Iterator iterator = instruction.getArgumentsList().iterator(); iterator.hasNext(); argsTypes.add(DotnetTypeFactory.toSootType(a.getVariable().getType().getFullname())))
        {
            a = (soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg)iterator.next();
            argsVariables.add(dotnetBody.variableManager.addOrGetVariable(a.getVariable(), jb));
        }

        methodRef = Scene.v().makeConstructorRef(clazz, argsTypes);
        listOfArgs = argsVariables;
        return newExpr;
    }
}
