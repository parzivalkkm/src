// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrivateAccessChecker.java

package soot.javaToJimple;

import java.util.ArrayList;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.visit.NodeVisitor;

public class PrivateAccessChecker extends NodeVisitor
{

    public ArrayList getList()
    {
        return list;
    }

    public PrivateAccessChecker()
    {
    }

    public Node leave(Node old, Node n, NodeVisitor visitor)
    {
        if(n instanceof Field)
        {
            FieldInstance fi = ((Field)n).fieldInstance();
            if(fi.flags().isPrivate())
                list.add(fi);
        }
        if(n instanceof Call)
        {
            MethodInstance mi = ((Call)n).methodInstance();
            if(mi.flags().isPrivate())
                list.add(mi);
        }
        return n;
    }

    private final ArrayList list = new ArrayList();
}
