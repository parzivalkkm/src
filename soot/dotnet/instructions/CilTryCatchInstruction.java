// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilTryCatchInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.members.method.DotnetBodyVariableManager;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.Jimple;
import soot.jimple.NopStmt;
import soot.util.Chain;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlockContainer, CatchFilterHandlerBody, CatchHandlerBody, 
//            CilBlock

public class CilTryCatchInstruction extends AbstractCilnstruction
{

    public CilTryCatchInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        List nopsToReplaceWithGoto = new ArrayList();
        SootClass exceptionClass = Scene.v().getSootClass("System.Exception");
        NopStmt gotoEndTryCatchBlockNop = Jimple.v().newNopStmt();
        CilBlockContainer tryContainer = new CilBlockContainer(instruction.getTryBlock(), dotnetBody, CilBlockContainer.BlockContainerKind.TRY);
        Body tryContainerBlock = tryContainer.jimplify();
        if(CilBlockContainer.LastStmtIsNotReturn(tryContainerBlock))
        {
            NopStmt nopStmt = Jimple.v().newNopStmt();
            tryContainerBlock.getUnits().add(nopStmt);
            nopsToReplaceWithGoto.add(nopStmt);
        }
        jb.getLocals().addAll(tryContainerBlock.getLocals());
        jb.getUnits().addAll(tryContainerBlock.getUnits());
        jb.getTraps().addAll(tryContainerBlock.getTraps());
        Local uncaughtExceptionVar = dotnetBody.variableManager.localGenerator.generateLocal(exceptionClass.getType());
        Unit exceptionIdentityStmt = Jimple.v().newIdentityStmt(uncaughtExceptionVar, Jimple.v().newCaughtExceptionRef());
        List protoHandlersList = instruction.getHandlersList();
        List handlersWithFilterList = new ArrayList();
        List handlersList = new ArrayList();
        CatchHandlerBody systemExceptionHandler = null;
        Iterator iterator = protoHandlersList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            soot.dotnet.proto.ProtoIlInstructions.IlTryCatchHandlerMsg handlerMsg = (soot.dotnet.proto.ProtoIlInstructions.IlTryCatchHandlerMsg)iterator.next();
            Local exceptionVar = dotnetBody.variableManager.addOrGetVariable(handlerMsg.getVariable(), jb);
            if(handlerMsg.getHasFilter())
            {
                CatchFilterHandlerBody filterHandler = new CatchFilterHandlerBody(dotnetBody, handlerMsg, exceptionVar, gotoEndTryCatchBlockNop);
                handlersWithFilterList.add(filterHandler);
            } else
            {
                CatchHandlerBody handler = new CatchHandlerBody(exceptionVar, handlerMsg, dotnetBody, tryContainerBlock, exceptionIdentityStmt, nopsToReplaceWithGoto);
                handlersList.add(handler);
                if(handlerMsg.getVariable().getType().getFullname().equals("System.Exception"))
                    systemExceptionHandler = handler;
            }
        } while(true);
        Body body;
        for(Iterator iterator1 = handlersList.iterator(); iterator1.hasNext(); jb.getTraps().addAll(body.getTraps()))
        {
            CatchHandlerBody handlerBody = (CatchHandlerBody)iterator1.next();
            body = handlerBody.getBody();
            if(handlerBody == systemExceptionHandler)
            {
                Map tmpTrapEnds = new HashMap();
                Trap trap;
                for(Iterator iterator4 = body.getTraps().iterator(); iterator4.hasNext(); tmpTrapEnds.put(trap, trap.getEndUnit()))
                    trap = (Trap)iterator4.next();

                Body filterHandlerBody;
                for(Iterator iterator5 = handlersWithFilterList.iterator(); iterator5.hasNext(); body.getTraps().addAll(filterHandlerBody.getTraps()))
                {
                    CatchFilterHandlerBody filterHandler = (CatchFilterHandlerBody)iterator5.next();
                    Local eVar = systemExceptionHandler.getExceptionVariable();
                    filterHandlerBody = filterHandler.getFilterHandlerBody(eVar);
                    body.getUnits().insertAfter(filterHandlerBody.getUnits(), body.getUnits().getFirst());
                }

                java.util.Map.Entry trapMap;
                for(Iterator iterator6 = tmpTrapEnds.entrySet().iterator(); iterator6.hasNext(); ((Trap)trapMap.getKey()).setEndUnit((Unit)trapMap.getValue()))
                    trapMap = (java.util.Map.Entry)iterator6.next();

            }
            jb.getUnits().addAll(body.getUnits());
        }

        if(systemExceptionHandler == null)
            jb.getTraps().add(Jimple.v().newTrap(exceptionClass, tryContainerBlock.getUnits().getFirst(), tryContainerBlock.getUnits().getLast(), exceptionIdentityStmt));
        jb.getUnits().add(exceptionIdentityStmt);
        if(systemExceptionHandler == null)
        {
            Body filterHandlerBody;
            for(Iterator iterator2 = handlersWithFilterList.iterator(); iterator2.hasNext(); jb.getTraps().addAll(filterHandlerBody.getTraps()))
            {
                CatchFilterHandlerBody filterHandler = (CatchFilterHandlerBody)iterator2.next();
                filterHandlerBody = filterHandler.getFilterHandlerBody(uncaughtExceptionVar);
                jb.getUnits().addAll(filterHandlerBody.getUnits());
            }

        }
        jb.getUnits().add(Jimple.v().newThrowStmt(uncaughtExceptionVar));
        jb.getUnits().add(gotoEndTryCatchBlockNop);
        Unit nop;
        soot.jimple.GotoStmt gotoStmt;
        for(Iterator iterator3 = nopsToReplaceWithGoto.iterator(); iterator3.hasNext(); jb.getUnits().swapWith(nop, gotoStmt))
        {
            nop = (Unit)iterator3.next();
            gotoStmt = Jimple.v().newGotoStmt(gotoEndTryCatchBlockNop);
        }

    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
