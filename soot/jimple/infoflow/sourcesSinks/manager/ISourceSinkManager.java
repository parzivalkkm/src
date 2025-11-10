// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ISourceSinkManager.java

package soot.jimple.infoflow.sourcesSinks.manager;

import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.AccessPath;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.manager:
//            SourceInfo, SinkInfo

public interface ISourceSinkManager
{

    public abstract void initialize();

    public abstract SourceInfo getSourceInfo(Stmt stmt, InfoflowManager infoflowmanager);

    public abstract SinkInfo getSinkInfo(Stmt stmt, InfoflowManager infoflowmanager, AccessPath accesspath);
}
