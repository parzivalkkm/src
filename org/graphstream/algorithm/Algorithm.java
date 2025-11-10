// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Algorithm.java

package org.graphstream.algorithm;

import org.graphstream.graph.Graph;

public interface Algorithm
{

    public abstract void init(Graph graph);

    public abstract void compute();
}
