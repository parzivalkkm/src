// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodCallFinder.java

package soot.dava;

import java.util.*;
import soot.*;
import soot.dava.internal.AST.ASTDoWhileNode;
import soot.dava.internal.AST.ASTForLoopNode;
import soot.dava.internal.AST.ASTIfElseNode;
import soot.dava.internal.AST.ASTIfNode;
import soot.dava.internal.AST.ASTLabeledBlockNode;
import soot.dava.internal.AST.ASTMethodNode;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.AST.ASTStatementSequenceNode;
import soot.dava.internal.AST.ASTSwitchNode;
import soot.dava.internal.AST.ASTSynchronizedBlockNode;
import soot.dava.internal.AST.ASTTryNode;
import soot.dava.internal.AST.ASTUnconditionalLoopNode;
import soot.dava.internal.AST.ASTWhileNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.traversals.ASTParentNodeFinder;
import soot.grimp.internal.GNewInvokeExpr;
import soot.grimp.internal.GThrowStmt;
import soot.jimple.*;

// Referenced classes of package soot.dava:
//            StaticDefinitionFinder, DavaStaticBlockCleaner

public class MethodCallFinder extends DepthFirstAdapter
{

    public MethodCallFinder(DavaStaticBlockCleaner cleaner)
    {
        this.cleaner = cleaner;
        underAnalysis = null;
    }

    public MethodCallFinder(boolean verbose, DavaStaticBlockCleaner cleaner)
    {
        super(verbose);
        this.cleaner = cleaner;
        underAnalysis = null;
    }

    public void inASTMethodNode(ASTMethodNode node)
    {
        underAnalysis = node;
    }

    public void inInvokeStmt(InvokeStmt s)
    {
        InvokeExpr invokeExpr = s.getInvokeExpr();
        SootMethod maybeInline = invokeExpr.getMethod();
        ASTMethodNode toInlineASTMethod = cleaner.inline(maybeInline);
        if(toInlineASTMethod == null)
            return;
        List subBodies = toInlineASTMethod.get_SubBodies();
        if(subBodies.size() != 1)
            throw new RuntimeException("Found ASTMEthod node with more than one subBodies");
        List body = (List)subBodies.get(0);
        ASTParentNodeFinder finder = new ASTParentNodeFinder();
        underAnalysis.apply(finder);
        List newChangedBodyPart = createChangedBodyPart(s, body, finder);
        boolean replaced = replaceSubBody(s, newChangedBodyPart, finder);
        if(replaced)
        {
            StaticDefinitionFinder defFinder = new StaticDefinitionFinder(maybeInline);
            toInlineASTMethod.apply(defFinder);
            if(defFinder.anyFinalFieldDefined())
            {
                SootClass runtime = Scene.v().loadClassAndSupport("java.lang.RuntimeException");
                if(runtime.declaresMethod("void <init>(java.lang.String)"))
                {
                    SootMethod sootMethod = runtime.getMethod("void <init>(java.lang.String)");
                    soot.SootMethodRef methodRef = sootMethod.makeRef();
                    RefType myRefType = RefType.v(runtime);
                    StringConstant tempString = StringConstant.v("This method used to have a definition of a final variable. Dava inlined the definition into the static initializer");
                    List list = new ArrayList();
                    list.add(tempString);
                    GNewInvokeExpr newInvokeExpr = new GNewInvokeExpr(myRefType, methodRef, list);
                    GThrowStmt throwStmt = new GThrowStmt(newInvokeExpr);
                    AugmentedStmt augStmt = new AugmentedStmt(throwStmt);
                    List sequence = new ArrayList();
                    sequence.add(augStmt);
                    ASTStatementSequenceNode seqNode = new ASTStatementSequenceNode(sequence);
                    List subBody = new ArrayList();
                    subBody.add(seqNode);
                    toInlineASTMethod.replaceBody(subBody);
                }
            }
        }
    }

    public List getSubBodyFromSingleSubBodyNode(ASTNode node)
    {
        List subBodies = node.get_SubBodies();
        if(subBodies.size() != 1)
            throw new RuntimeException("Found a single subBody node with more than 1 subBodies");
        else
            return (List)subBodies.get(0);
    }

