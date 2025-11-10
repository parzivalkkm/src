// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Xhtml.scala

package scala.xml;

import scala.Serializable;
import scala.collection.Seq;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            Xhtml$, NamespaceBinding, Node, NodeSeq, 
//            Utility$

public final class Xhtml
{

    public static boolean sequenceToXML$default$7()
    {
        return Xhtml$.MODULE$.sequenceToXML$default$7();
    }

    public static boolean sequenceToXML$default$6()
    {
        return Xhtml$.MODULE$.sequenceToXML$default$6();
    }

    public static boolean sequenceToXML$default$5()
    {
        return Xhtml$.MODULE$.sequenceToXML$default$5();
    }

    public static boolean sequenceToXML$default$4()
    {
        return Xhtml$.MODULE$.sequenceToXML$default$4();
    }

    public static StringBuilder sequenceToXML$default$3()
    {
        return Xhtml$.MODULE$.sequenceToXML$default$3();
    }

    public static NamespaceBinding sequenceToXML$default$2()
    {
        return Xhtml$.MODULE$.sequenceToXML$default$2();
    }

    public static boolean toXhtml$default$7()
    {
        return Xhtml$.MODULE$.toXhtml$default$7();
    }

    public static boolean toXhtml$default$6()
    {
        return Xhtml$.MODULE$.toXhtml$default$6();
    }

    public static boolean toXhtml$default$5()
    {
        return Xhtml$.MODULE$.toXhtml$default$5();
    }

    public static boolean toXhtml$default$4()
    {
        return Xhtml$.MODULE$.toXhtml$default$4();
    }

    public static StringBuilder toXhtml$default$3()
    {
        return Xhtml$.MODULE$.toXhtml$default$3();
    }

    public static NamespaceBinding toXhtml$default$2()
    {
        return Xhtml$.MODULE$.toXhtml$default$2();
    }

    public static void sequenceToXML(Seq seq, NamespaceBinding namespacebinding, StringBuilder stringbuilder, boolean flag, boolean flag1, boolean flag2, boolean flag3)
    {
        Xhtml$.MODULE$.sequenceToXML(seq, namespacebinding, stringbuilder, flag, flag1, flag2, flag3);
    }

    public static void toXhtml(Node node, NamespaceBinding namespacebinding, StringBuilder stringbuilder, boolean flag, boolean flag1, boolean flag2, boolean flag3)
    {
        Xhtml$.MODULE$.toXhtml(node, namespacebinding, stringbuilder, flag, flag1, flag2, flag3);
    }

    public static String toXhtml(NodeSeq nodeseq)
    {
        return Xhtml$.MODULE$.toXhtml(nodeseq);
    }

    public static String toXhtml(Node node)
    {
        return Xhtml$.MODULE$.toXhtml(node);
    }

    // Unreferenced inner class scala/xml/Xhtml$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Node x)
        {
            return Utility$.MODULE$.isAtomAndNotText(x);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Node)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/xml/Xhtml$$anonfun$toXhtml$1

/* anonymous class */
    public static class .anonfun.toXhtml._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder sb)
        {
            Node x$2 = node$1;
            NamespaceBinding x$4 = Xhtml$.MODULE$.toXhtml$default$2();
            boolean x$5 = Xhtml$.MODULE$.toXhtml$default$4();
            boolean x$6 = Xhtml$.MODULE$.toXhtml$default$5();
            boolean x$7 = Xhtml$.MODULE$.toXhtml$default$6();
            boolean x$8 = Xhtml$.MODULE$.toXhtml$default$7();
            Xhtml$.MODULE$.toXhtml(x$2, x$4, sb, x$5, x$6, x$7, x$8);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Node node$1;

            public 
            {
                this.node$1 = node$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/Xhtml$$anonfun$toXhtml$2

/* anonymous class */
    public static class .anonfun.toXhtml._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder sb)
        {
            Seq x$9 = nodeSeq$1;
            NamespaceBinding x$11 = Xhtml$.MODULE$.sequenceToXML$default$2();
            boolean x$12 = Xhtml$.MODULE$.sequenceToXML$default$4();
            boolean x$13 = Xhtml$.MODULE$.sequenceToXML$default$5();
            boolean x$14 = Xhtml$.MODULE$.sequenceToXML$default$6();
            boolean x$15 = Xhtml$.MODULE$.sequenceToXML$default$7();
            Xhtml$.MODULE$.sequenceToXML(x$9, x$11, sb, x$12, x$13, x$14, x$15);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final NodeSeq nodeSeq$1;

            public 
            {
                this.nodeSeq$1 = nodeSeq$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/Xhtml$$anonfun$toXhtml$3

/* anonymous class */
    public static class .anonfun.toXhtml._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Node x$1)
        {
            Xhtml$.MODULE$.toXhtml(x$1, x$16.scope(), sb$1, stripComments$1, decodeEntities$1, preserveWhitespace$1, minimizeTags$1);
        }

        public final volatile Object apply(Object v1)
        {
            apply((Node)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Node x$16;
        private final StringBuilder sb$1;
        private final boolean stripComments$1;
        private final boolean decodeEntities$1;
        private final boolean preserveWhitespace$1;
        private final boolean minimizeTags$1;

            public 
            {
                this.x$16 = x$16;
                this.sb$1 = sb$1;
                this.stripComments$1 = stripComments$1;
                this.decodeEntities$1 = decodeEntities$1;
                this.preserveWhitespace$1 = preserveWhitespace$1;
                this.minimizeTags$1 = minimizeTags$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/Xhtml$$anonfun$sequenceToXML$1

/* anonymous class */
    public static class .anonfun.sequenceToXML._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Node c)
        {
            Xhtml$.MODULE$.toXhtml(c, pscope$1, sb$2, stripComments$2, decodeEntities$2, preserveWhitespace$2, minimizeTags$2);
            return doSpaces$1 ? sb$2.append(' ') : BoxedUnit.UNIT;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Node)v1);
        }

        public static final long serialVersionUID = 0L;
        private final NamespaceBinding pscope$1;
        private final StringBuilder sb$2;
        private final boolean stripComments$2;
        private final boolean decodeEntities$2;
        private final boolean preserveWhitespace$2;
        private final boolean minimizeTags$2;
        private final boolean doSpaces$1;

            public 
            {
                this.pscope$1 = pscope$1;
                this.sb$2 = sb$2;
                this.stripComments$2 = stripComments$2;
                this.decodeEntities$2 = decodeEntities$2;
                this.preserveWhitespace$2 = preserveWhitespace$2;
                this.minimizeTags$2 = minimizeTags$2;
                this.doSpaces$1 = doSpaces$1;
                super();
            }
    }

}
