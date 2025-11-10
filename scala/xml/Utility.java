// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Utility.scala

package scala.xml;

import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.math.Ordered;
import scala.runtime.*;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml:
//            Utility$, NamespaceBinding, Node, MetaData, 
//            Group, PrefixedAttribute

public final class Utility
{
    public static class Escapes.
    {

        public Map pairs()
        {
            return pairs;
        }

        public Map escMap()
        {
            return escMap;
        }

        public Map unescMap()
        {
            return unescMap;
        }

        public static final Escapes. MODULE$;
        private final Map pairs;
        private final Map escMap;
        private final Map unescMap;

        static 
        {
            new Escapes.();
        }

        public Escapes.()
        {
            MODULE$ = this;
            this;
            Predef$.MODULE$.Map();
            Predef$.MODULE$;
            Tuple2 atuple2[] = new Tuple2[4];
            atuple2;
            Predef$ predef$ = Predef$.MODULE$;
            Character character = BoxesRunTime.boxToCharacter('<');
            scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
            atuple2[0] = new Tuple2("lt", character);
            atuple2;
_L3:
            1;
            if(false) goto _L2; else goto _L1
_L1:
            break MISSING_BLOCK_LABEL_68;
_L2:
            Character character1;
            Predef$ predef$1 = Predef$.MODULE$;
            character1 = BoxesRunTime.boxToCharacter('>');
            scala.Predef.ArrowAssoc. 2 = scala.Predef.ArrowAssoc..MODULE$;
              goto _L3
            new Tuple2("gt", character1);
            JVM INSTR aastore ;
            JVM INSTR dup ;
            break MISSING_BLOCK_LABEL_82;
_L4:
            2;
            break MISSING_BLOCK_LABEL_99;
            Character character2;
            Predef$ predef$2 = Predef$.MODULE$;
            character2 = BoxesRunTime.boxToCharacter('&');
            scala.Predef.ArrowAssoc. 3 = scala.Predef.ArrowAssoc..MODULE$;
              goto _L4
            new Tuple2("amp", character2);
            JVM INSTR aastore ;
            JVM INSTR dup ;
            break MISSING_BLOCK_LABEL_113;
_L5:
            3;
            break MISSING_BLOCK_LABEL_130;
            Character character3;
            Predef$ predef$3 = Predef$.MODULE$;
            character3 = BoxesRunTime.boxToCharacter('"');
            scala.Predef.ArrowAssoc. 4 = scala.Predef.ArrowAssoc..MODULE$;
              goto _L5
            new Tuple2("quot", character3);
            JVM INSTR aastore ;
            (Object[]);
            wrapRefArray();
            apply();
            (Map);
            pairs;
            escMap = (Map)pairs().map(new Serializable() {

                public final Tuple2 apply(Tuple2 x0$1)
                {
                    if(x0$1 != null)
                    {
                        Character character5 = BoxesRunTime.boxToCharacter(x0$1._2$mcC$sp());
                        Predef$ predef$5 = Predef$.MODULE$;
                        Predef$ predef$6 = Predef$.MODULE$;
                        String s = (new StringOps("&%s;")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                            x0$1._1()
                        }))));
                        scala.Predef.ArrowAssoc. 6 = scala.Predef.ArrowAssoc..MODULE$;
                        return new Tuple2(character5, s);
                    } else
                    {
                        throw new MatchError(x0$1);
                    }
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, Map$.MODULE$.canBuildFrom());
            Tuple2 atuple2_1[] = new Tuple2[1];
            Predef$ predef$4 = Predef$.MODULE$;
            Character character4 = BoxesRunTime.boxToCharacter('\'');
            scala.Predef.ArrowAssoc. 5 = scala.Predef.ArrowAssoc..MODULE$;
            atuple2_1[0] = new Tuple2("apos", character4);
            unescMap = pairs().$plus$plus(Predef$.MODULE$.Map().apply(Predef$.MODULE$.wrapRefArray((Object[])atuple2_1)));
            return;
        }
    }


    public static boolean checkPubID(String s)
    {
        return Utility$.MODULE$.checkPubID(s);
    }

    public static boolean checkSysID(String s)
    {
        return Utility$.MODULE$.checkSysID(s);
    }

    public static boolean isValidIANAEncoding(Seq seq)
    {
        return Utility$.MODULE$.isValidIANAEncoding(seq);
    }

    public static boolean isPubIDChar(char c)
    {
        return Utility$.MODULE$.isPubIDChar(c);
    }

    public static boolean isName(String s)
    {
        return Utility$.MODULE$.isName(s);
    }

    public static boolean isNameStart(char c)
    {
        return Utility$.MODULE$.isNameStart(c);
    }

    public static boolean isNameChar(char c)
    {
        return Utility$.MODULE$.isNameChar(c);
    }

    public static boolean isAlphaDigit(char c)
    {
        return Utility$.MODULE$.isAlphaDigit(c);
    }

    public static boolean isAlpha(char c)
    {
        return Utility$.MODULE$.isAlpha(c);
    }

    public static boolean isSpace(Seq seq)
    {
        return Utility$.MODULE$.isSpace(seq);
    }

    public static boolean isSpace(char c)
    {
        return Utility$.MODULE$.isSpace(c);
    }

    public static boolean toXML$default$7()
    {
        return Utility$.MODULE$.toXML$default$7();
    }

    public static boolean toXML$default$6()
    {
        return Utility$.MODULE$.toXML$default$6();
    }

    public static boolean toXML$default$5()
    {
        return Utility$.MODULE$.toXML$default$5();
    }

    public static boolean toXML$default$4()
    {
        return Utility$.MODULE$.toXML$default$4();
    }

    public static StringBuilder toXML$default$3()
    {
        return Utility$.MODULE$.toXML$default$3();
    }

    public static NamespaceBinding toXML$default$2()
    {
        return Utility$.MODULE$.toXML$default$2();
    }

    public static scala.Enumeration.Value serialize$default$7()
    {
        return Utility$.MODULE$.serialize$default$7();
    }

    public static boolean serialize$default$6()
    {
        return Utility$.MODULE$.serialize$default$6();
    }

    public static boolean serialize$default$5()
    {
        return Utility$.MODULE$.serialize$default$5();
    }

    public static boolean serialize$default$4()
    {
        return Utility$.MODULE$.serialize$default$4();
    }

    public static StringBuilder serialize$default$3()
    {
        return Utility$.MODULE$.serialize$default$3();
    }

    public static NamespaceBinding serialize$default$2()
    {
        return Utility$.MODULE$.serialize$default$2();
    }

    public static scala.Enumeration.Value sequenceToXML$default$7()
    {
        return Utility$.MODULE$.sequenceToXML$default$7();
    }

    public static boolean sequenceToXML$default$6()
    {
        return Utility$.MODULE$.sequenceToXML$default$6();
    }

    public static boolean sequenceToXML$default$5()
    {
        return Utility$.MODULE$.sequenceToXML$default$5();
    }

    public static boolean sequenceToXML$default$4()
    {
        return Utility$.MODULE$.sequenceToXML$default$4();
    }

    public static StringBuilder sequenceToXML$default$3()
    {
        return Utility$.MODULE$.sequenceToXML$default$3();
    }

    public static NamespaceBinding sequenceToXML$default$2()
    {
        return Utility$.MODULE$.sequenceToXML$default$2();
    }

    public static String parseCharRef(Function0 function0, Function0 function0_1, Function1 function1, Function1 function1_1)
    {
        return Utility$.MODULE$.parseCharRef(function0, function0_1, function1, function1_1);
    }

    public static Seq parseAttributeValue(String s)
    {
        return Utility$.MODULE$.parseAttributeValue(s);
    }

    public static String checkAttributeValue(String s)
    {
        return Utility$.MODULE$.checkAttributeValue(s);
    }

    public static String getName(String s, int i)
    {
        return Utility$.MODULE$.getName(s, i);
    }

    public static StringBuilder appendEscapedQuoted(String s, StringBuilder stringbuilder)
    {
        return Utility$.MODULE$.appendEscapedQuoted(s, stringbuilder);
    }

    public static StringBuilder appendQuoted(String s, StringBuilder stringbuilder)
    {
        return Utility$.MODULE$.appendQuoted(s, stringbuilder);
    }

    public static String appendQuoted(String s)
    {
        return Utility$.MODULE$.appendQuoted(s);
    }

    public static int hashCode(String s, String s1, int i, int j, Seq seq)
    {
        return Utility$.MODULE$.hashCode(s, s1, i, j, seq);
    }

    public static Option prefix(String s)
    {
        return Utility$.MODULE$.prefix(s);
    }

    public static void sequenceToXML(Seq seq, NamespaceBinding namespacebinding, StringBuilder stringbuilder, boolean flag, boolean flag1, boolean flag2, scala.Enumeration.Value value)
    {
        Utility$.MODULE$.sequenceToXML(seq, namespacebinding, stringbuilder, flag, flag1, flag2, value);
    }

    public static StringBuilder serialize(Node node, NamespaceBinding namespacebinding, StringBuilder stringbuilder, boolean flag, boolean flag1, boolean flag2, scala.Enumeration.Value value)
    {
        return Utility$.MODULE$.serialize(node, namespacebinding, stringbuilder, flag, flag1, flag2, value);
    }

    public static StringBuilder toXML(Node node, NamespaceBinding namespacebinding, StringBuilder stringbuilder, boolean flag, boolean flag1, boolean flag2, boolean flag3)
    {
        return Utility$.MODULE$.toXML(node, namespacebinding, stringbuilder, flag, flag1, flag2, flag3);
    }

    public static void collectNamespaces(Node node, Set set)
    {
        Utility$.MODULE$.collectNamespaces(node, set);
    }

    public static Set collectNamespaces(Seq seq)
    {
        return Utility$.MODULE$.collectNamespaces(seq);
    }

    public static StringBuilder unescape(String s, StringBuilder stringbuilder)
    {
        return Utility$.MODULE$.unescape(s, stringbuilder);
    }

    public static StringBuilder escape(String s, StringBuilder stringbuilder)
    {
        return Utility$.MODULE$.escape(s, stringbuilder);
    }

    public static String escape(String s)
    {
        return Utility$.MODULE$.escape(s);
    }

    public static Node sort(Node node)
    {
        return Utility$.MODULE$.sort(node);
    }

    public static MetaData sort(MetaData metadata)
    {
        return Utility$.MODULE$.sort(metadata);
    }

    public static Seq trimProper(Node node)
    {
        return Utility$.MODULE$.trimProper(node);
    }

    public static Node trim(Node node)
    {
        return Utility$.MODULE$.trim(node);
    }

    public static String implicitSbToString(StringBuilder stringbuilder)
    {
        return Utility$.MODULE$.implicitSbToString(stringbuilder);
    }

    public static char SU()
    {
        return Utility$.MODULE$.SU();
    }

    // Unreferenced inner class scala/xml/Utility$$anonfun$3

