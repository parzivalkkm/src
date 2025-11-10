// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JumpFunctions.java

package heros.solver;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import heros.EdgeFunction;
import java.util.*;

public class JumpFunctions
{

    public JumpFunctions(EdgeFunction allTop)
    {
        nonEmptyReverseLookup = HashBasedTable.create();
        nonEmptyForwardLookup = HashBasedTable.create();
        nonEmptyLookupByTargetNode = new LinkedHashMap();
        this.allTop = allTop;
    }

    public synchronized void addFunction(Object sourceVal, Object target, Object targetVal, EdgeFunction function)
    {
        if(!$assertionsDisabled && sourceVal == null)
            throw new AssertionError();
        if(!$assertionsDisabled && target == null)
            throw new AssertionError();
        if(!$assertionsDisabled && targetVal == null)
            throw new AssertionError();
        if(!$assertionsDisabled && function == null)
            throw new AssertionError();
        if(function.equalTo(allTop))
            return;
        Map sourceValToFunc = (Map)nonEmptyReverseLookup.get(target, targetVal);
        if(sourceValToFunc == null)
        {
            sourceValToFunc = new LinkedHashMap();
            nonEmptyReverseLookup.put(target, targetVal, sourceValToFunc);
        }
        sourceValToFunc.put(sourceVal, function);
        Map targetValToFunc = (Map)nonEmptyForwardLookup.get(sourceVal, target);
        if(targetValToFunc == null)
        {
            targetValToFunc = new LinkedHashMap();
            nonEmptyForwardLookup.put(sourceVal, target, targetValToFunc);
        }
        targetValToFunc.put(targetVal, function);
        Table table = (Table)nonEmptyLookupByTargetNode.get(target);
        if(table == null)
        {
            table = HashBasedTable.create();
            nonEmptyLookupByTargetNode.put(target, table);
        }
        table.put(sourceVal, targetVal, function);
    }

    public synchronized Map reverseLookup(Object target, Object targetVal)
    {
        if(!$assertionsDisabled && target == null)
            throw new AssertionError();
        if(!$assertionsDisabled && targetVal == null)
            throw new AssertionError();
        Map res = (Map)nonEmptyReverseLookup.get(target, targetVal);
        if(res == null)
            return Collections.emptyMap();
        else
            return res;
    }

    public synchronized Map forwardLookup(Object sourceVal, Object target)
    {
        if(!$assertionsDisabled && sourceVal == null)
            throw new AssertionError();
        if(!$assertionsDisabled && target == null)
            throw new AssertionError();
        Map res = (Map)nonEmptyForwardLookup.get(sourceVal, target);
        if(res == null)
            return Collections.emptyMap();
        else
            return res;
    }

    public synchronized Set lookupByTarget(Object target)
    {
        if(!$assertionsDisabled && target == null)
            throw new AssertionError();
        Table table = (Table)nonEmptyLookupByTargetNode.get(target);
        if(table == null)
            return Collections.emptySet();
        Set res = table.cellSet();
        if(res == null)
            return Collections.emptySet();
        else
            return res;
    }

    public synchronized boolean removeFunction(Object sourceVal, Object target, Object targetVal)
    {
        if(!$assertionsDisabled && sourceVal == null)
            throw new AssertionError();
        if(!$assertionsDisabled && target == null)
            throw new AssertionError();
        if(!$assertionsDisabled && targetVal == null)
            throw new AssertionError();
        Map sourceValToFunc = (Map)nonEmptyReverseLookup.get(target, targetVal);
        if(sourceValToFunc == null)
            return false;
        if(sourceValToFunc.remove(sourceVal) == null)
            return false;
        if(sourceValToFunc.isEmpty())
            nonEmptyReverseLookup.remove(targetVal, targetVal);
        Map targetValToFunc = (Map)nonEmptyForwardLookup.get(sourceVal, target);
        if(targetValToFunc == null)
            return false;
        if(targetValToFunc.remove(targetVal) == null)
            return false;
        if(targetValToFunc.isEmpty())
            nonEmptyForwardLookup.remove(sourceVal, target);
        Table table = (Table)nonEmptyLookupByTargetNode.get(target);
        if(table == null)
            return false;
        if(table.remove(sourceVal, targetVal) == null)
            return false;
        if(table.isEmpty())
            nonEmptyLookupByTargetNode.remove(target);
        return true;
    }

    public synchronized void clear()
    {
        nonEmptyForwardLookup.clear();
        nonEmptyLookupByTargetNode.clear();
        nonEmptyReverseLookup.clear();
    }

    protected Table nonEmptyReverseLookup;
    protected Table nonEmptyForwardLookup;
    protected Map nonEmptyLookupByTargetNode;
    private final EdgeFunction allTop;
    static final boolean $assertionsDisabled = !heros/solver/JumpFunctions.desiredAssertionStatus();

}
