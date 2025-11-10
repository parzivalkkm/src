// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEventReader.scala

package scala.xml.pull;

import java.util.concurrent.LinkedBlockingQueue;
import scala.*;
import scala.collection.*;
import scala.collection.immutable.List;
import scala.collection.mutable.StringBuilder;
import scala.io.Source;
import scala.runtime.*;
import scala.xml.*;
import scala.xml.dtd.DTD;
import scala.xml.dtd.ExternalID;
import scala.xml.parsing.*;

// Referenced classes of package scala.xml.pull:
//            ProducerConsumerIterator, XMLEvent, EvElemStart, EvElemEnd, 
//            EvProcInstr, EvComment, EvEntityRef, EvText

public class XMLEventReader extends AbstractIterator
    implements ProducerConsumerIterator
{
    public class POISON.
        implements XMLEvent, Product, Serializable
    {

        public String productPrefix()
        {
            return "POISON";
        }

        public int productArity()
        {
            return 0;
        }

        public Object productElement(int x$1)
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof POISON.;
        }

        public int hashCode()
        {
            return 0x8cff6308;
        }

        public String toString()
        {
            return "POISON";
        }

        private Object readResolve()
        {
            return $outer.POISON();
        }

        private final XMLEventReader $outer;

        public POISON.()
        {
            if(XMLEventReader.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = XMLEventReader.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class Parser extends MarkupHandler
        implements MarkupParser, ExternalSources, Runnable
    {

        public Source externalSource(String systemId)
        {
            return scala.xml.parsing.ExternalSources.class.externalSource(this, systemId);
        }

        public Source curInput()
        {
            return curInput;
        }

        public void curInput_$eq(Source x$1)
        {
            curInput = x$1;
        }

        public MarkupHandler scala$xml$parsing$MarkupParser$$handle()
        {
            return scala$xml$parsing$MarkupParser$$handle;
        }

        public List inpStack()
        {
            return inpStack;
        }

        public void inpStack_$eq(List x$1)
        {
            inpStack = x$1;
        }

        public int pos()
        {
            return pos;
        }

        public void pos_$eq(int x$1)
        {
            pos = x$1;
        }

        public int extIndex()
        {
            return extIndex;
        }

        public void extIndex_$eq(int x$1)
        {
            extIndex = x$1;
        }

        public int tmppos()
        {
            return tmppos;
        }

        public void tmppos_$eq(int x$1)
        {
            tmppos = x$1;
        }

        public boolean nextChNeeded()
        {
            return nextChNeeded;
        }

        public void nextChNeeded_$eq(boolean x$1)
        {
            nextChNeeded = x$1;
        }

        public boolean reachedEof()
        {
            return reachedEof;
        }

        public void reachedEof_$eq(boolean x$1)
        {
            reachedEof = x$1;
        }

        public char lastChRead()
        {
            return lastChRead;
        }

        public void lastChRead_$eq(char x$1)
        {
            lastChRead = x$1;
        }

        public StringBuilder cbuf()
        {
            return cbuf;
        }

        public DTD dtd()
        {
            return dtd;
        }

        public void dtd_$eq(DTD x$1)
        {
            dtd = x$1;
        }

        public Document doc()
        {
            return doc;
        }

        public void doc_$eq(Document x$1)
        {
            doc = x$1;
        }

        public void scala$xml$parsing$MarkupParser$_setter_$scala$xml$parsing$MarkupParser$$handle_$eq(MarkupHandler x$1)
        {
            scala$xml$parsing$MarkupParser$$handle = x$1;
        }

        public void scala$xml$parsing$MarkupParser$_setter_$cbuf_$eq(StringBuilder x$1)
        {
            cbuf = x$1;
        }

        public Nothing$ truncatedError(String msg)
        {
            return scala.xml.parsing.MarkupParser.class.truncatedError(this, msg);
        }

        public Nothing$ errorNoEnd(String tag)
        {
            return scala.xml.parsing.MarkupParser.class.errorNoEnd(this, tag);
        }

        public void xHandleError(char that, String msg)
        {
            scala.xml.parsing.MarkupParser.class.xHandleError(this, that, msg);
        }

        public BufferedIterator lookahead()
        {
            return scala.xml.parsing.MarkupParser.class.lookahead(this);
        }

        public char ch()
        {
            return scala.xml.parsing.MarkupParser.class.ch(this);
        }

        public boolean eof()
        {
            return scala.xml.parsing.MarkupParser.class.eof(this);
        }

        public MetaData xmlProcInstr()
        {
            return scala.xml.parsing.MarkupParser.class.xmlProcInstr(this);
        }

        public Tuple3 prolog()
        {
            return scala.xml.parsing.MarkupParser.class.prolog(this);
        }

        public Tuple2 textDecl()
        {
            return scala.xml.parsing.MarkupParser.class.textDecl(this);
        }

        public Document document()
        {
            return scala.xml.parsing.MarkupParser.class.document(this);
        }

        public StringBuilder putChar(char c)
        {
            return scala.xml.parsing.MarkupParser.class.putChar(this, c);
        }

        public MarkupHandler initialize()
        {
            return scala.xml.parsing.MarkupParser.class.initialize(this);
        }

        public char ch_returning_nextch()
        {
            return scala.xml.parsing.MarkupParser.class.ch_returning_nextch(this);
        }

        public Tuple2 mkAttributes(String name, NamespaceBinding pscope)
        {
            return scala.xml.parsing.MarkupParser.class.mkAttributes(this, name, pscope);
        }

        public NodeSeq mkProcInstr(int position, String name, String text)
        {
            return scala.xml.parsing.MarkupParser.class.mkProcInstr(this, position, name, text);
        }

        public void nextch()
        {
            scala.xml.parsing.MarkupParser.class.nextch(this);
        }

        public Tuple2 xAttributes(NamespaceBinding pscope)
        {
            return scala.xml.parsing.MarkupParser.class.xAttributes(this, pscope);
        }

        public String xEntityValue()
        {
            return scala.xml.parsing.MarkupParser.class.xEntityValue(this);
        }

        public NodeSeq xCharData()
        {
            return scala.xml.parsing.MarkupParser.class.xCharData(this);
        }

        public NodeSeq xComment()
        {
            return scala.xml.parsing.MarkupParser.class.xComment(this);
        }

        public void appendText(int pos, NodeBuffer ts, String txt)
        {
            scala.xml.parsing.MarkupParser.class.appendText(this, pos, ts, txt);
        }

        public void content1(NamespaceBinding pscope, NodeBuffer ts)
        {
            scala.xml.parsing.MarkupParser.class.content1(this, pscope, ts);
        }

        public NodeSeq content(NamespaceBinding pscope)
        {
            return scala.xml.parsing.MarkupParser.class.content(this, pscope);
        }

        public ExternalID externalID()
        {
            return scala.xml.parsing.MarkupParser.class.externalID(this);
        }

        public void parseDTD()
        {
            scala.xml.parsing.MarkupParser.class.parseDTD(this);
        }

        public NodeSeq element(NamespaceBinding pscope)
        {
            return scala.xml.parsing.MarkupParser.class.element(this, pscope);
        }

        public NodeSeq element1(NamespaceBinding pscope)
        {
            return scala.xml.parsing.MarkupParser.class.element1(this, pscope);
        }

        public String systemLiteral()
        {
            return scala.xml.parsing.MarkupParser.class.systemLiteral(this);
        }

        public String pubidLiteral()
        {
            return scala.xml.parsing.MarkupParser.class.pubidLiteral(this);
        }

        public void extSubset()
        {
            scala.xml.parsing.MarkupParser.class.extSubset(this);
        }

        public Object markupDecl1()
        {
            return scala.xml.parsing.MarkupParser.class.markupDecl1(this);
        }

        public void markupDecl()
        {
            scala.xml.parsing.MarkupParser.class.markupDecl(this);
        }

        public void intSubset()
        {
            scala.xml.parsing.MarkupParser.class.intSubset(this);
        }

        public void elementDecl()
        {
            scala.xml.parsing.MarkupParser.class.elementDecl(this);
        }

        public void attrDecl()
        {
            scala.xml.parsing.MarkupParser.class.attrDecl(this);
        }

        public void entityDecl()
        {
            scala.xml.parsing.MarkupParser.class.entityDecl(this);
        }

        public void notationDecl()
        {
            scala.xml.parsing.MarkupParser.class.notationDecl(this);
        }

        public void reportSyntaxError(int pos, String str)
        {
            scala.xml.parsing.MarkupParser.class.reportSyntaxError(this, pos, str);
        }

        public void reportSyntaxError(String str)
        {
            scala.xml.parsing.MarkupParser.class.reportSyntaxError(this, str);
        }

        public void reportValidationError(int pos, String str)
        {
            scala.xml.parsing.MarkupParser.class.reportValidationError(this, pos, str);
        }

        public void push(String entityName)
        {
            scala.xml.parsing.MarkupParser.class.push(this, entityName);
        }

        public void pushExternal(String systemId)
        {
            scala.xml.parsing.MarkupParser.class.pushExternal(this, systemId);
        }

        public void pop()
        {
            scala.xml.parsing.MarkupParser.class.pop(this);
        }

        public Nothing$ unreachable()
        {
            return scala.xml.parsing.MarkupParserCommon.class.unreachable(this);
        }

        public Tuple2 xTag(Object pscope)
        {
            return scala.xml.parsing.MarkupParserCommon.class.xTag(this, pscope);
        }

        public Object xProcInstr()
        {
            return scala.xml.parsing.MarkupParserCommon.class.xProcInstr(this);
        }

        public String xAttributeValue(char endCh)
        {
            return scala.xml.parsing.MarkupParserCommon.class.xAttributeValue(this, endCh);
        }

        public String xAttributeValue()
        {
            return scala.xml.parsing.MarkupParserCommon.class.xAttributeValue(this);
        }

        public void xEndTag(String startName)
        {
            scala.xml.parsing.MarkupParserCommon.class.xEndTag(this, startName);
        }

        public String xName()
        {
            return scala.xml.parsing.MarkupParserCommon.class.xName(this);
        }

        public String xCharRef(Function0 ch, Function0 nextch)
        {
            return scala.xml.parsing.MarkupParserCommon.class.xCharRef(this, ch, nextch);
        }

        public String xCharRef(Iterator it)
        {
            return scala.xml.parsing.MarkupParserCommon.class.xCharRef(this, it);
        }

        public String xCharRef()
        {
            return scala.xml.parsing.MarkupParserCommon.class.xCharRef(this);
        }

        public Object errorAndResult(String msg, Object x)
        {
            return scala.xml.parsing.MarkupParserCommon.class.errorAndResult(this, msg, x);
        }

        public void xToken(char that)
        {
            scala.xml.parsing.MarkupParserCommon.class.xToken(this, that);
        }

        public void xToken(Seq that)
        {
            scala.xml.parsing.MarkupParserCommon.class.xToken(this, that);
        }

        public void xEQ()
        {
            scala.xml.parsing.MarkupParserCommon.class.xEQ(this);
        }

        public void xSpaceOpt()
        {
            scala.xml.parsing.MarkupParserCommon.class.xSpaceOpt(this);
        }

        public void xSpace()
        {
            scala.xml.parsing.MarkupParserCommon.class.xSpace(this);
        }

        public Object returning(Object x, Function1 f)
        {
            return scala.xml.parsing.MarkupParserCommon.class.returning(this, x, f);
        }

        public Object saving(Object getter, Function1 setter, Function0 body)
        {
            return scala.xml.parsing.MarkupParserCommon.class.saving(this, getter, setter, body);
        }

        public Object xTakeUntil(Function2 handler, Function0 positioner, String until)
        {
            return scala.xml.parsing.MarkupParserCommon.class.xTakeUntil(this, handler, positioner, until);
        }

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

        public Source input()
        {
            return input;
        }

        public boolean preserveWS()
        {
            return preserveWS;
        }

        private int level()
        {
            return level;
        }

        private void level_$eq(int x$1)
        {
            level = x$1;
        }

        public NodeSeq setEvent(Seq es)
        {
            es.foreach(new Serializable() {

                public final void apply(XMLEvent x)
                {
                    $outer.outer().produce(x);
                }

                public final volatile Object apply(Object v1)
                {
                    apply((XMLEvent)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        super();
                        return;
                    }
                }
            }
);
            return NodeSeq$.MODULE$.Empty();
        }

        public void elemStart(int pos, String pre, String label, MetaData attrs, NamespaceBinding scope)
        {
            level_$eq(level() + 1);
            setEvent(Predef$.MODULE$.wrapRefArray((Object[])(new XMLEvent[] {
                new EvElemStart(pre, label, attrs, scope)
            })));
        }

        public void elemEnd(int pos, String pre, String label)
        {
            setEvent(Predef$.MODULE$.wrapRefArray((Object[])(new XMLEvent[] {
                new EvElemEnd(pre, label)
            })));
            level_$eq(level() - 1);
        }

        private boolean ignoreWritten()
        {
            return ignoreWritten;
        }

        private void ignoreWritten_$eq(boolean x$1)
        {
            ignoreWritten = x$1;
        }

        public final NodeSeq elem(int pos, String pre, String label, MetaData attrs, NamespaceBinding pscope, boolean empty, NodeSeq nodes)
        {
            if(level() != 1 || ignoreWritten()) goto _L2; else goto _L1
_L1:
            ignoreWritten_$eq(true);
            new Elem(null, "ignore", Null$.MODULE$, Predef$.MODULE$.$scope(), true, Predef$.MODULE$.wrapRefArray((Object[])new Node[0]));
              goto _L3
_L2:
            NodeSeq$.MODULE$.Empty();
_L3:
            return;
        }

        public NodeSeq procInstr(int pos, String target, String txt)
        {
            return setEvent(Predef$.MODULE$.wrapRefArray((Object[])(new XMLEvent[] {
                new EvProcInstr(target, txt)
            })));
        }

        public NodeSeq comment(int pos, String txt)
        {
            return setEvent(Predef$.MODULE$.wrapRefArray((Object[])(new XMLEvent[] {
                new EvComment(txt)
            })));
        }

        public NodeSeq entityRef(int pos, String n)
        {
            return setEvent(Predef$.MODULE$.wrapRefArray((Object[])(new XMLEvent[] {
                new EvEntityRef(n)
            })));
        }

        public NodeSeq text(int pos, String txt)
        {
            return setEvent(Predef$.MODULE$.wrapRefArray((Object[])(new XMLEvent[] {
                new EvText(txt)
            })));
        }

        public void run()
        {
            curInput_$eq(input());
            scala$xml$pull$XMLEventReader$Parser$$$outer().interruptibly(new Serializable() {

                public final Document apply()
                {
                    return ((MarkupParser)$outer.initialize()).document();
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final Parser $outer;

                public 
                {
                    if(Parser.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Parser.this;
                        super();
                        return;
                    }
                }
            }
);
            setEvent(Predef$.MODULE$.wrapRefArray((Object[])(new XMLEvent[] {
                scala$xml$pull$XMLEventReader$Parser$$$outer().POISON()
            })));
        }

        public XMLEventReader scala$xml$pull$XMLEventReader$Parser$$$outer()
        {
            return $outer;
        }

        public volatile Object mkProcInstr(Object position, String name, String text)
        {
            return mkProcInstr(BoxesRunTime.unboxToInt(position), name, text);
        }

        public volatile Object mkAttributes(String name, Object pscope)
        {
            return mkAttributes(name, (NamespaceBinding)pscope);
        }

        public volatile void tmppos_$eq(Object x$1)
        {
            tmppos_$eq(BoxesRunTime.unboxToInt(x$1));
        }

        public volatile Object tmppos()
        {
            return BoxesRunTime.boxToInteger(tmppos());
        }

        private final Source input;
        private final boolean preserveWS;
        private int level;
        private boolean ignoreWritten;
        public final XMLEventReader $outer;
        private Source curInput;
        private final MarkupHandler scala$xml$parsing$MarkupParser$$handle;
        private List inpStack;
        private int pos;
        private int extIndex;
        private int tmppos;
        private boolean nextChNeeded;
        private boolean reachedEof;
        private char lastChRead;
        private final StringBuilder cbuf;
        private DTD dtd;
        private Document doc;

        public Parser(Source input)
        {
            this.input = input;
            if(XMLEventReader.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = XMLEventReader.this;
                super();
                scala.xml.parsing.TokenTests.class.$init$(this);
                scala.xml.parsing.MarkupParserCommon.class.$init$(this);
                scala.xml.parsing.MarkupParser.class.$init$(this);
                scala.xml.parsing.ExternalSources.class.$init$(this);
                preserveWS = XMLEventReader.this.preserveWS();
                level = 0;
                ignoreWritten = false;
                return;
            }
        }
    }


    private POISON. POISON$lzycompute()
    {
        XMLEventReader xmleventreader = this;
        JVM INSTR monitorenter ;
        if(POISON$module == null)
            POISON$module = new POISON.();
        this;
        JVM INSTR monitorexit ;
        return POISON$module;
        xmleventreader;
        JVM INSTR monitorexit ;
        throw ;
    }

    private LinkedBlockingQueue scala$xml$pull$ProducerConsumerIterator$$queue$lzycompute()
    {
        XMLEventReader xmleventreader = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            scala$xml$pull$ProducerConsumerIterator$$queue = ProducerConsumerIterator.class.scala$xml$pull$ProducerConsumerIterator$$queue(this);
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return scala$xml$pull$ProducerConsumerIterator$$queue;
        xmleventreader;
        JVM INSTR monitorexit ;
        throw ;
    }

    public LinkedBlockingQueue scala$xml$pull$ProducerConsumerIterator$$queue()
    {
        return bitmap$0 ? scala$xml$pull$ProducerConsumerIterator$$queue : scala$xml$pull$ProducerConsumerIterator$$queue$lzycompute();
    }

    public void scala$xml$pull$ProducerConsumerIterator$_setter_$MaxQueueSize_$eq(int i)
    {
    }

    public Object scala$xml$pull$ProducerConsumerIterator$$buffer()
    {
        return scala$xml$pull$ProducerConsumerIterator$$buffer;
    }

    public void scala$xml$pull$ProducerConsumerIterator$$buffer_$eq(Object x$1)
    {
        scala$xml$pull$ProducerConsumerIterator$$buffer = x$1;
    }

    public Option interruptibly(Function0 body)
    {
        return ProducerConsumerIterator.class.interruptibly(this, body);
    }

    public void produce(Object x)
    {
        ProducerConsumerIterator.class.produce(this, x);
    }

    public boolean hasNext()
    {
        return ProducerConsumerIterator.class.hasNext(this);
    }

    public Object next()
    {
        return ProducerConsumerIterator.class.next(this);
    }

    public boolean available()
    {
        return ProducerConsumerIterator.class.available(this);
    }

    public boolean preserveWS()
    {
        return preserveWS;
    }

    public int MaxQueueSize()
    {
        return MaxQueueSize;
    }

    public POISON. POISON()
    {
        return POISON$module != null ? POISON$module : POISON$lzycompute();
    }

    public POISON. EndOfStream()
    {
        return EndOfStream;
    }

    public void stop()
    {
        produce(POISON());
        parserThread.interrupt();
    }

    public volatile Object EndOfStream()
    {
        return EndOfStream();
    }

    public XMLEventReader(Source src)
    {
        ProducerConsumerIterator.class.$init$(this);
        parser = new Parser(src);
        parserThread = new Thread(parser, "XMLEventReader");
        parserThread.start();
    }

    private final boolean preserveWS = true;
    private final int MaxQueueSize = 1000;
    private final POISON. EndOfStream = POISON();
    private final Parser parser;
    private final Thread parserThread;
    private volatile POISON. POISON$module;
    private final LinkedBlockingQueue scala$xml$pull$ProducerConsumerIterator$$queue;
    private Object scala$xml$pull$ProducerConsumerIterator$$buffer;
    private volatile boolean bitmap$0;
}
