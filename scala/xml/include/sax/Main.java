// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.scala

package scala.xml.include.sax;

import org.xml.sax.*;
import org.xml.sax.helpers.XMLFilterImpl;
import org.xml.sax.helpers.XMLReaderFactory;
import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.*;
import scala.util.control.Exception;
import scala.util.control.Exception$;
import scala.xml.package$;

// Referenced classes of package scala.xml.include.sax:
//            Main$, XIncludeFilter, XIncluder

public final class Main
{

    public static void main(String args[])
    {
        Main$.MODULE$.main(args);
    }

    // Unreferenced inner class scala/xml/include/sax/Main$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final XMLReader apply()
        {
            return XMLReaderFactory.createXMLReader();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/xml/include/sax/Main$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final XMLReader apply()
        {
            Serializable serializable;
            Option option;
            Option option1 = Main$.MODULE$.scala$xml$include$sax$Main$$saxe$1(new Serializable() {

                public final XMLReader apply()
                {
                    return XMLReaderFactory.createXMLReader(package$.MODULE$.XercesClassName());
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;

            }
);
            serializable = new Serializable() {

                public final Nothing$ apply()
                {
                    Main$.MODULE$.scala$xml$include$sax$Main$$fail$1("Could not find an XML parser");
                    throw new scala.runtime.NonLocalReturnControl.mcV.sp($outer._fld1, BoxedUnit.UNIT);
                }

                public final volatile Object apply()
                {
                    throw apply();
                }

                public static final long serialVersionUID = 0L;
                public final .anonfun._cls2 $outer;

                    public 
                    {
                        if(.anonfun._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun._cls2.this;
                            super();
                            return;
                        }
                    }
            }
;
            option = option1;
            if(option1.isEmpty())
                throw serializable.apply();
            else
                return (XMLReader)option.get();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        public final Object nonLocalReturnKey1$1;

            public 
            {
                this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/include/sax/Main$$anonfun$3

/* anonymous class */
    public static class .anonfun._cls3 extends AbstractFunction0
        implements Serializable
    {

        public final EntityResolver apply()
        {
            EntityResolver r = (EntityResolver)Class.forName(args$1[1]).newInstance();
            parser$1.setEntityResolver(r);
            return r;
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final String args$1[];
        private final XMLReader parser$1;

            public 
            {
                this.args$1 = args$1;
                this.parser$1 = parser$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/include/sax/Main$$anonfun$main$1

/* anonymous class */
    public static class .anonfun.main._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(String arg)
        {
            Option option;
            XIncluder s;
            XIncludeFilter includer;
            includer = new XIncludeFilter();
            includer.setParent(parser$1);
            s = new XIncluder(System.out, "UTF-8");
            includer.setContentHandler(s);
            option = resolver$1;
            if(!option.isEmpty()) goto _L2; else goto _L1
_L1:
            None$.MODULE$;
              goto _L3
_L2:
            Object obj = option.get();
            EntityResolver entityresolver = (EntityResolver)obj;
            includer.setEntityResolver(entityresolver);
            new Some(BoxedUnit.UNIT);
_L3:
            JVM INSTR pop ;
            Exception$.MODULE$.ignoring(Predef$.MODULE$.wrapRefArray((Object[])(new Class[] {
                org/xml/sax/SAXException
            }))).apply(new Serializable(includer, s) {

                public final void apply()
                {
                    apply$mcV$sp();
                }

                public void apply$mcV$sp()
                {
                    includer$1.setProperty(Main$.MODULE$.scala$xml$include$sax$Main$$lexicalHandler(), s$1);
                    s$1.setFilter(includer$1);
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final XIncludeFilter includer$1;
                private final XIncluder s$1;

                    public 
                    {
                        this.includer$1 = includer$1;
                        this.s$1 = s$1;
                        super();
                    }
            }
);
            includer.parse(arg);
            break MISSING_BLOCK_LABEL_218;
            SAXException saxexception;
            saxexception;
            Main$.MODULE$.scala$xml$include$sax$Main$$fail$1(saxexception.toString());
            break MISSING_BLOCK_LABEL_218;
            SAXParseException saxparseexception;
            saxparseexception;
            Main$.MODULE$.scala$xml$include$sax$Main$$fail$1(saxparseexception.toString());
            Predef$ predef$ = Predef$.MODULE$;
            Main$.MODULE$.scala$xml$include$sax$Main$$fail$1((new StringOps("Problem in %s at line %d")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                saxparseexception.getSystemId(), BoxesRunTime.boxToInteger(saxparseexception.getLineNumber())
            })))));
        }

        public final volatile Object apply(Object v1)
        {
            apply((String)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final XMLReader parser$1;
        private final Option resolver$1;

            public 
            {
                this.parser$1 = parser$1;
                this.resolver$1 = resolver$1;
                super();
            }
    }

}
