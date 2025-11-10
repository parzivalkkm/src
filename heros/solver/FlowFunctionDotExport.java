// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowFunctionDotExport.java

package heros.solver;

import com.google.common.collect.Table;
import heros.InterproceduralCFG;
import heros.ItemPrinter;
import java.io.*;
import java.util.*;

// Referenced classes of package heros.solver:
//            IDESolver, Pair

public class FlowFunctionDotExport
{
    private class UnitFactTracker
    {

        public void registerFactAtUnit(Object unit, Object fact)
        {
            FlowFunctionDotExport.getOrMakeSet(factsForUnit, unit).add(fact);
            factNumbers.add(new Pair(unit, fact));
        }

        public void registerUnit(Object method, Object unit)
        {
            unitNumbers.add(unit);
            FlowFunctionDotExport.getOrMakeSet(methodToUnit, method).add(unit);
        }

        public void registerStubUnit(Object method, Object unit)
        {
            if(!$assertionsDisabled && methodToUnit.containsKey(method))
            {
                throw new AssertionError();
            } else
            {
                unitNumbers.add(unit);
                FlowFunctionDotExport.getOrMakeSet(stubMethods, method).add(unit);
                return;
            }
        }

        public String getUnitLabel(Object unit)
        {
            return (new StringBuilder()).append("u").append(unitNumbers.get(unit)).toString();
        }

        public String getFactLabel(Object unit, Object fact)
        {
            return (new StringBuilder()).append("f").append(factNumbers.get(new Pair(unit, fact))).toString();
        }

        public String getEdgePoint(Object unit, Object fact)
        {
            return (new StringBuilder()).append(getUnitLabel(unit)).append(":").append(getFactLabel(unit, fact)).toString();
        }

        private Numberer factNumbers;
        private Numberer unitNumbers;
        private Map factsForUnit;
        private Map methodToUnit;
        private Map stubMethods;
        static final boolean $assertionsDisabled = !heros/solver/FlowFunctionDotExport.desiredAssertionStatus();
        final FlowFunctionDotExport this$0;





        private UnitFactTracker()
        {
            this$0 = FlowFunctionDotExport.this;
            super();
            factNumbers = new Numberer();
            unitNumbers = new Numberer();
            factsForUnit = new HashMap();
            methodToUnit = new HashMap();
            stubMethods = new HashMap();
        }

    }

    private static class Numberer
    {

        public void add(Object o)
        {
            if(map.containsKey(o))
            {
                return;
            } else
            {
                map.put(o, Long.valueOf(counter++));
                return;
            }
        }

        public long get(Object o)
        {
            if(o == null)
                throw new IllegalArgumentException("Null key");
            if(!map.containsKey(o))
                throw new IllegalArgumentException((new StringBuilder()).append("Failed to find number for: ").append(o).toString());
            else
                return ((Long)map.get(o)).longValue();
        }

        long counter;
        Map map;

        private Numberer()
        {
            counter = 1L;
            map = new HashMap();
        }

    }


    public FlowFunctionDotExport(IDESolver solver, ItemPrinter printer)
    {
        this(solver, printer, null);
    }

    public FlowFunctionDotExport(IDESolver solver, ItemPrinter printer, Set methodWhitelist)
    {
        this.solver = solver;
        this.printer = printer;
        this.methodWhitelist = methodWhitelist;
    }

    private static Set getOrMakeSet(Map map, Object key)
    {
        if(map.containsKey(key))
        {
            return (Set)map.get(key);
        } else
        {
            HashSet toRet = new HashSet();
            map.put(key, toRet);
            return toRet;
        }
    }

    private String escapeLabelString(String toEscape)
    {
        return toEscape.replace("\\", "\\\\").replace("\"", "\\\"").replace("<", "\\<").replace(">", "\\>");
    }

