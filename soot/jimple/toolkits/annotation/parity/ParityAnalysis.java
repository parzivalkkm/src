// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParityAnalysis.java

package soot.jimple.toolkits.annotation.parity;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.ForwardFlowAnalysis;
import soot.toolkits.scalar.LiveLocals;
import soot.util.Chain;

public class ParityAnalysis extends ForwardFlowAnalysis
{
    public static final class Parity extends Enum
    {

        public static Parity[] values()
        {
            return (Parity[])$VALUES.clone();
        }

        public static Parity valueOf(String name)
        {
            return (Parity)Enum.valueOf(soot/jimple/toolkits/annotation/parity/ParityAnalysis$Parity, name);
        }

        static Parity valueOf(int v)
        {
            return v % 2 != 0 ? ODD : EVEN;
        }

        static Parity valueOf(long v)
        {
            return v % 2L != 0L ? ODD : EVEN;
        }

        public static final Parity TOP;
        public static final Parity BOTTOM;
        public static final Parity EVEN;
        public static final Parity ODD;
        private static final Parity $VALUES[];

        static 
        {
            TOP = new Parity("TOP", 0);
            BOTTOM = new Parity("BOTTOM", 1);
            EVEN = new Parity("EVEN", 2);
            ODD = new Parity("ODD", 3);
            $VALUES = (new Parity[] {
                TOP, BOTTOM, EVEN, ODD
            });
        }

        private Parity(String s, int i)
        {
            super(s, i);
        }
    }


    public ParityAnalysis(UnitGraph g, LiveLocals filter)
    {
        super(g);
        body = g.getBody();
        this.filter = filter;
        filterUnitToBeforeFlow = new HashMap();
        filterUnitToAfterFlow = new HashMap();
        buildBeforeFilterMap();
        doAnalysis();
    }

    public ParityAnalysis(UnitGraph g)
    {
        super(g);
        body = g.getBody();
        filter = null;
        doAnalysis();
    }

