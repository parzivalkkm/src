// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityIntraproceduralAnalysis.java

package soot.jimple.toolkits.annotation.purity;

import java.io.File;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.ForwardFlowAnalysis;
import soot.util.dot.*;

// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityGraphBox, PurityGraph, AbstractInterproceduralAnalysis

public class PurityIntraproceduralAnalysis extends ForwardFlowAnalysis
{

    PurityIntraproceduralAnalysis(UnitGraph g, AbstractInterproceduralAnalysis inter)
    {
        super(g);
        this.inter = inter;
        doAnalysis();
    }

    protected PurityGraphBox newInitialFlow()
    {
        return new PurityGraphBox();
    }

    protected PurityGraphBox entryInitialFlow()
    {
        return new PurityGraphBox();
    }

    protected void merge(PurityGraphBox in1, PurityGraphBox in2, PurityGraphBox out)
    {
        if(out != in1)
            out.g = new PurityGraph(in1.g);
        out.g.union(in2.g);
    }

    protected void copy(PurityGraphBox source, PurityGraphBox dest)
    {
        dest.g = new PurityGraph(source.g);
    }

    protected void flowThrough(PurityGraphBox inValue, Unit unit, PurityGraphBox outValue)
    {
        Stmt stmt = (Stmt)unit;
        outValue.g = new PurityGraph(inValue.g);
        if(stmt.containsInvokeExpr())
            inter.analyseCall(inValue, stmt, outValue);
        else
        if(stmt instanceof AssignStmt)
        {
            Value leftOp = ((AssignStmt)stmt).getLeftOp();
            Value rightOp = ((AssignStmt)stmt).getRightOp();
            if(leftOp instanceof Local)
            {
                if(rightOp instanceof CastExpr)
                    rightOp = ((CastExpr)rightOp).getOp();
                Local left = (Local)leftOp;
                if(left.getType() instanceof RefLikeType)
                    if(rightOp instanceof Local)
                    {
                        Local right = (Local)rightOp;
                        outValue.g.assignLocalToLocal(right, left);
                    } else
                    if(rightOp instanceof ArrayRef)
                    {
                        Local right = (Local)((ArrayRef)rightOp).getBase();
                        outValue.g.assignFieldToLocal(stmt, right, "[]", left);
                    } else
                    if(rightOp instanceof InstanceFieldRef)
                    {
                        Local right = (Local)((InstanceFieldRef)rightOp).getBase();
                        String field = ((InstanceFieldRef)rightOp).getField().getName();
                        outValue.g.assignFieldToLocal(stmt, right, field, left);
                    } else
                    if(rightOp instanceof StaticFieldRef)
                        outValue.g.localIsUnknown(left);
                    else
                    if(!(rightOp instanceof Constant))
                        if(rightOp instanceof AnyNewExpr)
                            outValue.g.assignNewToLocal(stmt, left);
                        else
                        if(!(rightOp instanceof BinopExpr) && !(rightOp instanceof UnopExpr) && !(rightOp instanceof InstanceOfExpr))
                            throw new Error((new StringBuilder()).append("AssignStmt match failure (rightOp)").append(stmt).toString());
            } else
            if(leftOp instanceof ArrayRef)
            {
                Local left = (Local)((ArrayRef)leftOp).getBase();
                if(rightOp instanceof Local)
                {
                    Local right = (Local)rightOp;
                    if(right.getType() instanceof RefLikeType)
                        outValue.g.assignLocalToField(right, left, "[]");
                    else
                        outValue.g.mutateField(left, "[]");
                } else
                if(rightOp instanceof Constant)
                    outValue.g.mutateField(left, "[]");
                else
                    throw new Error((new StringBuilder()).append("AssignStmt match failure (rightOp)").append(stmt).toString());
            } else
            if(leftOp instanceof InstanceFieldRef)
            {
                Local left = (Local)((InstanceFieldRef)leftOp).getBase();
                String field = ((InstanceFieldRef)leftOp).getField().getName();
                if(rightOp instanceof Local)
                {
                    Local right = (Local)rightOp;
                    if(right.getType() instanceof RefLikeType)
                        outValue.g.assignLocalToField(right, left, field);
                    else
                        outValue.g.mutateField(left, field);
                } else
                if(rightOp instanceof Constant)
                    outValue.g.mutateField(left, field);
                else
                    throw new Error((new StringBuilder()).append("AssignStmt match failure (rightOp) ").append(stmt).toString());
            } else
            if(leftOp instanceof StaticFieldRef)
            {
                String field = ((StaticFieldRef)leftOp).getField().getName();
                if(rightOp instanceof Local)
                {
                    Local right = (Local)rightOp;
                    if(right.getType() instanceof RefLikeType)
                        outValue.g.assignLocalToStaticField(right, field);
                    else
                        outValue.g.mutateStaticField(field);
                } else
                if(rightOp instanceof Constant)
                    outValue.g.mutateStaticField(field);
                else
                    throw new Error((new StringBuilder()).append("AssignStmt match failure (rightOp) ").append(stmt).toString());
            } else
            {
                throw new Error((new StringBuilder()).append("AssignStmt match failure (leftOp) ").append(stmt).toString());
            }
        } else
        if(stmt instanceof IdentityStmt)
        {
            Local left = (Local)((IdentityStmt)stmt).getLeftOp();
            Value rightOp = ((IdentityStmt)stmt).getRightOp();
            if(rightOp instanceof ThisRef)
                outValue.g.assignThisToLocal(left);
            else
            if(rightOp instanceof ParameterRef)
            {
                ParameterRef p = (ParameterRef)rightOp;
                if(p.getType() instanceof RefLikeType)
                    outValue.g.assignParamToLocal(p.getIndex(), left);
            } else
            if(rightOp instanceof CaughtExceptionRef)
                outValue.g.localIsUnknown(left);
            else
                throw new Error((new StringBuilder()).append("IdentityStmt match failure (rightOp) ").append(stmt).toString());
        } else
        if(stmt instanceof ThrowStmt)
        {
            Value op = ((ThrowStmt)stmt).getOp();
            if(op instanceof Local)
            {
                Local v = (Local)op;
                outValue.g.localEscapes(v);
            } else
            if(!(op instanceof Constant))
                throw new Error((new StringBuilder()).append("ThrowStmt match failure ").append(stmt).toString());
        } else
        if(!(stmt instanceof ReturnVoidStmt))
            if(stmt instanceof ReturnStmt)
            {
                Value v = ((ReturnStmt)stmt).getOp();
                if(v instanceof Local)
                {
                    if(v.getType() instanceof RefLikeType)
                        outValue.g.returnLocal((Local)v);
                } else
                if(!(v instanceof Constant))
                    throw new Error((new StringBuilder()).append("ReturnStmt match failure ").append(stmt).toString());
            } else
            if(!(stmt instanceof IfStmt) && !(stmt instanceof GotoStmt) && !(stmt instanceof LookupSwitchStmt) && !(stmt instanceof TableSwitchStmt) && !(stmt instanceof MonitorStmt) && !(stmt instanceof BreakpointStmt) && !(stmt instanceof NopStmt))
                throw new Error((new StringBuilder()).append("Stmt match faliure ").append(stmt).toString());
    }

