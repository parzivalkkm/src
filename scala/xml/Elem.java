// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Elem.scala

package scala.xml;

import scala.Option;
import scala.Serializable;
import scala.collection.*;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml:
//            Node, Elem$, MetaData$, MetaData, 
//            NamespaceBinding

public class Elem extends Node
    implements Serializable
{

    public static Option unapplySeq(Node node)
    {
        return Elem$.MODULE$.unapplySeq(node);
    }

    public String prefix()
    {
        return prefix;
    }

    public String label()
    {
        return label;
    }

    public NamespaceBinding scope()
    {
        return scope;
    }

    public boolean minimizeEmpty()
    {
        return minimizeEmpty;
    }

    public Seq child()
    {
        return child;
    }

    public final boolean doCollectNamespaces()
    {
        return true;
    }

    public final boolean doTransform()
    {
        return true;
    }

    public MetaData attributes()
    {
        return attributes;
    }

    public Seq basisForHashCode()
    {
        String s = prefix();
        String s1 = label();
        MetaData metadata = attributes();
        return child().toList().$colon$colon(metadata).$colon$colon(s1).$colon$colon(s);
    }

    public final Elem $percent(MetaData updates)
    {
        MetaData x$5 = MetaData$.MODULE$.update(attributes(), scope(), updates);
        String x$6 = copy$default$1();
        String x$7 = copy$default$2();
        NamespaceBinding x$8 = copy$default$4();
        boolean x$9 = copy$default$5();
        Seq x$10 = copy$default$6();
        return copy(x$6, x$7, x$5, x$8, x$9, x$10);
    }

    public Elem copy(String prefix, String label, MetaData attributes, NamespaceBinding scope, boolean minimizeEmpty, Seq child)
    {
        return Elem$.MODULE$.apply(prefix, label, attributes, scope, minimizeEmpty, child);
    }

    public String copy$default$1()
    {
        return prefix();
    }

    public String copy$default$2()
    {
        return label();
    }

    public MetaData copy$default$3()
    {
        return attributes();
    }

    public NamespaceBinding copy$default$4()
    {
        return scope();
    }

    public boolean copy$default$5()
    {
        return minimizeEmpty();
    }

    public Seq copy$default$6()
    {
        return child().toSeq();
    }

    public String text()
    {
        return ((TraversableOnce)child().map(new Serializable() {

            public final String apply(Node x$4)
            {
                return x$4.text();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Node)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Seq$.MODULE$.canBuildFrom())).mkString();
    }

    public Elem(String prefix, String label, MetaData attributes1, NamespaceBinding scope, boolean minimizeEmpty, Seq child)
    {
        this.prefix = prefix;
        this.label = label;
        this.scope = scope;
        this.minimizeEmpty = minimizeEmpty;
        this.child = child;
        super();
        attributes = MetaData$.MODULE$.normalize(attributes1, scope);
        prefix;
        if(prefix != null)
            break MISSING_BLOCK_LABEL_59;
        JVM INSTR pop ;
        if("" != null)
            break MISSING_BLOCK_LABEL_77;
        break MISSING_BLOCK_LABEL_67;
        "";
        equals();
        JVM INSTR ifeq 77;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_67;
_L2:
        break MISSING_BLOCK_LABEL_77;
        throw new IllegalArgumentException("prefix of zero length, use null instead");
        if(scope == null)
            throw new IllegalArgumentException("scope is null, use scala.xml.TopScope for empty scope");
        else
            return;
    }

    /**
     * @deprecated Method Elem is deprecated
     */

    public Elem(String prefix, String label, MetaData attributes, NamespaceBinding scope, Seq child)
    {
        this(prefix, label, attributes, scope, child.isEmpty(), child);
    }

    private final String prefix;
    private final String label;
    private final NamespaceBinding scope;
    private final boolean minimizeEmpty;
    private final Seq child;
    private final MetaData attributes;
}
