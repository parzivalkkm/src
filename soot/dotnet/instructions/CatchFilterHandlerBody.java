// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CatchFilterHandlerBody.java

package soot.dotnet.instructions;

import java.util.ArrayList;
import java.util.Iterator;
import soot.*;
import soot.dotnet.members.method.BlockEntryPointsManager;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.*;
import soot.util.Chain;

// Referenced classes of package soot.dotnet.instructions:
//            CilBlockContainer

public class CatchFilterHandlerBody
{

    public CatchFilterHandlerBody(DotnetBody dotnetBody, soot.dotnet.proto.ProtoIlInstructions.IlTryCatchHandlerMsg handlerMsg, Local exceptionVar, Unit nopStmtEnd)
    {
        this.dotnetBody = dotnetBody;
        this.handlerMsg = handlerMsg;
        this.exceptionVar = exceptionVar;
        this.nopStmtEnd = nopStmtEnd;
    }

    public Body getFilterHandlerBody(Value generalExceptionVariable)
    {
        Body jb = new JimpleBody();
        AssignStmt assignStmt = Jimple.v().newAssignStmt(exceptionVar, generalExceptionVariable);
        jb.getUnits().add(assignStmt);
        NopStmt filterCondFalseNop = Jimple.v().newNopStmt();
        CilBlockContainer handlerFilterContainerBlock = new CilBlockContainer(handlerMsg.getFilter(), dotnetBody, CilBlockContainer.BlockContainerKind.CATCH_FILTER);
        Body handlerFilterContainerBlockBody = handlerFilterContainerBlock.jimplify();
        CilBlockContainer handlerBlock = new CilBlockContainer(handlerMsg.getBody(), dotnetBody, CilBlockContainer.BlockContainerKind.CATCH_HANDLER);
        Body handlerBody = handlerBlock.jimplify();
        ArrayList tmpToInsert = new ArrayList();
        Iterator iterator = handlerFilterContainerBlockBody.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit unit = (Unit)iterator.next();
            if(unit instanceof ReturnStmt)
                tmpToInsert.add(unit);
        } while(true);
        Unit returnStmt;
        soot.jimple.IfStmt ifRetCondStmt;
        for(Iterator iterator1 = tmpToInsert.iterator(); iterator1.hasNext(); dotnetBody.blockEntryPointsManager.swapGotoEntryUnit(ifRetCondStmt, returnStmt))
        {
            returnStmt = (Unit)iterator1.next();
            Value returnValue = ((ReturnStmt)returnStmt).getOp();
            soot.jimple.ConditionExpr cond = Jimple.v().newEqExpr(returnValue, IntConstant.v(0));
            ifRetCondStmt = Jimple.v().newIfStmt(cond, filterCondFalseNop);
            soot.jimple.GotoStmt gotoHandlerBodyCondTrueStmt = Jimple.v().newGotoStmt(handlerBody.getUnits().getFirst());
            handlerFilterContainerBlockBody.getUnits().insertAfter(gotoHandlerBodyCondTrueStmt, returnStmt);
            handlerFilterContainerBlockBody.getUnits().swapWith(returnStmt, ifRetCondStmt);
        }

        jb.getUnits().addAll(handlerFilterContainerBlockBody.getUnits());
        if(lastStmtIsNotReturn(handlerBody))
            handlerBody.getUnits().add(Jimple.v().newGotoStmt(nopStmtEnd));
        jb.getLocals().addAll(handlerBody.getLocals());
        jb.getUnits().addAll(handlerBody.getUnits());
        jb.getTraps().addAll(handlerBody.getTraps());
        jb.getUnits().add(filterCondFalseNop);
        return jb;
    }

    private static boolean lastStmtIsNotReturn(Body jb)
    {
        return !isExitStmt(jb.getUnits().getLast());
    }

    private static boolean isExitStmt(Unit unit)
    {
        return (unit instanceof ReturnStmt) || (unit instanceof ReturnVoidStmt) || (unit instanceof ThrowStmt);
    }

    private final soot.dotnet.proto.ProtoIlInstructions.IlTryCatchHandlerMsg handlerMsg;
    private final Local exceptionVar;
    private final Unit nopStmtEnd;
    private final DotnetBody dotnetBody;
}
