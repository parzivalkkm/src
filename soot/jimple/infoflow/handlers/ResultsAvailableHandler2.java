// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResultsAvailableHandler2.java

package soot.jimple.infoflow.handlers;

import soot.jimple.infoflow.results.ResultSinkInfo;
import soot.jimple.infoflow.results.ResultSourceInfo;

// Referenced classes of package soot.jimple.infoflow.handlers:
//            ResultsAvailableHandler

public interface ResultsAvailableHandler2
    extends ResultsAvailableHandler
{

    public abstract boolean onSingleResultAvailable(ResultSourceInfo resultsourceinfo, ResultSinkInfo resultsinkinfo);
}
