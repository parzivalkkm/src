// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ICFGDotVisualizer.java

package soot.jimple.toolkits.ide.icfg.dotexport;

import heros.InterproceduralCFG;
import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Unit;
import soot.util.dot.DotGraph;

public class ICFGDotVisualizer
{

    public ICFGDotVisualizer(String fileName, Unit startPoint, InterproceduralCFG icfg)
    {
        dotIcfg = new DotGraph("");
        visited = new ArrayList();
        this.fileName = fileName;
        this.startPoint = startPoint;
        this.icfg = icfg;
        if(this.fileName == null || this.fileName == "")
            System.out.println("Please provide a vaid filename");
        if(this.startPoint == null)
            System.out.println("startPoint is null!");
        if(this.icfg == null)
            System.out.println("ICFG is null!");
    }

    public void exportToDot()
    {
        if(startPoint != null && icfg != null && fileName != null)
        {
            graphTraverse(startPoint, icfg);
            dotIcfg.plot(fileName);
            logger.debug((new StringBuilder()).append("").append(fileName).append(".dot").toString());
        } else
        {
            System.out.println("Parameters not properly initialized!");
        }
    }

    private void graphTraverse(Unit startPoint, InterproceduralCFG icfg)
    {
        List currentSuccessors = icfg.getSuccsOf(startPoint);
        if(currentSuccessors.size() == 0)
        {
            System.out.println("Traversal complete");
            return;
        }
        for(Iterator iterator = currentSuccessors.iterator(); iterator.hasNext();)
        {
            Unit succ = (Unit)iterator.next();
            System.out.println((new StringBuilder()).append("Succesor: ").append(succ.toString()).toString());
            if(!visited.contains(succ))
            {
                dotIcfg.drawEdge(startPoint.toString(), succ.toString());
                visited.add(succ);
                graphTraverse(succ, icfg);
            } else
            {
                dotIcfg.drawEdge(startPoint.toString(), succ.toString());
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/ide/icfg/dotexport/ICFGDotVisualizer);
    private DotGraph dotIcfg;
    private ArrayList visited;
    String fileName;
    Unit startPoint;
    InterproceduralCFG icfg;

}
