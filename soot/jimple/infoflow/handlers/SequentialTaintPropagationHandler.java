// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequentialTaintPropagationHandler.java

package soot.jimple.infoflow.handlers;

import java.util.*;
import soot.Unit;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;

// Referenced classes of package soot.jimple.infoflow.handlers:
//            TaintPropagationHandler

public class SequentialTaintPropagationHandler
    implements TaintPropagationHandler
{

    public SequentialTaintPropagationHandler()
    {
        innerHandlers = new ArrayList();
    }

    public SequentialTaintPropagationHandler(List handlers)
    {
        innerHandlers = new ArrayList(handlers);
    }

    public void addHandler(TaintPropagationHandler handler)
    {
        if(handler != null)
            innerHandlers.add(handler);
    }

    public List getHandlers()
    {
        return innerHandlers;
    }

    public void notifyFlowIn(Unit stmt, Abstraction taint, InfoflowManager manager, TaintPropagationHandler.FlowFunctionType type)
    {
        TaintPropagationHandler handler;
        for(Iterator iterator = innerHandlers.iterator(); iterator.hasNext(); handler.notifyFlowIn(stmt, taint, manager, type))
            handler = (TaintPropagationHandler)iterator.next();

    }

    public Set notifyFlowOut(Unit stmt, Abstraction d1, Abstraction incoming, Set outgoing, InfoflowManager manager, TaintPropagationHandler.FlowFunctionType type)
    {
        Set resultSet = new HashSet();
        Iterator iterator = innerHandlers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TaintPropagationHandler handler = (TaintPropagationHandler)iterator.next();
            Set handlerResults = handler.notifyFlowOut(stmt, d1, incoming, outgoing, manager, type);
            if(handlerResults != null && !handlerResults.isEmpty())
                resultSet.addAll(handlerResults);
        } while(true);
        return resultSet;
    }

    public void addAllHandlers(TaintPropagationHandler handlers[])
    {
        if(handlers != null && handlers.length > 0)
        {
            TaintPropagationHandler ataintpropagationhandler[] = handlers;
            int i = ataintpropagationhandler.length;
            for(int j = 0; j < i; j++)
            {
                TaintPropagationHandler handler = ataintpropagationhandler[j];
                addHandler(handler);
            }

        }
    }

    private final List innerHandlers;
}
