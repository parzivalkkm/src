// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClassInfoFinder.java

package soot.javaToJimple;

import java.util.ArrayList;
import polyglot.ast.*;
import polyglot.visit.NodeVisitor;

public class InnerClassInfoFinder extends NodeVisitor
{

    public ArrayList memberList()
    {
        return memberList;
    }

    public ArrayList localClassDeclList()
    {
        return localClassDeclList;
    }

    public ArrayList anonBodyList()
    {
        return anonBodyList;
    }

    public InnerClassInfoFinder()
    {
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof LocalClassDecl)
            localClassDeclList.add(n);
        if((n instanceof New) && ((New)n).anonType() != null)
            anonBodyList.add(n);
        if(n instanceof ProcedureDecl)
            memberList.add(n);
        if(n instanceof FieldDecl)
            memberList.add(n);
        if(n instanceof Initializer)
            memberList.add(n);
        return enter(n);
    }

    private final ArrayList localClassDeclList = new ArrayList();
    private final ArrayList anonBodyList = new ArrayList();
    private final ArrayList memberList = new ArrayList();
}
