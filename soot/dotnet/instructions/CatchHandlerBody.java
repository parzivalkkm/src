// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CatchHandlerBody.java

package soot.dotnet.instructions;

import java.util.List;
import soot.*;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.*;
import soot.util.Chain;

// Referenced classes of package soot.dotnet.instructions:
//            CilBlockContainer

public class CatchHandlerBody
{

    public CatchHandlerBody(Local exceptionVariable, soot.dotnet.proto.ProtoIlInstructions.IlTryCatchHandlerMsg handlerMsg, DotnetBody dotnetBody, Body tryBody, Unit exceptionIdentityStmt, List nopsToReplaceWithGoto)
    {
        this.exceptionVariable = exceptionVariable;
        this.handlerMsg = handlerMsg;
        this.dotnetBody = dotnetBody;
        this.tryBody = tryBody;
        this.exceptionIdentityStmt = exceptionIdentityStmt;
        this.nopsToReplaceWithGoto = nopsToReplaceWithGoto;
    }

    public Local getExceptionVariable()
    {
        return exceptionVariable;
    }

    public Body getBody()
    {
        Body jb = new JimpleBody();
        Unit excStmt = Jimple.v().newIdentityStmt(exceptionVariable, Jimple.v().newCaughtExceptionRef());
        jb.getUnits().add(excStmt);
        CilBlockContainer handlerBlock = new CilBlockContainer(handlerMsg.getBody(), dotnetBody, CilBlockContainer.BlockContainerKind.CATCH_HANDLER);
        Body handlerBody = handlerBlock.jimplify();
        if(lastStmtIsNotReturn(handlerBody))
        {
            soot.jimple.NopStmt nopStmt = Jimple.v().newNopStmt();
            handlerBody.getUnits().add(nopStmt);
            nopsToReplaceWithGoto.add(nopStmt);
        }
        jb.getLocals().addAll(handlerBody.getLocals());
        jb.getUnits().addAll(handlerBody.getUnits());
        jb.getTraps().addAll(handlerBody.getTraps());
        soot.Trap trap = Jimple.v().newTrap(Scene.v().getSootClass(exceptionVariable.getType().toString()), tryBody.getUnits().getFirst(), tryBody.getUnits().getLast(), excStmt);
        jb.getTraps().add(trap);
        soot.Trap trapCatchThrow = Jimple.v().newTrap(exceptionClass, excStmt, handlerBody.getUnits().getLast(), exceptionIdentityStmt);
        jb.getTraps().add(trapCatchThrow);
        return jb;
    }

    private boolean lastStmtIsNotReturn(Body handlerBody)
    {
        if(handlerBody.getUnits().size() == 0)
            return true;
        else
            return !isExitStmt(handlerBody.getUnits().getLast());
    }

    private static boolean isExitStmt(Unit unit)
    {
        return (unit instanceof ReturnStmt) || (unit instanceof ReturnVoidStmt) || (unit instanceof ThrowStmt);
    }

    private final Local exceptionVariable;
    private final soot.dotnet.proto.ProtoIlInstructions.IlTryCatchHandlerMsg handlerMsg;
    private final DotnetBody dotnetBody;
    private final SootClass exceptionClass = Scene.v().getSootClass("System.Exception");
    private final Body tryBody;
    private final Unit exceptionIdentityStmt;
    private final List nopsToReplaceWithGoto;
}