    public void drawAsOneDot(String prefix, String name)
    {
        DotGraph dot = new DotGraph(name);
        dot.setGraphLabel(name);
        dot.setGraphAttribute("compound", "true");
        dot.setGraphAttribute("rankdir", "LR");
        Map node = new HashMap();
        int id = 0;
        for(Iterator iterator = graph.iterator(); iterator.hasNext();)
        {
            Unit stmt = (Unit)iterator.next();
            DotGraph sub = dot.createSubGraph((new StringBuilder()).append("cluster").append(id).toString());
            DotGraphNode label = sub.drawNode((new StringBuilder()).append("head").append(id).toString());
            String lbl = stmt.toString();
            if(lbl.startsWith("lookupswitch"))
                lbl = "lookupswitch...";
            else
            if(lbl.startsWith("tableswitch"))
                lbl = "tableswitch...";
            sub.setGraphLabel(" ");
            label.setLabel(lbl);
            label.setAttribute("fontsize", "18");
            label.setShape("box");
            ((PurityGraphBox)getFlowAfter(stmt)).g.fillDotGraph((new StringBuilder()).append("X").append(id).toString(), sub);
            node.put(stmt, Integer.valueOf(id));
            id++;
        }

        for(Iterator iterator1 = graph.iterator(); iterator1.hasNext();)
        {
            Unit src = (Unit)iterator1.next();
            Iterator iterator2 = graph.getSuccsOf(src).iterator();
            while(iterator2.hasNext()) 
            {
                Unit dst = (Unit)iterator2.next();
                DotGraphEdge edge = dot.drawEdge((new StringBuilder()).append("head").append(node.get(src)).toString(), (new StringBuilder()).append("head").append(node.get(dst)).toString());
                edge.setAttribute("ltail", (new StringBuilder()).append("cluster").append(node.get(src)).toString());
                edge.setAttribute("lhead", (new StringBuilder()).append("cluster").append(node.get(dst)).toString());
            }
        }

        File f = new File(SourceLocator.v().getOutputDir(), (new StringBuilder()).append(prefix).append(name).append(".dot").toString());
        dot.plot(f.getPath());
    }

    public void copyResult(PurityGraphBox dst)
    {
        PurityGraph r = new PurityGraph();
        Unit u;
        for(Iterator iterator = graph.getTails().iterator(); iterator.hasNext(); r.union(((PurityGraphBox)getFlowAfter(u)).g))
            u = (Unit)iterator.next();

        r.removeLocals();
        dst.g = r;
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((PurityGraphBox)obj, (Unit)obj1, (PurityGraphBox)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((PurityGraphBox)obj, (PurityGraphBox)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((PurityGraphBox)obj, (PurityGraphBox)obj1, (PurityGraphBox)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/purity/PurityIntraproceduralAnalysis);
    private final AbstractInterproceduralAnalysis inter;

}
