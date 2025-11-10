// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShimpleFactory.java

package soot.shimple;

import soot.shimple.toolkits.graph.GlobalValueNumberer;
import soot.toolkits.graph.*;

public interface ShimpleFactory
{

    public abstract void clearCache();

    public abstract UnitGraph getUnitGraph();

    public abstract BlockGraph getBlockGraph();

    public abstract DominatorsFinder getDominatorsFinder();

    public abstract DominatorTree getDominatorTree();

    public abstract DominanceFrontier getDominanceFrontier();

    public abstract GlobalValueNumberer getGlobalValueNumberer();

    public abstract ReversibleGraph getReverseBlockGraph();

    public abstract DominatorsFinder getReverseDominatorsFinder();

    public abstract DominatorTree getReverseDominatorTree();

    public abstract DominanceFrontier getReverseDominanceFrontier();
}
