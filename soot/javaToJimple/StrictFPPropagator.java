// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StrictFPPropagator.java

package soot.javaToJimple;

import polyglot.ast.*;
import polyglot.types.Flags;
import polyglot.visit.NodeVisitor;

public class StrictFPPropagator extends NodeVisitor
{

    public StrictFPPropagator(boolean val)
    {
        strict = false;
        strict = val;
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if((n instanceof ClassDecl) && ((ClassDecl)n).flags().isStrictFP())
            return new StrictFPPropagator(true);
        if((n instanceof LocalClassDecl) && ((LocalClassDecl)n).decl().flags().isStrictFP())
            return new StrictFPPropagator(true);
        if((n instanceof MethodDecl) && ((MethodDecl)n).flags().isStrictFP())
            return new StrictFPPropagator(true);
        if((n instanceof ConstructorDecl) && ((ConstructorDecl)n).flags().isStrictFP())
            return new StrictFPPropagator(true);
        else
            return this;
    }

    public Node leave(Node old, Node n, NodeVisitor nodeVisitor)
    {
        if(n instanceof MethodDecl)
        {
            MethodDecl decl = (MethodDecl)n;
            if(strict && !decl.flags().isAbstract() && !decl.flags().isStrictFP())
            {
                decl = decl.flags(decl.flags().StrictFP());
                return decl;
            }
        }
        if(n instanceof ConstructorDecl)
        {
            ConstructorDecl decl = (ConstructorDecl)n;
            if(strict && !decl.flags().isAbstract() && !decl.flags().isStrictFP())
                return decl.flags(decl.flags().StrictFP());
        }
        if(n instanceof LocalClassDecl)
        {
            LocalClassDecl decl = (LocalClassDecl)n;
            if(decl.decl().flags().isStrictFP())
                return decl.decl().flags(decl.decl().flags().clearStrictFP());
        }
        if(n instanceof ClassDecl)
        {
            ClassDecl decl = (ClassDecl)n;
            if(decl.flags().isStrictFP())
                return decl.flags(decl.flags().clearStrictFP());
        }
        return n;
    }

    boolean strict;
}
