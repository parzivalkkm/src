// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexArrayInitDetector.java

package soot.toDex;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

public class DexArrayInitDetector
{

    public DexArrayInitDetector()
    {
        arrayInitToFillValues = new HashMap();
        ignoreUnits = new HashSet();
        minimumArrayLength = -1;
    }

    public void constructArrayInitializations(Body body)
    {
        Unit arrayInitStmt = null;
        List arrayValues = null;
        Set curIgnoreUnits = null;
        int arraySize = 0;
        Value concernedArray = null;
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(!(u instanceof AssignStmt))
            {
                arrayValues = null;
            } else
            {
                AssignStmt assignStmt = (AssignStmt)u;
                if(assignStmt.getRightOp() instanceof NewArrayExpr)
                {
                    NewArrayExpr newArrayExp = (NewArrayExpr)assignStmt.getRightOp();
                    if(newArrayExp.getSize() instanceof IntConstant)
                    {
                        IntConstant intConst = (IntConstant)newArrayExp.getSize();
                        if(minimumArrayLength == -1 || intConst.value >= minimumArrayLength)
                        {
                            arrayValues = new ArrayList();
                            arraySize = intConst.value;
                            curIgnoreUnits = new HashSet();
                            concernedArray = assignStmt.getLeftOp();
                        }
                    } else
                    {
                        arrayValues = null;
                    }
                } else
                if((assignStmt.getLeftOp() instanceof ArrayRef) && (assignStmt.getRightOp() instanceof IntConstant) && arrayValues != null)
                {
                    ArrayRef aref = (ArrayRef)assignStmt.getLeftOp();
                    if(aref.getBase() != concernedArray)
                        arrayValues = null;
                    else
                    if(aref.getIndex() instanceof IntConstant)
                    {
                        IntConstant intConst = (IntConstant)aref.getIndex();
                        if(intConst.value == arrayValues.size())
                        {
                            arrayValues.add(assignStmt.getRightOp());
                            if(intConst.value == 0)
                                arrayInitStmt = u;
                            else
                            if(intConst.value == arraySize - 1)
                            {
                                curIgnoreUnits.add(u);
                                checkAndSave(arrayInitStmt, arrayValues, arraySize, curIgnoreUnits);
                                arrayValues = null;
                            } else
                            {
                                curIgnoreUnits.add(u);
                            }
                        } else
                        {
                            arrayValues = null;
                        }
                    } else
                    {
                        arrayValues = null;
                    }
                } else
                {
                    arrayValues = null;
                }
            }
        } while(true);
    }

    public void setMinimumArrayLength(int l)
    {
        minimumArrayLength = l;
    }

    private void checkAndSave(Unit arrayInitStmt, List arrayValues, int arraySize, Set curIgnoreUnits)
    {
        if(arrayValues != null && arrayValues.size() == arraySize && arrayInitStmt != null)
        {
            arrayInitToFillValues.put(arrayInitStmt, arrayValues);
            ignoreUnits.addAll(curIgnoreUnits);
        }
    }

    public List getValuesForArrayInit(Unit arrayInit)
    {
        return (List)arrayInitToFillValues.get(arrayInit);
    }

    public Set getIgnoreUnits()
    {
        return ignoreUnits;
    }

    public void fixTraps(Body activeBody)
    {
        Iterator trapIt = activeBody.getTraps().iterator();
label0:
        do
        {
            if(!trapIt.hasNext())
                break;
            Trap t = (Trap)trapIt.next();
            Unit beginUnit = t.getBeginUnit();
            Unit endUnit = t.getEndUnit();
            do
            {
                if(!ignoreUnits.contains(beginUnit))
                    break;
                beginUnit = activeBody.getUnits().getPredOf(beginUnit);
                if(beginUnit != endUnit)
                    continue;
                trapIt.remove();
                continue label0;
            } while(!arrayInitToFillValues.containsKey(beginUnit));
            while(ignoreUnits.contains(endUnit)) 
            {
                endUnit = activeBody.getUnits().getSuccOf(endUnit);
                if(beginUnit == endUnit)
                {
                    trapIt.remove();
                    continue label0;
                }
            }
            t.setBeginUnit(beginUnit);
            t.setEndUnit(endUnit);
        } while(true);
    }

    private Map arrayInitToFillValues;
    private Set ignoreUnits;
    private int minimumArrayLength;
}