/* anonymous class */
    public static class .anonfun._cls3 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$4

/* anonymous class */
    public static class .anonfun._cls4 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends scala.runtime.AbstractFunction0.mcC.sp
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$6

/* anonymous class */
    public static class .anonfun._cls6 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$7

/* anonymous class */
    public static class .anonfun._cls7 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$trim$1

/* anonymous class */
    public static class .anonfun.trim._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$sort$1

/* anonymous class */
    public static class .anonfun.sort._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$escape$1

/* anonymous class */
    public static class .anonfun.escape._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$getName$1

/* anonymous class */
    public static class .anonfun.getName._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$serialize$1

/* anonymous class */
    public static class .anonfun.serialize._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$trimProper$1

/* anonymous class */
    public static class .anonfun.trimProper._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$appendQuoted$1

/* anonymous class */
    public static class .anonfun.appendQuoted._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$sequenceToXML$1

/* anonymous class */
    public static class .anonfun.sequenceToXML._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/xml/Utility$$anonfun$sequenceToXML$2

/* anonymous class */
    public static class .anonfun.sequenceToXML._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$collectNamespaces$1

/* anonymous class */
    public static class .anonfun.collectNamespaces._cls1 extends AbstractFunction2
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$collectNamespaces$2

/* anonymous class */
    public static class .anonfun.collectNamespaces._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$collectNamespaces$3

/* anonymous class */
    public static class .anonfun.collectNamespaces._cls3 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/Utility$$anonfun$appendEscapedQuoted$1

/* anonymous class */
    public static class .anonfun.appendEscapedQuoted._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final StringBuilder apply(char c)
        {
            c;
            JVM INSTR tableswitch 34 34: default 20
        //                       34 31;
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

}
