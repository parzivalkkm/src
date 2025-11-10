// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FactFinder.java

package soot.dava.toolkits.base.finders;

import soot.dava.DavaBody;
import soot.dava.RetriggerAnalysisException;
import soot.dava.internal.SET.SETNode;
import soot.dava.internal.asg.AugmentedStmtGraph;

public interface FactFinder
{

    public abstract void find(DavaBody davabody, AugmentedStmtGraph augmentedstmtgraph, SETNode setnode)
        throws RetriggerAnalysisException;
}
