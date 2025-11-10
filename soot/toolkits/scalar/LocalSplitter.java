// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalSplitter.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.exceptions.ThrowAnalysis;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.util.Chain;
import soot.util.LocalBitSetPacker;

// Referenced classes of package soot.toolkits.scalar:
//            UnitValueBoxPair, LocalDefs, LocalUses, LocalDefsFactory

public class LocalSplitter extends BodyTransformer
{

    public LocalSplitter(soot.Singletons.Global g)
    {
    }

    public LocalSplitter(ThrowAnalysis ta)
    {
        this(ta, false);
    }

    public LocalSplitter(ThrowAnalysis ta, boolean omitExceptingUnitEdges)
    {
        throwAnalysis = ta;
        this.omitExceptingUnitEdges = omitExceptingUnitEdges;
    }

    public static LocalSplitter v()
    {
        return G.v().soot_toolkits_scalar_LocalSplitter();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Splitting locals...").toString());
        if(Options.v().time())
        {
            Timers.v().splitTimer.start();
            Timers.v().splitPhase1Timer.start();
        }
        if(throwAnalysis == null)
            throwAnalysis = Scene.v().getDefaultThrowAnalysis();
        if(!omitExceptingUnitEdges)
            omitExceptingUnitEdges = Options.v().omit_excepting_unit_edges();
        LocalBitSetPacker localPacker = new LocalBitSetPacker(body);
        localPacker.pack();
        ExceptionalUnitGraph graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, throwAnalysis, omitExceptingUnitEdges);
        LocalDefs defs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(graph, true);
        LocalUses uses = LocalUses.Factory.newLocalUses(graph, defs);
        if(Options.v().time())
        {
            Timers.v().splitPhase1Timer.end();
            Timers.v().splitPhase2Timer.start();
        }
        int localCount = localPacker.getLocalCount();
        BitSet localsVisited = new BitSet(localCount);
        BitSet localsToSplit = new BitSet(localCount);
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit s = (Unit)iterator.next();
            Iterator defsInUnitItr = s.getDefBoxes().iterator();
            if(defsInUnitItr.hasNext())
            {
                Value value = ((ValueBox)defsInUnitItr.next()).getValue();
                if(value instanceof Local)
                {
                    int localNumber = ((Local)value).getNumber();
                    if(localsVisited.get(localNumber))
                        localsToSplit.set(localNumber);
                    else
                        localsVisited.set(localNumber);
                }
            }
        } while(true);
        int w = 0;
        Set visited = new HashSet();
        iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit s = (Unit)iterator.next();
            Iterator defsInUnitItr = s.getDefBoxes().iterator();
            if(defsInUnitItr.hasNext())
            {
                Value singleDef = ((ValueBox)defsInUnitItr.next()).getValue();
                if(defsInUnitItr.hasNext())
                    throw new RuntimeException("stmt with more than 1 defbox!");
                if((singleDef instanceof Local) && !visited.remove(s))
                {
                    Local oldLocal = (Local)singleDef;
                    if(localsToSplit.get(oldLocal.getNumber()))
                    {
                        Local newLocal = (Local)oldLocal.clone();
                        String name = newLocal.getName();
                        if(name != null)
                            newLocal.setName((new StringBuilder()).append(name).append('#').append(++w).toString());
                        body.getLocals().add(newLocal);
                        Deque queue = new ArrayDeque();
                        queue.addFirst(s);
                        do
                        {
                            Unit head = (Unit)queue.removeFirst();
                            if(visited.add(head))
                            {
                                Iterator iterator1 = uses.getUsesOf(head).iterator();
                                do
                                {
                                    if(!iterator1.hasNext())
                                        break;
                                    UnitValueBoxPair use = (UnitValueBoxPair)iterator1.next();
                                    ValueBox vb = use.valueBox;
                                    Value v = vb.getValue();
                                    if(v != newLocal && (v instanceof Local))
                                    {
                                        queue.addAll(defs.getDefsOfAt((Local)v, use.unit));
                                        vb.setValue(newLocal);
                                    }
                                } while(true);
                                iterator1 = head.getDefBoxes().iterator();
                                do
                                {
                                    if(!iterator1.hasNext())
                                        break;
                                    ValueBox vb = (ValueBox)iterator1.next();
                                    Value v = vb.getValue();
                                    if(v instanceof Local)
                                        vb.setValue(newLocal);
                                } while(true);
                            }
                        } while(!queue.isEmpty());
                        visited.remove(s);
                    }
                }
            }
        } while(true);
        localPacker.unpack();
        if(Options.v().time())
        {
            Timers.v().splitPhase2Timer.end();
            Timers.v().splitTimer.end();
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/LocalSplitter);
    protected ThrowAnalysis throwAnalysis;
    protected boolean omitExceptingUnitEdges;

}
