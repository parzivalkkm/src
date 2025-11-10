// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Xhtml.scala

package scala.xml;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.xml.parsing.XhtmlEntities$;

// Referenced classes of package scala.xml:
//            Utility$, Comment, EntityRef, SpecialNode, 
//            Group, Node, MetaData, NamespaceBinding, 
//            TopScope$, NodeSeq

public final class Xhtml$
{

    public String toXhtml(Node node)
    {
        return Utility$.MODULE$.sbToString(new Serializable(node) {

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
);
    }

    public String toXhtml(NodeSeq nodeSeq)
    {
        return Utility$.MODULE$.sbToString(new Serializable(nodeSeq) {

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
);
    }

    private List minimizableElements()
    {
        return minimizableElements;
    }

    public void toXhtml(Node x, NamespaceBinding pscope, StringBuilder sb, boolean stripComments, boolean decodeEntities, boolean preserveWhitespace, boolean minimizeTags)
    {
label0:
        {
            if(x instanceof Comment)
            {
                Comment comment = (Comment)x;
                if(!stripComments)
                    comment.buildString(sb);
                break label0;
            }
            if(x instanceof EntityRef)
            {
                EntityRef entityref = (EntityRef)x;
                if(decodeEntities)
                {
                    decode$1(entityref, sb);
                    break label0;
                }
            }
            if(x instanceof SpecialNode)
            {
                SpecialNode specialnode = (SpecialNode)x;
                specialnode.buildString(sb);
            } else
            if(x instanceof Group)
            {
                Group group = (Group)x;
                group.nodes().foreach(new Serializable(x, sb, stripComments, decodeEntities, preserveWhitespace, minimizeTags) {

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
);
            } else
            {
                sb.append('<');
                x.nameToString(sb);
                Object _tmp = x.attributes() == null ? BoxedUnit.UNIT : x.attributes().buildString(sb);
                x.scope().buildString(sb, pscope);
                if(shortForm$1(x, minimizeTags))
                {
                    sb.append(" />");
                } else
                {
                    sb.append('>');
                    sequenceToXML(x.child(), x.scope(), sb, stripComments, decodeEntities, preserveWhitespace, minimizeTags);
                    sb.append("</");
                    x.nameToString(sb);
                    sb.append('>');
                }
            }
        }
    }

    public NamespaceBinding toXhtml$default$2()
    {
        return TopScope$.MODULE$;
    }

    public StringBuilder toXhtml$default$3()
    {
        return new StringBuilder();
    }

    public boolean toXhtml$default$4()
    {
        return false;
    }

    public boolean toXhtml$default$5()
    {
        return false;
    }

    public boolean toXhtml$default$6()
    {
        return false;
    }

    public boolean toXhtml$default$7()
    {
        return true;
    }

    public void sequenceToXML(Seq children, NamespaceBinding pscope, StringBuilder sb, boolean stripComments, boolean decodeEntities, boolean preserveWhitespace, boolean minimizeTags)
    {
        if(children.isEmpty())
        {
            return;
        } else
        {
            boolean doSpaces = children.forall(new Serializable() {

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
);
            ((IterableLike)children.take(children.length() - 1)).foreach(new Serializable(pscope, sb, stripComments, decodeEntities, preserveWhitespace, minimizeTags, doSpaces) {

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
);
            toXhtml((Node)children.last(), pscope, sb, stripComments, decodeEntities, preserveWhitespace, minimizeTags);
            return;
        }
    }

    public NamespaceBinding sequenceToXML$default$2()
    {
        return TopScope$.MODULE$;
    }

    public StringBuilder sequenceToXML$default$3()
    {
        return new StringBuilder();
    }

    public boolean sequenceToXML$default$4()
    {
        return false;
    }

    public boolean sequenceToXML$default$5()
    {
        return false;
    }

    public boolean sequenceToXML$default$6()
    {
        return false;
    }

    public boolean sequenceToXML$default$7()
    {
        return true;
    }

    private final StringBuilder decode$1(EntityRef er, StringBuilder sb$1)
    {
        StringBuilder stringbuilder;
label0:
        {
            Option option = XhtmlEntities$.MODULE$.entMap().get(er.entityName());
            if(option instanceof Some)
            {
                Some some = (Some)option;
                if(BoxesRunTime.unboxToChar(some.x()) >= '\200')
                {
                    stringbuilder = sb$1.append(BoxesRunTime.unboxToChar(some.x()));
                    break label0;
                }
            }
            stringbuilder = er.buildString(sb$1);
        }
        return stringbuilder;
    }

    private final boolean shortForm$1(Node x$16, boolean minimizeTags$1)
    {
        return minimizeTags$1 && (x$16.child() == null || x$16.child().length() == 0) && minimizableElements().contains(x$16.label());
    }

    private Xhtml$()
    {
        minimizableElements = List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
            "base", "meta", "link", "hr", "br", "param", "img", "area", "input", "col"
        })));
    }

    public static final Xhtml$ MODULE$ = this;
    private final List minimizableElements;

    static 
    {
        new Xhtml$();
    }
}
