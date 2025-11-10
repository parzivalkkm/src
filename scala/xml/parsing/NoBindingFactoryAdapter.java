// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoBindingFactoryAdapter.scala

package scala.xml.parsing;

import scala.collection.Seq;
import scala.collection.immutable.List;
import scala.collection.mutable.HashMap;
import scala.xml.*;
import scala.xml.factory.NodeFactory;

// Referenced classes of package scala.xml.parsing:
//            FactoryAdapter

public class NoBindingFactoryAdapter extends FactoryAdapter
    implements NodeFactory
{

    public boolean ignoreComments()
    {
        return ignoreComments;
    }

    public boolean ignoreProcInstr()
    {
        return ignoreProcInstr;
    }

    public HashMap cache()
    {
        return cache;
    }

    public void scala$xml$factory$NodeFactory$_setter_$ignoreComments_$eq(boolean x$1)
    {
        ignoreComments = x$1;
    }

    public void scala$xml$factory$NodeFactory$_setter_$ignoreProcInstr_$eq(boolean x$1)
    {
        ignoreProcInstr = x$1;
    }

    public void scala$xml$factory$NodeFactory$_setter_$cache_$eq(HashMap x$1)
    {
        cache = x$1;
    }

    public Node construct(int hash, List old, String pre, String name, MetaData attrSeq, NamespaceBinding scope, Seq children)
    {
        return scala.xml.factory.NodeFactory.class.construct(this, hash, old, pre, name, attrSeq, scope, children);
    }

    public boolean eqElements(Seq ch1, Seq ch2)
    {
        return scala.xml.factory.NodeFactory.class.eqElements(this, ch1, ch2);
    }

    public boolean nodeEquals(Node n, String pre, String name, MetaData attrSeq, NamespaceBinding scope, Seq children)
    {
        return scala.xml.factory.NodeFactory.class.nodeEquals(this, n, pre, name, attrSeq, scope, children);
    }

    public Node makeNode(String pre, String name, MetaData attrSeq, NamespaceBinding scope, Seq children)
    {
        return scala.xml.factory.NodeFactory.class.makeNode(this, pre, name, attrSeq, scope, children);
    }

    public Text makeText(String s)
    {
        return scala.xml.factory.NodeFactory.class.makeText(this, s);
    }

    public Seq makeComment(String s)
    {
        return scala.xml.factory.NodeFactory.class.makeComment(this, s);
    }

    public Seq makeProcInstr(String t, String s)
    {
        return scala.xml.factory.NodeFactory.class.makeProcInstr(this, t, s);
    }

    public boolean nodeContainsText(String label)
    {
        return true;
    }

    public Elem create(String pre, String label, MetaData attrs, NamespaceBinding scope, Seq children)
    {
        return Elem$.MODULE$.apply(pre, label, attrs, scope, children);
    }

    public Elem createNode(String pre, String label, MetaData attrs, NamespaceBinding scope, List children)
    {
        return Elem$.MODULE$.apply(pre, label, attrs, scope, children);
    }

    public Text createText(String text)
    {
        return Text$.MODULE$.apply(text);
    }

    public Seq createProcInstr(String target, String data)
    {
        return makeProcInstr(target, data);
    }

    public volatile Node createNode(String pre, String elemName, MetaData attribs, NamespaceBinding scope, List chIter)
    {
        return createNode(pre, elemName, attribs, scope, chIter);
    }

    public volatile Node create(String pre, String name, MetaData attrs, NamespaceBinding scope, Seq children)
    {
        return create(pre, name, attrs, scope, children);
    }

    public NoBindingFactoryAdapter()
    {
        scala.xml.factory.NodeFactory.class.$init$(this);
    }

    private final boolean ignoreComments;
    private final boolean ignoreProcInstr;
    private final HashMap cache;
}
