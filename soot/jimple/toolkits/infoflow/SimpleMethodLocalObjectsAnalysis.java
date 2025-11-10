// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleMethodLocalObjectsAnalysis.java

package soot.jimple.toolkits.infoflow;

import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.toolkits.graph.MutableDirectedGraph;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.jimple.toolkits.infoflow:
//            SimpleMethodInfoFlowAnalysis, AbstractDataSource, CachedEquivalentValue, ClassLocalObjectsAnalysis, 
//            InfoFlowAnalysis, CallLocalityContext

public class SimpleMethodLocalObjectsAnalysis extends SimpleMethodInfoFlowAnalysis
{

    public SimpleMethodLocalObjectsAnalysis(UnitGraph g, ClassLocalObjectsAnalysis cloa, InfoFlowAnalysis dfa)
    {
        super(g, dfa, true, true);
        mlocounter++;
        printMessages = false;
        SootMethod method = g.getBody().getMethod();
        AbstractDataSource sharedDataSource = new AbstractDataSource(new String("SHARED"));
        for(int i = 0; i < method.getParameterCount(); i++)
        {
            EquivalentValue paramEqVal = InfoFlowAnalysis.getNodeForParameterRef(method, i);
            if(!cloa.parameterIsLocal(method, paramEqVal))
            {
                addToEntryInitialFlow(sharedDataSource, paramEqVal.getValue());
                addToNewInitialFlow(sharedDataSource, paramEqVal.getValue());
            }
        }

        EquivalentValue fieldRefEqVal;
        for(Iterator iterator = cloa.getSharedFields().iterator(); iterator.hasNext(); addToNewInitialFlow(sharedDataSource, fieldRefEqVal.getValue()))
        {
            SootField sf = (SootField)iterator.next();
            fieldRefEqVal = InfoFlowAnalysis.getNodeForFieldRef(method, sf);
            addToEntryInitialFlow(sharedDataSource, fieldRefEqVal.getValue());
        }

        if(printMessages)
            logger.debug((new StringBuilder()).append("----- STARTING SHARED/LOCAL ANALYSIS FOR ").append(g.getBody().getMethod()).append(" -----").toString());
        doFlowInsensitiveAnalysis();
        if(printMessages)
            logger.debug((new StringBuilder()).append("----- ENDING   SHARED/LOCAL ANALYSIS FOR ").append(g.getBody().getMethod()).append(" -----").toString());
    }

    public SimpleMethodLocalObjectsAnalysis(UnitGraph g, CallLocalityContext context, InfoFlowAnalysis dfa)
    {
        super(g, dfa, true, true);
        mlocounter++;
        printMessages = false;
        SootMethod method = g.getBody().getMethod();
        AbstractDataSource sharedDataSource = new AbstractDataSource(new String("SHARED"));
        List sharedRefs = context.getSharedRefs();
        EquivalentValue refEqVal;
        for(Iterator sharedRefEqValIt = sharedRefs.iterator(); sharedRefEqValIt.hasNext(); addToNewInitialFlow(sharedDataSource, refEqVal.getValue()))
        {
            refEqVal = (EquivalentValue)sharedRefEqValIt.next();
            addToEntryInitialFlow(sharedDataSource, refEqVal.getValue());
        }

        if(printMessages)
        {
            logger.debug((new StringBuilder()).append("----- STARTING SHARED/LOCAL ANALYSIS FOR ").append(g.getBody().getMethod()).append(" -----").toString());
            logger.debug((new StringBuilder()).append("      ").append(context.toString().replaceAll("\n", "\n      ")).toString());
            logger.debug((new StringBuilder()).append("found ").append(sharedRefs.size()).append(" shared refs in context.").toString());
        }
        doFlowInsensitiveAnalysis();
        if(printMessages)
            logger.debug((new StringBuilder()).append("----- ENDING   SHARED/LOCAL ANALYSIS FOR ").append(g.getBody().getMethod()).append(" -----").toString());
    }

    public boolean isInterestingSource(Value source)
    {
        return source instanceof AbstractDataSource;
    }

    public boolean isInterestingSink(Value sink)
    {
        return true;
    }

    public boolean isObjectLocal(Value local)
    {
        EquivalentValue source = new CachedEquivalentValue(new AbstractDataSource(new String("SHARED")));
        if(infoFlowGraph.containsNode(source))
        {
            List sinks = infoFlowGraph.getSuccsOf(source);
            if(printMessages)
                logger.debug((new StringBuilder()).append("      Requested value ").append(local).append(" is ").append(sinks.contains(new CachedEquivalentValue(local)) ? "Shared" : "Local").append(" in ").append(sm).append(" ").toString());
            return !sinks.contains(new CachedEquivalentValue(local));
        }
        if(printMessages)
            logger.debug((new StringBuilder()).append("      Requested value ").append(local).append(" is Local (LIKE ALL VALUES) in ").append(sm).append(" ").toString());
        return true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/infoflow/SimpleMethodLocalObjectsAnalysis);
    public static int mlocounter = 0;

}
