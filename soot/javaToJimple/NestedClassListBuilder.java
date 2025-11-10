// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NestedClassListBuilder.java

package soot.javaToJimple;

import java.util.ArrayList;
import polyglot.ast.*;
import polyglot.types.ClassType;
import polyglot.visit.NodeVisitor;

public class NestedClassListBuilder extends NodeVisitor
{

    public ArrayList getClassDeclsList()
    {
        return classDeclsList;
    }

    public ArrayList getAnonClassBodyList()
    {
        return anonClassBodyList;
    }

    public ArrayList getNestedUsedList()
    {
        return nestedUsedList;
    }

    public NestedClassListBuilder()
    {
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof New)
            if(((New)n).anonType() != null && ((New)n).body() != null)
                anonClassBodyList.add(n);
            else
            if(((ClassType)((New)n).objectType().type()).isNested())
                nestedUsedList.add(n);
        if((n instanceof ClassDecl) && ((ClassDecl)n).type().isNested())
            classDeclsList.add(n);
        return enter(n);
    }

    private final ArrayList classDeclsList = new ArrayList();
    private final ArrayList anonClassBodyList = new ArrayList();
    private final ArrayList nestedUsedList = new ArrayList();
}
