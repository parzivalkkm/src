// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GuaranteedDefs.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.toolkits.scalar:
//            GuaranteedDefsAnalysis, FlowSet

public class GuaranteedDefs
{

    public GuaranteedDefs(UnitGraph graph)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(graph.getBody().getMethod().getName()).append("]     Constructing GuaranteedDefs...").toString());
        unitToGuaranteedDefs = new HashMap(graph.size() * 2 + 1, 0.7F);
        GuaranteedDefsAnalysis analysis = new GuaranteedDefsAnalysis(graph);
        Unit s;
        FlowSet set;
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); unitToGuaranteedDefs.put(s, Collections.unmodifiableList(set.toList())))
        {
            s = (Unit)iterator.next();
            set = (FlowSet)analysis.getFlowBefore(s);
        }

    }

    public List getGuaranteedDefs(Unit s)
    {
        return (List)unitToGuaranteedDefs.get(s);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/GuaranteedDefs);
    protected final Map unitToGuaranteedDefs;

}
