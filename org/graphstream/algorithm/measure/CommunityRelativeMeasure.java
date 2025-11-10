// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommunityRelativeMeasure.java

package org.graphstream.algorithm.measure;

import java.util.HashMap;
import org.graphstream.algorithm.Toolkit;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

// Referenced classes of package org.graphstream.algorithm.measure:
//            CommunityMeasure

public abstract class CommunityRelativeMeasure extends CommunityMeasure
{

    public CommunityRelativeMeasure(String marker)
    {
        super(marker);
        referenceMarker = "label";
    }

    public CommunityRelativeMeasure(String marker, String referenceMarker)
    {
        super(marker);
        this.referenceMarker = referenceMarker;
    }

    public abstract void compute();

    protected void initialize()
    {
        super.initialize();
        referenceCommunities = Toolkit.communities(graph, referenceMarker);
    }

    public void nodeAdded(String graphId, long timeId, String nodeId)
    {
        super.nodeAdded(graphId, timeId, nodeId);
        Node n = graph.getNode(nodeId);
        assignNode(nodeId, n.getAttribute(referenceMarker), referenceCommunities);
    }

    public void nodeRemoved(String graphId, long timeId, String nodeId)
    {
        super.nodeRemoved(graphId, timeId, nodeId);
        Node n = graph.getNode(nodeId);
        unassignNode(nodeId, n.getAttribute(referenceMarker), referenceCommunities);
    }

    public void nodeAttributeChanged(String graphId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        super.nodeAttributeChanged(graphId, timeId, nodeId, attribute, oldValue, newValue);
        if(attribute.equals(referenceMarker) && oldValue != newValue)
        {
            unassignNode(nodeId, oldValue, referenceCommunities);
            assignNode(nodeId, newValue, referenceCommunities);
        }
    }

    protected String referenceMarker;
    protected HashMap referenceCommunities;
}
