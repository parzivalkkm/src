// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeFactory.scala

package scala.xml.factory;

import scala.*;
import scala.collection.Seq;
import scala.collection.immutable.List;
import scala.collection.mutable.HashMap;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.xml.*;

public interface NodeFactory
{

    public abstract void scala$xml$factory$NodeFactory$_setter_$ignoreComments_$eq(boolean flag);

    public abstract void scala$xml$factory$NodeFactory$_setter_$ignoreProcInstr_$eq(boolean flag);

    public abstract void scala$xml$factory$NodeFactory$_setter_$cache_$eq(HashMap hashmap);

    public abstract boolean ignoreComments();

    public abstract boolean ignoreProcInstr();

    public abstract HashMap cache();

    public abstract Node create(String s, String s1, MetaData metadata, NamespaceBinding namespacebinding, Seq seq);

    public abstract Node construct(int i, List list, String s, String s1, MetaData metadata, NamespaceBinding namespacebinding, Seq seq);

    public abstract boolean eqElements(Seq seq, Seq seq1);

    public abstract boolean nodeEquals(Node node, String s, String s1, MetaData metadata, NamespaceBinding namespacebinding, Seq seq);

    public abstract Node makeNode(String s, String s1, MetaData metadata, NamespaceBinding namespacebinding, Seq seq);

    public abstract Text makeText(String s);

    public abstract Seq makeComment(String s);

    public abstract Seq makeProcInstr(String s, String s1);

    // Unreferenced inner class scala/xml/factory/NodeFactory$$anonfun$1

/* anonymous class */
    public class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Node x$2)
        {
            return $outer.nodeEquals(x$2, pre$1, name$1, attrSeq$1, scope$1, children$1);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Node)v1));
        }

        public static final long serialVersionUID = 0L;
        private final NodeFactory $outer;
        private final String pre$1;
        private final String name$1;
        private final MetaData attrSeq$1;
        private final NamespaceBinding scope$1;
        private final Seq children$1;

            public 
            {
                if(NodeFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NodeFactory.this;
                    this.pre$1 = pre$1;
                    this.name$1 = name$1;
                    this.attrSeq$1 = attrSeq$1;
                    this.scope$1 = scope$1;
                    this.children$1 = children$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/factory/NodeFactory$$anonfun$eqElements$1

/* anonymous class */
    public class .anonfun.eqElements._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Tuple2 x0$1)
        {
            if(x0$1 != null)
                return x0$1._1() == x0$1._2();
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
        }

        public static final long serialVersionUID = 0L;

    }

}
