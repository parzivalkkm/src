// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryFlowCompactor.java

package soot.jimple.infoflow.methodSummary.postProcessor;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSink;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSource;
import soot.jimple.infoflow.methodSummary.data.summary.*;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;

// Referenced classes of package soot.jimple.infoflow.methodSummary.postProcessor:
//            InfoflowResultPostProcessor

public class SummaryFlowCompactor
{

    public SummaryFlowCompactor(MethodSummaries summaries)
    {
        this.summaries = summaries;
    }

    public void compact()
    {
        compactFlowSet();
        removeDuplicateFlows();
        compactGaps();
    }

    private void compactFlowSet()
    {
        int flowsRemoved = 0;
        boolean hasChanged = false;
        do
        {
            hasChanged = false;
            Iterator flowIt = summaries.iterator();
label0:
            do
            {
                if(!flowIt.hasNext())
                    break;
                MethodFlow flow = (MethodFlow)flowIt.next();
                Iterator iterator = summaries.iterator();
                MethodFlow flow2;
                do
                {
                    if(!iterator.hasNext())
                        continue label0;
                    flow2 = (MethodFlow)iterator.next();
                } while(flow == flow2 || !flow.isCoarserThan(flow2));
                flowIt.remove();
                flowsRemoved++;
                hasChanged = true;
            } while(!hasChanged);
        } while(hasChanged);
        logger.info("Removed {} flows in favour of more precise ones", Integer.valueOf(flowsRemoved));
    }

    public void compactGaps()
    {
        if(summaries == null || !summaries.hasGaps())
            return;
        Set gaps = summaries.getAllGaps().iterator();
        do
        {
            if(!gaps.hasNext())
                break;
            GapDefinition gd = (GapDefinition)gaps.next();
            if(summaries.getOutFlowsForGap(gd).isEmpty())
            {
                summaries.removeAll(summaries.getInFlowsForGap(gd));
                summaries.removeGap(gd);
            }
        } while(true);
        gaps = new HashSet(summaries.getAllGaps());
        Iterator iterator = gaps.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            GapDefinition gd = (GapDefinition)iterator.next();
            boolean gapIsUsed = false;
            Iterator iterator1 = summaries.getAllFlows().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                MethodFlow flow = (MethodFlow)iterator1.next();
                if(flow.source().getGap() != gd && flow.sink().getGap() != gd)
                    continue;
                gapIsUsed = true;
                break;
            } while(true);
            if(!gapIsUsed)
                summaries.removeGap(gd);
        } while(true);
    }

    private void removeDuplicateFlows()
    {
        Iterator flowIt = summaries.iterator();
label0:
        do
        {
            if(!flowIt.hasNext())
                break;
            MethodFlow curFlow = (MethodFlow)flowIt.next();
            Iterator iterator = summaries.iterator();
            MethodFlow compFlow;
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                compFlow = (MethodFlow)iterator.next();
            } while(curFlow == compFlow || !compFlow.isAlias() || !curFlow.isAlias() || !curFlow.reverse().equals(compFlow) || (curFlow.source().getGap() == null && curFlow.sink().getGap() != null || curFlow.source().getGap() == null && curFlow.sink().getGap() == null && compare(curFlow.source().getAccessPath(), compFlow.source().getAccessPath()) > 0));
            flowIt.remove();
        } while(true);
    }

    private int compare(AccessPathFragment accessPath, AccessPathFragment accessPath2)
    {
        if(accessPath == null && accessPath2 == null)
            return 0;
        if(accessPath == null)
            return -1;
        if(accessPath2 == null)
            return 1;
        else
            return compare(accessPath.getFields(), accessPath2.getFields());
    }

    private int compare(String accessPath[], String accessPath2[])
    {
        if(accessPath == accessPath2)
            return 0;
        if(accessPath == null)
            return -1;
        if(accessPath2 == null)
            return 1;
        if(accessPath.length > accessPath2.length)
            return -1;
        else
            return Arrays.toString(accessPath).compareTo(Arrays.toString(accessPath2));
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/methodSummary/postProcessor/InfoflowResultPostProcessor);
    private final MethodSummaries summaries;

}
