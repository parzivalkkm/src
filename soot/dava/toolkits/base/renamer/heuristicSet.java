// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   heuristicSet.java

package soot.dava.toolkits.base.renamer;

import java.io.PrintStream;
import java.util.*;
import soot.Local;

// Referenced classes of package soot.dava.toolkits.base.renamer:
//            heuristicTuple

public class heuristicSet
{

    public heuristicSet()
    {
        set = new HashMap();
    }

    private heuristicTuple getTuple(Local var)
    {
        return (heuristicTuple)set.get(var);
    }

    public void add(Local var, int bits)
    {
        heuristicTuple temp = new heuristicTuple(bits);
        set.put(var, temp);
    }

    public void addCastString(Local var, String castString)
    {
        heuristicTuple retrieved = getTuple(var);
        retrieved.addCastString(castString);
    }

    public List getCastStrings(Local var)
    {
        heuristicTuple retrieved = getTuple(var);
        return retrieved.getCastStrings();
    }

    public void setFieldName(Local var, String fieldName)
    {
        heuristicTuple retrieved = getTuple(var);
        retrieved.setFieldName(fieldName);
    }

    public List getFieldName(Local var)
    {
        heuristicTuple retrieved = getTuple(var);
        return retrieved.getFieldName();
    }

    public void setObjectClassName(Local var, String objectClassName)
    {
        heuristicTuple retrieved = getTuple(var);
        retrieved.setObjectClassName(objectClassName);
    }

    public List getObjectClassName(Local var)
    {
        heuristicTuple retrieved = getTuple(var);
        return retrieved.getObjectClassName();
    }

    public void setMethodName(Local var, String methodName)
    {
        heuristicTuple retrieved = getTuple(var);
        retrieved.setMethodName(methodName);
    }

    public List getMethodName(Local var)
    {
        heuristicTuple retrieved = getTuple(var);
        return retrieved.getMethodName();
    }

    public void setHeuristic(Local var, int bitIndex)
    {
        heuristicTuple retrieved = getTuple(var);
        retrieved.setHeuristic(bitIndex);
    }

    public boolean getHeuristic(Local var, int bitIndex)
    {
        heuristicTuple retrieved = getTuple(var);
        return retrieved.getHeuristic(bitIndex);
    }

    public boolean isAnyHeuristicSet(Local var)
    {
        heuristicTuple retrieved = getTuple(var);
        return retrieved.isAnyHeuristicSet();
    }

    public void print()
    {
        Object local;
        String tuple;
        for(Iterator it = set.keySet().iterator(); it.hasNext(); System.out.println((new StringBuilder()).append(local).append("  ").append(tuple).append(" DefinedType: ").append(((Local)local).getType()).toString()))
        {
            local = it.next();
            heuristicTuple temp = (heuristicTuple)set.get(local);
            tuple = temp.getPrint();
        }

    }

    public Iterator getLocalsIterator()
    {
        return set.keySet().iterator();
    }

    public boolean contains(Local var)
    {
        return set.get(var) != null;
    }

    HashMap set;
}
