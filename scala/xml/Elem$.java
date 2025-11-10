// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Elem.scala

package scala.xml;

import scala.*;
import scala.collection.Seq;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml:
//            Elem, SpecialNode, Group, Node, 
//            MetaData, NamespaceBinding

public final class Elem$
    implements Serializable
{

    /**
     * @deprecated Method apply is deprecated
     */

    public Elem apply(String prefix, String label, MetaData attributes, NamespaceBinding scope, Seq child)
    {
        return apply(prefix, label, attributes, scope, child.isEmpty(), child);
    }

    public Elem apply(String prefix, String label, MetaData attributes, NamespaceBinding scope, boolean minimizeEmpty, Seq child)
    {
        return new Elem(prefix, label, attributes, scope, minimizeEmpty, child);
    }

    public Option unapplySeq(Node n)
    {
        boolean flag;
        if(n instanceof SpecialNode)
            flag = true;
        else
        if(n instanceof Group)
            flag = true;
        else
            flag = false;
        Object obj;
        if(flag)
            obj = None$.MODULE$;
        else
            obj = new Some(new Tuple5(n.prefix(), n.label(), n.attributes(), n.scope(), n.child()));
        return ((Option) (obj));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Elem$()
    {
    }

    public static final Elem$ MODULE$ = this;

    static 
    {
        new Elem$();
    }

    // Unreferenced inner class scala/xml/Elem$$anonfun$text$1

/* anonymous class */
    public class anonfun.text._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}
