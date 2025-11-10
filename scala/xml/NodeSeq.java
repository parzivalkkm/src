// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeSeq.scala

package scala.xml;

import scala.Function1;
import scala.MatchError;
import scala.Option;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.collection.AbstractSeq;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSeqLike;
import scala.collection.GenTraversable;
import scala.collection.IndexedSeqOptimized;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.SeqLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.List;
import scala.collection.immutable.Seq;
import scala.collection.immutable.Seq$;
import scala.collection.immutable.StringOps;
import scala.collection.immutable.StringOps$;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.runtime.ObjectRef;
import scala.runtime.VolatileByteRef;

// Referenced classes of package scala.xml:
//            Equality, NodeSeq$, Node, Group

public abstract class NodeSeq extends AbstractSeq
    implements Seq, Equality
{

    public static NodeSeq seqToNodeSeq(scala.collection.Seq seq1)
    {
        return NodeSeq$.MODULE$.seqToNodeSeq(seq1);
    }

    public static CanBuildFrom canBuildFrom()
    {
        return NodeSeq$.MODULE$.canBuildFrom();
    }

    public static NodeSeq fromSeq(scala.collection.Seq seq1)
    {
        return NodeSeq$.MODULE$.fromSeq(seq1);
    }

    public static NodeSeq Empty()
    {
        return NodeSeq$.MODULE$.Empty();
    }

    public boolean strict_$bang$eq(Equality other)
    {
        return Equality.class.strict_$bang$eq(this, other);
    }

    public int hashCode()
    {
        return Equality.class.hashCode(this);
    }

    public boolean equals(Object other)
    {
        return Equality.class.equals(this, other);
    }

    public final boolean xml_$eq$eq(Object other)
    {
        return Equality.class.xml_$eq$eq(this, other);
    }

    public final boolean xml_$bang$eq(Object other)
    {
        return Equality.class.xml_$bang$eq(this, other);
    }

    public GenericCompanion companion()
    {
        return scala.collection.immutable.Seq.class.companion(this);
    }

    public Seq toSeq()
    {
        return scala.collection.immutable.Seq.class.toSeq(this);
    }

    public Seq seq()
    {
        return scala.collection.immutable.Seq.class.seq(this);
    }

    public Combiner parCombiner()
    {
        return scala.collection.immutable.Seq.class.parCombiner(this);
    }

    public Builder newBuilder()
    {
        return NodeSeq$.MODULE$.newBuilder();
    }

    public abstract scala.collection.Seq theSeq();

    public int length()
    {
        return theSeq().length();
    }

    public Iterator iterator()
    {
        return theSeq().iterator();
    }

    public Node apply(int i)
    {
        return (Node)theSeq().apply(i);
    }

    public NodeSeq apply(Function1 f)
    {
        return (NodeSeq)filter(f);
    }

    public boolean xml_sameElements(Iterable that)
    {
        Iterator these = iterator();
        Iterator those;
        for(those = that.iterator(); these.hasNext() && those.hasNext();)
            if(((Equality)these.next()).xml_$bang$eq(those.next()))
                return false;

        return !these.hasNext() && !those.hasNext();
    }

    public scala.collection.Seq basisForHashCode()
    {
        return theSeq();
    }

    public boolean canEqual(Object other)
    {
        boolean flag;
        if(other instanceof NodeSeq)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public boolean strict_$eq$eq(Equality other)
    {
        boolean flag;
        if(other instanceof NodeSeq)
        {
            NodeSeq nodeseq = (NodeSeq)other;
            flag = length() == nodeseq.length() && theSeq().sameElements(nodeseq.theSeq());
        } else
        {
            flag = false;
        }
        return flag;
    }

    public NodeSeq $bslash(String that)
    {
        "";
        if("" != null)
            break MISSING_BLOCK_LABEL_14;
        JVM INSTR pop ;
        if(that != null)
            break MISSING_BLOCK_LABEL_27;
        break MISSING_BLOCK_LABEL_21;
        that;
        equals();
        JVM INSTR ifeq 27;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_21;
_L2:
        break MISSING_BLOCK_LABEL_27;
        throw fail$1(that);
        "_";
        if("_" != null)
            break MISSING_BLOCK_LABEL_41;
        JVM INSTR pop ;
        if(that != null)
            break MISSING_BLOCK_LABEL_64;
        break MISSING_BLOCK_LABEL_48;
        that;
        equals();
        JVM INSTR ifeq 64;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_48;
_L4:
        break MISSING_BLOCK_LABEL_64;
        NodeSeq nodeseq;
        nodeseq = makeSeq$1(new Serializable() {

            public final boolean apply(Node x$3)
            {
                return !x$3.isAtom();
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Node)v1));
            }

            public static final long serialVersionUID = 0L;

        }
);
        break MISSING_BLOCK_LABEL_112;
        Predef$ predef$ = Predef$.MODULE$;
        if(StringOps$.MODULE$.apply$extension(that, 0) == '@' && length() == 1)
            nodeseq = atResult$1(that);
        else
            nodeseq = makeSeq$1(new Serializable(that) {

                public final boolean apply(Node x$4)
                {
                    String s;
                    String s1 = x$4.label();
                    s1;
                    s1;
                    s = that$1;
                    JVM INSTR ifnonnull 21;
                       goto _L1 _L2
_L1:
                    JVM INSTR pop ;
                    if(s == null) goto _L4; else goto _L3
_L2:
                    s;
                    equals();
                    JVM INSTR ifeq 32;
                       goto _L4 _L3
_L4:
                    true;
                      goto _L5
_L3:
                    false;
_L5:
                    return;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Node)v1));
                }

                public static final long serialVersionUID = 0L;
                private final String that$1;

            public 
            {
                this.that$1 = that$1;
                super();
            }
            }
);
        return nodeseq;
    }

    public NodeSeq $bslash$bslash(String that)
    {
        "_";
        if("_" != null)
            break MISSING_BLOCK_LABEL_14;
        JVM INSTR pop ;
        if(that != null)
            break MISSING_BLOCK_LABEL_37;
        break MISSING_BLOCK_LABEL_21;
        that;
        equals();
        JVM INSTR ifeq 37;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_21;
_L2:
        break MISSING_BLOCK_LABEL_37;
        NodeSeq nodeseq;
        nodeseq = filt$1(new Serializable() {

            public final boolean apply(Node x$6)
            {
                return !x$6.isAtom();
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Node)v1));
            }

            public static final long serialVersionUID = 0L;

        }
);
        break MISSING_BLOCK_LABEL_107;
        Predef$ predef$ = Predef$.MODULE$;
        if(StringOps$.MODULE$.apply$extension(that, 0) == '@')
            nodeseq = (NodeSeq)filt$1(new Serializable() {

                public final boolean apply(Node x$7)
                {
                    return !x$7.isAtom();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Node)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).flatMap(new Serializable(that) {

                public final NodeSeq apply(Node x$8)
                {
                    return x$8.$bslash(that$2);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Node)v1);
                }

                public static final long serialVersionUID = 0L;
                private final String that$2;

            public 
            {
                this.that$2 = that$2;
                super();
            }
            }
