// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalStmtPair.java

package soot.jimple;

import soot.Local;

// Referenced classes of package soot.jimple:
//            Stmt

public class LocalStmtPair
{

    public LocalStmtPair(Local local, Stmt stmt)
    {
        this.local = local;
        this.stmt = stmt;
    }

    public boolean equals(Object other)
    {
        return (other instanceof LocalStmtPair) && ((LocalStmtPair)other).local == local && ((LocalStmtPair)other).stmt == stmt;
    }

    public int hashCode()
    {
        return local.hashCode() * 101 + stmt.hashCode() + 17;
    }

    Local local;
    Stmt stmt;
}
