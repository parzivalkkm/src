// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleIFDSSolver.java

package soot.jimple.toolkits.ide;

import com.google.common.collect.Table;
import heros.IFDSTabulationProblem;
import heros.InterproceduralCFG;
import heros.solver.IFDSSolver;
import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;

// Referenced classes of package soot.jimple.toolkits.ide:
//            SortableCSVString

public class JimpleIFDSSolver extends IFDSSolver
{

    public JimpleIFDSSolver(IFDSTabulationProblem problem)
    {
        this(problem, false);
    }

    public JimpleIFDSSolver(IFDSTabulationProblem problem, boolean dumpResults)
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
            for(Iterator iterator = val.cellSet().iterator(); iterator.hasNext(); res.add(new SortableCSVString((new StringBuilder()).append(methodOf).append(";").append(entry.getRowKey()).append("@").append(i).append(";").append(entry.getColumnKey()).append(";").append(entry.getValue()).toString(), i)))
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
            SortableCSVString string;
            for(Iterator iterator1 = res.iterator(); iterator1.hasNext(); out.println(string.value.replace("\"", "'")))
                string = (SortableCSVString)iterator1.next();

            out.flush();
            out.close();
        }
        catch(FileNotFoundException e)
        {
            logger.error(e.getMessage(), e);
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/ide/JimpleIFDSSolver);
    private final boolean DUMP_RESULTS;

}
