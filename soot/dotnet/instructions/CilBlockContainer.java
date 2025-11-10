// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilBlockContainer.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.members.method.BlockEntryPointsManager;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.*;

// Referenced classes of package soot.dotnet.instructions:
//            CilBlock, CilInstruction

public class CilBlockContainer
    implements CilInstruction
{
    public static final class BlockContainerKind extends Enum
    {

        public static BlockContainerKind[] values()
        {
            return (BlockContainerKind[])$VALUES.clone();
        }

        public static BlockContainerKind valueOf(String name)
        {
            return (BlockContainerKind)Enum.valueOf(soot/dotnet/instructions/CilBlockContainer$BlockContainerKind, name);
        }

        public static final BlockContainerKind NORMAL;
        public static final BlockContainerKind TRY;
        public static final BlockContainerKind CATCH_HANDLER;
        public static final BlockContainerKind CATCH_FILTER;
        public static final BlockContainerKind FAULT;
        public static final BlockContainerKind FINALLY;
        public static final BlockContainerKind CHILD;
        private static final BlockContainerKind $VALUES[];

        static 
        {
            NORMAL = new BlockContainerKind("NORMAL", 0);
            TRY = new BlockContainerKind("TRY", 1);
            CATCH_HANDLER = new BlockContainerKind("CATCH_HANDLER", 2);
            CATCH_FILTER = new BlockContainerKind("CATCH_FILTER", 3);
            FAULT = new BlockContainerKind("FAULT", 4);
            FINALLY = new BlockContainerKind("FINALLY", 5);
            CHILD = new BlockContainerKind("CHILD", 6);
            $VALUES = (new BlockContainerKind[] {
                NORMAL, TRY, CATCH_HANDLER, CATCH_FILTER, FAULT, FINALLY, CHILD
            });
        }

        private BlockContainerKind(String s, int i)
        {
            super(s, i);
        }
    }


    public CilBlockContainer(soot.dotnet.proto.ProtoIlInstructions.IlBlockContainerMsg blockContainer, DotnetBody dotnetBody)
    {
        this(blockContainer, dotnetBody, BlockContainerKind.NORMAL);
    }

    public CilBlockContainer(soot.dotnet.proto.ProtoIlInstructions.IlBlockContainerMsg blockContainer, DotnetBody dotnetBody, BlockContainerKind blockContainerKind)
    {
        this.blockContainer = blockContainer;
        this.dotnetBody = dotnetBody;
        this.blockContainerKind = blockContainerKind;
        blockEntryPointsManager = new BlockEntryPointsManager();
        skipBlockContainerStmt = Jimple.v().newNopStmt();
    }

    public void jimplify(Body jb)
    {
        if(blockContainer == null || blockContainer.getBlocksList().size() == 0 || ((soot.dotnet.proto.ProtoIlInstructions.IlBlock)blockContainer.getBlocksList().get(0)).getListOfIlInstructionsCount() == 0)
            return;
        CilBlock cilBlock;
        for(Iterator iterator = blockContainer.getBlocksList().iterator(); iterator.hasNext(); cilBlock.jimplify(jb))
        {
            soot.dotnet.proto.ProtoIlInstructions.IlBlock block = (soot.dotnet.proto.ProtoIlInstructions.IlBlock)iterator.next();
            cilBlock = new CilBlock(block, dotnetBody, this);
        }

        if(isChildBlockContainer())
            jb.getUnits().add(skipBlockContainerStmt);
        blockEntryPointsManager.swapGotoEntriesInJBody(jb);
    }

    public Body jimplify()
    {
        Body jbTmp = Jimple.v().newBody();
        jbTmp.setMethod(new SootMethod("", new ArrayList(), RefType.v("")));
        jimplify(jbTmp);
        return jbTmp;
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new RuntimeException((new StringBuilder()).append(getClass().getName()).append(" does not have expressions, but statements!").toString());
    }

    public static boolean LastStmtIsNotReturn(Body jb)
    {
        if(jb.getUnits().size() == 0)
            return true;
        else
            return !isExitStmt(jb.getUnits().getLast());
    }

    static boolean isExitStmt(Unit unit)
    {
        return (unit instanceof ReturnStmt) || (unit instanceof ReturnVoidStmt) || (unit instanceof ThrowStmt);
    }

    public DotnetBody getDeclaringDotnetBody()
    {
        return dotnetBody;
    }

    public boolean isChildBlockContainer()
    {
        return !getBlockContainerKind().equals(BlockContainerKind.NORMAL);
    }

    public BlockContainerKind getBlockContainerKind()
    {
        return blockContainerKind;
    }

    public Stmt getSkipBlockContainerStmt()
    {
        return skipBlockContainerStmt;
    }

    private final soot.dotnet.proto.ProtoIlInstructions.IlBlockContainerMsg blockContainer;
    private final DotnetBody dotnetBody;
    public final BlockEntryPointsManager blockEntryPointsManager;
    private final Stmt skipBlockContainerStmt;
    private final BlockContainerKind blockContainerKind;
}
