// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModel.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.Iterator;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.util.automata.WordBerrySethi;
import scala.util.regexp.Base;
import scala.util.regexp.WordExp;
import scala.xml.Utility$;

// Referenced classes of package scala.xml.dtd:
//            ContentModel$, MIXED

public abstract class ContentModel
{
    public static class ElemName extends scala.util.regexp.WordExp.Label
        implements Product, Serializable
    {

        public String name()
        {
            return name;
        }

        public String toString()
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps("ElemName(\"%s\")")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                name()
            }))));
        }

        public ElemName copy(String name)
        {
            return new ElemName(name);
        }

        public String copy$default$1()
        {
            return name();
        }

        public String productPrefix()
        {
            return "ElemName";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return name();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof ElemName;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if(x$1 instanceof ElemName)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s;
            ElemName elemname;
            String s1;
            elemname = (ElemName)x$1;
            s1 = name();
            s1;
            s1;
            s = elemname.name();
            JVM INSTR ifnonnull 51;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(s == null) goto _L8; else goto _L7
_L6:
            s;
            equals();
            JVM INSTR ifeq 71;
               goto _L8 _L7
_L8:
            if(!elemname.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        private final String name;

        public ElemName(String name)
        {
            this.name = name;
            super(ContentModel$.MODULE$);
            scala.Product.class.$init$(this);
        }
    }

    public static class ElemName. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "ElemName";
        }

        public ElemName apply(String name)
        {
            return new ElemName(name);
        }

        public Option unapply(ElemName x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.name()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final ElemName. MODULE$ = this;

        static 
        {
            new ElemName.();
        }

        public ElemName.()
        {
        }
    }

    public static class Translator. extends WordBerrySethi
    {

        public ContentModel$ lang()
        {
            return lang;
        }

        public volatile Base lang()
        {
            return lang();
        }

        public volatile WordExp lang()
        {
            return lang();
        }

        public static final Translator. MODULE$ = this;
        private final ContentModel$ lang;

        static 
        {
            new Translator.();
        }

        public Translator.()
        {
            lang = ContentModel$.MODULE$;
        }
    }


    public static Set getLabels(scala.util.regexp.Base.RegExp regexp)
    {
        return ContentModel$.MODULE$.getLabels(regexp);
    }

    public static ContentModel parse(String s)
    {
        return ContentModel$.MODULE$.parse(s);
    }

    public static boolean containsText(ContentModel contentmodel)
    {
        return ContentModel$.MODULE$.containsText(contentmodel);
    }

    public static boolean isMixed(ContentModel contentmodel)
    {
        return ContentModel$.MODULE$.isMixed(contentmodel);
    }

    public static scala.util.regexp.WordExp.Wildcard. Wildcard()
    {
        return ContentModel$.MODULE$.Wildcard();
    }

    public static scala.util.regexp.WordExp.Letter. Letter()
    {
        return ContentModel$.MODULE$.Letter();
    }

    public static scala.util.regexp.Base.Star. Star()
    {
        return ContentModel$.MODULE$.Star();
    }

    public static scala.util.regexp.Base.Sequ. Sequ()
    {
        return ContentModel$.MODULE$.Sequ();
    }

    public static scala.util.regexp.Base.Alt. Alt()
    {
        return ContentModel$.MODULE$.Alt();
    }

    public String toString()
    {
        return Utility$.MODULE$.sbToString(new Serializable() {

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
                if(ContentModel.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ContentModel.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public abstract StringBuilder buildString(StringBuilder stringbuilder);

    public ContentModel()
    {
    }

    // Unreferenced inner class scala/xml/dtd/ContentModel$$anonfun$isMixed$1

/* anonymous class */
    public static class .anonfun.isMixed._cls1 extends scala.runtime.AbstractPartialFunction.mcZL.sp
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/dtd/ContentModel$$anonfun$buildString$1

/* anonymous class */
    public static class .anonfun.buildString._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/dtd/ContentModel$$anonfun$buildString$2

/* anonymous class */
    public static class .anonfun.buildString._cls2 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/dtd/ContentModel$$anonfun$scala$xml$dtd$ContentModel$$traverse$1$1

/* anonymous class */
    public static class .anonfun.scala.xml.dtd.ContentModel..traverse._cls1._cls1 extends AbstractFunction1
        implements Serializable
    {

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


    // Unreferenced inner class scala/xml/dtd/ContentModel$$anonfun$scala$xml$dtd$ContentModel$$traverse$1$2

/* anonymous class */
    public static class .anonfun.scala.xml.dtd.ContentModel..traverse._cls1._cls2 extends AbstractFunction1
        implements Serializable
    {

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

}
