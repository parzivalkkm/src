// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilBlock.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.BlockEntryPointsManager;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;
import soot.util.Chain;

// Referenced classes of package soot.dotnet.instructions:
//            CilInstruction, CilInstructionFactory, CilBlockContainer

public class CilBlock
    implements CilInstruction
{

    public CilBlockContainer getDeclaredBlockContainer()
    {
        return blockContainer;
    }

    public CilBlock(soot.dotnet.proto.ProtoIlInstructions.IlBlock block, DotnetBody dotnetBody, CilBlockContainer blockContainer)
    {
        entryUnit = null;
        this.block = block;
        this.dotnetBody = dotnetBody;
        this.blockContainer = blockContainer;
    }

    public void jimplify(Body jb)
    {
        boolean setBlockGotoStmt = false;
        Body jbTmp = Jimple.v().newBody();
        jbTmp.setMethod(new SootMethod("", new ArrayList(), RefType.v("")));
        Iterator iterator = block.getListOfIlInstructionsList().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction = (soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg)iterator.next();
            CilInstruction cilInstruction = CilInstructionFactory.fromInstructionMsg(instruction, dotnetBody, this);
            cilInstruction.jimplify(jbTmp);
            if(!setBlockGotoStmt && jbTmp.getUnits().size() != 0)
            {
                setBlockGotoStmt = true;
                entryUnit = jbTmp.getUnits().getFirst();
                dotnetBody.blockEntryPointsManager.putBlockEntryPoint(getBlockName(), entryUnit);
                blockContainer.blockEntryPointsManager.putBlockEntryPoint(getBlockName(), entryUnit);
            }
        } while(true);
        if(jbTmp.getUnits().size() != 0)
        {
            dotnetBody.blockEntryPointsManager.putBlockEntryPoint((new StringBuilder()).append("END_").append(getBlockName()).toString(), jbTmp.getUnits().getLast());
            blockContainer.blockEntryPointsManager.putBlockEntryPoint((new StringBuilder()).append("END_").append(getBlockName()).toString(), entryUnit);
        }
        jb.getUnits().addAll(jbTmp.getUnits());
        jb.getLocals().addAll(jbTmp.getLocals());
        jb.getTraps().addAll(jbTmp.getTraps());
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException();
    }

    public String getBlockName()
    {
        return block.getBlockName();
    }

    public Unit getEntryUnit()
    {
        if(entryUnit == null)
            throw new RuntimeException("getEntryUnit() was called before jimplifying!");
        else
            return entryUnit;
    }

    private final soot.dotnet.proto.ProtoIlInstructions.IlBlock block;
    private final DotnetBody dotnetBody;
    private final CilBlockContainer blockContainer;
    private Unit entryUnit;
}
