// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopFinder.java

package soot.jimple.toolkits.annotation.logic;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.toolkits.graph.*;

// Referenced classes of package soot.jimple.toolkits.annotation.logic:
//            Loop

public class LoopFinder extends BodyTransformer
{

    public LoopFinder()
    {
        loops = null;
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        getLoops(b);
    }

    public Set getLoops(Body b)
    {
        if(loops != null)
            return loops;
        else
            return getLoops(((UnitGraph) (ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b))));
    }

    public Set getLoops(UnitGraph g)
    {
        if(this.loops != null)
            return this.loops;
        MHGDominatorsFinder a = new MHGDominatorsFinder(g);
        Map loops = new HashMap();
        for(Iterator iterator = g.getBody().getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            List succs = g.getSuccsOf(u);
            List dominaters = a.getDominators(u);
            List headers = new ArrayList();
            Iterator iterator2 = succs.iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                Unit succ = (Unit)iterator2.next();
                if(dominaters.contains(succ))
                    headers.add((Stmt)succ);
            } while(true);
            iterator2 = headers.iterator();
            while(iterator2.hasNext()) 
            {
                Unit header = (Unit)iterator2.next();
                List loopBody = getLoopBodyFor(header, u, g);
                if(loops.containsKey(header))
                {
                    List lb1 = (List)loops.get(header);
                    loops.put((Stmt)header, union(lb1, loopBody));
                } else
                {
                    loops.put((Stmt)header, loopBody);
                }
            }
        }

        Set ret = new HashSet();
        java.util.Map.Entry entry;
        for(Iterator iterator1 = loops.entrySet().iterator(); iterator1.hasNext(); ret.add(new Loop((Stmt)entry.getKey(), (List)entry.getValue(), g)))
            entry = (java.util.Map.Entry)iterator1.next();

        this.loops = ret;
        return ret;
    }

    private List getLoopBodyFor(Unit header, Unit node, UnitGraph g)
    {
        List loopBody = new ArrayList();
        Deque stack = new ArrayDeque();
        loopBody.add((Stmt)header);
        stack.push(node);
        do
        {
            if(stack.isEmpty())
                break;
            Stmt next = (Stmt)stack.pop();
            if(!loopBody.contains(next))
            {
                loopBody.add(0, next);
                Iterator iterator = g.getPredsOf(next).iterator();
                while(iterator.hasNext()) 
                {
                    Unit u = (Unit)iterator.next();
                    stack.push(u);
                }
            }
        } while(true);
        if(!$assertionsDisabled && (node != header || loopBody.size() != 1) && loopBody.get(loopBody.size() - 2) != node)
            throw new AssertionError();
        if(!$assertionsDisabled && loopBody.get(loopBody.size() - 1) != header)
            throw new AssertionError();
        else
            return loopBody;
    }

    private List union(List l1, List l2)
    {
        Iterator iterator = l2.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Stmt next = (Stmt)iterator.next();
            if(!l1.contains(next))
                l1.add(next);
        } while(true);
        return l1;
    }

    private Set loops;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/annotation/logic/LoopFinder.desiredAssertionStatus();

}
