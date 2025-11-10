// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassLiteralChecker.java

package soot.javaToJimple;

import java.util.ArrayList;
import polyglot.ast.*;
import polyglot.types.Type;
import polyglot.visit.NodeVisitor;

public class ClassLiteralChecker extends NodeVisitor
{

    public ArrayList getList()
    {
        return list;
    }

    public ClassLiteralChecker()
    {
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
        if(n instanceof ClassLit)
        {
            ClassLit lit = (ClassLit)n;
            if(!lit.typeNode().type().isPrimitive())
                list.add(n);
        }
        return enter(n);
    }

    private final ArrayList list = new ArrayList();
}
