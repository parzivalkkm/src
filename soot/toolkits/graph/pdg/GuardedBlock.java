// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnhancedUnitGraph.java

package soot.toolkits.graph.pdg;

import soot.Unit;

class GuardedBlock
{

    public GuardedBlock(Unit s, Unit e)
    {
        start = s;
        end = e;
    }

    public int hashCode()
    {
        int result = 17;
        result = 37 * result + start.hashCode();
        result = 37 * result + end.hashCode();
        return result;
    }

    public boolean equals(Object rhs)
    {
        if(rhs == this)
            return true;
        if(!(rhs instanceof GuardedBlock))
        {
            return false;
        } else
        {
            GuardedBlock rhsGB = (GuardedBlock)rhs;
            return start == rhsGB.start && end == rhsGB.end;
        }
    }

    Unit start;
    Unit end;
}