    public List createNewSubBody(List orignalBody, List partNewBody, Object stmtSeqNode)
    {
        List newBody = new ArrayList();
        Iterator it = orignalBody.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object temp = it.next();
            if(temp == stmtSeqNode)
                break;
            newBody.add(temp);
        } while(true);
        newBody.addAll(partNewBody);
        for(; it.hasNext(); newBody.add(it.next()));
        return newBody;
    }

    public boolean replaceSubBody(InvokeStmt s, List newChangedBodyPart, ASTParentNodeFinder finder)
    {
label0:
        {
            Object stmtSeqNode;
            ASTNode node;
label1:
            {
                List ifBody;
                List elseBody;
                int subBodyNumber;
label2:
                {
                    stmtSeqNode = finder.getParentOf(s);
                    Object ParentOfStmtSeq = finder.getParentOf(stmtSeqNode);
                    if(ParentOfStmtSeq == null)
                        throw new RuntimeException("MethodCall FInder: parent of stmt seq node not found");
                    node = (ASTNode)ParentOfStmtSeq;
                    if(node instanceof ASTMethodNode)
                    {
                        List subBodyToReplace = getSubBodyFromSingleSubBodyNode(node);
                        List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                        ((ASTMethodNode)node).replaceBody(newBody);
                        return true;
                    }
                    if(node instanceof ASTSynchronizedBlockNode)
                    {
                        List subBodyToReplace = getSubBodyFromSingleSubBodyNode(node);
                        List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                        ((ASTSynchronizedBlockNode)node).replaceBody(newBody);
                        return true;
                    }
                    if(node instanceof ASTLabeledBlockNode)
                    {
                        List subBodyToReplace = getSubBodyFromSingleSubBodyNode(node);
                        List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                        ((ASTLabeledBlockNode)node).replaceBody(newBody);
                        return true;
                    }
                    if(node instanceof ASTUnconditionalLoopNode)
                    {
                        List subBodyToReplace = getSubBodyFromSingleSubBodyNode(node);
                        List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                        ((ASTUnconditionalLoopNode)node).replaceBody(newBody);
                        return true;
                    }
                    if(node instanceof ASTIfNode)
                    {
                        List subBodyToReplace = getSubBodyFromSingleSubBodyNode(node);
                        List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                        ((ASTIfNode)node).replaceBody(newBody);
                        return true;
                    }
                    if(node instanceof ASTWhileNode)
                    {
                        List subBodyToReplace = getSubBodyFromSingleSubBodyNode(node);
                        List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                        ((ASTWhileNode)node).replaceBody(newBody);
                        return true;
                    }
                    if(node instanceof ASTDoWhileNode)
                    {
                        List subBodyToReplace = getSubBodyFromSingleSubBodyNode(node);
                        List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                        ((ASTDoWhileNode)node).replaceBody(newBody);
                        return true;
                    }
                    if(node instanceof ASTForLoopNode)
                    {
                        List subBodyToReplace = getSubBodyFromSingleSubBodyNode(node);
                        List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                        ((ASTForLoopNode)node).replaceBody(newBody);
                        return true;
                    }
                    if(!(node instanceof ASTIfElseNode))
                        break label1;
                    List subBodies = node.get_SubBodies();
                    if(subBodies.size() != 2)
                        throw new RuntimeException("Found an ifelse ASTNode which does not have two bodies");
                    ifBody = (List)subBodies.get(0);
                    elseBody = (List)subBodies.get(1);
                    subBodyNumber = -1;
                    Iterator it = ifBody.iterator();
                    Object temp;
                    do
                    {
                        if(!it.hasNext())
                            break;
                        temp = it.next();
                        if(temp != stmtSeqNode)
                            continue;
                        subBodyNumber = 0;
                        break;
                    } while(true);
                    if(subBodyNumber == 0)
                        break label2;
                    it = elseBody.iterator();
                    do
                    {
                        if(!it.hasNext())
                            break label2;
                        temp = it.next();
                    } while(temp != stmtSeqNode);
                    subBodyNumber = 1;
                }
                List subBodyToReplace = null;
                if(subBodyNumber == 0)
                    subBodyToReplace = ifBody;
                else
                if(subBodyNumber == 1)
                    subBodyToReplace = elseBody;
                else
                    throw new RuntimeException("Could not find the related ASTNode in the method");
                List newBody = createNewSubBody(subBodyToReplace, newChangedBodyPart, stmtSeqNode);
                if(subBodyNumber == 0)
                {
                    ((ASTIfElseNode)node).replaceBody(newBody, elseBody);
                    return true;
                }
                if(subBodyNumber == 1)
                {
                    ((ASTIfElseNode)node).replaceBody(ifBody, newBody);
                    return true;
                }
                break label0;
            }
            if(node instanceof ASTTryNode)
            {
                List tryBody = ((ASTTryNode)node).get_TryBody();
                Iterator it = tryBody.iterator();
                boolean inTryBody = false;
                do
                {
                    if(!it.hasNext())
                        break;
                    ASTNode temp = (ASTNode)it.next();
                    if(temp != stmtSeqNode)
                        continue;
                    inTryBody = true;
                    break;
                } while(true);
                if(!inTryBody)
                {
                    return false;
                } else
                {
                    List newBody = createNewSubBody(tryBody, newChangedBodyPart, stmtSeqNode);
                    ((ASTTryNode)node).replaceTryBody(newBody);
                    return true;
                }
            }
            if(!(node instanceof ASTSwitchNode))
                break label0;
            List indexList = ((ASTSwitchNode)node).getIndexList();
            Map index2BodyList = ((ASTSwitchNode)node).getIndex2BodyList();
            Iterator it = indexList.iterator();
            Object currentIndex;
            List body;
            boolean found;
label3:
            do
            {
                do
                {
                    if(!it.hasNext())
                        break label0;
                    currentIndex = it.next();
                    body = (List)index2BodyList.get(currentIndex);
                } while(body == null);
                found = false;
                Iterator itBody = body.iterator();
                ASTNode temp;
                do
                {
                    if(!itBody.hasNext())
                        continue label3;
                    temp = (ASTNode)itBody.next();
                } while(temp != stmtSeqNode);
                found = true;
            } while(!found);
            List newBody = createNewSubBody(body, newChangedBodyPart, stmtSeqNode);
            index2BodyList.put(currentIndex, newBody);
            ((ASTSwitchNode)node).replaceIndex2BodyList(index2BodyList);
            return true;
        }
        return false;
    }

    public List createChangedBodyPart(InvokeStmt s, List body, ASTParentNodeFinder finder)
    {
        Object parent = finder.getParentOf(s);
        if(parent == null)
            throw new RuntimeException("MethodCall FInder: parent of invoke stmt not found");
        ASTNode parentNode = (ASTNode)parent;
        if(!(parentNode instanceof ASTStatementSequenceNode))
            throw new RuntimeException("MethodCall FInder: parent node not a stmt seq node");
        ASTStatementSequenceNode orignal = (ASTStatementSequenceNode)parentNode;
        List newInitialNode = new ArrayList();
        Iterator it = orignal.getStatements().iterator();
        do
        {
            if(!it.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)it.next();
            soot.jimple.Stmt tempStmt = as.get_Stmt();
            if(tempStmt == s)
                break;
            newInitialNode.add(as);
        } while(true);
        List newSecondNode = new ArrayList();
        for(; it.hasNext(); newSecondNode.add(it.next()));
        List toReturn = new ArrayList();
        if(newInitialNode.size() != 0)
            toReturn.add(new ASTStatementSequenceNode(newInitialNode));
        toReturn.addAll(body);
        if(newSecondNode.size() != 0)
            toReturn.add(new ASTStatementSequenceNode(newSecondNode));
        return toReturn;
    }

    ASTMethodNode underAnalysis;
    DavaStaticBlockCleaner cleaner;
}