, NodeSeq$.MODULE$.canBuildFrom());
        else
            nodeseq = filt$1(new Serializable(that) {

                public final boolean apply(Node x)
                {
                    if(x.isAtom()) goto _L2; else goto _L1
_L1:
                    String s;
                    String s1 = x.label();
                    s1;
                    s1;
                    s = that$2;
                    JVM INSTR ifnonnull 28;
                       goto _L3 _L4
_L3:
                    JVM INSTR pop ;
                    if(s == null) goto _L5; else goto _L2
_L4:
                    s;
                    equals();
                    JVM INSTR ifeq 39;
                       goto _L5 _L2
_L5:
                    true;
                      goto _L6
_L2:
                    false;
_L6:
                    return;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Node)v1));
                }

                public static final long serialVersionUID = 0L;
                private final String that$2;

            public 
            {
                this.that$2 = that$2;
                super();
            }
            }
);
        return nodeseq;
    }

    public String toString()
    {
        return theSeq().mkString();
    }

    public String text()
    {
        return ((TraversableOnce)map(new Serializable() {

            public final String apply(Node x$9)
            {
                return x$9.text();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Node)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Seq$.MODULE$.canBuildFrom())).mkString();
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile IterableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile IterableView view()
    {
        return view();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Iterable thisCollection()
    {
        return thisCollection();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.Seq seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile scala.collection.Seq toSeq()
    {
        return toSeq();
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Object apply(int idx)
    {
        return apply(idx);
    }

    private final Nothing$ fail$1(String that$1)
    {
        throw new IllegalArgumentException(that$1);
    }

    private final Node y$lzycompute$1(ObjectRef y$lzy$1, VolatileByteRef bitmap$0$1)
    {
        NodeSeq nodeseq = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0$1.elem & 1) == 0)
        {
            y$lzy$1.elem = apply(0);
            bitmap$0$1.elem = (byte)(bitmap$0$1.elem | 1);
        }
        this;
        JVM INSTR monitorexit ;
        return (Node)y$lzy$1.elem;
        nodeseq;
        JVM INSTR monitorexit ;
        throw ;
    }

    private final Node y$1(ObjectRef y$lzy$1, VolatileByteRef bitmap$0$1)
    {
        return (byte)(bitmap$0$1.elem & 1) != 0 ? (Node)y$lzy$1.elem : y$lzycompute$1(y$lzy$1, bitmap$0$1);
    }

    private final NodeSeq atResult$1(String that$1)
    {
        String uri;
        String key;
        Tuple2 tuple2_1;
        ObjectRef y$lzy;
        VolatileByteRef bitmap$0;
        y$lzy = new ObjectRef(null);
        bitmap$0 = new VolatileByteRef((byte)0);
        if(that$1.length() == 1)
            throw fail$1(that$1);
        Predef$ predef$ = Predef$.MODULE$;
        if(StringOps$.MODULE$.apply$extension(that$1, 1) != '{')
            break MISSING_BLOCK_LABEL_219;
        int i = that$1.indexOf('}');
        if(i == -1)
            throw fail$1(that$1);
        tuple2_1 = new Tuple2(that$1.substring(2, i), that$1.substring(i + 1, that$1.length()));
        if(tuple2_1 == null)
            break MISSING_BLOCK_LABEL_209;
        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
        uri = (String)tuple2._1();
        key = (String)tuple2._2();
        uri;
        if(uri != null)
            break MISSING_BLOCK_LABEL_154;
        JVM INSTR pop ;
        if("" == null)
            break MISSING_BLOCK_LABEL_185;
        break MISSING_BLOCK_LABEL_162;
        "";
        equals();
        JVM INSTR ifne 185;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_162;
_L2:
        break MISSING_BLOCK_LABEL_185;
        key;
        if(key != null)
            break MISSING_BLOCK_LABEL_177;
        JVM INSTR pop ;
        if("" != null)
            break MISSING_BLOCK_LABEL_191;
        break MISSING_BLOCK_LABEL_185;
        "";
        equals();
        JVM INSTR ifeq 191;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_185;
_L4:
        break MISSING_BLOCK_LABEL_191;
        throw fail$1(that$1);
        attr = y$1(y$lzy, bitmap$0).attribute(uri, key);
        break MISSING_BLOCK_LABEL_254;
        throw new MatchError(tuple2_1);
        Option attr;
        Predef$ predef$1 = Predef$.MODULE$;
        attr = y$1(y$lzy, bitmap$0).attribute((String)(new StringOps(that$1)).drop(1));
        Object obj;
        if(attr instanceof Some)
        {
            Some some = (Some)attr;
            obj = new Group((scala.collection.Seq)some.x());
        } else
        {
            obj = NodeSeq$.MODULE$.Empty();
        }
        return ((NodeSeq) (obj));
    }

    private final NodeSeq makeSeq$1(Function1 cond)
    {
        return NodeSeq$.MODULE$.fromSeq((scala.collection.Seq)((TraversableLike)flatMap(new Serializable() {

            public final scala.collection.Seq apply(Node x$2)
            {
                return x$2.child();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Node)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, NodeSeq$.MODULE$.canBuildFrom())).filter(cond));
    }

    private final NodeSeq filt$1(Function1 cond)
    {
        return (NodeSeq)((TraversableLike)flatMap(new Serializable() {

            public final List apply(Node x$5)
            {
                return x$5.descendant_or_self();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Node)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, NodeSeq$.MODULE$.canBuildFrom())).filter(cond);
    }

    public NodeSeq()
    {
        scala.collection.immutable.Traversable.class.$init$(this);
        scala.collection.immutable.Iterable.class.$init$(this);
        scala.collection.immutable.Seq.class.$init$(this);
        Equality.class.$init$(this);
    }

    // Unreferenced inner class scala/xml/NodeSeq$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends NodeSeq
    {

        public scala.collection.Seq theSeq()
        {
            return s$1;
        }

        private final scala.collection.Seq s$1;

            public 
            {
                this.s$1 = s$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/NodeSeq$$anon$2

/* anonymous class */
    public static class .anon._cls2
        implements CanBuildFrom
    {

        public Builder apply(NodeSeq from)
        {
            return NodeSeq$.MODULE$.newBuilder();
        }

        public Builder apply()
        {
            return NodeSeq$.MODULE$.newBuilder();
        }

        public volatile Builder apply(Object from)
        {
            return apply((NodeSeq)from);
        }

    }


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$newBuilder$1

/* anonymous class */
    public static class .anonfun.newBuilder._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final NodeSeq apply(scala.collection.Seq s)
        {
            return NodeSeq$.MODULE$.fromSeq(s);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((scala.collection.Seq)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
