// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Loop.java

package soot.jimple.toolkits.annotation.logic;

import java.util.*;
import soot.Unit;
import soot.jimple.Stmt;
import soot.toolkits.graph.UnitGraph;

public class Loop
{

    Loop(Stmt head, List loopStatements, UnitGraph g)
    {
        header = head;
        this.g = g;
        loopStatements.remove(head);
        loopStatements.add(0, head);
        backJump = (Stmt)loopStatements.get(loopStatements.size() - 1);
        if(!$assertionsDisabled && !g.getSuccsOf(backJump).contains(head))
        {
            throw new AssertionError();
        } else
        {
            this.loopStatements = loopStatements;
            return;
        }
    }

    public Stmt getHead()
    {
        return header;
    }

    public Stmt getBackJumpStmt()
    {
        return backJump;
    }

    public List getLoopStatements()
    {
        return loopStatements;
    }

    public Collection getLoopExits()
    {
        if(loopExits == null)
        {
            loopExits = new HashSet();
            for(Iterator iterator = loopStatements.iterator(); iterator.hasNext();)
            {
                Stmt s = (Stmt)iterator.next();
                Iterator iterator1 = g.getSuccsOf(s).iterator();
                while(iterator1.hasNext()) 
                {
                    Unit succ = (Unit)iterator1.next();
                    if(!loopStatements.contains(succ))
                        loopExits.add(s);
                }
            }

        }
        return loopExits;
    }

    public Collection targetsOfLoopExit(Stmt loopExit)
    {
        if(!$assertionsDisabled && !getLoopExits().contains(loopExit))
            throw new AssertionError();
        List succs = g.getSuccsOf(loopExit);
        Collection res = new HashSet();
        Stmt s;
        for(Iterator iterator = succs.iterator(); iterator.hasNext(); res.add(s))
        {
            Unit u = (Unit)iterator.next();
            s = (Stmt)u;
        }

        res.removeAll(loopStatements);
        return res;
    }

    public boolean loopsForever()
    {
        return getLoopExits().isEmpty();
    }

    public boolean hasSingleExit()
    {
        return getLoopExits().size() == 1;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (header != null ? header.hashCode() : 0);
        result = 31 * result + (loopStatements != null ? loopStatements.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        Loop other = (Loop)obj;
        if(header == null)
        {
            if(other.header != null)
                return false;
        } else
        if(!header.equals(other.header))
            return false;
        if(loopStatements == null)
        {
            if(other.loopStatements != null)
                return false;
        } else
        if(!loopStatements.equals(other.loopStatements))
            return false;
        return true;
    }

    protected final Stmt header;
    protected final Stmt backJump;
    protected final List loopStatements;
    protected final UnitGraph g;
    protected Collection loopExits;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/annotation/logic/Loop.desiredAssertionStatus();

}
