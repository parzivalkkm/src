// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastDexTrapTightener.java

package soot.toDex;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

public class FastDexTrapTightener extends BodyTransformer
{

    public FastDexTrapTightener(soot.Singletons.Global g)
    {
    }

    public static FastDexTrapTightener v()
    {
        return G.v().soot_toDex_FastDexTrapTightener();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator trapIt = b.getTraps().snapshotIterator();
        do
        {
            if(!trapIt.hasNext())
                break;
            Trap t;
            Unit beginUnit;
            for(t = (Trap)trapIt.next(); !isDexInstruction(beginUnit = t.getBeginUnit()) && t.getBeginUnit() != t.getEndUnit(); t.setBeginUnit(b.getUnits().getSuccOf(beginUnit)));
            if(t.getBeginUnit() == t.getEndUnit())
                trapIt.remove();
        } while(true);
    }

    private boolean isDexInstruction(Unit unit)
    {
        if(unit instanceof IdentityStmt)
        {
            IdentityStmt is = (IdentityStmt)unit;
            return !(is.getRightOp() instanceof ThisRef) && !(is.getRightOp() instanceof ParameterRef);
        } else
        {
            return true;
        }
    }
}
