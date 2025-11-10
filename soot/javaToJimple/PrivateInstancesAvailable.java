// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrivateInstancesAvailable.java

package soot.javaToJimple;

import java.util.ArrayList;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.IdentityKey;
import polyglot.visit.NodeVisitor;

public class PrivateInstancesAvailable extends NodeVisitor
{

    public ArrayList getList()
    {
        return list;
    }

    public PrivateInstancesAvailable()
    {
    }

    public Node leave(Node old, Node n, NodeVisitor visitor)
    {
        if(n instanceof FieldDecl)
        {
            FieldInstance fi = ((FieldDecl)n).fieldInstance();
            if(fi.flags().isPrivate())
                list.add(new IdentityKey(fi));
        }
        if(n instanceof ProcedureDecl)
        {
            ProcedureInstance pi = ((ProcedureDecl)n).procedureInstance();
            if(pi.flags().isPrivate())
                list.add(new IdentityKey(pi));
        }
        return n;
    }

    private final ArrayList list = new ArrayList();
}
