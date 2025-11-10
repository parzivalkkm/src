// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementValidator.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.*;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.immutable.*;
import scala.collection.mutable.BitSet;
import scala.collection.mutable.Map;
import scala.runtime.*;
import scala.util.automata.*;
import scala.util.regexp.Base;
import scala.util.regexp.WordExp;
import scala.xml.*;

// Referenced classes of package scala.xml.dtd:
//            ELEMENTS, REQUIRED$, AttrDecl, MakeValidationException$, 
//            DefaultDecl, ANY$, EMPTY$, PCDATA$, 
//            MIXED, ContentModel$, ContentModel, DEFAULT, 
//            ValidationException

public class ElementValidator
    implements Function1
{

    public boolean apply$mcZD$sp(double v1)
    {
        return scala.Function1.class.apply$mcZD$sp(this, v1);
    }

    public double apply$mcDD$sp(double v1)
    {
        return scala.Function1.class.apply$mcDD$sp(this, v1);
    }

    public float apply$mcFD$sp(double v1)
    {
        return scala.Function1.class.apply$mcFD$sp(this, v1);
    }

    public int apply$mcID$sp(double v1)
    {
        return scala.Function1.class.apply$mcID$sp(this, v1);
    }

    public long apply$mcJD$sp(double v1)
    {
        return scala.Function1.class.apply$mcJD$sp(this, v1);
    }

    public void apply$mcVD$sp(double v1)
    {
        scala.Function1.class.apply$mcVD$sp(this, v1);
    }

    public boolean apply$mcZF$sp(float v1)
    {
        return scala.Function1.class.apply$mcZF$sp(this, v1);
    }

    public double apply$mcDF$sp(float v1)
    {
        return scala.Function1.class.apply$mcDF$sp(this, v1);
    }

    public float apply$mcFF$sp(float v1)
    {
        return scala.Function1.class.apply$mcFF$sp(this, v1);
    }

    public int apply$mcIF$sp(float v1)
    {
        return scala.Function1.class.apply$mcIF$sp(this, v1);
    }

    public long apply$mcJF$sp(float v1)
    {
        return scala.Function1.class.apply$mcJF$sp(this, v1);
    }

    public void apply$mcVF$sp(float v1)
    {
        scala.Function1.class.apply$mcVF$sp(this, v1);
    }

    public boolean apply$mcZI$sp(int v1)
    {
        return scala.Function1.class.apply$mcZI$sp(this, v1);
    }

    public double apply$mcDI$sp(int v1)
    {
        return scala.Function1.class.apply$mcDI$sp(this, v1);
    }

    public float apply$mcFI$sp(int v1)
    {
        return scala.Function1.class.apply$mcFI$sp(this, v1);
    }

    public int apply$mcII$sp(int v1)
    {
        return scala.Function1.class.apply$mcII$sp(this, v1);
    }

    public long apply$mcJI$sp(int v1)
    {
        return scala.Function1.class.apply$mcJI$sp(this, v1);
    }

    public void apply$mcVI$sp(int v1)
    {
        scala.Function1.class.apply$mcVI$sp(this, v1);
    }

    public boolean apply$mcZJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcZJ$sp(this, v1);
    }

    public double apply$mcDJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcDJ$sp(this, v1);
    }

    public float apply$mcFJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcFJ$sp(this, v1);
    }

    public int apply$mcIJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcIJ$sp(this, v1);
    }

    public long apply$mcJJ$sp(long v1)
    {
        return scala.Function1.class.apply$mcJJ$sp(this, v1);
    }

    public void apply$mcVJ$sp(long v1)
    {
        scala.Function1.class.apply$mcVJ$sp(this, v1);
    }

    public Function1 compose(Function1 g)
    {
        return scala.Function1.class.compose(this, g);
    }

    public Function1 compose$mcZD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZD$sp(this, g);
    }

    public Function1 compose$mcDD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDD$sp(this, g);
    }

    public Function1 compose$mcFD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFD$sp(this, g);
    }

    public Function1 compose$mcID$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcID$sp(this, g);
    }

    public Function1 compose$mcJD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJD$sp(this, g);
    }

    public Function1 compose$mcVD$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVD$sp(this, g);
    }

    public Function1 compose$mcZF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZF$sp(this, g);
    }

    public Function1 compose$mcDF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDF$sp(this, g);
    }

    public Function1 compose$mcFF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFF$sp(this, g);
    }

    public Function1 compose$mcIF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcIF$sp(this, g);
    }

    public Function1 compose$mcJF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJF$sp(this, g);
    }

    public Function1 compose$mcVF$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVF$sp(this, g);
    }

    public Function1 compose$mcZI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZI$sp(this, g);
    }

    public Function1 compose$mcDI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDI$sp(this, g);
    }

    public Function1 compose$mcFI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFI$sp(this, g);
    }

    public Function1 compose$mcII$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcII$sp(this, g);
    }

    public Function1 compose$mcJI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJI$sp(this, g);
    }

    public Function1 compose$mcVI$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVI$sp(this, g);
    }

    public Function1 compose$mcZJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcZJ$sp(this, g);
    }

    public Function1 compose$mcDJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcDJ$sp(this, g);
    }

    public Function1 compose$mcFJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcFJ$sp(this, g);
    }

    public Function1 compose$mcIJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcIJ$sp(this, g);
    }

    public Function1 compose$mcJJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcJJ$sp(this, g);
    }

    public Function1 compose$mcVJ$sp(Function1 g)
    {
        return scala.Function1.class.compose$mcVJ$sp(this, g);
    }

    public Function1 andThen(Function1 g)
    {
        return scala.Function1.class.andThen(this, g);
    }

    public Function1 andThen$mcZD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZD$sp(this, g);
    }

    public Function1 andThen$mcDD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDD$sp(this, g);
    }

    public Function1 andThen$mcFD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFD$sp(this, g);
    }

    public Function1 andThen$mcID$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcID$sp(this, g);
    }

    public Function1 andThen$mcJD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJD$sp(this, g);
    }

    public Function1 andThen$mcVD$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVD$sp(this, g);
    }

    public Function1 andThen$mcZF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZF$sp(this, g);
    }

    public Function1 andThen$mcDF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDF$sp(this, g);
    }

    public Function1 andThen$mcFF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFF$sp(this, g);
    }

    public Function1 andThen$mcIF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcIF$sp(this, g);
    }

    public Function1 andThen$mcJF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJF$sp(this, g);
    }

    public Function1 andThen$mcVF$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVF$sp(this, g);
    }

    public Function1 andThen$mcZI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZI$sp(this, g);
    }

    public Function1 andThen$mcDI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDI$sp(this, g);
    }

    public Function1 andThen$mcFI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFI$sp(this, g);
    }

    public Function1 andThen$mcII$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcII$sp(this, g);
    }

    public Function1 andThen$mcJI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJI$sp(this, g);
    }

    public Function1 andThen$mcVI$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVI$sp(this, g);
    }

    public Function1 andThen$mcZJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcZJ$sp(this, g);
    }

    public Function1 andThen$mcDJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcDJ$sp(this, g);
    }

    public Function1 andThen$mcFJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcFJ$sp(this, g);
    }

    public Function1 andThen$mcIJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcIJ$sp(this, g);
    }

    public Function1 andThen$mcJJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcJJ$sp(this, g);
    }

    public Function1 andThen$mcVJ$sp(Function1 g)
    {
        return scala.Function1.class.andThen$mcVJ$sp(this, g);
    }

    public String toString()
    {
        return scala.Function1.class.toString(this);
    }

    public List scala$xml$dtd$ElementValidator$$exc()
    {
        return scala$xml$dtd$ElementValidator$$exc;
    }

    public void scala$xml$dtd$ElementValidator$$exc_$eq(List x$1)
    {
        scala$xml$dtd$ElementValidator$$exc = x$1;
    }

    public ContentModel contentModel()
    {
        return contentModel;
    }

    public void contentModel_$eq(ContentModel x$1)
    {
        contentModel = x$1;
    }

    public DetWordAutom dfa()
    {
        return dfa;
    }

    public void dfa_$eq(DetWordAutom x$1)
    {
        dfa = x$1;
    }

    public List adecls()
    {
        return adecls;
    }

    public void adecls_$eq(List x$1)
    {
        adecls = x$1;
    }

    public void setContentModel(ContentModel cm)
    {
        contentModel_$eq(cm);
        if(cm instanceof ELEMENTS)
        {
            ELEMENTS elements = (ELEMENTS)cm;
            scala.util.automata.NondetWordAutom nfa = ContentModel.Translator..MODULE$.automatonFrom(elements.r(), 1);
            dfa_$eq((new SubsetConstruction(nfa)).determinize());
        } else
        {
            dfa_$eq(null);
        }
    }

    public ContentModel getContentModel()
    {
        return contentModel();
    }

    public void setMetaData(List adecls)
    {
        adecls_$eq(adecls);
    }

    public Iterable getIterable(Seq nodes, boolean skipPCDATA)
    {
        return (Iterable)((TraversableLike)nodes.filter(new Serializable(skipPCDATA) {

            public final boolean apply(Node x0$1)
            {
                boolean flag1;
label0:
                {
label1:
                    {
                        boolean flag;
label2:
                        {
                            if(!(x0$1 instanceof SpecialNode))
                                break label1;
                            SpecialNode specialnode = (SpecialNode)x0$1;
                            if(specialnode instanceof Atom)
                            {
                                Atom atom = (Atom)specialnode;
                                if($outer.scala$xml$dtd$ElementValidator$$isAllWhitespace$1(atom))
                                {
                                    flag = false;
                                    break label2;
                                }
                            }
                            flag = !skipPCDATA$1;
                        }
                        flag1 = flag;
                        break label0;
                    }
                    flag1 = x0$1.namespace() == null;
                }
                return flag1;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Node)v1));
            }

            public static final long serialVersionUID = 0L;
            private final ElementValidator $outer;
            private final boolean skipPCDATA$1;

            public 
            {
                if(ElementValidator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ElementValidator.this;
                    this.skipPCDATA$1 = skipPCDATA$1;
                    super();
                    return;
                }
            }
        }
)).map(new Serializable() {

            public final ContentModel.ElemName apply(Node x)
            {
                return new ContentModel.ElemName(x.label());
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Node)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, Seq$.MODULE$.canBuildFrom());
    }

    public boolean check(MetaData md)
    {
        int len;
        ObjectRef ok;
        List these1;
        len = scala$xml$dtd$ElementValidator$$exc().length();
        ok = new ObjectRef(new BitSet(adecls().length()));
        md.foreach(new Serializable(ok) {

            public final void apply(MetaData attr)
            {
                Option option = find$1(attr.key());
                None$.MODULE$;
                if(None$.MODULE$ != null)
                    break MISSING_BLOCK_LABEL_24;
                JVM INSTR pop ;
                if(option != null)
                    break MISSING_BLOCK_LABEL_61;
                break MISSING_BLOCK_LABEL_31;
                option;
                equals();
                JVM INSTR ifeq 61;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_31;
_L2:
                break MISSING_BLOCK_LABEL_61;
                $outer.scala$xml$dtd$ElementValidator$$exc_$eq($outer.scala$xml$dtd$ElementValidator$$exc().$colon$colon(MakeValidationException$.MODULE$.fromUndefinedAttribute(attr.key())));
                break MISSING_BLOCK_LABEL_198;
                String s;
                DEFAULT default1;
                String s1;
                if(!(option instanceof Some))
                    break MISSING_BLOCK_LABEL_198;
                Some some = (Some)option;
                if(some.x() == null || !(((AttrDecl)some.x())._mthdefault() instanceof DEFAULT))
                    break MISSING_BLOCK_LABEL_198;
                default1 = (DEFAULT)((AttrDecl)some.x())._mthdefault();
                if(!default1.fixed())
                    break MISSING_BLOCK_LABEL_198;
                s1 = attr.value().toString();
                s1;
                s1;
                s = default1.attValue();
                JVM INSTR ifnonnull 149;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_140;
_L4:
                break MISSING_BLOCK_LABEL_149;
                JVM INSTR pop ;
                if(s == null)
                    break MISSING_BLOCK_LABEL_198;
                break MISSING_BLOCK_LABEL_157;
                s;
                equals();
                JVM INSTR ifne 198;
                   goto _L5 _L6
_L5:
                break MISSING_BLOCK_LABEL_157;
_L6:
                break MISSING_BLOCK_LABEL_198;
                $outer.scala$xml$dtd$ElementValidator$$exc_$eq($outer.scala$xml$dtd$ElementValidator$$exc().$colon$colon(MakeValidationException$.MODULE$.fromFixedAttribute(attr.key(), default1.attValue(), attr.value().toString())));
            }

            public final volatile Object apply(Object v1)
            {
                apply((MetaData)v1);
                return BoxedUnit.UNIT;
            }

            private final String attrStr$1(MetaData attr$1)
            {
                return attr$1.value().toString();
            }

            private final Option find$1(String Key)
            {
                Object obj = new Object();
                ((LinearSeqOptimized)$outer.adecls().zipWithIndex(List$.MODULE$.canBuildFrom())).find(new Serializable(Key, obj) {

                    public final boolean apply(Tuple2 x0$2)
                    {
                        if(x0$2 == null || x0$2._1() == null)
                            break MISSING_BLOCK_LABEL_89;
                        Key$1;
                        String s;
                        s = ((AttrDecl)x0$2._1()).name();
                        if(Key$1 != null)
                            break MISSING_BLOCK_LABEL_38;
                        JVM INSTR pop ;
                        if(s != null)
                            break MISSING_BLOCK_LABEL_89;
                        break MISSING_BLOCK_LABEL_45;
                        s;
                        equals();
                        JVM INSTR ifeq 89;
                           goto _L1 _L2
_L1:
                        break MISSING_BLOCK_LABEL_45;
_L2:
                        break MISSING_BLOCK_LABEL_89;
                        ((BitSet)$outer._fld1.elem).$plus$eq(x0$2._2$mcI$sp());
                        throw new NonLocalReturnControl(nonLocalReturnKey1$1, new Some(x0$2._1()));
                        return false;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anonfun.check._cls1 $outer;
                    private final String Key$1;
                    private final Object nonLocalReturnKey1$1;

                    public 
                    {
                        if(.anonfun.check._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.check._cls1.this;
                            this.Key$1 = Key$1;
                            this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                            super();
                            return;
                        }
                    }
                }
);
                None$.MODULE$;
                  goto _L1
                JVM INSTR dup ;
                NonLocalReturnControl nonlocalreturncontrol;
                nonlocalreturncontrol;
                key();
                obj;
                JVM INSTR if_acmpne 68;
                   goto _L2 _L3
_L2:
                (Option)nonlocalreturncontrol.value();
_L1:
                return;
_L3:
                throw nonlocalreturncontrol;
            }

            public static final long serialVersionUID = 0L;
            private final ElementValidator $outer;
            public final ObjectRef ok$1;

            public 
            {
                if(ElementValidator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ElementValidator.this;
                    this.ok$1 = ok$1;
                    super();
                    return;
                }
            }
        }
);
        these1 = (List)adecls().zipWithIndex(List$.MODULE$.ReusableCBF());
_L4:
        Tuple2 tuple2;
        if(these1.isEmpty())
            return scala$xml$dtd$ElementValidator$$exc().length() == len;
        tuple2 = (Tuple2)these1.head();
        if(tuple2 == null || tuple2._1() == null)
            break MISSING_BLOCK_LABEL_225;
        REQUIRED$.MODULE$;
        DefaultDecl defaultdecl;
        defaultdecl = ((AttrDecl)tuple2._1())._mthdefault();
        if(REQUIRED$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_154;
        JVM INSTR pop ;
        if(defaultdecl != null)
            break MISSING_BLOCK_LABEL_225;
        break MISSING_BLOCK_LABEL_162;
        defaultdecl;
        equals();
        JVM INSTR ifeq 225;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_162;
_L2:
        break MISSING_BLOCK_LABEL_225;
        if(!((BitSet)ok.elem).apply(BoxesRunTime.boxToInteger(tuple2._2$mcI$sp())))
            scala$xml$dtd$ElementValidator$$exc_$eq(scala$xml$dtd$ElementValidator$$exc().$colon$colon(MakeValidationException$.MODULE$.fromMissingAttribute(((AttrDecl)tuple2._1()).name(), ((AttrDecl)tuple2._1()).tpe())));
        these1 = (List)these1.tail();
        if(true) goto _L4; else goto _L3
_L3:
    }

    public boolean check(Seq nodes)
    {
        ContentModel contentmodel = contentModel();
        ANY$.MODULE$;
        if(ANY$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_22;
        JVM INSTR pop ;
        if(contentmodel != null)
            break MISSING_BLOCK_LABEL_36;
        break MISSING_BLOCK_LABEL_30;
        contentmodel;
        equals();
        JVM INSTR ifeq 36;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_30;
_L2:
        break MISSING_BLOCK_LABEL_36;
        boolean flag;
        flag = true;
        break MISSING_BLOCK_LABEL_311;
        EMPTY$.MODULE$;
        if(EMPTY$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_52;
        JVM INSTR pop ;
        if(contentmodel != null)
            break MISSING_BLOCK_LABEL_76;
        break MISSING_BLOCK_LABEL_60;
        contentmodel;
        equals();
        JVM INSTR ifeq 76;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_60;
_L4:
        break MISSING_BLOCK_LABEL_76;
        flag = getIterable(nodes, false).isEmpty();
        break MISSING_BLOCK_LABEL_311;
        PCDATA$.MODULE$;
        if(PCDATA$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_92;
        JVM INSTR pop ;
        if(contentmodel != null)
            break MISSING_BLOCK_LABEL_116;
        break MISSING_BLOCK_LABEL_100;
        contentmodel;
        equals();
        JVM INSTR ifeq 116;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_100;
_L6:
        break MISSING_BLOCK_LABEL_116;
        flag = getIterable(nodes, true).isEmpty();
        break MISSING_BLOCK_LABEL_311;
        if(contentmodel instanceof MIXED)
        {
            MIXED mixed = (MIXED)contentmodel;
            if(mixed.r() instanceof scala.util.regexp.Base.Alt)
            {
                scala.util.regexp.Base.Alt alt = (scala.util.regexp.Base.Alt)mixed.r();
                Some some = ContentModel$.MODULE$.Alt().unapplySeq(alt);
                if(!some.isEmpty())
                {
                    int j = scala$xml$dtd$ElementValidator$$exc().length();
                    ((IterableLike)((TraversableLike)getIterable(nodes, true).map(new Serializable() {

                        public final String apply(ContentModel.ElemName x$1)
                        {
                            return x$1.name();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((ContentModel.ElemName)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
, Iterable$.MODULE$.canBuildFrom())).filterNot(new Serializable(some) {

                        public final boolean apply(String Key)
                        {
                            return $outer.scala$xml$dtd$ElementValidator$$find$2(Key, o17$1);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply((String)v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final ElementValidator $outer;
                        private final Option o17$1;

            public 
            {
                if(ElementValidator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ElementValidator.this;
                    this.o17$1 = o17$1;
                    super();
                    return;
                }
            }
                    }
)).foreach(new Serializable() {

                        public final void apply(String x$2)
                        {
                            $outer.scala$xml$dtd$ElementValidator$$exc_$eq($outer.scala$xml$dtd$ElementValidator$$exc().$colon$colon(MakeValidationException$.MODULE$.fromUndefinedElement(x$2)));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply((String)v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ElementValidator $outer;

            public 
            {
                if(ElementValidator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ElementValidator.this;
                    super();
                    return;
                }
            }
                    }
);
                    flag = scala$xml$dtd$ElementValidator$$exc().length() == j;
                    break MISSING_BLOCK_LABEL_311;
                }
            }
        }
        if(contentmodel instanceof ELEMENTS)
            flag = dfa().isFinal(BoxesRunTime.unboxToInt(getIterable(nodes, false).foldLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int q, ContentModel.ElemName e)
                {
                    return BoxesRunTime.unboxToInt($outer.dfa().delta()[q].getOrElse(e, new Serializable(e) {

                        public final Nothing$ apply()
                        {
                            Predef$ predef$ = Predef$.MODULE$;
                            throw new ValidationException((new StringOps("element %s not allowed here")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                                e$1
                            })))));
                        }

                        public final volatile Object apply()
                        {
                            throw apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ContentModel.ElemName e$1;

                    public 
                    {
                        this.e$1 = e$1;
                        super();
                    }
                    }
));
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (ContentModel.ElemName)v2));
                }

                public static final long serialVersionUID = 0L;
                private final ElementValidator $outer;

            public 
            {
                if(ElementValidator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ElementValidator.this;
                    super();
                    return;
                }
            }
            }
)));
        else
            flag = false;
        return flag;
    }

    public boolean apply(Node n)
    {
        return (contentModel() == null || check(n.child())) && (adecls() == null || check(n.attributes()));
    }

    public volatile Object apply(Object v1)
    {
        return BoxesRunTime.boxToBoolean(apply((Node)v1));
    }

    public final boolean scala$xml$dtd$ElementValidator$$isAllWhitespace$1(Atom a)
    {
        return PartialFunction$.MODULE$.cond(a.data(), new Serializable() {

            public final Object applyOrElse(Object x1, Function1 default)
            {
                String s1;
                if(!(x1 instanceof String))
                    break MISSING_BLOCK_LABEL_46;
                String s = (String)x1;
                s1 = s.trim();
                s1;
                if(s1 != null)
                    break MISSING_BLOCK_LABEL_29;
                JVM INSTR pop ;
                if("" != null)
                    break MISSING_BLOCK_LABEL_46;
                break MISSING_BLOCK_LABEL_37;
                "";
                equals();
                JVM INSTR ifeq 46;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_37;
_L2:
                break MISSING_BLOCK_LABEL_46;
                Object obj;
                obj = BoxesRunTime.boxToBoolean(true);
                break MISSING_BLOCK_LABEL_55;
                obj = default.apply(x1);
                return obj;
            }

            public final boolean isDefinedAt(Object x1)
            {
                String s1;
                if(!(x1 instanceof String))
                    break MISSING_BLOCK_LABEL_42;
                String s = (String)x1;
                s1 = s.trim();
                s1;
                if(s1 != null)
                    break MISSING_BLOCK_LABEL_29;
                JVM INSTR pop ;
                if("" != null)
                    break MISSING_BLOCK_LABEL_42;
                break MISSING_BLOCK_LABEL_37;
                "";
                equals();
                JVM INSTR ifeq 42;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_37;
_L2:
                break MISSING_BLOCK_LABEL_42;
                boolean flag;
                flag = true;
                break MISSING_BLOCK_LABEL_44;
                flag = false;
                return flag;
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public final boolean scala$xml$dtd$ElementValidator$$find$2(String Key, Option o17$1)
    {
        return ((IterableLike)o17$1.get()).exists(new Serializable(Key) {

            public final boolean apply(scala.util.regexp.Base.RegExp x0$4)
            {
                scala.util.regexp.WordExp.Letter letter;
                if(!(x0$4 instanceof scala.util.regexp.WordExp.Letter))
                    break MISSING_BLOCK_LABEL_59;
                letter = (scala.util.regexp.WordExp.Letter)x0$4;
                if(letter.a() == null)
                    break MISSING_BLOCK_LABEL_59;
                Key$2;
                String s;
                s = ((ContentModel.ElemName)letter.a()).name();
                if(Key$2 != null)
                    break MISSING_BLOCK_LABEL_46;
                JVM INSTR pop ;
                if(s != null)
                    break MISSING_BLOCK_LABEL_59;
                break MISSING_BLOCK_LABEL_53;
                s;
                equals();
                JVM INSTR ifeq 59;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_53;
_L2:
                break MISSING_BLOCK_LABEL_59;
                boolean flag;
                flag = true;
                break MISSING_BLOCK_LABEL_62;
                flag = false;
                return flag;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((scala.util.regexp.Base.RegExp)v1));
            }

            public static final long serialVersionUID = 0L;
            private final String Key$2;

            public 
            {
                this.Key$2 = Key$2;
                super();
            }
        }
);
    }

    public ElementValidator()
    {
        scala.Function1.class.$init$(this);
        scala$xml$dtd$ElementValidator$$exc = Nil$.MODULE$;
    }

    private List scala$xml$dtd$ElementValidator$$exc;
    private ContentModel contentModel;
    private DetWordAutom dfa;
    private List adecls;
}
