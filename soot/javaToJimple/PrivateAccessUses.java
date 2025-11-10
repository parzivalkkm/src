// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrivateAccessUses.java

package soot.javaToJimple;

import java.util.ArrayList;
import polyglot.ast.*;
import polyglot.util.IdentityKey;
import polyglot.visit.NodeVisitor;

public class PrivateAccessUses extends NodeVisitor
{

    public ArrayList getList()
    {
        return list;
    }

    public void avail(ArrayList list)
    {
        avail = list;
    }

    public PrivateAccessUses()
    {
    }

    public Node leave(Node old, Node n, NodeVisitor visitor)
    {
        if(n instanceof Field)
        {
            polyglot.types.FieldInstance fi = ((Field)n).fieldInstance();
            if(avail.contains(new IdentityKey(fi)))
                list.add(new IdentityKey(fi));
        }
        if(n instanceof Call)
        {
            polyglot.types.ProcedureInstance pi = ((Call)n).methodInstance();
            if(avail.contains(new IdentityKey(pi)))
                list.add(new IdentityKey(pi));
        }
        if(n instanceof New)
        {
            polyglot.types.ProcedureInstance pi = ((New)n).constructorInstance();
            if(avail.contains(new IdentityKey(pi)))
                list.add(new IdentityKey(pi));
        }
        if(n instanceof ConstructorCall)
        {
            polyglot.types.ProcedureInstance pi = ((ConstructorCall)n).constructorInstance();
            if(avail.contains(new IdentityKey(pi)))
                list.add(new IdentityKey(pi));
        }
        return n;
    }

    private final ArrayList list = new ArrayList();
    private ArrayList avail;
}