    private void numberEdges(Table edgeSet, UnitFactTracker utf)
    {
        Iterator iterator = edgeSet.cellSet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            com.google.common.collect.Table.Cell c = (com.google.common.collect.Table.Cell)iterator.next();
            Object sourceUnit = c.getRowKey();
            Object destUnit = c.getColumnKey();
            Object destMethod = solver.icfg.getMethodOf(destUnit);
            Object sourceMethod = solver.icfg.getMethodOf(sourceUnit);
            if(!isMethodFiltered(sourceMethod) || !isMethodFiltered(destMethod))
            {
                if(isMethodFiltered(destMethod))
                    utf.registerStubUnit(destMethod, destUnit);
                else
                    utf.registerUnit(destMethod, destUnit);
                if(isMethodFiltered(sourceMethod))
                    utf.registerStubUnit(sourceMethod, sourceUnit);
                else
                    utf.registerUnit(sourceMethod, sourceUnit);
                Iterator iterator1 = ((Map)c.getValue()).entrySet().iterator();
                while(iterator1.hasNext()) 
                {
                    java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                    utf.registerFactAtUnit(sourceUnit, entry.getKey());
                    Iterator iterator2 = ((Set)entry.getValue()).iterator();
                    while(iterator2.hasNext()) 
                    {
                        Object destFact = iterator2.next();
                        utf.registerFactAtUnit(destUnit, destFact);
                    }
                }
            }
        } while(true);
    }

    private boolean isMethodFiltered(Object method)
    {
        return methodWhitelist != null && !methodWhitelist.contains(method);
    }

    private boolean isNodeFiltered(Object node)
    {
        return isMethodFiltered(solver.icfg.getMethodOf(node));
    }

    private void printMethodUnits(Set units, Object method, PrintStream pf, UnitFactTracker utf)
    {
        for(Iterator iterator = units.iterator(); iterator.hasNext(); pf.println("\"];"))
        {
            Object methodUnit = iterator.next();
            Set loc = (Set)utf.factsForUnit.get(methodUnit);
            String unitText = escapeLabelString(printer.printNode(methodUnit, method));
            pf.print((new StringBuilder()).append(utf.getUnitLabel(methodUnit)).append(" [shape=record,label=\"").append(unitText).append(" ").toString());
            if(loc == null)
                continue;
            Object hl;
            for(Iterator iterator1 = loc.iterator(); iterator1.hasNext(); pf.print((new StringBuilder()).append("| <").append(utf.getFactLabel(methodUnit, hl)).append("> ").append(escapeLabelString(printer.printFact(hl))).toString()))
                hl = iterator1.next();

        }

    }

    public void dumpDotFile(String fileName)
    {
        File f;
        PrintStream pf;
        f = new File(fileName);
        pf = null;
        try
        {
            pf = new PrintStream(f);
            UnitFactTracker utf = new UnitFactTracker();
            numberEdges(solver.computedIntraPEdges, utf);
            numberEdges(solver.computedInterPEdges, utf);
            pf.println("digraph ifds {node[shape=record];");
            int methodCounter = 0;
            for(Iterator iterator = utf.methodToUnit.entrySet().iterator(); iterator.hasNext(); pf.println("}"))
            {
                java.util.Map.Entry kv = (java.util.Map.Entry)iterator.next();
                Set intraProc = (Set)kv.getValue();
                pf.println((new StringBuilder()).append("subgraph cluster").append(methodCounter).append(" {").toString());
                methodCounter++;
                printMethodUnits(intraProc, kv.getKey(), pf, utf);
                for(Iterator iterator4 = intraProc.iterator(); iterator4.hasNext();)
                {
                    Object methodUnit = iterator4.next();
                    Map flows = solver.computedIntraPEdges.row(methodUnit);
                    Iterator iterator6 = flows.entrySet().iterator();
                    while(iterator6.hasNext()) 
                    {
                        java.util.Map.Entry kv2 = (java.util.Map.Entry)iterator6.next();
                        Object destUnit = kv2.getKey();
                        Iterator iterator7 = ((Map)kv2.getValue()).entrySet().iterator();
                        while(iterator7.hasNext()) 
                        {
                            java.util.Map.Entry pointFlow = (java.util.Map.Entry)iterator7.next();
                            Iterator iterator8 = ((Set)pointFlow.getValue()).iterator();
                            while(iterator8.hasNext()) 
                            {
                                Object destFact = iterator8.next();
                                String edge = (new StringBuilder()).append(utf.getEdgePoint(methodUnit, pointFlow.getKey())).append(" -> ").append(utf.getEdgePoint(destUnit, destFact)).toString();
                                pf.print(edge);
                                pf.println(";");
                            }
                        }
                    }
                }

                pf.println((new StringBuilder()).append("label=\"").append(escapeLabelString(printer.printMethod(kv.getKey()))).append("\";").toString());
            }

            for(Iterator iterator1 = utf.stubMethods.entrySet().iterator(); iterator1.hasNext(); pf.println("}"))
            {
                java.util.Map.Entry kv = (java.util.Map.Entry)iterator1.next();
                pf.println((new StringBuilder()).append("subgraph cluster").append(methodCounter++).append(" {").toString());
                printMethodUnits((Set)kv.getValue(), kv.getKey(), pf, utf);
                pf.println((new StringBuilder()).append("label=\"").append(escapeLabelString((new StringBuilder()).append("[STUB] ").append(printer.printMethod(kv.getKey())).toString())).append("\";").toString());
                pf.println("graph[style=dotted];");
            }

            Iterator iterator2 = solver.computedInterPEdges.cellSet().iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                com.google.common.collect.Table.Cell c = (com.google.common.collect.Table.Cell)iterator2.next();
                if(!isNodeFiltered(c.getRowKey()) || !isNodeFiltered(c.getColumnKey()))
                {
                    Iterator iterator3 = ((Map)c.getValue()).entrySet().iterator();
                    while(iterator3.hasNext()) 
                    {
                        java.util.Map.Entry kv = (java.util.Map.Entry)iterator3.next();
                        Iterator iterator5 = ((Set)kv.getValue()).iterator();
                        while(iterator5.hasNext()) 
                        {
                            Object dFact = iterator5.next();
                            pf.print(utf.getEdgePoint(c.getRowKey(), kv.getKey()));
                            pf.print(" -> ");
                            pf.print(utf.getEdgePoint(c.getColumnKey(), dFact));
                            pf.println(" [style=dotted];");
                        }
                    }
                }
            } while(true);
            pf.println("}");
        }
        catch(FileNotFoundException e)
        {
            throw new RuntimeException("Writing dot output failed", e);
        }
        if(pf != null)
            pf.close();
        break MISSING_BLOCK_LABEL_893;
        Exception exception;
        exception;
        if(pf != null)
            pf.close();
        throw exception;
    }

    private final IDESolver solver;
    private final ItemPrinter printer;
    private final Set methodWhitelist;

}
