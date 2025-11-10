// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InteractionHandler.java

package soot.toolkits.graph.interaction;

import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.toolkits.annotation.callgraph.CallGraphGrapher;
import soot.options.Options;
import soot.toolkits.graph.DirectedGraph;

// Referenced classes of package soot.toolkits.graph.interaction:
//            InteractionEvent, IInteractionConstants, IInteractionListener

public class InteractionHandler
{

    public InteractionHandler(soot.Singletons.Global g)
    {
        cgReset = false;
        cgDone = false;
    }

    public static InteractionHandler v()
    {
        return G.v().soot_toolkits_graph_interaction_InteractionHandler();
    }

    public ArrayList getStopUnitList()
    {
        return stopUnitList;
    }

    public void addToStopUnitList(Object elem)
    {
        if(stopUnitList == null)
            stopUnitList = new ArrayList();
        stopUnitList.add(elem);
    }

    public void removeFromStopUnitList(Object elem)
    {
        if(stopUnitList.contains(elem))
            stopUnitList.remove(elem);
    }

    public void handleNewAnalysis(Transform t, Body b)
    {
        if(PhaseOptions.getBoolean(PhaseOptions.v().getPhaseOptions(t.getPhaseName()), "enabled"))
        {
            String name = (new StringBuilder()).append(t.getPhaseName()).append(" for method: ").append(b.getMethod().getName()).toString();
            currentPhaseName(name);
            currentPhaseEnabled(true);
            doneCurrent(false);
        } else
        {
            currentPhaseEnabled(false);
            setInteractThisAnalysis(false);
        }
    }

    public void handleCfgEvent(DirectedGraph g)
    {
        if(currentPhaseEnabled())
        {
            logger.debug((new StringBuilder()).append("Analyzing: ").append(currentPhaseName()).toString());
            doInteraction(new InteractionEvent(0, currentPhaseName()));
        }
        if(isInteractThisAnalysis())
            doInteraction(new InteractionEvent(2, g));
    }

    public void handleStopAtNodeEvent(Object u)
    {
        if(isInteractThisAnalysis())
            doInteraction(new InteractionEvent(13, u));
    }

    public void handleBeforeAnalysisEvent(Object beforeFlow)
    {
        if(isInteractThisAnalysis())
            if(autoCon())
                doInteraction(new InteractionEvent(11, beforeFlow));
            else
                doInteraction(new InteractionEvent(4, beforeFlow));
    }

    public void handleAfterAnalysisEvent(Object afterFlow)
    {
        if(isInteractThisAnalysis())
            if(autoCon())
                doInteraction(new InteractionEvent(12, afterFlow));
            else
                doInteraction(new InteractionEvent(5, afterFlow));
    }

    public void handleTransformDone(Transform t, Body b)
    {
        doneCurrent(true);
        if(isInteractThisAnalysis())
            doInteraction(new InteractionEvent(6, null));
    }

    public void handleCallGraphStart(Object info, CallGraphGrapher grapher)
    {
        setGrapher(grapher);
        doInteraction(new InteractionEvent(50, info));
        if(!isCgReset())
        {
            handleCallGraphNextMethod();
        } else
        {
            setCgReset(false);
            handleReset();
        }
    }

    public void handleCallGraphNextMethod()
    {
        if(!cgDone())
        {
            getGrapher().setNextMethod(getNextMethod());
            getGrapher().handleNextMethod();
        }
    }

    public void setCgReset(boolean v)
    {
        cgReset = v;
    }

    public boolean isCgReset()
    {
        return cgReset;
    }

    public void handleReset()
    {
        if(!cgDone())
            getGrapher().reset();
    }

    public void handleCallGraphPart(Object info)
    {
        doInteraction(new InteractionEvent(52, info));
        if(!isCgReset())
        {
            handleCallGraphNextMethod();
        } else
        {
            setCgReset(false);
            handleReset();
        }
    }

    private void setGrapher(CallGraphGrapher g)
    {
        grapher = g;
    }

    private CallGraphGrapher getGrapher()
    {
        return grapher;
    }

    public void setNextMethod(SootMethod m)
    {
        nextMethod = m;
    }

    private SootMethod getNextMethod()
    {
        return nextMethod;
    }

    private synchronized void doInteraction(InteractionEvent event)
    {
        getInteractionListener().setEvent(event);
        getInteractionListener().handleEvent();
    }

    public synchronized void waitForContinue()
    {
        try
        {
            wait();
        }
        catch(InterruptedException e)
        {
            logger.debug((new StringBuilder()).append("").append(e.getMessage()).toString());
        }
    }

    public void setInteractThisAnalysis(boolean b)
    {
        interactThisAnalysis = b;
    }

    public boolean isInteractThisAnalysis()
    {
        return interactThisAnalysis;
    }

    public synchronized void setInteractionCon()
    {
        notify();
    }

    public boolean isInteractionCon()
    {
        return interactionCon;
    }

    public void setInteractionListener(IInteractionListener listener)
    {
        interactionListener = listener;
    }

    public IInteractionListener getInteractionListener()
    {
        return interactionListener;
    }

    public void currentPhaseName(String name)
    {
        currentPhaseName = name;
    }

    public String currentPhaseName()
    {
        return currentPhaseName;
    }

    public void currentPhaseEnabled(boolean b)
    {
        currentPhaseEnabled = b;
    }

    public boolean currentPhaseEnabled()
    {
        return currentPhaseEnabled;
    }

    public void cgDone(boolean b)
    {
        cgDone = b;
    }

    public boolean cgDone()
    {
        return cgDone;
    }

    public void doneCurrent(boolean b)
    {
        doneCurrent = b;
    }

    public boolean doneCurrent()
    {
        return doneCurrent;
    }

    public void autoCon(boolean b)
    {
        autoCon = b;
    }

    public boolean autoCon()
    {
        return autoCon;
    }

    public void stopInteraction(boolean b)
    {
        Options.v().set_interactive_mode(false);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/interaction/InteractionHandler);
    private ArrayList stopUnitList;
    private boolean cgReset;
    private CallGraphGrapher grapher;
    private SootMethod nextMethod;
    private boolean interactThisAnalysis;
    private boolean interactionCon;
    private IInteractionListener interactionListener;
    private String currentPhaseName;
    private boolean currentPhaseEnabled;
    private boolean cgDone;
    private boolean doneCurrent;
    private boolean autoCon;

}
