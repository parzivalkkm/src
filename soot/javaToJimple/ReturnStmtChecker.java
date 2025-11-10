// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReturnStmtChecker.java

package soot.javaToJimple;

import polyglot.ast.Node;
import polyglot.ast.Return;
import polyglot.visit.NodeVisitor;

public class ReturnStmtChecker extends NodeVisitor
{

    public boolean hasRet()
    {
        return hasReturn;
    }

    public ReturnStmtChecker()
    {
        hasReturn = false;
    }

    public Node leave(Node old, Node n, NodeVisitor visitor)
    {
        if(n instanceof Return)
            hasReturn = true;
        return n;
    }

    private boolean hasReturn;
}
