// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractGraphBuilder.java

package com.google.common.graph;

import com.google.common.base.Optional;

// Referenced classes of package com.google.common.graph:
//            ElementOrder

abstract class AbstractGraphBuilder
{

    AbstractGraphBuilder(boolean directed)
    {
        allowsSelfLoops = false;
        nodeOrder = ElementOrder.insertion();
        expectedNodeCount = Optional.absent();
        this.directed = directed;
    }

    final boolean directed;
    boolean allowsSelfLoops;
    ElementOrder nodeOrder;
    Optional expectedNodeCount;
}
