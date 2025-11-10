// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.scala

package scala.xml.include.sax;

import java.io.PrintStream;
import org.xml.sax.*;
import org.xml.sax.helpers.XMLFilterImpl;
import org.xml.sax.helpers.XMLReaderFactory;
import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.runtime.*;
import scala.util.control.Exception;
import scala.util.control.Exception$;
import scala.xml.package$;

// Referenced classes of package scala.xml.include.sax:
//            XIncludeFilter, XIncluder

/**
 * @deprecated Class Main$ is deprecated
 */

public final class Main$
{

    private String namespacePrefixes()
    {
        return namespacePrefixes;
    }

    public String scala$xml$include$sax$Main$$lexicalHandler()
    {
        return scala$xml$include$sax$Main$$lexicalHandler;
    }

    public void main(String args[])
    {
        Object obj = new Object();
        final Serializable final_$outer;
        Option option1;
        Serializable serializable = new Serializable() {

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
;
        final_$outer = new Serializable(obj) {

            public final XMLReader apply()
            {
                Serializable serializable3;
                Option option3;
                Option option4 = Main$.MODULE$.scala$xml$include$sax$Main$$saxe$1(new .anonfun.apply._cls2());
                serializable3 = new Serializable() {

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
                    public final anonfun._cls2 $outer;

                    public 
                    {
                        if(anonfun._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anonfun._cls2.this;
                            super();
                            return;
                        }
                    }
                }
;
                option3 = option4;
                if(option4.isEmpty())
                    throw serializable3.apply();
                else
                    return (XMLReader)option3.get();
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
;
        option1 = Exception$.MODULE$.catching(Predef$.MODULE$.wrapRefArray((Object[])(new Class[] {
            org/xml/sax/SAXException
        }))).opt(serializable);
        if(!option1.isEmpty()) goto _L2; else goto _L1
_L1:
        Option option;
        Object obj1;
        Serializable serializable1 = new Serializable() {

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
;
        Main$ main$ = this;
        option = Exception$.MODULE$.catching(Predef$.MODULE$.wrapRefArray((Object[])(new Class[] {
            org/xml/sax/SAXException
        }))).opt(serializable1);
        if(option.isEmpty())
        {
            Main$ main$1 = this;
            System.err.println("Could not find an XML parser");
            obj1 = new scala.runtime.NonLocalReturnControl.mcV.sp(obj, BoxedUnit.UNIT);
            break MISSING_BLOCK_LABEL_340;
        }
        (XMLReader)option.get();
          goto _L3
_L2:
        option1.get();
_L3:
        (XMLReader);
        XMLReader parser;
        parser;
        Predef$ predef$;
        Object aobj[];
        scala.collection.mutable.ArrayOps.ofRef ofref;
        Main$ main$2;
        Option option2;
        String args2[];
        Option resolver;
        try
        {
            parser.setFeature(namespacePrefixes(), true);
        }
        catch(SAXException saxexception)
        {
            System.err.println(saxexception);
            return;
        }
        aobj = (Object[])args;
        predef$ = Predef$.MODULE$;
        ofref = new scala.collection.mutable.ArrayOps.ofRef(aobj);
        if(scala.collection.IndexedSeqOptimized.class.isEmpty(ofref))
            return;
        if(dashR$1(args))
        {
            Object aobj1[] = (Object[])args;
            Predef$ predef$1 = Predef$.MODULE$;
            scala.collection.mutable.ArrayOps.ofRef ofref1 = new scala.collection.mutable.ArrayOps.ofRef(aobj1);
            args2 = (String[])scala.collection.IndexedSeqOptimized.class.drop(ofref1, 2);
        } else
        {
            args2 = args;
        }
        if(dashR$1(args))
        {
            resolver = None$.MODULE$;
            break MISSING_BLOCK_LABEL_357;
        }
        option2 = Exception$.MODULE$.catching(Predef$.MODULE$.wrapRefArray((Object[])(new Class[] {
            java/lang/Exception
        }))).opt(new Serializable(args, parser) {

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
);
        if(!option2.isEmpty())
            break MISSING_BLOCK_LABEL_353;
        main$2 = this;
        System.err.println("Could not load requested EntityResolver");
        obj1 = new scala.runtime.NonLocalReturnControl.mcV.sp(obj, BoxedUnit.UNIT);
        if(((NonLocalReturnControl) (obj1)).key() != obj)
            break MISSING_BLOCK_LABEL_431;
        break MISSING_BLOCK_LABEL_425;
        resolver = option2;
        Object aobj2[] = (Object[])args2;
        Predef$ predef$2 = Predef$.MODULE$;
        Serializable serializable2 = new Serializable(parser, resolver) {

            public final void apply(String arg)
            {
                Option option3;
                XIncluder s;
                XIncludeFilter includer;
                includer = new XIncludeFilter();
                includer.setParent(parser$1);
                s = new XIncluder(System.out, "UTF-8");
                includer.setContentHandler(s);
                option3 = resolver$1;
                if(!option3.isEmpty()) goto _L2; else goto _L1
_L1:
                None$.MODULE$;
                  goto _L3
_L2:
                Object obj2 = option3.get();
                EntityResolver entityresolver = (EntityResolver)obj2;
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
                SAXException saxexception1;
                saxexception1;
                Main$.MODULE$.scala$xml$include$sax$Main$$fail$1(saxexception1.toString());
                break MISSING_BLOCK_LABEL_218;
                SAXParseException saxparseexception;
                saxparseexception;
                Main$.MODULE$.scala$xml$include$sax$Main$$fail$1(saxparseexception.toString());
                Predef$ predef$3 = Predef$.MODULE$;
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
;
        scala.collection.mutable.ArrayOps.ofRef ofref2 = new scala.collection.mutable.ArrayOps.ofRef(aobj2);
        scala.collection.IndexedSeqOptimized.class.foreach(ofref2, serializable2);
        break MISSING_BLOCK_LABEL_430;
        JVM INSTR dup ;
        obj1;
        key();
        obj;
        JVM INSTR if_acmpne 431;
           goto _L4 _L5
_L4:
        break MISSING_BLOCK_LABEL_425;
_L5:
        break MISSING_BLOCK_LABEL_431;
        ((NonLocalReturnControl) (obj1)).value$mcV$sp();
        return;
        throw obj1;
    }

    public final Option scala$xml$include$sax$Main$$saxe$1(Function0 body)
    {
        return Exception$.MODULE$.catching(Predef$.MODULE$.wrapRefArray((Object[])(new Class[] {
            org/xml/sax/SAXException
        }))).opt(body);
    }

    public final void scala$xml$include$sax$Main$$fail$1(String msg)
    {
        System.err.println(msg);
    }

    private final boolean dashR$1(String args$1[])
    {
        if(Predef$.MODULE$.refArrayOps((Object[])args$1).size() < 2) goto _L2; else goto _L1
_L1:
        args$1[0];
        if(args$1[0] != null) goto _L4; else goto _L3
_L3:
        JVM INSTR pop ;
        if("-r" == null) goto _L5; else goto _L2
_L4:
        "-r";
        equals();
        JVM INSTR ifeq 47;
           goto _L5 _L2
_L5:
        true;
          goto _L6
_L2:
        false;
_L6:
        return;
    }

    private Main$()
    {
    }

    public static final Main$ MODULE$ = this;
    private final String namespacePrefixes = "http://xml.org/sax/features/namespace-prefixes";
    private final String scala$xml$include$sax$Main$$lexicalHandler = "http://xml.org/sax/properties/lexical-handler";

    static 
    {
        new Main$();
    }
}
