// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IIPCManager.java

package soot.jimple.infoflow.ipc;

import heros.InterproceduralCFG;
import soot.jimple.Stmt;

public interface IIPCManager
{

    public abstract boolean isIPC(Stmt stmt, InterproceduralCFG interproceduralcfg);

    public abstract void updateJimpleForICC();
}
