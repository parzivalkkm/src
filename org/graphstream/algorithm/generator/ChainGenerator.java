// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChainGenerator.java

package org.graphstream.algorithm.generator;


// Referenced classes of package org.graphstream.algorithm.generator:
//            BaseGenerator

public class ChainGenerator extends BaseGenerator
{

    public ChainGenerator()
    {
        this(true, true, false);
    }

    public ChainGenerator(boolean directed, boolean doublyLinked, boolean loopBack)
    {
        super(directed, false);
        nodeNames = 0;
        this.doublyLinked = true;
        this.loopBack = false;
        this.doublyLinked = doublyLinked;
        this.loopBack = loopBack;
    }

    public void begin()
    {
        addNode(Integer.toString(nodeNames));
    }

    public boolean nextEvents()
    {
        String id_previous = Integer.toString(nodeNames);
        String id_next = Integer.toString(++nodeNames);
        addNode(id_next);
        addEdge(null, id_previous, id_next);
        if(doublyLinked && directed)
            addEdge(null, id_next, id_previous);
        return true;
    }

    public void end()
    {
        if(loopBack)
            addEdge(null, Integer.toString(nodeNames), "0");
        super.end();
    }

    protected int nodeNames;
    protected boolean doublyLinked;
    private boolean loopBack;
}
