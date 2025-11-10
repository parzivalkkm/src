// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInterproceduralAnalysis.java

package soot.jimple.toolkits.annotation.purity;

import java.io.File;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootMethod;
import soot.SourceLocator;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.PseudoTopologicalOrderer;
import soot.util.dot.*;

// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            DirectedCallGraph, SootMethodFilter

public abstract class AbstractInterproceduralAnalysis
{

    public AbstractInterproceduralAnalysis(CallGraph cg, SootMethodFilter filter, Iterator heads, boolean verbose)
    {
        this.cg = cg;
        dg = new DirectedCallGraph(cg, filter, heads, verbose);
        int i = 0;
        for(Iterator iterator = (new PseudoTopologicalOrderer()).newList(dg, true).iterator(); iterator.hasNext();)
        {
            SootMethod m = (SootMethod)iterator.next();
            order.put(m, Integer.valueOf(i));
            i++;
        }

    }

    protected abstract Object newInitialSummary();

    protected abstract Object summaryOfUnanalysedMethod(SootMethod sootmethod);

    protected abstract void analyseMethod(SootMethod sootmethod, Object obj);

    protected abstract void applySummary(Object obj, Stmt stmt, Object obj1, Object obj2);

    protected abstract void merge(Object obj, Object obj1, Object obj2);

    protected abstract void copy(Object obj, Object obj1);

    protected void fillDotGraph(String prefix, Object o, DotGraph out)
    {
        throw new Error("abstract function AbstractInterproceduralAnalysis.fillDotGraph called but not implemented.");
    }

    public void analyseCall(Object src, Stmt callStmt, Object dst)
    {
        Object accum = newInitialSummary();
        copy(accum, dst);
        for(Iterator it = cg.edgesOutOf(callStmt); it.hasNext(); merge(dst, accum, dst))
        {
            Edge edge = (Edge)it.next();
            SootMethod m = edge.tgt();
            Object elem;
            if(data.containsKey(m))
            {
                elem = data.get(m);
            } else
            {
                if(!unanalysed.containsKey(m))
                    unanalysed.put(m, summaryOfUnanalysedMethod(m));
                elem = unanalysed.get(m);
            }
            applySummary(src, callStmt, elem, accum);
        }

    }

    public void drawAsOneDot(String name)
    {
        DotGraph dot = new DotGraph(name);
        dot.setGraphLabel(name);
        dot.setGraphAttribute("compound", "true");
        int id = 0;
        Map idmap = new HashMap();
        for(Iterator iterator = dg.iterator(); iterator.hasNext();)
        {
            SootMethod m = (SootMethod)iterator.next();
            DotGraph sub = dot.createSubGraph((new StringBuilder()).append("cluster").append(id).toString());
            DotGraphNode label = sub.drawNode((new StringBuilder()).append("head").append(id).toString());
            idmap.put(m, Integer.valueOf(id));
            sub.setGraphLabel("");
            label.setLabel((new StringBuilder()).append("(").append(order.get(m)).append(") ").append(m.toString()).toString());
            label.setAttribute("fontsize", "18");
            label.setShape("box");
            if(data.containsKey(m))
                fillDotGraph((new StringBuilder()).append("X").append(id).toString(), data.get(m), sub);
            id++;
        }

        for(Iterator iterator1 = dg.iterator(); iterator1.hasNext();)
        {
            SootMethod m = (SootMethod)iterator1.next();
            Iterator iterator2 = dg.getSuccsOf(m).iterator();
            while(iterator2.hasNext()) 
            {
                SootMethod mm = (SootMethod)iterator2.next();
                DotGraphEdge edge = dot.drawEdge((new StringBuilder()).append("head").append(idmap.get(m)).toString(), (new StringBuilder()).append("head").append(idmap.get(mm)).toString());
                edge.setAttribute("ltail", (new StringBuilder()).append("cluster").append(idmap.get(m)).toString());
                edge.setAttribute("lhead", (new StringBuilder()).append("cluster").append(idmap.get(mm)).toString());
            }
        }

        File f = new File(SourceLocator.v().getOutputDir(), (new StringBuilder()).append(name).append(".dot").toString());
        dot.plot(f.getPath());
    }

    public void drawAsManyDot(String prefix, boolean drawUnanalysed)
    {
        DotGraph dot;
        File f;
        for(Iterator iterator = data.keySet().iterator(); iterator.hasNext(); dot.plot(f.getPath()))
        {
            SootMethod m = (SootMethod)iterator.next();
            dot = new DotGraph(m.toString());
            dot.setGraphLabel(m.toString());
            fillDotGraph("X", data.get(m), dot);
            f = new File(SourceLocator.v().getOutputDir(), (new StringBuilder()).append(prefix).append(m.toString()).append(".dot").toString());
        }

        if(drawUnanalysed)
        {
            DotGraph dot;
            File f;
            for(Iterator iterator1 = unanalysed.keySet().iterator(); iterator1.hasNext(); dot.plot(f.getPath()))
            {
                SootMethod m = (SootMethod)iterator1.next();
                dot = new DotGraph(m.toString());
                dot.setGraphLabel((new StringBuilder()).append(m.toString()).append(" (unanalysed)").toString());
                fillDotGraph("X", unanalysed.get(m), dot);
                f = new File(SourceLocator.v().getOutputDir(), (new StringBuilder()).append(prefix).append(m.toString()).append("_u").append(".dot").toString());
            }

        }
    }

    public Object getSummaryFor(SootMethod m)
    {
        if(data.containsKey(m))
            return data.get(m);
        if(unanalysed.containsKey(m))
            return unanalysed.get(m);
        else
            return newInitialSummary();
    }

    public Iterator getAnalysedMethods()
    {
        return data.keySet().iterator();
    }

    protected void doAnalysis(boolean verbose)
    {
        class _cls1IntComparator
            implements Comparator
        {

            public int compare(SootMethod o1, SootMethod o2)
            {
                return ((Integer)order.get(o1)).intValue() - ((Integer)order.get(o2)).intValue();
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((SootMethod)obj, (SootMethod)obj1);
            }

            final AbstractInterproceduralAnalysis this$0;

            _cls1IntComparator()
            {
                this.this$0 = AbstractInterproceduralAnalysis.this;
                super();
            }
        }

        SortedSet queue = new TreeSet(new _cls1IntComparator());
        SootMethod o;
        for(Iterator iterator = order.keySet().iterator(); iterator.hasNext(); queue.add(o))
        {
            o = (SootMethod)iterator.next();
            data.put(o, newInitialSummary());
        }

        Map nb = new HashMap();
        do
        {
            if(queue.isEmpty())
                break;
            SootMethod m = (SootMethod)queue.first();
            queue.remove(m);
            Object newSummary = newInitialSummary();
            Object oldSummary = data.get(m);
            if(nb.containsKey(m))
                nb.put(m, Integer.valueOf(((Integer)nb.get(m)).intValue() + 1));
            else
                nb.put(m, Integer.valueOf(1));
            if(verbose)
                logger.debug((new StringBuilder()).append(" |- processing ").append(m.toString()).append(" (").append(nb.get(m)).append("-st time)").toString());
            analyseMethod(m, newSummary);
            if(!oldSummary.equals(newSummary))
            {
                data.put(m, newSummary);
                queue.addAll(dg.getPredsOf(m));
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/purity/AbstractInterproceduralAnalysis);
    public static final boolean doCheck = false;
    protected final CallGraph cg;
    protected final DirectedGraph dg;
    protected final Map data = new HashMap();
    protected final Map order = new HashMap();
    protected final Map unanalysed = new HashMap();

}
