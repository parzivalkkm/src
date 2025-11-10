// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssertStmtChecker.java

package soot.javaToJimple;

import polyglot.ast.*;
import polyglot.visit.NodeVisitor;

public class AssertStmtChecker extends NodeVisitor
{

    public boolean isHasAssert()
    {
        return hasAssert;
    }

    public AssertStmtChecker()
    {
        hasAssert = false;
    }

    public Node override(Node parent, Node n)
    {
        if((n instanceof ClassDecl) || (n instanceof New) && ((New)n).anonType() != null)
            return n;
        else
            return null;
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof Assert)
            hasAssert = true;
        return enter(n);
    }

    private boolean hasAssert;
}
