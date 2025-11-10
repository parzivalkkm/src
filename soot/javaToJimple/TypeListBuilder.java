// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeListBuilder.java

package soot.javaToJimple;

import java.util.HashSet;
import polyglot.ast.*;
import polyglot.types.ClassType;
import polyglot.visit.NodeVisitor;

public class TypeListBuilder extends NodeVisitor
{

    public HashSet getList()
    {
        return list;
    }

    public TypeListBuilder()
    {
    }

    public Node leave(Node old, Node n, NodeVisitor visitor)
    {
        if(n instanceof Typed)
        {
            Typed typedNode = (Typed)n;
            if(typedNode.type() instanceof ClassType)
                list.add(typedNode.type());
        }
        if(n instanceof ClassDecl)
        {
            ClassDecl cd = (ClassDecl)n;
            list.add(cd.type());
        }
        return n;
    }

    private final HashSet list = new HashSet();
}
