// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CPFlowSet.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import java.util.HashMap;
import soot.Local;
import soot.SootField;
import soot.dava.DecompilationException;
import soot.toolkits.scalar.AbstractFlowSet;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.dava.toolkits.base.AST.structuredAnalysis:
//            DavaFlowSet, CPTuple, CPVariable

public class CPFlowSet extends DavaFlowSet
{

    public CPFlowSet()
    {
    }

    public CPFlowSet(CPFlowSet other)
    {
        numElements = other.numElements;
        maxElements = other.maxElements;
        elements = new CPTuple[other.getElementCount()];
        for(int i = 0; i < other.getElementCount(); i++)
            if(other.getElementAt(i) != null)
                ((CPTuple[])elements)[i] = ((CPTuple)other.getElementAt(i)).clone();
            else
                ((CPTuple[])elements)[i] = null;

        breakList = (HashMap)other.breakList.clone();
        continueList = (HashMap)other.continueList.clone();
        implicitBreaks = (HashMap)other.implicitBreaks.clone();
        implicitContinues = (HashMap)other.implicitContinues.clone();
    }

    public Object contains(String className, String localOrField)
    {
        for(int i = 0; i < numElements; i++)
        {
            CPTuple current = (CPTuple)getElementAt(i);
            if(!current.getSootClassName().equals(className))
                continue;
            if(current.containsField())
            {
                if(current.getVariable().getSootField().getName().equals(localOrField))
                    return current.getValue();
                continue;
            }
            if(current.containsLocal() && current.getVariable().getLocal().getName().equals(localOrField))
                return current.getValue();
        }

        return null;
    }

    public void addIfNotPresent(CPTuple newTuple)
    {
        for(int i = 0; i < numElements; i++)
        {
            CPTuple current = ((CPTuple[])elements)[i];
            if(!current.getSootClassName().equals(newTuple.getSootClassName()))
                continue;
            CPVariable curVar = current.getVariable();
            CPVariable newTupleVar = newTuple.getVariable();
            if(curVar.equals(newTupleVar))
            {
                current.setValue(newTuple.getValue());
                return;
            }
        }

        add(newTuple);
    }

    public void addIfNotPresentButDontUpdate(CPTuple newTuple)
    {
        for(int i = 0; i < numElements; i++)
        {
            CPTuple current = ((CPTuple[])elements)[i];
            if(!current.getSootClassName().equals(newTuple.getSootClassName()))
                continue;
            CPVariable curVar = current.getVariable();
            CPVariable newTupleVar = newTuple.getVariable();
            if(!curVar.equals(newTupleVar))
                continue;
            if(current.isTop())
                current.setValue(newTuple.getValue());
            return;
        }

    }

    public void intersection(FlowSet otherFlow, FlowSet destFlow)
    {
        if(!(otherFlow instanceof CPFlowSet) || !(destFlow instanceof CPFlowSet))
        {
            super.intersection(otherFlow, destFlow);
            return;
        }
        CPFlowSet other = (CPFlowSet)otherFlow;
        CPFlowSet dest = (CPFlowSet)destFlow;
        CPFlowSet workingSet;
        if(dest == other || dest == this)
        {
            workingSet = new CPFlowSet();
        } else
        {
            workingSet = dest;
            workingSet.clear();
        }
        for(int i = 0; i < numElements; i++)
        {
            CPTuple thisTuple = (CPTuple)getElementAt(i);
            String className = thisTuple.getSootClassName();
            CPVariable thisVar = thisTuple.getVariable();
            CPTuple matchFound = null;
            CPTuple otherTuple = null;
            int j = 0;
            do
            {
                if(j >= other.numElements)
                    break;
                otherTuple = (CPTuple)other.getElementAt(j);
                String tempClass = otherTuple.getSootClassName();
                if(tempClass.equals(className) && otherTuple.getVariable().equals(thisVar))
                {
                    matchFound = otherTuple;
                    break;
                }
                j++;
            } while(true);
            if(matchFound != null)
            {
                if(thisTuple.isTop())
                {
                    workingSet.add(thisTuple.clone());
                    continue;
                }
                if(matchFound.isTop())
                {
                    workingSet.add(matchFound.clone());
                    continue;
                }
                if(!matchFound.isTop() && !thisTuple.isTop())
                {
                    Object matchedValue = matchFound.getValue();
                    Object thisValue = thisTuple.getValue();
                    if(matchedValue.equals(thisValue))
                        workingSet.add(thisTuple.clone());
                    else
                        workingSet.add(new CPTuple(className, thisVar, true));
                } else
                {
                    throw new DecompilationException("Ran out of cases in CPVariable values...report bug to developer");
                }
            } else
            {
                workingSet.add(thisTuple.clone());
            }
        }

        for(int i = 0; i < other.numElements; i++)
        {
            CPTuple otherTuple = (CPTuple)other.getElementAt(i);
            String otherClassName = otherTuple.getSootClassName();
            CPVariable otherVar = otherTuple.getVariable();
            boolean inBoth = false;
            int j = 0;
            do
            {
                if(j >= numElements)
                    break;
                CPTuple thisTuple = (CPTuple)getElementAt(j);
                String thisClassName = thisTuple.getSootClassName();
                CPVariable thisVar = thisTuple.getVariable();
                if(otherClassName.equals(thisClassName) && thisVar.equals(otherVar))
                {
                    inBoth = true;
                    break;
                }
                j++;
            } while(true);
            if(!inBoth)
                workingSet.add(otherTuple.clone());
        }

    }

    public CPFlowSet clone()
    {
        return new CPFlowSet(this);
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append("Printing CPFlowSet: ");
        for(int i = 0; i < numElements; i++)
            b.append((new StringBuilder()).append("\n").append(((CPTuple[])elements)[i].toString()).toString());

        b.append("\n");
        return b.toString();
    }

    public volatile DavaFlowSet clone()
    {
        return clone();
    }

    public volatile AbstractFlowSet clone()
    {
        return clone();
    }

    public volatile FlowSet clone()
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }
}
