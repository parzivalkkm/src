// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IAbstractionPathBuilder.java

package soot.jimple.infoflow.data.pathBuilders;

import java.util.Set;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.results.*;

public interface IAbstractionPathBuilder
    extends IMemoryBoundedSolver
{
    public static interface OnPathBuilderResultAvailable
    {

        public abstract void onResultAvailable(ResultSourceInfo resultsourceinfo, ResultSinkInfo resultsinkinfo);
    }


    public abstract void computeTaintPaths(Set set);

    public abstract InfoflowResults getResults();

    public abstract void addResultAvailableHandler(OnPathBuilderResultAvailable onpathbuilderresultavailable);

    public abstract void runIncrementalPathCompuation();
}
