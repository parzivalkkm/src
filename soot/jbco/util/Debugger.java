// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Debugger.java

package soot.jbco.util;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.baf.*;
import soot.util.Chain;

public class Debugger
{

    public Debugger()
    {
    }

    public static void printBaf(Body b)
    {
        System.out.println((new StringBuilder()).append(b.getMethod().getName()).append("\n").toString());
        int i = 0;
        Map index = new HashMap();
        for(Iterator it = b.getUnits().iterator(); it.hasNext(); index.put(it.next(), new Integer(i++)));
        Object o;
        for(Iterator it = b.getUnits().iterator(); it.hasNext(); System.out.println((new StringBuilder()).append(((Integer)index.get(o)).toString()).append(" ").append(o).append(" ").append((o instanceof TargetArgInst) ? ((Integer)index.get(((TargetArgInst)o).getTarget())).toString() : "").toString()))
            o = it.next();

        System.out.println("\n");
    }

    public static void printUnits(Body b, String msg)
    {
        int i = 0;
        Map numbers = new HashMap();
        PatchingChain u = b.getUnits();
        for(Iterator it = u.snapshotIterator(); it.hasNext(); numbers.put(it.next(), new Integer(i++)));
        int jsr = 0;
        System.out.println((new StringBuilder()).append("\r\r").append(b.getMethod().getName()).append("  ").append(msg).toString());
        for(Iterator udit = u.snapshotIterator(); udit.hasNext();)
        {
            Unit unit = (Unit)udit.next();
            Integer numb = (Integer)numbers.get(unit);
            if(numb.intValue() == 149)
                System.out.println("hi");
            if(unit instanceof TargetArgInst)
            {
                if(unit instanceof JSRInst)
                    jsr++;
                TargetArgInst ti = (TargetArgInst)unit;
                if(ti.getTarget() == null)
                    System.out.println((new StringBuilder()).append(unit).append(" null null null null null null null null null").toString());
                else
                    System.out.println((new StringBuilder()).append(((Integer)numbers.get(unit)).toString()).append(" ").append(unit).append("   #").append(((Integer)numbers.get(ti.getTarget())).toString()).toString());
            } else
            if(unit instanceof TableSwitchInst)
            {
                TableSwitchInst tswi = (TableSwitchInst)unit;
                System.out.println((new StringBuilder()).append(((Integer)numbers.get(unit)).toString()).append(" SWITCH:").toString());
                System.out.println((new StringBuilder()).append("\tdefault: ").append(tswi.getDefaultTarget()).append("  ").append(((Integer)numbers.get(tswi.getDefaultTarget())).toString()).toString());
                int index = 0;
                int x = tswi.getLowIndex();
                while(x <= tswi.getHighIndex()) 
                {
                    System.out.println((new StringBuilder()).append("\t ").append(x).append(": ").append(tswi.getTarget(index)).append("  ").append(((Integer)numbers.get(tswi.getTarget(index++))).toString()).toString());
                    x++;
                }
            } else
            {
                System.out.println((new StringBuilder()).append(numb.toString()).append(" ").append(unit).toString());
            }
        }

        Trap t;
        for(Iterator tit = b.getTraps().iterator(); tit.hasNext(); System.out.println((new StringBuilder()).append(numbers.get(t.getBeginUnit())).append(" ").append(t.getBeginUnit()).append(" to ").append(numbers.get(t.getEndUnit())).append(" ").append(t.getEndUnit()).append("  at ").append(numbers.get(t.getHandlerUnit())).append(" ").append(t.getHandlerUnit()).toString()))
            t = (Trap)tit.next();

        if(jsr > 0)
            System.out.println((new StringBuilder()).append("\r\tJSR Instructions: ").append(jsr).toString());
    }

    public static void printUnits(PatchingChain u, String msg)
    {
        int i = 0;
        HashMap numbers = new HashMap();
        for(Iterator it = u.snapshotIterator(); it.hasNext(); numbers.put(it.next(), new Integer(i++)));
        System.out.println((new StringBuilder()).append("\r\r***********  ").append(msg).toString());
        for(Iterator udit = u.snapshotIterator(); udit.hasNext();)
        {
            Unit unit = (Unit)udit.next();
            Integer numb = (Integer)numbers.get(unit);
            if(numb.intValue() == 149)
                System.out.println("hi");
            if(unit instanceof TargetArgInst)
            {
                TargetArgInst ti = (TargetArgInst)unit;
                if(ti.getTarget() == null)
                    System.out.println((new StringBuilder()).append(unit).append(" null null null null null null null null null").toString());
                else
                    System.out.println((new StringBuilder()).append(((Integer)numbers.get(unit)).toString()).append(" ").append(unit).append("   #").append(((Integer)numbers.get(ti.getTarget())).toString()).toString());
            } else
            if(unit instanceof TableSwitchInst)
            {
                TableSwitchInst tswi = (TableSwitchInst)unit;
                System.out.println((new StringBuilder()).append(((Integer)numbers.get(unit)).toString()).append(" SWITCH:").toString());
                System.out.println((new StringBuilder()).append("\tdefault: ").append(tswi.getDefaultTarget()).append("  ").append(((Integer)numbers.get(tswi.getDefaultTarget())).toString()).toString());
                int index = 0;
                int x = tswi.getLowIndex();
                while(x <= tswi.getHighIndex()) 
                {
                    System.out.println((new StringBuilder()).append("\t ").append(x).append(": ").append(tswi.getTarget(index)).append("  ").append(((Integer)numbers.get(tswi.getTarget(index++))).toString()).toString());
                    x++;
                }
            } else
            {
                System.out.println((new StringBuilder()).append(numb.toString()).append(" ").append(unit).toString());
            }
        }

    }
}
