// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributePipe.java

package org.graphstream.stream;


// Referenced classes of package org.graphstream.stream:
//            PipeBase, AttributePredicate

public class AttributePipe extends PipeBase
{
    protected class FalsePredicate
        implements AttributePredicate
    {

        public boolean matches(String attributeName, Object attributeValue)
        {
            return false;
        }

        final AttributePipe this$0;

        protected FalsePredicate()
        {
            this$0 = AttributePipe.this;
            super();
        }
    }


    public AttributePipe()
    {
        globalPredicate = new FalsePredicate();
        graphPredicate = new FalsePredicate();
        nodePredicate = new FalsePredicate();
        edgePredicate = new FalsePredicate();
    }

    public void setGlobalAttributeFilter(AttributePredicate filter)
    {
        if(filter == null)
            globalPredicate = new FalsePredicate();
        else
            globalPredicate = filter;
    }

    public void setGraphAttributeFilter(AttributePredicate filter)
    {
        if(filter == null)
            graphPredicate = new FalsePredicate();
        else
            graphPredicate = filter;
    }

    public void setNodeAttributeFilter(AttributePredicate filter)
    {
        if(filter == null)
            nodePredicate = new FalsePredicate();
        else
            nodePredicate = filter;
    }

    public void setEdgeAttributeFilter(AttributePredicate filter)
    {
        if(filter == null)
            edgePredicate = new FalsePredicate();
        else
            edgePredicate = filter;
    }

    public AttributePredicate getGlobalAttributeFilter()
    {
        return globalPredicate;
    }

    public AttributePredicate getGraphAttributeFilter()
    {
        return graphPredicate;
    }

    public AttributePredicate getNodeAttributeFilter()
    {
        return nodePredicate;
    }

    public AttributePredicate getEdgeAttributeFilter()
    {
        return edgePredicate;
    }

    public void edgeAttributeAdded(String graphId, long timeId, String edgeId, String attribute, Object value)
    {
        if(!edgePredicate.matches(attribute, value) && !globalPredicate.matches(attribute, value))
            sendEdgeAttributeAdded(graphId, timeId, edgeId, attribute, value);
    }

    public void edgeAttributeChanged(String graphId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(!edgePredicate.matches(attribute, newValue) && !globalPredicate.matches(attribute, newValue))
            sendEdgeAttributeChanged(graphId, timeId, edgeId, attribute, oldValue, newValue);
    }

    public void edgeAttributeRemoved(String graphId, long timeId, String edgeId, String attribute)
    {
        if(!edgePredicate.matches(attribute, null) && !globalPredicate.matches(attribute, null))
            sendEdgeAttributeRemoved(graphId, timeId, edgeId, attribute);
    }

    public void graphAttributeAdded(String graphId, long timeId, String attribute, Object value)
    {
        if(!graphPredicate.matches(attribute, value) && !globalPredicate.matches(attribute, value))
            sendGraphAttributeAdded(graphId, timeId, attribute, value);
    }

    public void graphAttributeChanged(String graphId, long timeId, String attribute, Object oldValue, Object newValue)
    {
        if(!graphPredicate.matches(attribute, newValue) && !globalPredicate.matches(attribute, newValue))
            sendGraphAttributeChanged(graphId, timeId, attribute, oldValue, newValue);
    }

    public void graphAttributeRemoved(String graphId, long timeId, String attribute)
    {
        if(!graphPredicate.matches(attribute, null) && !globalPredicate.matches(attribute, null))
            sendGraphAttributeRemoved(graphId, timeId, attribute);
    }

    public void nodeAttributeAdded(String graphId, long timeId, String nodeId, String attribute, Object value)
    {
        if(!nodePredicate.matches(attribute, value) && !globalPredicate.matches(attribute, value))
            sendNodeAttributeAdded(graphId, timeId, nodeId, attribute, value);
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(!nodePredicate.matches(attribute, newValue) && !globalPredicate.matches(attribute, newValue))
            sendNodeAttributeChanged(graphId, timeId, nodeId, attribute, oldValue, newValue);
    }

    public void nodeAttributeRemoved(String graphId, long timeId, String nodeId, String attribute)
    {
        if(!nodePredicate.matches(attribute, null) && !globalPredicate.matches(attribute, null))
            sendNodeAttributeRemoved(graphId, timeId, nodeId, attribute);
    }

    protected AttributePredicate globalPredicate;
    protected AttributePredicate graphPredicate;
    protected AttributePredicate nodePredicate;
    protected AttributePredicate edgePredicate;
}
