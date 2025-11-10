// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructingHandler.scala

package scala.xml.parsing;

import scala.xml.*;

// Referenced classes of package scala.xml.parsing:
//            MarkupHandler

public abstract class ConstructingHandler extends MarkupHandler
{

    public abstract boolean preserveWS();

    public NodeSeq elem(int pos, String pre, String label, MetaData attrs, NamespaceBinding pscope, boolean empty, NodeSeq nodes)
    {
        return Elem$.MODULE$.apply(pre, label, attrs, pscope, empty, nodes);
    }

    public ProcInstr procInstr(int pos, String target, String txt)
    {
        return new ProcInstr(target, txt);
    }

    public Comment comment(int pos, String txt)
    {
        return new Comment(txt);
    }

    public EntityRef entityRef(int pos, String n)
    {
        return new EntityRef(n);
    }

    public Text text(int pos, String txt)
    {
        return Text$.MODULE$.apply(txt);
    }

    public volatile NodeSeq text(int pos, String txt)
    {
        return text(pos, txt);
    }

    public volatile NodeSeq entityRef(int pos, String n)
    {
        return entityRef(pos, n);
    }

    public volatile NodeSeq comment(int pos, String comment)
    {
        return comment(pos, comment);
    }

    public volatile NodeSeq procInstr(int pos, String target, String txt)
    {
        return procInstr(pos, target, txt);
    }

    public ConstructingHandler()
    {
    }
}
