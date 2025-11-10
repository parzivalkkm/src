// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowAlgorithm.java

package org.graphstream.algorithm.flow;

import org.graphstream.algorithm.Algorithm;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

public interface FlowAlgorithm
    extends Algorithm
{

    public abstract double getFlow(Node node, Node node1);

    public abstract void setFlow(Node node, Node node1, double d);

    public abstract double getCapacity(Node node, Node node1);

    public abstract void setCapacity(Node node, Node node1, double d);

    public abstract void setCapacityAttribute(String s);

    public abstract String getCapacityAttribute();

    public abstract double getMaximumFlow();

    public abstract String getFlowSourceId();

    public abstract String getFlowSinkId();

    public abstract void init(Graph graph, String s, String s1);
}
