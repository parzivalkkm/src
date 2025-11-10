// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexReturnPacker.java

package soot.dexpler;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.ReturnStmt;
import soot.jimple.ReturnVoidStmt;

public class DexReturnPacker extends BodyTransformer
{

    public DexReturnPacker()
    {
    }

    public static DexReturnPacker v()
    {
        return new DexReturnPacker();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Unit lastUnit = null;
        for(Iterator unitIt = b.getUnits().iterator(); unitIt.hasNext();)
        {
            Unit curUnit = (Unit)unitIt.next();
            if((curUnit instanceof ReturnStmt) || (curUnit instanceof ReturnVoidStmt))
            {
                if(lastUnit != null && isEqual(lastUnit, curUnit))
                {
                    curUnit.redirectJumpsToThisTo(lastUnit);
                    unitIt.remove();
                } else
                {
                    lastUnit = curUnit;
                }
            } else
            {
                lastUnit = null;
            }
        }

    }

    private boolean isEqual(Unit unit1, Unit unit2)
    {
        if(unit1 == unit2 || unit1.equals(unit2))
            return true;
        if(unit1.getClass() == unit2.getClass())
        {
            if(unit1 instanceof ReturnVoidStmt)
                return true;
            if(unit1 instanceof ReturnStmt)
                return ((ReturnStmt)unit1).getOp() == ((ReturnStmt)unit2).getOp();
        }
        return false;
    }
}
