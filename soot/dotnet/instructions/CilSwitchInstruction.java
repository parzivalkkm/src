// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilSwitchInstruction.java

package soot.dotnet.instructions;

import java.util.*;
import soot.*;
import soot.dotnet.exceptions.NoExpressionInstructionException;
import soot.dotnet.members.method.BlockEntryPointsManager;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;
import soot.jimple.Jimple;
import soot.jimple.NopStmt;

// Referenced classes of package soot.dotnet.instructions:
//            AbstractCilnstruction, CilInstruction, CilInstructionFactory, CilBlock, 
//            CilBlockContainer

public class CilSwitchInstruction extends AbstractCilnstruction
{

    public CilSwitchInstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        super(instruction, dotnetBody, cilBlock);
    }

    public void jimplify(Body jb)
    {
        CilInstruction cilExpr = CilInstructionFactory.fromInstructionMsg(instruction.getKeyInstr(), dotnetBody, cilBlock);
        Value key = cilExpr.jimplifyExpr(jb);
        int lowIndex = (int)instruction.getSwitchSections(0).getLabel();
        int highIndex = (int)instruction.getSwitchSections(instruction.getSwitchSectionsCount() - 1).getLabel();
        Unit defaultInstruct = Jimple.v().newNopStmt();
        static class _cls1
        {

            static final int $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[];

            static 
            {
                $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode = new int[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.values().length];
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.BRANCH.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LEAVE.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
            }
        }

        switch(_cls1..SwitchMap.soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode[instruction.getDefaultInst().getOpCode().ordinal()])
        {
        case 1: // '\001'
            cilBlock.getDeclaredBlockContainer().blockEntryPointsManager.gotoTargetsInBody.put(defaultInstruct, instruction.getDefaultInst().getTargetLabel());
            break;

        case 2: // '\002'
            if(cilBlock.getDeclaredBlockContainer().isChildBlockContainer() && !instruction.getDefaultInst().getTargetLabel().equals("IL_0000"))
                defaultInstruct = cilBlock.getDeclaredBlockContainer().getSkipBlockContainerStmt();
            else
                dotnetBody.blockEntryPointsManager.gotoTargetsInBody.put(defaultInstruct, "RETURNLEAVE");
            break;

        default:
            throw new RuntimeException((new StringBuilder()).append("CilSwitchInstruction: Opcode ").append(instruction.getDefaultInst().getOpCode().name()).append(" not implemented!").toString());
        }
        List targets = new ArrayList();
        soot.jimple.TableSwitchStmt tableSwitchStmt = instruction.getSwitchSectionsList().iterator();
        do
        {
            if(!tableSwitchStmt.hasNext())
                break;
            soot.dotnet.proto.ProtoIlInstructions.IlSwitchSectionMsg section = (soot.dotnet.proto.ProtoIlInstructions.IlSwitchSectionMsg)tableSwitchStmt.next();
            NopStmt nopStmt = Jimple.v().newNopStmt();
            switch(_cls1..SwitchMap.soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode[section.getTargetInstr().getOpCode().ordinal()])
            {
            case 1: // '\001'
                targets.add(nopStmt);
                cilBlock.getDeclaredBlockContainer().blockEntryPointsManager.gotoTargetsInBody.put(nopStmt, section.getTargetInstr().getTargetLabel());
                break;

            case 2: // '\002'
                if(cilBlock.getDeclaredBlockContainer().isChildBlockContainer() && !section.getTargetInstr().getTargetLabel().equals("IL_0000"))
                {
                    targets.add(cilBlock.getDeclaredBlockContainer().getSkipBlockContainerStmt());
                } else
                {
                    targets.add(nopStmt);
                    dotnetBody.blockEntryPointsManager.gotoTargetsInBody.put(nopStmt, "RETURNLEAVE");
                }
                break;

            default:
                throw new RuntimeException((new StringBuilder()).append("CilSwitchInstruction: Opcode ").append(section.getTargetInstr().getOpCode().name()).append(" not implemented!").toString());
            }
        } while(true);
        tableSwitchStmt = Jimple.v().newTableSwitchStmt(key, lowIndex, highIndex, targets, defaultInstruct);
        jb.getUnits().add(tableSwitchStmt);
    }

    public Value jimplifyExpr(Body jb)
    {
        throw new NoExpressionInstructionException(instruction);
    }
}
