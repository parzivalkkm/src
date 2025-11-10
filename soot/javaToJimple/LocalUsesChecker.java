// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalUsesChecker.java

package soot.javaToJimple;

import java.util.ArrayList;
import polyglot.ast.*;
import polyglot.util.IdentityKey;
import polyglot.visit.NodeVisitor;

public class LocalUsesChecker extends NodeVisitor
{

    public ArrayList getLocals()
    {
        return locals;
    }

    public ArrayList getNews()
    {
        return news;
    }

    public ArrayList getLocalDecls()
    {
        return localDecls;
    }

    public LocalUsesChecker()
    {
    }

    public Node leave(Node old, Node n, NodeVisitor visitor)
    {
        if((n instanceof Local) && !locals.contains(new IdentityKey(((Local)n).localInstance())) && !((Local)n).isConstant())
            locals.add(new IdentityKey(((Local)n).localInstance()));
        if(n instanceof LocalDecl)
            localDecls.add(new IdentityKey(((LocalDecl)n).localInstance()));
        if(n instanceof Formal)
            localDecls.add(new IdentityKey(((Formal)n).localInstance()));
        if(n instanceof New)
            news.add(n);
        return n;
    }

    private final ArrayList locals = new ArrayList();
    private final ArrayList localDecls = new ArrayList();
    private final ArrayList news = new ArrayList();
}
