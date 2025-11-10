// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultMarkupHandler.scala

package scala.xml.parsing;

import scala.xml.*;

// Referenced classes of package scala.xml.parsing:
//            MarkupHandler

public abstract class DefaultMarkupHandler extends MarkupHandler
{

    public NodeSeq elem(int pos, String pre, String label, MetaData attrs, NamespaceBinding scope, boolean empty, NodeSeq args)
    {
        return NodeSeq$.MODULE$.Empty();
    }

    public NodeSeq procInstr(int pos, String target, String txt)
    {
        return NodeSeq$.MODULE$.Empty();
    }

    public NodeSeq comment(int pos, String comment)
    {
        return NodeSeq$.MODULE$.Empty();
    }

    public NodeSeq entityRef(int pos, String n)
    {
        return NodeSeq$.MODULE$.Empty();
    }

    public NodeSeq text(int pos, String txt)
    {
        return NodeSeq$.MODULE$.Empty();
    }

    public DefaultMarkupHandler()
    {
    }
}
