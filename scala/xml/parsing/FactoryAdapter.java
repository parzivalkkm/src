// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FactoryAdapter.scala

package scala.xml.parsing;

import java.io.*;
import java.net.URL;
import javax.xml.parsers.SAXParser;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.helpers.DefaultHandler;
import scala.*;
import scala.collection.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.runtime.*;
import scala.xml.*;
import scala.xml.factory.XMLLoader;

public abstract class FactoryAdapter extends DefaultHandler
    implements XMLLoader
{

    public FactoryAdapter adapter()
    {
        return scala.xml.factory.XMLLoader.class.adapter(this);
    }

    public SAXParser parser()
    {
        return scala.xml.factory.XMLLoader.class.parser(this);
    }

    public Node loadXML(InputSource source, SAXParser parser)
    {
        return scala.xml.factory.XMLLoader.class.loadXML(this, source, parser);
    }

    public Node loadFile(File file)
    {
        return scala.xml.factory.XMLLoader.class.loadFile(this, file);
    }

    public Node loadFile(FileDescriptor fd)
    {
        return scala.xml.factory.XMLLoader.class.loadFile(this, fd);
    }

    public Node loadFile(String name)
    {
        return scala.xml.factory.XMLLoader.class.loadFile(this, name);
    }

    public Node load(InputStream is)
    {
        return scala.xml.factory.XMLLoader.class.load(this, is);
    }

    public Node load(Reader reader)
    {
        return scala.xml.factory.XMLLoader.class.load(this, reader);
    }

    public Node load(String sysID)
    {
        return scala.xml.factory.XMLLoader.class.load(this, sysID);
    }

    public Node load(InputSource source)
    {
        return scala.xml.factory.XMLLoader.class.load(this, source);
    }

    public Node load(URL url)
    {
        return scala.xml.factory.XMLLoader.class.load(this, url);
    }

    public Node loadString(String string)
    {
        return scala.xml.factory.XMLLoader.class.loadString(this, string);
    }

    public Node rootElem()
    {
        return rootElem;
    }

    public void rootElem_$eq(Node x$1)
    {
        rootElem = x$1;
    }

    public StringBuilder buffer()
    {
        return buffer;
    }

    public Stack attribStack()
    {
        return attribStack;
    }

    public Stack hStack()
    {
        return hStack;
    }

    public Stack tagStack()
    {
        return tagStack;
    }

    public Stack scopeStack()
    {
        return scopeStack;
    }

    public void scopeStack_$eq(Stack x$1)
    {
        scopeStack = x$1;
    }

    public String curTag()
    {
        return curTag;
    }

    public void curTag_$eq(String x$1)
    {
        curTag = x$1;
    }

    public boolean capture()
    {
        return capture;
    }

    public void capture_$eq(boolean x$1)
    {
        capture = x$1;
    }

    public abstract boolean nodeContainsText(String s);

    public abstract Node createNode(String s, String s1, MetaData metadata, NamespaceBinding namespacebinding, List list);

    public abstract Text createText(String s);

    public abstract Seq createProcInstr(String s, String s1);

    public boolean normalizeWhitespace()
    {
        return normalizeWhitespace;
    }

    public void characters(char ch[], int offset, int length)
    {
        if(capture())
        {
            if(normalizeWhitespace())
            {
                Iterator it = Predef$.MODULE$.charArrayOps((char[])Predef$.MODULE$.charArrayOps(ch).slice(offset, offset + length)).iterator();
                do
                {
                    if(!it.hasNext())
                        break;
                    char c = BoxesRunTime.unboxToChar(it.next());
                    Predef$ predef$ = Predef$.MODULE$;
                    boolean isSpace = RichChar$.MODULE$.isWhitespace$extension(c);
                    buffer().append(isSpace ? ' ' : c);
                    if(isSpace)
                        it = it.dropWhile(new Serializable() {

                            public final boolean apply(char x$1)
                            {
                                Predef$ predef$1 = Predef$.MODULE$;
                                return RichChar$.MODULE$.isWhitespace$extension(x$1);
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
                            }

                            public static final long serialVersionUID = 0L;

                        }
);
                } while(true);
            } else
            {
                buffer().appendAll(ch, offset, length);
            }
            return;
        } else
        {
            return;
        }
    }

    public Tuple2 scala$xml$parsing$FactoryAdapter$$splitName(String s)
    {
        int idx = s.indexOf(':');
        if(idx >= 0) goto _L2; else goto _L1
_L1:
        new Tuple2(null, s);
          goto _L3
_L2:
        Predef$ predef$ = Predef$.MODULE$;
        Predef$ predef$1 = Predef$.MODULE$;
        new Tuple2((new StringOps(s)).take(idx), (new StringOps(s)).drop(idx + 1));
_L3:
        return;
    }

    public void startElement(String uri, String _localName, String qname, Attributes attributes)
    {
        captureText();
        tagStack().push(curTag());
        curTag_$eq(qname);
        String localName = (String)scala$xml$parsing$FactoryAdapter$$splitName(qname)._2();
        capture_$eq(nodeContainsText(localName));
        hStack().push(null);
        ObjectRef m = new ObjectRef(Null$.MODULE$);
        ObjectRef scpe = scopeStack().isEmpty() ? new ObjectRef(TopScope$.MODULE$) : new ObjectRef((NamespaceBinding)scopeStack().top());
        Predef$ predef$ = Predef$.MODULE$;
        int i = attributes.getLength();
        Range$ range$ = Range$.MODULE$;
        Range range;
        Serializable serializable;
        Range range1 = new Range(0, i, 1);
        serializable = new Serializable(attributes, m, scpe) {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                String qname;
                String pre;
                String key;
                String value;
                Tuple2 tuple2_1;
                qname = attributes$1.getQName(i);
                value = attributes$1.getValue(i);
                tuple2_1 = $outer.scala$xml$parsing$FactoryAdapter$$splitName(qname);
                if(tuple2_1 == null)
                    break MISSING_BLOCK_LABEL_217;
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                pre = (String)tuple2._1();
                key = (String)tuple2._2();
                pre;
                if(pre != null)
                    break MISSING_BLOCK_LABEL_89;
                JVM INSTR pop ;
                if("xmlns" == null)
                    break MISSING_BLOCK_LABEL_124;
                break MISSING_BLOCK_LABEL_97;
                "xmlns";
                equals();
                JVM INSTR ifne 124;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_97;
_L2:
                break MISSING_BLOCK_LABEL_124;
                if(pre != null)
                    break MISSING_BLOCK_LABEL_172;
                qname;
                if(qname != null)
                    break MISSING_BLOCK_LABEL_116;
                JVM INSTR pop ;
                if("xmlns" != null)
                    break MISSING_BLOCK_LABEL_172;
                break MISSING_BLOCK_LABEL_124;
                "xmlns";
                equals();
                JVM INSTR ifeq 172;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_124;
_L4:
                break MISSING_BLOCK_LABEL_172;
                String arg = pre != null ? key : null;
                scpe$1.elem = new NamespaceBinding(arg, nullIfEmpty$1(value), (NamespaceBinding)scpe$1.elem);
                break MISSING_BLOCK_LABEL_216;
                m$1.elem = (MetaData)Attribute$.MODULE$.apply(Option$.MODULE$.apply(pre), key, Text$.MODULE$.apply(value), (MetaData)m$1.elem);
                return;
                throw new MatchError(tuple2_1);
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            private final String nullIfEmpty$1(String s)
            {
                s;
                if(s != null) goto _L2; else goto _L1
_L1:
                JVM INSTR pop ;
                if("" == null) goto _L4; else goto _L3
_L2:
                "";
                equals();
                JVM INSTR ifeq 26;
                   goto _L4 _L3
_L4:
                null;
                  goto _L5
_L3:
                s;
_L5:
                return;
            }

            public static final long serialVersionUID = 0L;
            private final FactoryAdapter $outer;
            private final Attributes attributes$1;
            private final ObjectRef m$1;
            private final ObjectRef scpe$1;

            public 
            {
                if(FactoryAdapter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = FactoryAdapter.this;
                    this.attributes$1 = attributes$1;
                    this.m$1 = m$1;
                    this.scpe$1 = scpe$1;
                    super();
                    return;
                }
            }
        }
;
        range = range1;
        if(range1.validateRangeBoundaries(serializable))
        {
            int i1 = range.start();
            int terminal1 = range.terminalElement();
            int step1 = range.step();
            for(; i1 != terminal1; i1 += step1)
                serializable.apply$mcVI$sp(i1);

        }
        scopeStack().push((NamespaceBinding)scpe.elem);
        attribStack().push((MetaData)m.elem);
    }

    public void captureText()
    {
        Object _tmp = !capture() || buffer().length() <= 0 ? BoxedUnit.UNIT : hStack().push(createText(buffer().toString()));
        buffer().clear();
    }

    public void endElement(String uri, String _localName, String qname)
    {
        captureText();
        MetaData metaData = (MetaData)attribStack().pop();
        Serializable serializable = new Serializable() {

            public final Node apply()
            {
                return (Node)$outer.hStack().pop();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final FactoryAdapter $outer;

            public 
            {
                if(FactoryAdapter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = FactoryAdapter.this;
                    super();
                    return;
                }
            }
        }
;
        Iterator$ iterator$ = Iterator$.MODULE$;
        List v = (new scala.collection.Iterator..anon._cls9(serializable)).takeWhile(new Serializable() {

            public final boolean apply(Node x$3)
            {
                return x$3 != null;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Node)v1));
            }

            public static final long serialVersionUID = 0L;

        }
).toList().reverse();
        Tuple2 tuple2_1 = scala$xml$parsing$FactoryAdapter$$splitName(qname);
        if(tuple2_1 != null)
        {
            Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
            String pre = (String)tuple2._1();
            String localName = (String)tuple2._2();
            NamespaceBinding scp = (NamespaceBinding)scopeStack().pop();
            rootElem_$eq(createNode(pre, localName, metaData, scp, v));
            hStack().push(rootElem());
            curTag_$eq((String)tagStack().pop());
            capture_$eq(curTag() != null && nodeContainsText(curTag()));
            return;
        } else
        {
            throw new MatchError(tuple2_1);
        }
    }

    public void processingInstruction(String target, String data)
    {
        hStack().pushAll(createProcInstr(target, data));
    }

    public FactoryAdapter()
    {
        scala.xml.factory.XMLLoader.class.$init$(this);
        rootElem = null;
        scopeStack = new Stack();
        curTag = null;
        capture = false;
    }

    private Node rootElem;
    private final StringBuilder buffer = new StringBuilder();
    private final Stack attribStack = new Stack();
    private final Stack hStack = new Stack();
    private final Stack tagStack = new Stack();
    private Stack scopeStack;
    private String curTag;
    private boolean capture;
    private final boolean normalizeWhitespace = false;
}
