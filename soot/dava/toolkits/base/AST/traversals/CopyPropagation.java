// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CopyPropagation.java

package soot.dava.toolkits.base.AST.traversals;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.structuredAnalysis.DavaFlowSet;
import soot.dava.toolkits.base.AST.structuredAnalysis.ReachingCopies;
import soot.jimple.DefinitionStmt;
import soot.jimple.Stmt;

// Referenced classes of package soot.dava.toolkits.base.AST.traversals:
//            ASTUsesAndDefs, ASTParentNodeFinder, ClosestAbruptTargetFinder

public class CopyPropagation extends DepthFirstAdapter
{

    public CopyPropagation(ASTNode AST)
    {
        someCopyStmtModified = false;
        this.AST = AST;
        ASTMODIFIED = false;
        setup();
    }

    public CopyPropagation(boolean verbose, ASTNode AST)
    {
        super(verbose);
        someCopyStmtModified = false;
        this.AST = AST;
        ASTMODIFIED = false;
        setup();
    }

    private void setup()
    {
        if(DEBUG)
            System.out.println("computing usesAnd Defs");
        useDefs = new ASTUsesAndDefs(AST);
        AST.apply(useDefs);
        if(DEBUG)
            System.out.println("computing usesAnd Defs....done");
        reachingCopies = new ReachingCopies(AST);
        parentOf = new ASTParentNodeFinder();
        AST.apply(parentOf);
    }

