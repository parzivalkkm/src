// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeSeq.scala

package scala.xml;

import scala.Serializable;
import scala.collection.Seq;
import scala.collection.generic.CanBuildFrom;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.Builder;
import scala.collection.mutable.ListBuffer;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.xml:
//            NodeSeq, Node

public final class NodeSeq$
{

    public final NodeSeq Empty()
    {
        return Empty;
    }

    public NodeSeq fromSeq(Seq s)
    {
        return new NodeSeq(s) {

            public Seq theSeq()
            {
                return s$1;
            }

            private final Seq s$1;

            public 
            {
                this.s$1 = s$1;
                super();
            }
        }
;
    }

    public CanBuildFrom canBuildFrom()
    {
        return new CanBuildFrom() {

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
;
    }

    public Builder newBuilder()
    {
        return scala.collection.mutable.Builder.class.mapResult(new ListBuffer(), new Serializable() {

            public final NodeSeq apply(Seq s)
            {
                return NodeSeq$.MODULE$.fromSeq(s);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Seq)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public NodeSeq seqToNodeSeq(Seq s)
    {
        return fromSeq(s);
    }

    private NodeSeq$()
    {
        Empty = fromSeq(Nil$.MODULE$);
    }

    public static final NodeSeq$ MODULE$ = this;
    private final NodeSeq Empty;

    static 
    {
        new NodeSeq$();
    }

    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$text$1

/* anonymous class */
    public class anonfun.text._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$filt$1$1

/* anonymous class */
    public class anonfun.filt._cls1._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$$bslash$1

/* anonymous class */
    public class anonfun..bslash._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$$bslash$2

/* anonymous class */
    public class anonfun..bslash._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$makeSeq$1$1

/* anonymous class */
    public class anonfun.makeSeq._cls1._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Seq apply(Node x$2)
        {
            return x$2.child();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Node)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$$bslash$bslash$1

/* anonymous class */
    public class anonfun..bslash.bslash._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$$bslash$bslash$2

/* anonymous class */
    public class anonfun..bslash.bslash._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$$bslash$bslash$3

/* anonymous class */
    public class anonfun..bslash.bslash._cls3 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/NodeSeq$$anonfun$$bslash$bslash$4

/* anonymous class */
    public class anonfun..bslash.bslash._cls4 extends AbstractFunction1
        implements Serializable
    {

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

}
