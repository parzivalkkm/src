// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionCheckerError.java

package soot.jimple.toolkits.base;

import soot.SootClass;
import soot.SootMethod;
import soot.jimple.Stmt;
import soot.tagkit.SourceLnPosTag;

public class ExceptionCheckerError extends Exception
{

    public ExceptionCheckerError(SootMethod m, SootClass sc, Stmt s, SourceLnPosTag pos)
    {
        method(m);
        excType(sc);
        throwing(s);
        position(pos);
    }

    public SootMethod method()
    {
        return method;
    }

    public void method(SootMethod sm)
    {
        method = sm;
    }

    public SootClass excType()
    {
        return excType;
    }

    public void excType(SootClass sc)
    {
        excType = sc;
    }

    public Stmt throwing()
    {
        return throwing;
    }

    public void throwing(Stmt s)
    {
        throwing = s;
    }

    public SourceLnPosTag position()
    {
        return position;
    }

    public void position(SourceLnPosTag pos)
    {
        position = pos;
    }

    private SootMethod method;
    private SootClass excType;
    private Stmt throwing;
    private SourceLnPosTag position;
}
