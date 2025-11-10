// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrayRWFinder.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.toolkits.pointer.*;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSection

public class StrayRWFinder extends BackwardFlowAnalysis
{

    StrayRWFinder(UnitGraph graph, Body b, List tns)
    {
        super(graph);
        emptySet = new ArraySparseSet();
        body = b;
        this.tns = tns;
        if(G.v().Union_factory == null)
            G.v().Union_factory = new UnionFactory() {

                public Union newUnion()
                {
                    return FullObjectSet.v();
                }

                final StrayRWFinder this$0;

            
            {
                this.this$0 = StrayRWFinder.this;
                super();
            }
            }
;
        sea = Scene.v().getSideEffectAnalysis();
        sea.findNTRWSets(body.getMethod());
        doAnalysis();
    }

    protected Object newInitialFlow()
    {
        return emptySet.clone();
    }

    protected Object entryInitialFlow()
    {
        return emptySet.clone();
    }

    protected void flowThrough(Object inValue, Object unit, Object outValue)
    {
        FlowSet in = (FlowSet)inValue;
        FlowSet out = (FlowSet)outValue;
        RWSet stmtRead = sea.readSet(body.getMethod(), (Stmt)unit);
        RWSet stmtWrite = sea.writeSet(body.getMethod(), (Stmt)unit);
        boolean addSelf = Boolean.FALSE.booleanValue();
        Iterator tnIt = tns.iterator();
        do
        {
            if(!tnIt.hasNext())
                break;
            CriticalSection tn = (CriticalSection)tnIt.next();
            if(stmtRead.hasNonEmptyIntersection(tn.write) || stmtWrite.hasNonEmptyIntersection(tn.read) || stmtWrite.hasNonEmptyIntersection(tn.write))
                addSelf = Boolean.TRUE.booleanValue();
        } while(true);
        in.copy(out);
        if(addSelf)
        {
            CriticalSection tn = new CriticalSection(false, body.getMethod(), 0);
            tn.entermonitor = (Stmt)unit;
            tn.units.add((Unit)unit);
            tn.read.union(stmtRead);
            tn.write.union(stmtWrite);
            out.add(tn);
        }
    }

    protected void merge(Object in1, Object in2, Object out)
    {
        FlowSet inSet1 = ((FlowSet)in1).clone();
        FlowSet inSet2 = ((FlowSet)in2).clone();
        FlowSet outSet = (FlowSet)out;
        inSet1.union(inSet2, outSet);
    }

    protected void copy(Object source, Object dest)
    {
        FlowSet sourceSet = (FlowSet)source;
        FlowSet destSet = (FlowSet)dest;
        sourceSet.copy(destSet);
    }

    FlowSet emptySet;
    Map unitToGenerateSet;
    Body body;
    SideEffectAnalysis sea;
    List tns;
}
