// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Utility.scala

package scala.xml;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.Map;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.*;
import scala.math.Ordered;
import scala.runtime.*;
import scala.util.hashing.MurmurHash3$;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml:
//            Node, Text, Elem$, MetaData, 
//            NamespaceBinding, Text$, TextBuffer, Null$, 
//            MinimizeMode$, TopScope$, Comment, SpecialNode, 
//            Group, Elem, NodeBuffer, EntityRef, 
//            Utility, PrefixedAttribute

public final class Utility$
    implements TokenTests
{

    public final boolean isSpace(char ch)
    {
        return scala.xml.parsing.TokenTests.class.isSpace(this, ch);
    }

    public final boolean isSpace(Seq cs)
    {
        return scala.xml.parsing.TokenTests.class.isSpace(this, cs);
    }

    public boolean isAlpha(char c)
    {
        return scala.xml.parsing.TokenTests.class.isAlpha(this, c);
    }

    public boolean isAlphaDigit(char c)
    {
        return scala.xml.parsing.TokenTests.class.isAlphaDigit(this, c);
    }

    public boolean isNameChar(char ch)
    {
        return scala.xml.parsing.TokenTests.class.isNameChar(this, ch);
    }

    public boolean isNameStart(char ch)
    {
        return scala.xml.parsing.TokenTests.class.isNameStart(this, ch);
    }

    public boolean isName(String s)
    {
        return scala.xml.parsing.TokenTests.class.isName(this, s);
    }

    public boolean isPubIDChar(char ch)
    {
        return scala.xml.parsing.TokenTests.class.isPubIDChar(this, ch);
    }

    public boolean isValidIANAEncoding(Seq ianaEncoding)
    {
        return scala.xml.parsing.TokenTests.class.isValidIANAEncoding(this, ianaEncoding);
    }

    public boolean checkSysID(String s)
    {
        return scala.xml.parsing.TokenTests.class.checkSysID(this, s);
    }

    public boolean checkPubID(String s)
    {
        return scala.xml.parsing.TokenTests.class.checkPubID(this, s);
    }

    public final char SU()
    {
        return '\032';
    }

    public String implicitSbToString(StringBuilder sb)
    {
        return sb.toString();
    }

    public String sbToString(Function1 f)
    {
        StringBuilder sb = new StringBuilder();
        f.apply(sb);
        return sb.toString();
    }

    public boolean isAtomAndNotText(Node x)
    {
        return x.isAtom() && !(x instanceof Text);
    }

    public Node trim(Node x)
    {
        Option option = Elem$.MODULE$.unapplySeq(x);
        if(option.isEmpty())
            throw new MatchError(x);
        else
            return Elem$.MODULE$.apply((String)((Tuple5)option.get())._1(), (String)((Tuple5)option.get())._2(), (MetaData)((Tuple5)option.get())._3(), (NamespaceBinding)((Tuple5)option.get())._4(), (Seq)((TraversableLike)((Tuple5)option.get())._5()).flatMap(new Serializable() {

                public final Seq apply(Node x)
                {
                    return Utility$.MODULE$.trimProper(x);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Node)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()));
    }

    public Seq trimProper(Node x)
    {
        Option option1 = Elem$.MODULE$.unapplySeq((Node)x);
        Object obj;
        if(option1.isEmpty())
        {
            Option option = Text$.MODULE$.unapply(x);
            if(option.isEmpty())
                obj = x;
            else
                obj = (new TextBuffer()).append(Predef$.MODULE$.wrapString((String)option.get())).toText();
        } else
        {
            obj = Elem$.MODULE$.apply((String)((Tuple5)option1.get())._1(), (String)((Tuple5)option1.get())._2(), (MetaData)((Tuple5)option1.get())._3(), (NamespaceBinding)((Tuple5)option1.get())._4(), (Seq)((TraversableLike)((Tuple5)option1.get())._5()).flatMap(new Serializable() {

                public final Seq apply(Node x)
                {
                    return Utility$.MODULE$.trimProper(x);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Node)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()));
        }
        return ((Seq) (obj));
    }

    public MetaData sort(MetaData md)
    {
        if(md != Null$.MODULE$ && md.next() != Null$.MODULE$) goto _L2; else goto _L1
_L1:
        md;
          goto _L3
_L2:
        MetaData smaller;
        MetaData greater;
        String key = md.key();
        smaller = sort(md.filter(new Serializable(key) {

            public final boolean apply(MetaData m)
            {
                String s = m.key();
                Predef$ predef$ = Predef$.MODULE$;
                return (new StringOps(s)).$less(key$1);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((MetaData)v1));
            }

            public static final long serialVersionUID = 0L;
            private final String key$1;

            public 
            {
                this.key$1 = key$1;
                super();
            }
        }
));
        greater = sort(md.filter(new Serializable(key) {

            public final boolean apply(MetaData m)
            {
                String s = m.key();
                Predef$ predef$ = Predef$.MODULE$;
                return (new StringOps(s)).$greater(key$1);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((MetaData)v1));
            }

            public static final long serialVersionUID = 0L;
            private final String key$1;

            public 
            {
                this.key$1 = key$1;
                super();
            }
        }
));
        smaller.copy(md.copy(greater));
_L3:
        return;
    }

    public Node sort(Node n)
    {
        Option option = Elem$.MODULE$.unapplySeq(n);
        Object obj;
        if(option.isEmpty())
            obj = n;
        else
            obj = Elem$.MODULE$.apply((String)((Tuple5)option.get())._1(), (String)((Tuple5)option.get())._2(), sort((MetaData)((Tuple5)option.get())._3()), (NamespaceBinding)((Tuple5)option.get())._4(), (Seq)((TraversableLike)((Tuple5)option.get())._5()).map(new Serializable() {

                public final Node apply(Node n)
                {
                    return Utility$.MODULE$.sort(n);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Node)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()));
        return ((Node) (obj));
    }

    public final String escape(String text)
    {
        return sbToString(new Serializable(text) {

            public final void apply(StringBuilder x$1)
            {
                Utility$.MODULE$.escape(text$1, x$1);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final String text$1;

            public 
            {
                this.text$1 = text$1;
                super();
            }
        }
);
    }

    public final StringBuilder escape(String text, StringBuilder s)
    {
        int len = text.length();
        int pos = 0;
        Object obj;
        do
        {
            if(pos >= len)
                break;
            char c = text.charAt(pos);
            switch(c)
            {
            default:
                obj = c < ' ' ? ((Object) (BoxedUnit.UNIT)) : ((Object) (s.append(c)));
                break;

            case 9: // '\t'
                obj = s.append('\t');
                break;

            case 13: // '\r'
                obj = s.append('\r');
                break;

            case 10: // '\n'
                obj = s.append('\n');
                break;

            case 34: // '"'
                obj = s.append("&quot;");
                break;

            case 38: // '&'
                obj = s.append("&amp;");
                break;

            case 62: // '>'
                obj = s.append("&gt;");
                break;

            case 60: // '<'
                obj = s.append("&lt;");
                break;
            }
            Object _tmp = obj;
            pos++;
        } while(true);
        return s;
    }

    public final StringBuilder unescape(String ref, StringBuilder s)
    {
        Option option;
        char c;
        scala.Predef..less.colon.less less1;
        Object obj;
        Object obj1 = (option = Utility.Escapes..MODULE$.unescMap().get(ref)).isEmpty() ? ((Object) (None$.MODULE$)) : ((Object) (new Some(s.append(c = BoxesRunTime.unboxToChar(option.get())))));
        less1 = Predef$.MODULE$.conforms();
        obj = obj1;
        return (StringBuilder)(((Option) (obj1)).isEmpty() ? less1.apply(null) : ((Option) (obj)).get());
    }

    public Set collectNamespaces(Seq nodes)
    {
        return (Set)nodes.foldLeft(new HashSet(), new Serializable() {

            public final HashSet apply(HashSet set, Node x)
            {
                Utility$.MODULE$.collectNamespaces(x, set);
                return set;
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((HashSet)v1, (Node)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public void collectNamespaces(Node n, Set set)
    {
        if(n.doCollectNamespaces())
        {
            set.$plus$eq(n.namespace());
            n.attributes().foreach(new Serializable(n, set) {

                public final Object apply(MetaData a)
                {
                    Object obj;
                    if(a instanceof PrefixedAttribute)
                        obj = set$1.$plus$eq(a.getNamespace(n$1));
                    else
                        obj = BoxedUnit.UNIT;
                    return obj;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((MetaData)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Node n$1;
                private final Set set$1;

            public 
            {
                this.n$1 = n$1;
                this.set$1 = set$1;
                super();
            }
            }
);
            n.child().foreach(new Serializable(set) {

                public final void apply(Node i)
                {
                    Utility$.MODULE$.collectNamespaces(i, set$1);
                }

                public final volatile Object apply(Object v1)
                {
                    apply((Node)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final Set set$1;

            public 
            {
                this.set$1 = set$1;
                super();
            }
            }
);
        }
    }

    /**
     * @deprecated Method toXML is deprecated
     */

    public StringBuilder toXML(Node x, NamespaceBinding pscope, StringBuilder sb, boolean stripComments, boolean decodeEntities, boolean preserveWhitespace, boolean minimizeTags)
    {
        return serialize(x, pscope, sb, stripComments, decodeEntities, preserveWhitespace, minimizeTags ? MinimizeMode$.MODULE$.Always() : MinimizeMode$.MODULE$.Never());
    }

    public NamespaceBinding toXML$default$2()
    {
        return TopScope$.MODULE$;
    }

    public StringBuilder toXML$default$3()
    {
        return new StringBuilder();
    }

    public boolean toXML$default$4()
    {
        return false;
    }

    public boolean toXML$default$5()
    {
        return true;
    }

    public boolean toXML$default$6()
    {
        return false;
    }

    public boolean toXML$default$7()
    {
        return false;
    }

    public StringBuilder serialize(Node x, NamespaceBinding pscope, StringBuilder sb, boolean stripComments, boolean decodeEntities, boolean preserveWhitespace, scala.Enumeration.Value minimizeTags)
    {
        Elem elem;
        StringBuilder stringbuilder;
        if(x instanceof Comment)
        {
            Comment comment = (Comment)x;
            if(!stripComments)
            {
                stringbuilder = comment.buildString(sb);
                break MISSING_BLOCK_LABEL_307;
            }
        }
        if(x instanceof SpecialNode)
        {
            SpecialNode specialnode = (SpecialNode)x;
            stringbuilder = specialnode.buildString(sb);
            break MISSING_BLOCK_LABEL_307;
        }
        if(x instanceof Group)
        {
            Group group = (Group)x;
            group.nodes().foreach(new Serializable(sb, minimizeTags, group) {

                public final StringBuilder apply(Node c)
                {
                    NamespaceBinding x$9 = x4$1.scope();
                    StringBuilder x$10 = sb$2;
                    scala.Enumeration.Value x$11 = minimizeTags$2;
                    boolean x$12 = Utility$.MODULE$.serialize$default$4();
                    boolean x$13 = Utility$.MODULE$.serialize$default$5();
                    boolean x$14 = Utility$.MODULE$.serialize$default$6();
                    return Utility$.MODULE$.serialize(c, x$9, x$10, x$12, x$13, x$14, x$11);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Node)v1);
                }

                public static final long serialVersionUID = 0L;
                private final StringBuilder sb$2;
                private final scala.Enumeration.Value minimizeTags$2;
                private final Group x4$1;

            public 
            {
                this.sb$2 = sb$2;
                this.minimizeTags$2 = minimizeTags$2;
                this.x4$1 = x4$1;
                super();
            }
            }
);
            stringbuilder = sb;
            break MISSING_BLOCK_LABEL_307;
        }
        if(!(x instanceof Elem))
            break MISSING_BLOCK_LABEL_310;
        elem = (Elem)x;
        sb.append('<');
        elem.nameToString(sb);
        elem.attributes() == null ? BoxedUnit.UNIT : elem.attributes().buildString(sb);
        elem.scope().buildString(sb, pscope);
        if(!elem.child().isEmpty())
            break MISSING_BLOCK_LABEL_248;
        minimizeTags;
        scala.Enumeration.Value value;
        value = MinimizeMode$.MODULE$.Always();
        if(minimizeTags != null)
            break MISSING_BLOCK_LABEL_191;
        JVM INSTR pop ;
        if(value == null)
            break MISSING_BLOCK_LABEL_238;
        break MISSING_BLOCK_LABEL_199;
        value;
        equals();
        JVM INSTR ifne 238;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_199;
_L2:
        break MISSING_BLOCK_LABEL_238;
        minimizeTags;
        scala.Enumeration.Value value1;
        value1 = MinimizeMode$.MODULE$.Default();
        if(minimizeTags != null)
            break MISSING_BLOCK_LABEL_222;
        JVM INSTR pop ;
        if(value1 != null)
            break MISSING_BLOCK_LABEL_248;
        break MISSING_BLOCK_LABEL_230;
        value1;
        equals();
        JVM INSTR ifeq 248;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_230;
_L4:
        break MISSING_BLOCK_LABEL_248;
        if(!elem.minimizeEmpty())
            break MISSING_BLOCK_LABEL_248;
        stringbuilder = sb.append("/>");
        break MISSING_BLOCK_LABEL_307;
        sb.append('>');
        sequenceToXML(elem.child(), elem.scope(), sb, stripComments, sequenceToXML$default$5(), sequenceToXML$default$6(), sequenceToXML$default$7());
        sb.append("</");
        elem.nameToString(sb);
        stringbuilder = sb.append('>');
        return stringbuilder;
        throw new IllegalArgumentException((new StringBuilder()).append("Don't know how to serialize a ").append(x.getClass().getName()).toString());
    }

    public NamespaceBinding serialize$default$2()
    {
        return TopScope$.MODULE$;
    }

    public StringBuilder serialize$default$3()
    {
        return new StringBuilder();
    }

    public boolean serialize$default$4()
    {
        return false;
    }

    public boolean serialize$default$5()
    {
        return true;
    }

    public boolean serialize$default$6()
    {
        return false;
    }

    public scala.Enumeration.Value serialize$default$7()
    {
        return MinimizeMode$.MODULE$.Default();
    }

    public void sequenceToXML(Seq children, NamespaceBinding pscope, StringBuilder sb, boolean stripComments, boolean decodeEntities, boolean preserveWhitespace, scala.Enumeration.Value minimizeTags)
    {
        if(children.isEmpty())
            return;
        if(children.forall(new Serializable() {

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
))
        {
            Iterator it = children.iterator();
            Node f = (Node)it.next();
            serialize(f, pscope, sb, stripComments, decodeEntities, preserveWhitespace, minimizeTags);
            Node x;
            for(; it.hasNext(); serialize(x, pscope, sb, stripComments, decodeEntities, preserveWhitespace, minimizeTags))
            {
                x = (Node)it.next();
                sb.append(' ');
            }

        } else
        {
            children.foreach(new Serializable(pscope, sb, stripComments, decodeEntities, preserveWhitespace, minimizeTags) {

                public final StringBuilder apply(Node x$3)
                {
                    return Utility$.MODULE$.serialize(x$3, pscope$1, sb$1, stripComments$1, decodeEntities$1, preserveWhitespace$1, minimizeTags$1);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Node)v1);
                }

                public static final long serialVersionUID = 0L;
                private final NamespaceBinding pscope$1;
                private final StringBuilder sb$1;
                private final boolean stripComments$1;
                private final boolean decodeEntities$1;
                private final boolean preserveWhitespace$1;
                private final scala.Enumeration.Value minimizeTags$1;

            public 
            {
                this.pscope$1 = pscope$1;
                this.sb$1 = sb$1;
                this.stripComments$1 = stripComments$1;
                this.decodeEntities$1 = decodeEntities$1;
                this.preserveWhitespace$1 = preserveWhitespace$1;
                this.minimizeTags$1 = minimizeTags$1;
                super();
            }
            }
);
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
        return true;
    }

    public boolean sequenceToXML$default$6()
    {
        return false;
    }

    public scala.Enumeration.Value sequenceToXML$default$7()
    {
        return MinimizeMode$.MODULE$.Default();
    }

    public final Option prefix(String name)
    {
        int i = name.indexOf(':');
        Some some;
        switch(i)
        {
        default:
            some = new Some(name.substring(0, i));
            break;

        case -1: 
            some = None$.MODULE$;
            break;
        }
        return some;
    }

    public int hashCode(String pre, String label, int attribHashCode, int scpeHash, Seq children)
    {
        return MurmurHash3$.MODULE$.orderedHash((TraversableOnce)((SeqLike)((SeqLike)children.$plus$colon(BoxesRunTime.boxToInteger(scpeHash), Seq$.MODULE$.canBuildFrom())).$plus$colon(BoxesRunTime.boxToInteger(attribHashCode), Seq$.MODULE$.canBuildFrom())).$plus$colon(label, Seq$.MODULE$.canBuildFrom()), ScalaRunTime$.MODULE$.hash(pre));
    }

    public String appendQuoted(String s)
    {
        return sbToString(new Serializable(s) {

            public final void apply(StringBuilder x$7)
            {
                Utility$.MODULE$.appendQuoted(s$1, x$7);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final String s$1;

            public 
            {
                this.s$1 = s$1;
                super();
            }
        }
);
    }

    public StringBuilder appendQuoted(String s, StringBuilder sb)
    {
        Predef$ predef$ = Predef$.MODULE$;
        char ch = (new StringOps(s)).contains(BoxesRunTime.boxToCharacter('"')) ? '\'' : '"';
        return sb.append(ch).append(s).append(ch);
    }

    public StringBuilder appendEscapedQuoted(String s, StringBuilder sb)
    {
        sb.append('"');
        Predef$ predef$ = Predef$.MODULE$;
        scala.collection.IndexedSeqOptimized.class.foreach(new StringOps(s), new Serializable(sb) {

            public final StringBuilder apply(char c)
            {
                c;
                JVM INSTR tableswitch 34 34: default 20
            //                           34 31;
                   goto _L1 _L2
_L1:
                sb$3.append(c);
                  goto _L3
_L2:
                sb$3.append('\\');
                sb$3.append('"');
_L3:
                return;
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToChar(v1));
            }

            public static final long serialVersionUID = 0L;
            private final StringBuilder sb$3;

            public 
            {
                this.sb$3 = sb$3;
                super();
            }
        }
);
        return sb.append('"');
    }

    public String getName(String s, int index)
    {
        if(index < s.length()) goto _L2; else goto _L1
_L1:
        null;
          goto _L3
_L2:
        String xs;
        Predef$ predef$ = Predef$.MODULE$;
        xs = (String)scala.collection.IndexedSeqOptimized.class.drop(new StringOps(s), index);
        Predef$ predef$1 = Predef$.MODULE$;
        if(!scala.collection.TraversableOnce.class.nonEmpty(new StringOps(xs))) goto _L5; else goto _L4
_L4:
        char c;
        Predef$ predef$2 = Predef$.MODULE$;
        c = BoxesRunTime.unboxToChar(scala.collection.IndexedSeqOptimized.class.head(new StringOps(xs)));
        if(!scala.xml.parsing.TokenTests.class.isNameStart(this, c)) goto _L5; else goto _L6
_L6:
        Predef$ predef$3 = Predef$.MODULE$;
        (String)scala.collection.IndexedSeqOptimized.class.takeWhile(new StringOps(xs), new Serializable() {

            public final boolean apply(char ch)
            {
                return Utility$.MODULE$.isNameChar(ch);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
            }

            public static final long serialVersionUID = 0L;

        }
);
          goto _L3
_L5:
        "";
_L3:
        return;
    }

    public String checkAttributeValue(String value)
    {
        int i = 0;
        do
        {
            if(i >= value.length())
                break;
            char c = value.charAt(i);
            switch(c)
            {
            case 38: // '&'
                String n = getName(value, i + 1);
                if(n == null)
                    return (new StringBuilder()).append("malformed entity reference in attribute value [").append(value).append("]").toString();
                if((i = i + n.length() + 1) >= value.length() || value.charAt(i) != ';')
                    return (new StringBuilder()).append("malformed entity reference in attribute value [").append(value).append("]").toString();
                // fall through

            default:
                i++;
                break;

            case 60: // '<'
                return "< not allowed in attribute value";
            }
        } while(true);
        return null;
    }

    public Seq parseAttributeValue(String value)
    {
        Iterator it;
        StringBuilder rfb;
        StringBuilder sb;
        NodeBuffer nb;
        sb = new StringBuilder();
        rfb = null;
        nb = new NodeBuffer();
        Predef$ predef$ = Predef$.MODULE$;
        it = (new StringOps(value)).iterator();
_L6:
        CharRef c;
        if(!it.hasNext())
            break MISSING_BLOCK_LABEL_347;
        c = new CharRef(BoxesRunTime.unboxToChar(it.next()));
        if(c.elem != '&') goto _L2; else goto _L1
_L1:
        c.elem = BoxesRunTime.unboxToChar(it.next());
        if(c.elem != '#') goto _L4; else goto _L3
_L3:
        String theChar;
        c.elem = BoxesRunTime.unboxToChar(it.next());
        theChar = parseCharRef(new Serializable(c) {

            public final char apply()
            {
                return c$1.elem;
            }

            public char apply$mcC$sp()
            {
                return c$1.elem;
            }

            public final volatile Object apply()
            {
                return BoxesRunTime.boxToCharacter(apply());
            }

            public static final long serialVersionUID = 0L;
            public final CharRef c$1;

            public 
            {
                this.c$1 = c$1;
                super();
            }
        }
, new Serializable(it, c) {

            public final void apply()
            {
                c$1.elem = BoxesRunTime.unboxToChar(it$1.next());
            }

            public void apply$mcV$sp()
            {
                c$1.elem = BoxesRunTime.unboxToChar(it$1.next());
            }

            public final volatile Object apply()
            {
                apply();
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final Iterator it$1;
            public final CharRef c$1;

            public 
            {
                this.it$1 = it$1;
                this.c$1 = c$1;
                super();
            }
        }
, new Serializable() {

            public final Nothing$ apply(String s)
            {
                throw new RuntimeException(s);
            }

            public final volatile Object apply(Object v1)
            {
                throw apply((String)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, new Serializable() {

            public final Nothing$ apply(String s)
            {
                throw new RuntimeException(s);
            }

            public final volatile Object apply(Object v1)
            {
                throw apply((String)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
        sb.append(theChar);
          goto _L5
_L4:
        Object obj;
        if(rfb == null)
            rfb = new StringBuilder();
        rfb.append(c.elem);
        for(c.elem = BoxesRunTime.unboxToChar(it.next()); c.elem != ';'; c.elem = BoxesRunTime.unboxToChar(it.next()))
            rfb.append(c.elem);

        String ref = rfb.toString();
        rfb.clear();
        StringBuilder stringbuilder = unescape(ref, sb);
        if(stringbuilder == null)
        {
            if(sb.length() > 0)
            {
                nb.$plus$eq(Text$.MODULE$.apply(sb.toString()));
                sb.clear();
            }
            obj = nb.$plus$eq(new EntityRef(ref));
        } else
        {
            obj = BoxedUnit.UNIT;
        }
        obj;
          goto _L5
_L2:
        sb.append(c.elem);
_L5:
        JVM INSTR pop ;
          goto _L6
        if(sb.length() <= 0) goto _L8; else goto _L7
_L7:
        Text x;
        x = Text$.MODULE$.apply(sb.toString());
        if(nb.length() == 0)
            return x;
        nb.$plus$eq(x);
          goto _L9
_L8:
        BoxedUnit.UNIT;
_L9:
        JVM INSTR pop ;
        return nb;
    }

    public String parseCharRef(Function0 ch, Function0 nextch, Function1 reportSyntaxError, Function1 reportTruncatedError)
    {
        boolean hex;
        int base;
        int i;
label0:
        {
            if(ch.apply$mcC$sp() == 'x')
            {
                nextch.apply$mcV$sp();
                if(true)
                {
                    hex = true;
                    break label0;
                }
            }
            hex = false;
        }
        base = hex ? 16 : 10;
        i = 0;
_L9:
        char c;
        if(ch.apply$mcC$sp() == ';')
            break; /* Loop/switch isn't completed */
        c = ch.apply$mcC$sp();
        c;
        JVM INSTR lookupswitch 23: default 260
    //                   26: 303
    //                   48: 368
    //                   49: 368
    //                   50: 368
    //                   51: 368
    //                   52: 368
    //                   53: 368
    //                   54: 368
    //                   55: 368
    //                   56: 368
    //                   57: 368
    //                   65: 316
    //                   66: 316
    //                   67: 316
    //                   68: 316
    //                   69: 316
    //                   70: 316
    //                   97: 316
    //                   98: 316
    //                   99: 316
    //                   100: 316
    //                   101: 316
    //                   102: 316;
           goto _L1 _L2 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L4 _L4 _L4 _L4 _L4 _L4 _L4 _L4 _L4 _L4 _L4 _L4
_L1:
        reportSyntaxError.apply((new StringBuilder()).append("character '").append(BoxesRunTime.boxToCharacter(ch.apply$mcC$sp())).append("' not allowed in char ref\n").toString());
          goto _L5
_L2:
        reportTruncatedError.apply("");
          goto _L5
_L4:
        if(!hex) goto _L7; else goto _L6
_L6:
        char c1 = ch.apply$mcC$sp();
        Predef$ predef$ = Predef$.MODULE$;
        i = i * base + RichChar$.MODULE$.asDigit$extension(c1);
        BoxedUnit.UNIT;
          goto _L5
_L7:
        reportSyntaxError.apply("hex char not allowed in decimal char ref\nDid you mean to write &#x ?");
          goto _L5
_L3:
        char c2 = ch.apply$mcC$sp();
        Predef$ predef$1 = Predef$.MODULE$;
        i = i * base + RichChar$.MODULE$.asDigit$extension(c2);
        BoxedUnit.UNIT;
_L5:
        JVM INSTR pop ;
        nextch.apply$mcV$sp();
        if(true) goto _L9; else goto _L8
_L8:
        return new String(new int[] {
            i
        }, 0, 1);
    }

    private Utility$()
    {
        scala.xml.parsing.TokenTests.class.$init$(this);
    }

    public static final Utility$ MODULE$ = this;
    private final char SU;

    static 
    {
        new Utility$();
    }
}
