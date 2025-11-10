// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldRWTagger.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.CallGraph;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            SideEffectAnalysis, FullRWSet, DumbPointerAnalysis, RWSet, 
//            UnionFactory, FullObjectSet, Union

public class FieldRWTagger extends BodyTransformer
{
    protected class UniqueRWSets
        implements Iterable
    {

        RWSet getUnique(RWSet s)
        {
            if(s != null)
            {
                for(Iterator iterator1 = l.iterator(); iterator1.hasNext();)
                {
                    RWSet ret = (RWSet)iterator1.next();
                    if(ret.isEquivTo(s))
                        return ret;
                }

                l.add(s);
            }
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

        protected final ArrayList l = new ArrayList();
        final FieldRWTagger this$0;

        protected UniqueRWSets()
        {
            this.this$0 = FieldRWTagger.this;
            super();
        }
    }


    public FieldRWTagger(soot.Singletons.Global g)
    {
        numRWs = 0;
        numWRs = 0;
        numRRs = 0;
        numWWs = 0;
        numNatives = 0;
        startTime = null;
        optionDontTag = false;
        optionNaive = false;
    }

    public static FieldRWTagger v()
    {
        return G.v().soot_jimple_toolkits_pointer_FieldRWTagger();
    }

    protected void initializationStuff(String phaseName)
    {
        if(G.v().Union_factory == null)
            G.v().Union_factory = new UnionFactory() {

                public Union newUnion()
                {
                    return FullObjectSet.v();
                }

                final FieldRWTagger this$0;

            
            {
                this.this$0 = FieldRWTagger.this;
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
        initializationStuff(phaseName);
        SideEffectAnalysis sea = new SideEffectAnalysis(DumbPointerAnalysis.v(), Scene.v().getCallGraph());
        sea.findNTRWSets(body.getMethod());
        HashMap stmtToReadSet = new HashMap();
        HashMap stmtToWriteSet = new HashMap();
        UniqueRWSets sets = new UniqueRWSets();
        optionDontTag = PhaseOptions.getBoolean(options, "dont-tag");
        boolean justDoTotallyConservativeThing = "<clinit>".equals(body.getMethod().getName());
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            Stmt stmt = (Stmt)u;
            if(stmt.containsInvokeExpr())
                if(justDoTotallyConservativeThing)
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
    }

    public int numRWs;
    public int numWRs;
    public int numRRs;
    public int numWWs;
    public int numNatives;
    public Date startTime;
    boolean optionDontTag;
    boolean optionNaive;
    private CallGraph cg;
}
