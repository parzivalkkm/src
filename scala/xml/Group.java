// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Group.scala

package scala.xml;

import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            Node, Equality, MetaData

public final class Group extends Node
    implements Product, Serializable
{

    public Seq nodes()
    {
        return nodes;
    }

    public Seq theSeq()
    {
        return nodes();
    }

    public boolean canEqual(Object other)
    {
        boolean flag;
        if(other instanceof Group)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public boolean strict_$eq$eq(Equality other)
    {
        boolean flag;
        if(other instanceof Group)
        {
            Group group = (Group)other;
            flag = nodes().sameElements(group.nodes());
        } else
        {
            flag = false;
        }
        return flag;
    }

    public Seq basisForHashCode()
    {
        return nodes();
    }

    private Nothing$ fail(String msg)
    {
        Predef$ predef$ = Predef$.MODULE$;
        throw new UnsupportedOperationException((new StringOps("class Group does not support method '%s'")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            msg
        })))));
    }

    public Nothing$ label()
    {
        return fail("label");
    }

    public Nothing$ attributes()
    {
        return fail("attributes");
    }

    public Nothing$ namespace()
    {
        return fail("namespace");
    }

    public Nothing$ child()
    {
        return fail("child");
    }

    public Nothing$ buildString(StringBuilder sb)
    {
        return fail("toString(StringBuilder)");
    }

    public Group copy(Seq nodes)
    {
        return new Group(nodes);
    }

    public Seq copy$default$1()
    {
        return nodes();
    }

    public String productPrefix()
    {
        return "Group";
    }

    public int productArity()
    {
        return 1;
    }

    public Object productElement(int x$1)
    {
        switch(x$1)
        {
        default:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

        case 0: // '\0'
            return nodes();
        }
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public volatile Seq child()
    {
        throw child();
    }

    public volatile String namespace()
    {
        throw namespace();
    }

    public volatile MetaData attributes()
    {
        throw attributes();
    }

    public volatile String label()
    {
        throw label();
    }

    public Group(Seq nodes)
    {
        this.nodes = nodes;
        super();
        scala.Product.class.$init$(this);
    }

    private final Seq nodes;
}
