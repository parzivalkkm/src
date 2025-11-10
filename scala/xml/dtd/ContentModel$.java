// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModel.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.*;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.Set;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.util.regexp.Base;
import scala.util.regexp.WordExp;
import scala.xml.Utility$;

// Referenced classes of package scala.xml.dtd:
//            PCDATA$, ContentModel, ContentModelParser$, ANY$, 
//            EMPTY$, ELEMENTS, MIXED

public final class ContentModel$ extends WordExp
{

    public boolean isMixed(ContentModel cm)
    {
        return PartialFunction$.MODULE$.cond(cm, new Serializable() {

            public final Object applyOrElse(ContentModel x1, Function1 default)
            {
                Object obj;
                if(x1 instanceof MIXED)
                    obj = BoxesRunTime.boxToBoolean(true);
                else
                    obj = default.apply(x1);
                return obj;
            }

            public final boolean isDefinedAt(ContentModel x1)
            {
                boolean flag;
                if(x1 instanceof MIXED)
                    flag = true;
                else
                    flag = false;
                return flag;
            }

            public final volatile boolean isDefinedAt(Object x)
            {
                return isDefinedAt((ContentModel)x);
            }

            public final volatile Object applyOrElse(Object x, Function1 default)
            {
                return applyOrElse((ContentModel)x, default);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public boolean containsText(ContentModel cm)
    {
        cm;
        PCDATA$ pcdata$ = PCDATA$.MODULE$;
        if(cm != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(pcdata$ == null) goto _L4; else goto _L3
_L2:
        pcdata$;
        equals();
        JVM INSTR ifne 32;
           goto _L3 _L4
_L3:
        if(!isMixed(cm)) goto _L5; else goto _L4
_L4:
        true;
          goto _L6
_L5:
        false;
_L6:
        return;
    }

    public ContentModel parse(String s)
    {
        return ContentModelParser$.MODULE$.parse(s);
    }

    public Set getLabels(scala.util.regexp.Base.RegExp r)
    {
        return scala$xml$dtd$ContentModel$$traverse$1(r);
    }

    public String buildString(scala.util.regexp.Base.RegExp r)
    {
        return Utility$.MODULE$.sbToString(new Serializable(r) {

            public final void apply(StringBuilder x$1)
            {
                ContentModel$.MODULE$.buildString(r$1, x$1);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final scala.util.regexp.Base.RegExp r$1;

            public 
            {
                this.r$1 = r$1;
                super();
            }
        }
);
    }

    private void buildString(Seq rs, StringBuilder sb, char sep)
    {
        buildString((scala.util.regexp.Base.RegExp)rs.head(), sb);
        ((IterableLike)rs.tail()).foreach(new Serializable(sb, sep) {

            public final StringBuilder apply(scala.util.regexp.Base.RegExp z)
            {
                sb$1.append(sep$1);
                return ContentModel$.MODULE$.buildString(z, sb$1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((scala.util.regexp.Base.RegExp)v1);
            }

            public static final long serialVersionUID = 0L;
            private final StringBuilder sb$1;
            private final char sep$1;

            public 
            {
                this.sb$1 = sb$1;
                this.sep$1 = sep$1;
                super();
            }
        }
);
    }

    public StringBuilder buildString(ContentModel c, StringBuilder sb)
    {
        ANY$.MODULE$;
        if(ANY$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(c != null)
            break MISSING_BLOCK_LABEL_33;
        break MISSING_BLOCK_LABEL_22;
        c;
        equals();
        JVM INSTR ifeq 33;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_33;
        StringBuilder stringbuilder;
        stringbuilder = sb.append("ANY");
        break MISSING_BLOCK_LABEL_136;
        EMPTY$.MODULE$;
        if(EMPTY$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_48;
        JVM INSTR pop ;
        if(c != null)
            break MISSING_BLOCK_LABEL_66;
        break MISSING_BLOCK_LABEL_55;
        c;
        equals();
        JVM INSTR ifeq 66;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_55;
_L4:
        break MISSING_BLOCK_LABEL_66;
        stringbuilder = sb.append("EMPTY");
        break MISSING_BLOCK_LABEL_136;
        PCDATA$.MODULE$;
        if(PCDATA$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_81;
        JVM INSTR pop ;
        if(c != null)
            break MISSING_BLOCK_LABEL_99;
        break MISSING_BLOCK_LABEL_88;
        c;
        equals();
        JVM INSTR ifeq 99;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_88;
_L6:
        break MISSING_BLOCK_LABEL_99;
        stringbuilder = sb.append("(#PCDATA)");
        break MISSING_BLOCK_LABEL_136;
        boolean flag;
        if(c instanceof ELEMENTS)
            flag = true;
        else
        if(c instanceof MIXED)
            flag = true;
        else
            flag = false;
        if(!flag)
            break MISSING_BLOCK_LABEL_139;
        stringbuilder = c.buildString(sb);
        return stringbuilder;
        throw new MatchError(c);
    }

    public StringBuilder buildString(scala.util.regexp.Base.RegExp r, StringBuilder sb)
    {
        scala.util.regexp.Base.Eps. 1 = Eps();
        1;
        if(1 != null)
            break MISSING_BLOCK_LABEL_16;
        JVM INSTR pop ;
        if(r != null)
            break MISSING_BLOCK_LABEL_29;
        break MISSING_BLOCK_LABEL_23;
        r;
        equals();
        JVM INSTR ifeq 29;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_23;
_L2:
        break MISSING_BLOCK_LABEL_29;
        StringBuilder stringbuilder;
        stringbuilder = sb;
        break MISSING_BLOCK_LABEL_249;
        if(r instanceof scala.util.regexp.Base.Sequ)
        {
            scala.util.regexp.Base.Sequ sequ = (scala.util.regexp.Base.Sequ)r;
            scala.Some some = Sequ().unapplySeq(sequ);
            if(!some.isEmpty())
            {
                sb.append('(');
                buildString((Seq)some.get(), sb, ',');
                stringbuilder = sb.append(')');
                break MISSING_BLOCK_LABEL_249;
            }
        }
        if(r instanceof scala.util.regexp.Base.Alt)
        {
            scala.util.regexp.Base.Alt alt = (scala.util.regexp.Base.Alt)r;
            scala.Some some1 = Alt().unapplySeq(alt);
            if(!some1.isEmpty())
            {
                sb.append('(');
                buildString((Seq)some1.get(), sb, '|');
                stringbuilder = sb.append(')');
                break MISSING_BLOCK_LABEL_249;
            }
        }
        if(r instanceof scala.util.regexp.Base.Star)
        {
            scala.util.regexp.Base.Star star = (scala.util.regexp.Base.Star)r;
            if(star.r() != null)
            {
                scala.util.regexp.Base.RegExp regexp = star.r();
                sb.append('(');
                buildString(regexp, sb);
                stringbuilder = sb.append(")*");
                break MISSING_BLOCK_LABEL_249;
            }
        }
        if(!(r instanceof scala.util.regexp.WordExp.Letter))
            break MISSING_BLOCK_LABEL_252;
        scala.util.regexp.WordExp.Letter letter = (scala.util.regexp.WordExp.Letter)r;
        if(letter.a() == null)
            break MISSING_BLOCK_LABEL_252;
        stringbuilder = sb.append(((ContentModel.ElemName)letter.a()).name());
        return stringbuilder;
        throw new MatchError(r);
    }

    public final Set scala$xml$dtd$ContentModel$$traverse$1(scala.util.regexp.Base.RegExp r)
    {
label0:
        {
            Set set;
label1:
            {
                do
                {
                    if(r instanceof scala.util.regexp.WordExp.Letter)
                    {
                        scala.util.regexp.WordExp.Letter letter = (scala.util.regexp.WordExp.Letter)r;
                        if(letter.a() != null)
                        {
                            set = (Set)Predef$.MODULE$.Set().apply(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
                                ((ContentModel.ElemName)letter.a()).name()
                            })));
                            break label1;
                        }
                    }
                    if(!(r instanceof scala.util.regexp.Base.Star))
                        break;
                    scala.util.regexp.Base.Star star = (scala.util.regexp.Base.Star)r;
                    r = star.r();
                } while(true);
                if(r instanceof scala.util.regexp.Base.Sequ)
                {
                    scala.util.regexp.Base.Sequ sequ = (scala.util.regexp.Base.Sequ)r;
                    scala.Some some = Sequ().unapplySeq(sequ);
                    if(!some.isEmpty())
                    {
                        set = (Set)Predef$.MODULE$.Set().apply((Seq)((TraversableLike)some.get()).flatMap(new Serializable() {

                            public final Set apply(scala.util.regexp.Base.RegExp r)
                            {
                                return ContentModel$.MODULE$.scala$xml$dtd$ContentModel$$traverse$1(r);
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return apply((scala.util.regexp.Base.RegExp)v1);
                            }

                            public static final long serialVersionUID = 0L;

                        }
, Seq$.MODULE$.canBuildFrom()));
                        break label1;
                    }
                }
                if(!(r instanceof scala.util.regexp.Base.Alt))
                    break label0;
                scala.util.regexp.Base.Alt alt = (scala.util.regexp.Base.Alt)r;
                scala.Some some1 = Alt().unapplySeq(alt);
                if(some1.isEmpty())
                    break label0;
                set = (Set)Predef$.MODULE$.Set().apply((Seq)((TraversableLike)some1.get()).flatMap(new Serializable() {

                    public final Set apply(scala.util.regexp.Base.RegExp r)
                    {
                        return ContentModel$.MODULE$.scala$xml$dtd$ContentModel$$traverse$1(r);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((scala.util.regexp.Base.RegExp)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
, Seq$.MODULE$.canBuildFrom()));
            }
            return set;
        }
        throw new MatchError(r);
    }

    private ContentModel$()
    {
    }

    public static final ContentModel$ MODULE$ = this;

    static 
    {
        new ContentModel$();
    }

    // Unreferenced inner class scala/xml/dtd/ContentModel$$anonfun$toString$1

/* anonymous class */
    public class anonfun.toString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder sb)
        {
            $outer.buildString(sb);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ContentModel $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
