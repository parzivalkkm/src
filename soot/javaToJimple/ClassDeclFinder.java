// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDeclFinder.java

package soot.javaToJimple;

import java.util.ArrayList;
import polyglot.ast.ClassDecl;
import polyglot.ast.Node;
import polyglot.visit.NodeVisitor;

public class ClassDeclFinder extends NodeVisitor
{

    public ArrayList declsFound()
    {
        return declsFound;
    }

    public ClassDeclFinder()
    {
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof ClassDecl)
            declsFound.add((ClassDecl)n);
        return enter(n);
    }

    private final ArrayList declsFound = new ArrayList();
}
