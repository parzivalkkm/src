// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   heuristicTuple.java

package soot.dava.toolkits.base.renamer;

import java.util.*;

// Referenced classes of package soot.dava.toolkits.base.renamer:
//            infoGatheringAnalysis

public class heuristicTuple
{

    public heuristicTuple(int bits)
    {
        heuristics = new BitSet(bits);
        methodName = new Vector();
        objectClassName = new Vector();
        fieldName = new Vector();
        castStrings = new Vector();
        bitSetSize = bits;
    }

    public void addCastString(String castString)
    {
        castStrings.add(castString);
        setHeuristic(10);
    }

    public List getCastStrings()
    {
        return castStrings;
    }

    public void setFieldName(String fieldName)
    {
        this.fieldName.add(fieldName);
        setHeuristic(8);
    }

    public List getFieldName()
    {
        return fieldName;
    }

    public void setObjectClassName(String objectClassName)
    {
        this.objectClassName.add(objectClassName);
        setHeuristic(0);
    }

    public List getObjectClassName()
    {
        return objectClassName;
    }

    public void setMethodName(String methodName)
    {
        this.methodName.add(methodName);
        setHeuristic(1);
        if(methodName.startsWith("get") || methodName.startsWith("set"))
            setHeuristic(2);
    }

    public List getMethodName()
    {
        return methodName;
    }

    public void setHeuristic(int bitIndex)
    {
        heuristics.set(bitIndex);
    }

    public boolean getHeuristic(int bitIndex)
    {
        return heuristics.get(bitIndex);
    }

    public boolean isAnyHeuristicSet()
    {
        return !heuristics.isEmpty();
    }

    public String getPrint()
    {
        String temp = "BitSet: ";
        for(int i = 0; i < bitSetSize; i++)
            if(getHeuristic(i))
                temp = temp.concat("1");
            else
                temp = temp.concat("0");

        temp = temp.concat((new StringBuilder()).append("  Field: ").append(fieldName.toString()).toString());
        temp = temp.concat("  Method: ");
        for(Iterator it = getMethodName().iterator(); it.hasNext();)
            temp = temp.concat((new StringBuilder()).append((String)it.next()).append(" , ").toString());

        temp = temp.concat((new StringBuilder()).append("  Class: ").append(objectClassName.toString()).toString());
        return temp;
    }

    BitSet heuristics;
    int bitSetSize;
    Vector methodName;
    Vector objectClassName;
    Vector fieldName;
    Vector castStrings;
}
