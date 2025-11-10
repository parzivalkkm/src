// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilTryFinallyInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.util.Chain;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlockContainer, CilBlock

public class CilTryFinallyInstruction extends AbstractCilnstruction
{

    public CilTryFinallyInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        CilBlockContainer tryContainer = new CilBlockContainer(instruction.getTryBlock(), dotnetBody, CilBlockContainer.BlockContainerKind.TRY);
        Body tryContainerBlock = tryContainer.jimplify();
        CilBlockContainer finallyBlockContainer = new CilBlockContainer(instruction.getFinallyBlock(), dotnetBody, CilBlockContainer.BlockContainerKind.FINALLY);
        Body finallyBlockContainerBody = finallyBlockContainer.jimplify();
        tryContainerBlock.getLocals().addAll(finallyBlockContainerBody.getLocals());
        Map tmpTrapEnds = new HashMap();
        Trap trap;
        for(Iterator iterator = tryContainerBlock.getTraps().iterator(); iterator.hasNext(); tmpTrapEnds.put(trap, trap.getEndUnit()))
            trap = (Trap)iterator.next();

        ArrayList tmpUnits = new ArrayList();
        Iterator iterator1 = tryContainerBlock.getUnits().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit unit = (Unit)iterator1.next();
            if(CilBlockContainer.isExitStmt(unit))
                tmpUnits.add(unit);
        } while(true);
        Body cloneFinallyBlock;
        for(Iterator iterator2 = tmpUnits.iterator(); iterator2.hasNext(); tryContainerBlock.getTraps().addAll(cloneFinallyBlock.getTraps()))
        {
            Unit unit = (Unit)iterator2.next();
            finallyBlockContainerBody.setMethod(new SootMethod("", new ArrayList(), RefType.v("")));
            cloneFinallyBlock = (Body)finallyBlockContainerBody.clone(true);
            tryContainerBlock.getUnits().insertBefore(cloneFinallyBlock.getUnits(), unit);
        }

        java.util.Map.Entry trapMap;
        for(Iterator iterator3 = tmpTrapEnds.entrySet().iterator(); iterator3.hasNext(); ((Trap)trapMap.getKey()).setEndUnit((Unit)trapMap.getValue()))
            trapMap = (java.util.Map.Entry)iterator3.next();

        jb.getLocals().addAll(tryContainerBlock.getLocals());
        jb.getUnits().addAll(tryContainerBlock.getUnits());
        jb.getTraps().addAll(tryContainerBlock.getTraps());
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
