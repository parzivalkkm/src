// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReachingCopies.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import java.util.Iterator;
import soot.Local;
import soot.Value;
import soot.dava.internal.AST.ASTUnaryBinaryCondition;
import soot.jimple.DefinitionStmt;
import soot.jimple.Stmt;

// Referenced classes of package soot.dava.toolkits.base.AST.structuredAnalysis:
//            StructuredAnalysis, DavaFlowSet

public class ReachingCopies extends StructuredAnalysis
{
    public class LocalPair
    {

        public Local getLeftLocal()
        {
            return leftLocal;
        }

        public Local getRightLocal()
        {
            return rightLocal;
        }

        public boolean equals(Object other)
        {
            return (other instanceof LocalPair) && leftLocal.toString().equals(((LocalPair)other).getLeftLocal().toString()) && rightLocal.toString().equals(((LocalPair)other).getRightLocal().toString());
        }

        public boolean contains(Local local)
        {
            return leftLocal.toString().equals(local.toString()) || rightLocal.toString().equals(local.toString());
        }

        public String toString()
        {
            StringBuffer b = new StringBuffer();
            b.append((new StringBuilder()).append("<").append(leftLocal.toString()).append(",").append(rightLocal.toString()).append(">").toString());
            return b.toString();
        }

        private final Local leftLocal;
        private final Local rightLocal;
        final ReachingCopies this$0;

        public LocalPair(Local left, Local right)
        {
            this.this$0 = ReachingCopies.this;
            super();
            leftLocal = left;
            rightLocal = right;
        }
    }


    public ReachingCopies(Object analyze)
    {
        DavaFlowSet temp = process(analyze, new DavaFlowSet());
    }

    public DavaFlowSet emptyFlowSet()
    {
        return new DavaFlowSet();
    }

    public void setMergeType()
    {
        MERGETYPE = 2;
    }

    public DavaFlowSet newInitialFlow()
    {
        return new DavaFlowSet();
    }

    public DavaFlowSet cloneFlowSet(DavaFlowSet flowSet)
    {
        return flowSet.clone();
    }

    public DavaFlowSet processUnaryBinaryCondition(ASTUnaryBinaryCondition cond, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processSynchronizedLocal(Local local, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processSwitchKey(Value key, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processStatement(Stmt s, DavaFlowSet input)
    {
        DavaFlowSet inSet = input;
        if(inSet == NOPATH)
            return inSet;
        if(s instanceof DefinitionStmt)
        {
            DavaFlowSet toReturn = cloneFlowSet(inSet);
            Value leftOp = ((DefinitionStmt)s).getLeftOp();
            Value rightOp = ((DefinitionStmt)s).getRightOp();
            if(leftOp instanceof Local)
                kill(toReturn, (Local)leftOp);
            if((leftOp instanceof Local) && (rightOp instanceof Local))
                gen(toReturn, (Local)leftOp, (Local)rightOp);
            return toReturn;
        } else
        {
            return input;
        }
    }

    public void gen(DavaFlowSet in, Local left, Local right)
    {
        LocalPair localp = new LocalPair(left, right);
        in.add(localp);
    }

    public void kill(DavaFlowSet in, Local redefined)
    {
        Iterator listIt = in.iterator();
        do
        {
            if(!listIt.hasNext())
                break;
            LocalPair tempPair = (LocalPair)listIt.next();
            if(tempPair.contains(redefined))
                listIt.remove();
        } while(true);
    }

    public DavaFlowSet getReachingCopies(Object node)
    {
        DavaFlowSet beforeSet = getBeforeSet(node);
        if(beforeSet == null)
            throw new RuntimeException("Could not get reaching copies of node/stmt");
        else
            return beforeSet;
    }
}