    private void buildBeforeFilterMap()
    {
        Unit s;
        Map map;
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext(); filterUnitToBeforeFlow.put(s, map))
        {
            s = (Unit)iterator.next();
            map = new HashMap();
            Local l;
            for(Iterator iterator1 = filter.getLiveLocalsBefore(s).iterator(); iterator1.hasNext(); map.put(l, Parity.BOTTOM))
                l = (Local)iterator1.next();

        }

    }

    protected void merge(Map inMap1, Map inMap2, Map outMap)
    {
        for(Iterator iterator = inMap1.keySet().iterator(); iterator.hasNext();)
        {
            Value var1 = (Value)iterator.next();
            Parity inVal1 = (Parity)inMap1.get(var1);
            Parity inVal2 = (Parity)inMap2.get(var1);
            if(inVal2 == null)
                outMap.put(var1, inVal1);
            else
            if(Parity.BOTTOM.equals(inVal1))
                outMap.put(var1, inVal2);
            else
            if(Parity.BOTTOM.equals(inVal2))
                outMap.put(var1, inVal1);
            else
            if(Parity.EVEN.equals(inVal1) && Parity.EVEN.equals(inVal2))
                outMap.put(var1, Parity.EVEN);
            else
            if(Parity.ODD.equals(inVal1) && Parity.ODD.equals(inVal2))
                outMap.put(var1, Parity.ODD);
            else
                outMap.put(var1, Parity.TOP);
        }

    }

    protected void copy(Map sourceIn, Map destOut)
    {
        destOut.clear();
        destOut.putAll(sourceIn);
    }

    private Parity getParity(Map in, Value val)
    {
        if((val instanceof AddExpr) | (val instanceof SubExpr))
        {
            Parity resVal1 = getParity(in, ((BinopExpr)val).getOp1());
            Parity resVal2 = getParity(in, ((BinopExpr)val).getOp2());
            if(Parity.TOP.equals(resVal1) | Parity.TOP.equals(resVal2))
                return Parity.TOP;
            if(Parity.BOTTOM.equals(resVal1) | Parity.BOTTOM.equals(resVal2))
                return Parity.BOTTOM;
            if(resVal1.equals(resVal2))
                return Parity.EVEN;
            else
                return Parity.ODD;
        }
        if(val instanceof MulExpr)
        {
            Parity resVal1 = getParity(in, ((BinopExpr)val).getOp1());
            Parity resVal2 = getParity(in, ((BinopExpr)val).getOp2());
            if(Parity.TOP.equals(resVal1) | Parity.TOP.equals(resVal2))
                return Parity.TOP;
            if(Parity.BOTTOM.equals(resVal1) | Parity.BOTTOM.equals(resVal2))
                return Parity.BOTTOM;
            if(resVal1.equals(resVal2))
                return resVal1;
            else
                return Parity.EVEN;
        }
        if(val instanceof IntConstant)
        {
            int value = ((IntConstant)val).value;
            return Parity.valueOf(value);
        }
        if(val instanceof LongConstant)
        {
            long value = ((LongConstant)val).value;
            return Parity.valueOf(value);
        } else
        {
            Parity p = (Parity)in.get(val);
            return p == null ? Parity.TOP : p;
        }
    }

    protected void flowThrough(Map in, Unit s, Map out)
    {
        out.putAll(in);
        if(s instanceof DefinitionStmt)
        {
            DefinitionStmt sDefStmt = (DefinitionStmt)s;
            Value left = sDefStmt.getLeftOp();
            if(left instanceof Local)
            {
                Type leftType = left.getType();
                if((leftType instanceof IntegerType) || (leftType instanceof LongType))
                    out.put(left, getParity(out, sDefStmt.getRightOp()));
            }
        }
        Iterator iterator = s.getUseAndDefBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox next = (ValueBox)iterator.next();
            Value val = next.getValue();
            if(val instanceof ArithmeticConstant)
                out.put(val, getParity(out, val));
        } while(true);
        if(Options.v().interactive_mode())
        {
            buildAfterFilterMap(s);
            updateAfterFilterMap(s);
        }
    }

    private void buildAfterFilterMap(Unit s)
    {
        Map map = new HashMap();
        Local local;
        for(Iterator iterator = filter.getLiveLocalsAfter(s).iterator(); iterator.hasNext(); map.put(local, Parity.BOTTOM))
            local = (Local)iterator.next();

        filterUnitToAfterFlow.put(s, map);
    }

    protected Map entryInitialFlow()
    {
        return newInitialFlow();
    }

    private void updateBeforeFilterMap()
    {
        Unit s;
        Map allData;
        Map filterData;
        for(Iterator iterator = filterUnitToBeforeFlow.keySet().iterator(); iterator.hasNext(); filterUnitToBeforeFlow.put(s, updateFilter(allData, filterData)))
        {
            s = (Unit)iterator.next();
            allData = (Map)getFlowBefore(s);
            filterData = (Map)filterUnitToBeforeFlow.get(s);
        }

    }

    private void updateAfterFilterMap(Unit s)
    {
        Map allData = (Map)getFlowAfter(s);
        Map filterData = (Map)filterUnitToAfterFlow.get(s);
        filterUnitToAfterFlow.put(s, updateFilter(allData, filterData));
    }

    private Map updateFilter(Map allData, Map filterData)
    {
        if(allData != null)
        {
            for(Iterator iterator = filterData.keySet().iterator(); iterator.hasNext();)
            {
                Value v = (Value)iterator.next();
                Parity d = (Parity)allData.get(v);
                if(d == null)
                    filterData.remove(v);
                else
                    filterData.put(v, d);
            }

        }
        return filterData;
    }

    protected Map newInitialFlow()
    {
        Map initMap = new HashMap();
        Iterator iterator = body.getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local l = (Local)iterator.next();
            Type t = l.getType();
            if((t instanceof IntegerType) || (t instanceof LongType))
                initMap.put(l, Parity.BOTTOM);
        } while(true);
        iterator = body.getUseAndDefBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox vb = (ValueBox)iterator.next();
            Value val = vb.getValue();
            if(val instanceof ArithmeticConstant)
                initMap.put(val, getParity(initMap, val));
        } while(true);
        if(Options.v().interactive_mode())
            updateBeforeFilterMap();
        return initMap;
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((Map)obj, (Unit)obj1, (Map)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((Map)obj, (Map)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((Map)obj, (Map)obj1, (Map)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private final Body body;
    private final LiveLocals filter;
}
