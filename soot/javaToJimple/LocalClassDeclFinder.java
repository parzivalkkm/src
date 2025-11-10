// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalClassDeclFinder.java

package soot.javaToJimple;

import polyglot.ast.*;
import polyglot.types.ClassType;
import polyglot.visit.NodeVisitor;

public class LocalClassDeclFinder extends NodeVisitor
{

    public void typeToFind(ClassType type)
    {
        typeToFind = type;
    }

    public LocalClassDecl declFound()
    {
        return declFound;
    }

    public LocalClassDeclFinder()
    {
        declFound = null;
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if((n instanceof LocalClassDecl) && ((LocalClassDecl)n).decl().type().equals(typeToFind))
            declFound = (LocalClassDecl)n;
        return enter(n);
    }

    private ClassType typeToFind;
    private LocalClassDecl declFound;
}
