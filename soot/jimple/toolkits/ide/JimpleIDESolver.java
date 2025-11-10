// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleIDESolver.java

package soot.jimple.toolkits.ide;

import com.google.common.collect.Table;
import heros.IDETabulationProblem;
import heros.InterproceduralCFG;
import heros.solver.IDESolver;
import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;

public class JimpleIDESolver extends IDESolver
{

    public JimpleIDESolver(IDETabulationProblem problem)
    {
        this(problem, false);
    }

    public JimpleIDESolver(IDETabulationProblem problem, boolean dumpResults)
    {
        super(problem);
        DUMP_RESULTS = dumpResults;
    }

    public void solve()
    {
        super.solve();
        if(DUMP_RESULTS)
            dumpResults();
    }

    public void dumpResults()
    {
        try
        {
            PrintWriter out = new PrintWriter(new FileOutputStream((new StringBuilder()).append("ideSolverDump").append(System.currentTimeMillis()).append(".csv").toString()));
            List res = new ArrayList();
            com.google.common.collect.Table.Cell entry;
            SootMethod methodOf;
            int i;
label0:
            for(Iterator iterator = val.cellSet().iterator(); iterator.hasNext(); res.add((new StringBuilder()).append(methodOf).append(";").append(entry.getRowKey()).append("@").append(i).append(";").append(entry.getColumnKey()).append(";").append(entry.getValue()).toString()))
            {
                entry = (com.google.common.collect.Table.Cell)iterator.next();
                methodOf = (SootMethod)icfg.getMethodOf(entry.getRowKey());
                PatchingChain units = methodOf.getActiveBody().getUnits();
                i = 0;
                Iterator iterator2 = units.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        continue label0;
                    Unit unit = (Unit)iterator2.next();
                    if(unit == entry.getRowKey())
                        continue label0;
                    i++;
                } while(true);
            }

            Collections.sort(res);
            String string;
            for(Iterator iterator1 = res.iterator(); iterator1.hasNext(); out.println(string))
                string = (String)iterator1.next();

            out.flush();
            out.close();
        }
        catch(FileNotFoundException e)
        {
            logger.error(e.getMessage(), e);
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/ide/JimpleIDESolver);
    private final boolean DUMP_RESULTS;

}
