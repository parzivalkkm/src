// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SideEffectTagger.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.CallGraph;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            FullRWSet, DependenceGraph, RWSet, DependenceTag, 
//            SideEffectAnalysis, UnionFactory, MemoryEfficientRasUnion, Union

public class SideEffectTagger extends BodyTransformer
{
    protected class UniqueRWSets
        implements Iterable
    {

        RWSet getUnique(RWSet s)
        {
            if(s == null)
                return s;
            for(Iterator iterator1 = l.iterator(); iterator1.hasNext();)
            {
                RWSet ret = (RWSet)iterator1.next();
                if(ret.isEquivTo(s))
                    return ret;
            }

            l.add(s);
            return s;
        }

        public Iterator iterator()
        {
            return l.iterator();
        }

        short indexOf(RWSet s)
        {
            short i = 0;
            for(Iterator iterator1 = l.iterator(); iterator1.hasNext();)
            {
                RWSet ret = (RWSet)iterator1.next();
                if(ret.isEquivTo(s))
                    return i;
                i++;
            }

            return -1;
        }

        protected ArrayList l;
        final SideEffectTagger this$0;

        protected UniqueRWSets()
        {
            this.this$0 = SideEffectTagger.this;
            super();
            l = new ArrayList();
        }
    }


    public SideEffectTagger(soot.Singletons.Global g)
    {
        numRWs = 0;
        numWRs = 0;
        numRRs = 0;
        numWWs = 0;
        numNatives = 0;
        startTime = null;
        optionNaive = false;
    }

    public static SideEffectTagger v()
    {
        return G.v().soot_jimple_toolkits_pointer_SideEffectTagger();
    }

    protected void initializationStuff(String phaseName)
    {
        G.v().Union_factory = new UnionFactory() {

            public Union newUnion()
            {
                return new MemoryEfficientRasUnion();
            }

            final SideEffectTagger this$0;

            
            {
                this.this$0 = SideEffectTagger.this;
                super();
            }
        }
;
        if(startTime == null)
            startTime = new Date();
        cg = Scene.v().getCallGraph();
    }

    protected Object keyFor(Stmt s)
    {
        if(s.containsInvokeExpr())
        {
            if(optionNaive)
                throw new RuntimeException("shouldn't get here");
            Iterator it = cg.edgesOutOf(s);
            if(!it.hasNext())
                return Collections.emptyList();
            ArrayList ret = new ArrayList();
            for(; it.hasNext(); ret.add(it.next()));
            return ret;
        } else
        {
            return s;
        }
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        HashMap stmtToReadSet;
        HashMap stmtToWriteSet;
        UniqueRWSets sets;
        DependenceGraph graph;
        Iterator iterator;
        initializationStuff(phaseName);
        SideEffectAnalysis sea = Scene.v().getSideEffectAnalysis();
        optionNaive = PhaseOptions.getBoolean(options, "naive");
        if(!optionNaive)
            sea.findNTRWSets(body.getMethod());
        stmtToReadSet = new HashMap();
        stmtToWriteSet = new HashMap();
        sets = new UniqueRWSets();
        boolean justDoTotallyConservativeThing = "<clinit>".equals(body.getMethod().getName());
        graph = body.getUnits().iterator();
        do
        {
            if(!graph.hasNext())
                break;
            Unit next = (Unit)graph.next();
            Stmt stmt = (Stmt)next;
            if(justDoTotallyConservativeThing || optionNaive && stmt.containsInvokeExpr())
            {
                stmtToReadSet.put(stmt, sets.getUnique(new FullRWSet()));
                stmtToWriteSet.put(stmt, sets.getUnique(new FullRWSet()));
            } else
            {
                Object key = keyFor(stmt);
                if(!stmtToReadSet.containsKey(key))
                {
                    stmtToReadSet.put(key, sets.getUnique(sea.readSet(body.getMethod(), stmt)));
                    stmtToWriteSet.put(key, sets.getUnique(sea.writeSet(body.getMethod(), stmt)));
                }
            }
        } while(true);
        graph = new DependenceGraph();
        iterator = sets.iterator();
_L2:
        RWSet outer;
        Iterator iterator2;
        if(!iterator.hasNext())
            break MISSING_BLOCK_LABEL_365;
        outer = (RWSet)iterator.next();
        iterator2 = sets.iterator();
_L4:
        if(!iterator2.hasNext()) goto _L2; else goto _L1
_L1:
        RWSet inner = (RWSet)iterator2.next();
        if(inner != outer) goto _L3; else goto _L2
_L3:
        if(outer.hasNonEmptyIntersection(inner))
            graph.addEdge(sets.indexOf(outer), sets.indexOf(inner));
          goto _L4
        body.getMethod().addTag(graph);
        Iterator iterator1 = body.getUnits().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit next = (Unit)iterator1.next();
            Stmt stmt = (Stmt)next;
            Object key = !optionNaive || !stmt.containsInvokeExpr() ? keyFor(stmt) : ((Object) (stmt));
            RWSet read = (RWSet)stmtToReadSet.get(key);
            RWSet write = (RWSet)stmtToWriteSet.get(key);
            if(read != null || write != null)
            {
                DependenceTag tag = new DependenceTag();
                if(read != null && read.getCallsNative())
                {
                    tag.setCallsNative();
                    numNatives++;
                } else
                if(write != null && write.getCallsNative())
                {
                    tag.setCallsNative();
                    numNatives++;
                }
                tag.setRead(sets.indexOf(read));
                tag.setWrite(sets.indexOf(write));
                stmt.addTag(tag);
            }
        } while(true);
        return;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/pointer/SideEffectTagger);
    public int numRWs;
    public int numWRs;
    public int numRRs;
    public int numWWs;
    public int numNatives;
    public Date startTime;
    boolean optionNaive;
    private CallGraph cg;

}
