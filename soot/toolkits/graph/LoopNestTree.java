// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopNestTree.java

package soot.toolkits.graph;

import java.util.*;
import soot.Body;
import soot.jimple.toolkits.annotation.logic.Loop;
import soot.jimple.toolkits.annotation.logic.LoopFinder;

public class LoopNestTree extends TreeSet
{
    private static class LoopNestTreeComparator
        implements Comparator
    {

        public int compare(Loop loop1, Loop loop2)
        {
            Collection stmts1 = loop1.getLoopStatements();
            Collection stmts2 = loop2.getLoopStatements();
            if(stmts1.equals(stmts2))
                if(!$assertionsDisabled && !loop1.getHead().equals(loop2.getHead()))
                    throw new AssertionError();
                else
                    return 0;
            if(stmts1.containsAll(stmts2))
                return 1;
            return !stmts2.containsAll(stmts1) ? 1 : -1;
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((Loop)obj, (Loop)obj1);
        }

        static final boolean $assertionsDisabled = !soot/toolkits/graph/LoopNestTree.desiredAssertionStatus();


        private LoopNestTreeComparator()
        {
        }

    }


    public LoopNestTree(Body b)
    {
        this(computeLoops(b));
    }

    public LoopNestTree(Collection loops)
    {
        super(new LoopNestTreeComparator());
        addAll(loops);
    }

    private static Collection computeLoops(Body b)
    {
        return (new LoopFinder()).getLoops(b);
    }

    public boolean hasNestedLoops()
    {
        LoopNestTreeComparator comp = new LoopNestTreeComparator();
        Iterator iterator = iterator();
label0:
        do
            if(iterator.hasNext())
            {
                Loop loop1 = (Loop)iterator.next();
                Iterator iterator1 = iterator();
                Loop loop2;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    loop2 = (Loop)iterator1.next();
                } while(comp.compare(loop1, loop2) == 0);
                break;
            } else
            {
                return false;
            }
        while(true);
        return true;
    }
}
