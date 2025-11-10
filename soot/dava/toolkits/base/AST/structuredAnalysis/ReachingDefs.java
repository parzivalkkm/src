// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReachingDefs.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import java.io.PrintStream;
import java.util.*;
import soot.Local;
import soot.Value;
import soot.dava.internal.AST.*;
import soot.dava.toolkits.base.AST.traversals.AllDefinitionsFinder;
import soot.jimple.DefinitionStmt;
import soot.jimple.Stmt;

// Referenced classes of package soot.dava.toolkits.base.AST.structuredAnalysis:
//            StructuredAnalysis, DavaFlowSet

public class ReachingDefs extends StructuredAnalysis
{

    public ReachingDefs(Object analyze)
    {
        toAnalyze = analyze;
        process(analyze, new DavaFlowSet());
    }

    public DavaFlowSet emptyFlowSet()
    {
        return new DavaFlowSet();
    }

    public DavaFlowSet newInitialFlow()
    {
        DavaFlowSet initial = new DavaFlowSet();
        AllDefinitionsFinder defFinder = new AllDefinitionsFinder();
        ((ASTNode)toAnalyze).apply(defFinder);
        List allDefs = defFinder.getAllDefs();
        DefinitionStmt def;
        for(Iterator iterator = allDefs.iterator(); iterator.hasNext(); initial.add(def))
            def = (DefinitionStmt)iterator.next();

        return initial;
    }

    public void setMergeType()
    {
        MERGETYPE = 1;
    }

    public DavaFlowSet cloneFlowSet(DavaFlowSet flowSet)
    {
        return flowSet.clone();
    }

    public DavaFlowSet processUnaryBinaryCondition(ASTUnaryBinaryCondition cond, DavaFlowSet inSet)
    {
        return inSet;
    }

    public DavaFlowSet processSynchronizedLocal(Local local, DavaFlowSet inSet)
    {
        return inSet;
    }

    public DavaFlowSet processSwitchKey(Value key, DavaFlowSet inSet)
    {
        return inSet;
    }

    public DavaFlowSet processStatement(Stmt s, DavaFlowSet inSet)
    {
        if(inSet == NOPATH)
            return inSet;
        if(s instanceof DefinitionStmt)
        {
            DavaFlowSet toReturn = cloneFlowSet(inSet);
            Value leftOp = ((DefinitionStmt)s).getLeftOp();
            if(leftOp instanceof Local)
            {
                kill(toReturn, (Local)leftOp);
                gen(toReturn, (DefinitionStmt)s);
                return toReturn;
            }
        }
        return inSet;
    }

    public void gen(DavaFlowSet in, DefinitionStmt s)
    {
        in.add(s);
    }

    public void kill(DavaFlowSet in, Local redefined)
    {
        String redefinedLocalName = redefined.getName();
        Iterator listIt = in.iterator();
        do
        {
            if(!listIt.hasNext())
                break;
            DefinitionStmt tempStmt = (DefinitionStmt)listIt.next();
            Value leftOp = tempStmt.getLeftOp();
            if(leftOp instanceof Local)
            {
                String storedLocalName = ((Local)leftOp).getName();
                if(redefinedLocalName.compareTo(storedLocalName) == 0)
                    listIt.remove();
            }
        } while(true);
    }

    public List getReachingDefs(Local local, Object node)
    {
        ArrayList toReturn = new ArrayList();
        DavaFlowSet beforeSet = null;
        if((node instanceof ASTWhileNode) || (node instanceof ASTDoWhileNode) || (node instanceof ASTUnconditionalLoopNode) || (node instanceof ASTForLoopNode))
            beforeSet = getAfterSet(node);
        else
            beforeSet = getBeforeSet(node);
        if(beforeSet == null)
            throw new RuntimeException("Could not get reaching defs of node");
        Iterator iterator = beforeSet.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object temp = iterator.next();
            if(!(temp instanceof DefinitionStmt))
                throw new RuntimeException((new StringBuilder()).append("Not an instanceof DefinitionStmt").append(temp).toString());
            DefinitionStmt stmt = (DefinitionStmt)temp;
            Value leftOp = stmt.getLeftOp();
            if(leftOp.toString().compareTo(local.toString()) == 0)
                toReturn.add(stmt);
        } while(true);
        return toReturn;
    }

    public void reachingDefsToString(Object node)
    {
        DavaFlowSet beforeSet = null;
        if((node instanceof ASTWhileNode) || (node instanceof ASTDoWhileNode) || (node instanceof ASTUnconditionalLoopNode) || (node instanceof ASTForLoopNode))
            beforeSet = getAfterSet(node);
        else
            beforeSet = getBeforeSet(node);
        if(beforeSet == null)
            throw new RuntimeException("Could not get reaching defs of node");
        Object o;
        for(Iterator iterator = beforeSet.iterator(); iterator.hasNext(); System.out.println((new StringBuilder()).append("Reaching def:").append(o).toString()))
            o = iterator.next();

    }

    Object toAnalyze;
}
