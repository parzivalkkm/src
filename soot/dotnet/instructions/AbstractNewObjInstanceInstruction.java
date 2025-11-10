// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNewObjInstanceInstruction.java

package soot.dotnet.instructions;

import java.util.List;
import soot.*;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlock

public abstract class AbstractNewObjInstanceInstruction extends AbstractCilnstruction
{

    public AbstractNewObjInstanceInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public SootMethodRef getMethodRef()
    {
        return methodRef;
    }

    public List getListOfArgs()
    {
        return listOfArgs;
    }

    public void resolveCallConstructorBody(Body jb, Local variableObject)
    {
        soot.jimple.SpecialInvokeExpr specialInvokeExpr = Jimple.v().newSpecialInvokeExpr(variableObject, getMethodRef(), getListOfArgs());
        soot.jimple.InvokeStmt invokeStmt = Jimple.v().newInvokeStmt(specialInvokeExpr);
        jb.getUnits().add(invokeStmt);
    }

    protected SootMethodRef methodRef;
    protected List listOfArgs;
}
