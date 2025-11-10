// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedRegion.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.ArrayList;
import java.util.List;
import soot.jimple.Stmt;
import soot.toolkits.scalar.Pair;

public class SynchronizedRegion
{

    public SynchronizedRegion()
    {
        prepStmt = null;
        entermonitor = null;
        beginning = null;
        earlyEnds = new ArrayList();
        exceptionalEnd = null;
        end = null;
        last = null;
        after = null;
    }

    public SynchronizedRegion(SynchronizedRegion sr)
    {
        prepStmt = sr.prepStmt;
        entermonitor = sr.entermonitor;
        beginning = sr.beginning;
        earlyEnds = new ArrayList();
        earlyEnds.addAll(sr.earlyEnds);
        exceptionalEnd = null;
        end = sr.end;
        last = sr.last;
        after = sr.after;
    }

    protected Object clone()
    {
        return new SynchronizedRegion(this);
    }

    public Stmt prepStmt;
    public Stmt entermonitor;
    public Stmt beginning;
    public List earlyEnds;
    public Pair exceptionalEnd;
    public Pair end;
    public Stmt last;
    public Stmt after;
}