    public void outASTMethodNode(ASTMethodNode node)
    {
        if(ASTMODIFIED)
        {
            AST.apply(ClosestAbruptTargetFinder.v());
            CopyPropagation prop1 = new CopyPropagation(AST);
            AST.apply(prop1);
        }
    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(isCopyStmt(s))
                handleCopyStmt((DefinitionStmt)s);
        } while(true);
    }

    public boolean isCopyStmt(Stmt s)
    {
        if(!(s instanceof DefinitionStmt))
            return false;
        Value leftOp = ((DefinitionStmt)s).getLeftOp();
        Value rightOp = ((DefinitionStmt)s).getRightOp();
        return (leftOp instanceof Local) && (rightOp instanceof Local);
    }

    public void handleCopyStmt(DefinitionStmt copyStmt)
    {
        Local definedLocal = (Local)copyStmt.getLeftOp();
        Object temp = useDefs.getDUChain(copyStmt);
        ArrayList uses = new ArrayList();
        if(temp != null)
            uses = (ArrayList)temp;
        if(uses.size() != 0)
        {
            if(DEBUG)
            {
                System.out.println((new StringBuilder()).append(">>>>The defined local:").append(definedLocal).append(" is used in the following").toString());
                System.out.println((new StringBuilder()).append("\n numof uses:").append(uses.size()).append(uses).append(">>>>>>>>>>>>>>>\n\n").toString());
            }
            Local leftLocal = (Local)copyStmt.getLeftOp();
            Local rightLocal = (Local)copyStmt.getRightOp();
            soot.dava.toolkits.base.AST.structuredAnalysis.ReachingCopies.LocalPair localPair = new soot.dava.toolkits.base.AST.structuredAnalysis.ReachingCopies.LocalPair(reachingCopies, leftLocal, rightLocal);
            for(Iterator useIt = uses.iterator(); useIt.hasNext();)
            {
                Object tempUse = useIt.next();
                DavaFlowSet reaching = reachingCopies.getReachingCopies(tempUse);
                if(!reaching.contains(localPair))
                    return;
            }

            Object tempUse;
            for(Iterator useIt = uses.iterator(); useIt.hasNext(); replace(leftLocal, rightLocal, tempUse))
            {
                tempUse = useIt.next();
                if(DEBUG)
                    System.out.println((new StringBuilder()).append("copy stmt reached this use").append(tempUse).toString());
            }

            removeStmt(copyStmt);
            if(someCopyStmtModified)
            {
                setup();
                someCopyStmtModified = false;
            }
        } else
        {
            removeStmt(copyStmt);
        }
    }

    public void removeStmt(Stmt stmt)
    {
        Object tempParent = parentOf.getParentOf(stmt);
        if(tempParent == null)
            return;
        ASTNode parent = (ASTNode)tempParent;
        if(!(parent instanceof ASTStatementSequenceNode))
            throw new RuntimeException("Found a stmt whose parent is not an ASTStatementSequenceNode");
        ASTStatementSequenceNode parentNode = (ASTStatementSequenceNode)parent;
        ArrayList newSequence = new ArrayList();
        Iterator iterator = parentNode.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(s.toString().compareTo(stmt.toString()) != 0)
                newSequence.add(as);
        } while(true);
        parentNode.setStatements(newSequence);
        ASTMODIFIED = true;
    }

    public void modifyUses(Local from, Local to, ASTCondition cond)
    {
        if(cond instanceof ASTAggregatedCondition)
        {
            modifyUses(from, to, ((ASTAggregatedCondition)cond).getLeftOp());
            modifyUses(from, to, ((ASTAggregatedCondition)cond).getRightOp());
        } else
        if(cond instanceof ASTUnaryCondition)
        {
            Value val = ((ASTUnaryCondition)cond).getValue();
            if(val instanceof Local)
            {
                Local local = (Local)val;
                if(local.getName().compareTo(from.getName()) == 0)
                {
                    ((ASTUnaryCondition)cond).setValue(to);
                    ASTMODIFIED = true;
                }
            } else
            {
                Iterator it = val.getUseBoxes().iterator();
                do
                {
                    if(!it.hasNext())
                        break;
                    ValueBox valBox = (ValueBox)it.next();
                    Value tempVal = valBox.getValue();
                    if(tempVal instanceof Local)
                    {
                        Local local = (Local)tempVal;
                        if(local.getName().compareTo(from.getName()) == 0)
                        {
                            valBox.setValue(to);
                            ASTMODIFIED = true;
                        }
                    }
                } while(true);
            }
        } else
        if(cond instanceof ASTBinaryCondition)
        {
            Value val = ((ASTBinaryCondition)cond).getConditionExpr();
            Iterator it = val.getUseBoxes().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                ValueBox valBox = (ValueBox)it.next();
                Value tempVal = valBox.getValue();
                if(tempVal instanceof Local)
                {
                    Local local = (Local)tempVal;
                    if(local.getName().compareTo(from.getName()) == 0)
                    {
                        valBox.setValue(to);
                        ASTMODIFIED = true;
                    }
                }
            } while(true);
        } else
        {
            throw new RuntimeException("Method getUseList in CopyPropagation encountered unknown condition type");
        }
    }

    public void modifyUseBoxes(Local from, Local to, List useBoxes)
    {
        Iterator it = useBoxes.iterator();
        do
        {
            if(!it.hasNext())
                break;
            ValueBox valBox = (ValueBox)it.next();
            Value tempVal = valBox.getValue();
            if(tempVal instanceof Local)
            {
                Local local = (Local)tempVal;
                if(local.getName().compareTo(from.getName()) == 0)
                {
                    valBox.setValue(to);
                    ASTMODIFIED = true;
                }
            }
        } while(true);
    }

    public void replace(Local from, Local to, Object use)
    {
        if(use instanceof Stmt)
        {
            Stmt s = (Stmt)use;
            if(isCopyStmt(s))
                someCopyStmtModified = true;
            List useBoxes = s.getUseBoxes();
            if(DEBUG)
                System.out.println((new StringBuilder()).append("Printing uses for stmt").append(useBoxes).toString());
            modifyUseBoxes(from, to, useBoxes);
        } else
        if(use instanceof ASTNode)
        {
            if(use instanceof ASTSwitchNode)
            {
                ASTSwitchNode temp = (ASTSwitchNode)use;
                Value val = temp.get_Key();
                if(val instanceof Local)
                {
                    if(((Local)val).getName().compareTo(from.getName()) == 0)
                    {
                        ASTMODIFIED = true;
                        temp.set_Key(to);
                    }
                } else
                {
                    List useBoxes = val.getUseBoxes();
                    modifyUseBoxes(from, to, useBoxes);
                }
            } else
            if(use instanceof ASTSynchronizedBlockNode)
            {
                ASTSynchronizedBlockNode temp = (ASTSynchronizedBlockNode)use;
                Local local = temp.getLocal();
                if(local.getName().compareTo(from.getName()) == 0)
                {
                    temp.setLocal(to);
                    ASTMODIFIED = true;
                }
            } else
            if(use instanceof ASTIfNode)
            {
                if(DEBUG)
                    System.out.println("Use is an instanceof if node");
                ASTIfNode temp = (ASTIfNode)use;
                ASTCondition cond = temp.get_Condition();
                modifyUses(from, to, cond);
            } else
            if(use instanceof ASTIfElseNode)
            {
                ASTIfElseNode temp = (ASTIfElseNode)use;
                ASTCondition cond = temp.get_Condition();
                modifyUses(from, to, cond);
            } else
            if(use instanceof ASTWhileNode)
            {
                ASTWhileNode temp = (ASTWhileNode)use;
                ASTCondition cond = temp.get_Condition();
                modifyUses(from, to, cond);
            } else
            if(use instanceof ASTDoWhileNode)
            {
                ASTDoWhileNode temp = (ASTDoWhileNode)use;
                ASTCondition cond = temp.get_Condition();
                modifyUses(from, to, cond);
            } else
            if(use instanceof ASTForLoopNode)
            {
                ASTForLoopNode temp = (ASTForLoopNode)use;
                Stmt s;
                for(Iterator iterator = temp.getInit().iterator(); iterator.hasNext(); replace(from, to, s))
                {
                    AugmentedStmt as = (AugmentedStmt)iterator.next();
                    s = as.get_Stmt();
                }

                Stmt s;
                for(Iterator iterator1 = temp.getUpdate().iterator(); iterator1.hasNext(); replace(from, to, s))
                {
                    AugmentedStmt as = (AugmentedStmt)iterator1.next();
                    s = as.get_Stmt();
                }

                ASTCondition cond = temp.get_Condition();
                modifyUses(from, to, cond);
            } else
            {
                throw new RuntimeException("Encountered an unknown ASTNode in copyPropagation method replace");
            }
        } else
        {
            throw new RuntimeException("Encountered an unknown use in copyPropagation method replace");
        }
    }

    public static boolean DEBUG = false;
    ASTNode AST;
    ASTUsesAndDefs useDefs;
    ReachingCopies reachingCopies;
    ASTParentNodeFinder parentOf;
    boolean someCopyStmtModified;
    boolean ASTMODIFIED;

}
