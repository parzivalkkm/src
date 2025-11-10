// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpanningTree.java

package org.graphstream.algorithm;

import java.util.Iterator;

// Referenced classes of package org.graphstream.algorithm:
//            Algorithm

public interface SpanningTree
    extends Algorithm
{

    public abstract String getFlagAttribute();

    public abstract void setFlagAttribute(String s);

    public abstract Object getFlagOn();

    public abstract void setFlagOn(Object obj);

    public abstract Object getFlagOff();

    public abstract void setFlagOff(Object obj);

    public abstract void clear();

    public abstract Iterator getTreeEdgesIterator();

    public abstract Iterable getTreeEdges();
}
