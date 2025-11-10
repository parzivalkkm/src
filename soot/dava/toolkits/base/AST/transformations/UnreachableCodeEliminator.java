// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnreachableCodeEliminator.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.structuredAnalysis.UnreachableCodeFinder;

public class UnreachableCodeEliminator extends DepthFirstAdapter
{

    public UnreachableCodeEliminator(ASTNode AST)
    {
        DUBUG = true;
        this.AST = AST;
        setup();
    }

    public UnreachableCodeEliminator(boolean verbose, ASTNode AST)
    {
        super(verbose);
        DUBUG = true;
        this.AST = AST;
        setup();
    }

    private void setup()
    {
        codeFinder = new UnreachableCodeFinder(AST);
    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        List toRemove = new ArrayList();
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            soot.jimple.Stmt s = as.get_Stmt();
            if(!codeFinder.isConstructReachable(s))
                toRemove.add(as);
        } while(true);
        AugmentedStmt as;
        for(Iterator iterator1 = toRemove.iterator(); iterator1.hasNext(); node.getStatements().remove(as))
            as = (AugmentedStmt)iterator1.next();

    }

    public void normalRetrieving(ASTNode node)
    {
        if(node instanceof ASTSwitchNode)
        {
            dealWithSwitchNode((ASTSwitchNode)node);
            return;
        }
        List toReturn = new ArrayList();
        for(Iterator sbit = node.get_SubBodies().iterator(); sbit.hasNext();)
        {
            Object subBody = sbit.next();
            Iterator it;
            for(it = ((List)subBody).iterator(); it.hasNext();)
            {
                ASTNode temp = (ASTNode)it.next();
                if(!codeFinder.isConstructReachable(temp))
                    toReturn.add(temp);
                else
                    temp.apply(this);
            }

            it = toReturn.iterator();
            while(it.hasNext()) 
                ((List)subBody).remove(it.next());
        }

    }

    public void caseASTTryNode(ASTTryNode node)
    {
        List tryBody = node.get_TryBody();
        Iterator it = tryBody.iterator();
        List toReturn = new ArrayList();
        while(it.hasNext()) 
        {
            ASTNode temp = (ASTNode)it.next();
            if(!codeFinder.isConstructReachable(temp))
                toReturn.add(temp);
            else
                temp.apply(this);
        }
        for(it = toReturn.iterator(); it.hasNext(); tryBody.remove(it.next()));
        Map exceptionMap = node.get_ExceptionMap();
        Map paramMap = node.get_ParamMap();
        List catchList = node.get_CatchList();
        Iterator itBody = null;
        for(it = catchList.iterator(); it.hasNext();)
        {
            soot.dava.internal.AST.ASTTryNode.container catchBody = (soot.dava.internal.AST.ASTTryNode.container)it.next();
            SootClass sootClass = (SootClass)exceptionMap.get(catchBody);
            Type type = sootClass.getType();
            caseType(type);
            Local local = (Local)paramMap.get(catchBody);
            decideCaseExprOrRef(local);
            List body = (List)catchBody.o;
            toReturn = new ArrayList();
            for(itBody = body.iterator(); itBody.hasNext();)
            {
                ASTNode temp = (ASTNode)itBody.next();
                if(!codeFinder.isConstructReachable(temp))
                    toReturn.add(temp);
                else
                    temp.apply(this);
            }

            itBody = toReturn.iterator();
            while(itBody.hasNext()) 
                body.remove(itBody.next());
        }

    }

    private void dealWithSwitchNode(ASTSwitchNode node)
    {
        List indexList = node.getIndexList();
        Map index2BodyList = node.getIndex2BodyList();
        Iterator it = indexList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object currentIndex = it.next();
            List body = (List)index2BodyList.get(currentIndex);
            if(body != null)
            {
                List toReturn = new ArrayList();
                for(Iterator itBody = body.iterator(); itBody.hasNext();)
                {
                    ASTNode temp = (ASTNode)itBody.next();
                    if(!codeFinder.isConstructReachable(temp))
                        toReturn.add(temp);
                    else
                        temp.apply(this);
                }

                Iterator newit = toReturn.iterator();
                while(newit.hasNext()) 
                    body.remove(newit.next());
            }
        } while(true);
    }

    public boolean DUBUG;
    ASTNode AST;
    UnreachableCodeFinder codeFinder;
}
