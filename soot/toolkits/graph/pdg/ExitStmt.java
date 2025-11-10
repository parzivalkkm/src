// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnhancedUnitGraph.java

package soot.toolkits.graph.pdg;

import soot.jimple.internal.JNopStmt;

class ExitStmt extends JNopStmt
{

    public ExitStmt()
    {
    }

    public Object clone()
    {
        return new ExitStmt();
    }

    public boolean fallsThrough()
    {
        return true;
    }

    public boolean branches()
    {
        return false;
    }
}
