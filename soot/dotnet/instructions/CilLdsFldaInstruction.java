// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilLdsFldaInstruction.java

package soot.dotnet.instructions;

import soot.*;
import soot.dotnet.exceptions.NoStatementInstructionException;
import soot.dotnet.members.AbstractDotnetMember;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetTypeFactory;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlock

public class CilLdsFldaInstruction extends AbstractCilnstruction
{

    public CilLdsFldaInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        throw new NoStatementInstructionException(instruction);
    }

    public Value jimplifyExpr(Body jb)
    {
        SootClass declaringClass = SootResolver.v().makeClassRef(instruction.getField().getDeclaringType().getFullname());
        Value rewriteField = AbstractDotnetMember.checkRewriteCilSpecificMember(declaringClass, instruction.getField().getName());
        if(rewriteField != null)
        {
            return rewriteField;
        } else
        {
            soot.SootFieldRef fieldRef = Scene.v().makeFieldRef(declaringClass, instruction.getField().getName(), DotnetTypeFactory.toSootType(instruction.getField().getType()), true);
            return Jimple.v().newStaticFieldRef(fieldRef);
        }
    }
}
