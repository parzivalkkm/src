// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopFinder.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.*;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.tagkit.Tag;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            DfsForBackEdge, LoopBodyFinder, PegGraph

public class LoopFinder
{

    LoopFinder(PegGraph peg)
    {
        soot.util.Chain chain = peg.getMainPegChain();
        DfsForBackEdge dfsForBackEdge = new DfsForBackEdge(chain, peg);
        Map backEdges = dfsForBackEdge.getBackEdges();
        LoopBodyFinder lbf = new LoopBodyFinder(backEdges, peg);
        Set loopBody = lbf.getLoopBody();
        testLoops(loopBody);
        chainToLoop.put(chain, loopBody);
    }

    private void testLoops(Set loopBody)
    {
        System.out.println("====loops===");
        for(Iterator it = loopBody.iterator(); it.hasNext();)
        {
            Set loop = (Set)it.next();
            Iterator loopIt = loop.iterator();
            System.out.println("---loop---");
            while(loopIt.hasNext()) 
            {
                JPegStmt o = (JPegStmt)loopIt.next();
                Tag tag = (Tag)o.getTags().get(0);
                System.out.println((new StringBuilder()).append(tag).append(" ").append(o).toString());
            }
        }

        System.out.println("===end===loops===");
    }

    private final Map chainToLoop = new HashMap();
}
