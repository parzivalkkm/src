// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilTryFaultInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.util.Chain;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilBlockContainer, CilBlock

public class CilTryFaultInstruction extends AbstractCilnstruction
{

    public CilTryFaultInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        CilBlockContainer tryContainer = new CilBlockContainer(instruction.getTryBlock(), dotnetBody, CilBlockContainer.BlockContainerKind.TRY);
        Body tryContainerBlock = tryContainer.jimplify();
        CilBlockContainer faultBlockContainer = new CilBlockContainer(instruction.getFaultBlock(), dotnetBody, CilBlockContainer.BlockContainerKind.FAULT);
        Body faultBlockContainerBody = faultBlockContainer.jimplify();
        tryContainerBlock.getLocals().addAll(faultBlockContainerBody.getLocals());
        Map tmpTrapEnds = new HashMap();
        Iterator iterator1 = tryContainerBlock.getTraps().iterator();
        if(iterator1.hasNext())
        {
            Trap trap = (Trap)iterator1.next();
            tmpTrapEnds.put(trap, trap.getEndUnit());
            Unit handlerUnit = trap.getHandlerUnit();
            Iterator iterator = tryContainerBlock.getUnits().iterator(handlerUnit);
            ArrayList tmpUnits = new ArrayList();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit next = (Unit)iterator.next();
                if(CilBlockContainer.isExitStmt(next))
                    tmpUnits.add(next);
            } while(true);
            Body cloneFaultBlock;
            for(Iterator iterator3 = tmpUnits.iterator(); iterator3.hasNext(); tryContainerBlock.getTraps().addAll(cloneFaultBlock.getTraps()))
            {
                Unit unit = (Unit)iterator3.next();
                faultBlockContainerBody.setMethod(new SootMethod("", new ArrayList(), RefType.v("")));
                cloneFaultBlock = (Body)faultBlockContainerBody.clone(true);
                tryContainerBlock.getUnits().insertBefore(cloneFaultBlock.getUnits(), unit);
            }

        }
        java.util.Map.Entry trapMap;
        for(Iterator iterator2 = tmpTrapEnds.entrySet().iterator(); iterator2.hasNext(); ((Trap)trapMap.getKey()).setEndUnit((Unit)trapMap.getValue()))
            trapMap = (java.util.Map.Entry)iterator2.next();

        jb.getLocals().addAll(tryContainerBlock.getLocals());
        jb.getUnits().addAll(tryContainerBlock.getUnits());
        jb.getTraps().addAll(tryContainerBlock.getTraps());
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
