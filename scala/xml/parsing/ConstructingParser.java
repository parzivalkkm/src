// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructingParser.scala

package scala.xml.parsing;

import java.io.File;
import scala.*;
import scala.collection.*;
import scala.collection.immutable.List;
import scala.collection.mutable.StringBuilder;
import scala.io.Source;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.xml.*;
import scala.xml.dtd.DTD;
import scala.xml.dtd.ExternalID;

// Referenced classes of package scala.xml.parsing:
//            ConstructingHandler, ExternalSources, MarkupParser, ConstructingParser$, 
//            MarkupHandler

public class ConstructingParser extends ConstructingHandler
    implements ExternalSources, MarkupParser
{

    public static ConstructingParser fromSource(Source source, boolean flag)
    {
        return ConstructingParser$.MODULE$.fromSource(source, flag);
    }

    public static ConstructingParser fromFile(File file, boolean flag)
    {
        return ConstructingParser$.MODULE$.fromFile(file, flag);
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
        return MarkupParser.class.truncatedError(this, msg);
    }

    public Nothing$ errorNoEnd(String tag)
    {
        return MarkupParser.class.errorNoEnd(this, tag);
    }

    public void xHandleError(char that, String msg)
    {
        MarkupParser.class.xHandleError(this, that, msg);
    }

    public BufferedIterator lookahead()
    {
        return MarkupParser.class.lookahead(this);
    }

    public char ch()
    {
        return MarkupParser.class.ch(this);
    }

    public boolean eof()
    {
        return MarkupParser.class.eof(this);
    }

    public MetaData xmlProcInstr()
    {
        return MarkupParser.class.xmlProcInstr(this);
    }

    public Tuple3 prolog()
    {
        return MarkupParser.class.prolog(this);
    }

    public Tuple2 textDecl()
    {
        return MarkupParser.class.textDecl(this);
    }

    public Document document()
    {
        return MarkupParser.class.document(this);
    }

    public StringBuilder putChar(char c)
    {
        return MarkupParser.class.putChar(this, c);
    }

    public MarkupHandler initialize()
    {
        return MarkupParser.class.initialize(this);
    }

    public char ch_returning_nextch()
    {
        return MarkupParser.class.ch_returning_nextch(this);
    }

    public Tuple2 mkAttributes(String name, NamespaceBinding pscope)
    {
        return MarkupParser.class.mkAttributes(this, name, pscope);
    }

    public NodeSeq mkProcInstr(int position, String name, String text)
    {
        return MarkupParser.class.mkProcInstr(this, position, name, text);
    }

    public void nextch()
    {
        MarkupParser.class.nextch(this);
    }

    public Tuple2 xAttributes(NamespaceBinding pscope)
    {
        return MarkupParser.class.xAttributes(this, pscope);
    }

    public String xEntityValue()
    {
        return MarkupParser.class.xEntityValue(this);
    }

    public NodeSeq xCharData()
    {
        return MarkupParser.class.xCharData(this);
    }

    public NodeSeq xComment()
    {
        return MarkupParser.class.xComment(this);
    }

    public void appendText(int pos, NodeBuffer ts, String txt)
    {
        MarkupParser.class.appendText(this, pos, ts, txt);
    }

    public void content1(NamespaceBinding pscope, NodeBuffer ts)
    {
        MarkupParser.class.content1(this, pscope, ts);
    }

    public NodeSeq content(NamespaceBinding pscope)
    {
        return MarkupParser.class.content(this, pscope);
    }

    public ExternalID externalID()
    {
        return MarkupParser.class.externalID(this);
    }

    public void parseDTD()
    {
        MarkupParser.class.parseDTD(this);
    }

    public NodeSeq element(NamespaceBinding pscope)
    {
        return MarkupParser.class.element(this, pscope);
    }

    public NodeSeq element1(NamespaceBinding pscope)
    {
        return MarkupParser.class.element1(this, pscope);
    }

    public String systemLiteral()
    {
        return MarkupParser.class.systemLiteral(this);
    }

    public String pubidLiteral()
    {
        return MarkupParser.class.pubidLiteral(this);
    }

    public void extSubset()
    {
        MarkupParser.class.extSubset(this);
    }

    public Object markupDecl1()
    {
        return MarkupParser.class.markupDecl1(this);
    }

    public void markupDecl()
    {
        MarkupParser.class.markupDecl(this);
    }

    public void intSubset()
    {
        MarkupParser.class.intSubset(this);
    }

    public void elementDecl()
    {
        MarkupParser.class.elementDecl(this);
    }

    public void attrDecl()
    {
        MarkupParser.class.attrDecl(this);
    }

    public void entityDecl()
    {
        MarkupParser.class.entityDecl(this);
    }

    public void notationDecl()
    {
        MarkupParser.class.notationDecl(this);
    }

    public void reportSyntaxError(int pos, String str)
    {
        MarkupParser.class.reportSyntaxError(this, pos, str);
    }

    public void reportSyntaxError(String str)
    {
        MarkupParser.class.reportSyntaxError(this, str);
    }

    public void reportValidationError(int pos, String str)
    {
        MarkupParser.class.reportValidationError(this, pos, str);
    }

    public void push(String entityName)
    {
        MarkupParser.class.push(this, entityName);
    }

    public void pushExternal(String systemId)
    {
        MarkupParser.class.pushExternal(this, systemId);
    }

    public void pop()
    {
        MarkupParser.class.pop(this);
    }

    public Nothing$ unreachable()
    {
        return MarkupParserCommon.class.unreachable(this);
    }

    public Tuple2 xTag(Object pscope)
    {
        return MarkupParserCommon.class.xTag(this, pscope);
    }

    public Object xProcInstr()
    {
        return MarkupParserCommon.class.xProcInstr(this);
    }

    public String xAttributeValue(char endCh)
    {
        return MarkupParserCommon.class.xAttributeValue(this, endCh);
    }

    public String xAttributeValue()
    {
        return MarkupParserCommon.class.xAttributeValue(this);
    }

    public void xEndTag(String startName)
    {
        MarkupParserCommon.class.xEndTag(this, startName);
    }

    public String xName()
    {
        return MarkupParserCommon.class.xName(this);
    }

    public String xCharRef(Function0 ch, Function0 nextch)
    {
        return MarkupParserCommon.class.xCharRef(this, ch, nextch);
    }

    public String xCharRef(Iterator it)
    {
        return MarkupParserCommon.class.xCharRef(this, it);
    }

    public String xCharRef()
    {
        return MarkupParserCommon.class.xCharRef(this);
    }

    public Object errorAndResult(String msg, Object x)
    {
        return MarkupParserCommon.class.errorAndResult(this, msg, x);
    }

    public void xToken(char that)
    {
        MarkupParserCommon.class.xToken(this, that);
    }

    public void xToken(Seq that)
    {
        MarkupParserCommon.class.xToken(this, that);
    }

    public void xEQ()
    {
        MarkupParserCommon.class.xEQ(this);
    }

    public void xSpaceOpt()
    {
        MarkupParserCommon.class.xSpaceOpt(this);
    }

    public void xSpace()
    {
        MarkupParserCommon.class.xSpace(this);
    }

    public Object returning(Object x, Function1 f)
    {
        return MarkupParserCommon.class.returning(this, x, f);
    }

    public Object saving(Object getter, Function1 setter, Function0 body)
    {
        return MarkupParserCommon.class.saving(this, getter, setter, body);
    }

    public Object xTakeUntil(Function2 handler, Function0 positioner, String until)
    {
        return MarkupParserCommon.class.xTakeUntil(this, handler, positioner, until);
    }

    public final boolean isSpace(char ch)
    {
        return TokenTests.class.isSpace(this, ch);
    }

    public final boolean isSpace(Seq cs)
    {
        return TokenTests.class.isSpace(this, cs);
    }

    public boolean isAlpha(char c)
    {
        return TokenTests.class.isAlpha(this, c);
    }

    public boolean isAlphaDigit(char c)
    {
        return TokenTests.class.isAlphaDigit(this, c);
    }

    public boolean isNameChar(char ch)
    {
        return TokenTests.class.isNameChar(this, ch);
    }

    public boolean isNameStart(char ch)
    {
        return TokenTests.class.isNameStart(this, ch);
    }

    public boolean isName(String s)
    {
        return TokenTests.class.isName(this, s);
    }

    public boolean isPubIDChar(char ch)
    {
        return TokenTests.class.isPubIDChar(this, ch);
    }

    public boolean isValidIANAEncoding(Seq ianaEncoding)
    {
        return TokenTests.class.isValidIANAEncoding(this, ianaEncoding);
    }

    public boolean checkSysID(String s)
    {
        return TokenTests.class.checkSysID(this, s);
    }

    public boolean checkPubID(String s)
    {
        return TokenTests.class.checkPubID(this, s);
    }

    public Source externalSource(String systemId)
    {
        return ExternalSources.class.externalSource(this, systemId);
    }

    public Source input()
    {
        return input;
    }

    public boolean preserveWS()
    {
        return preserveWS;
    }

    public void log(String s)
    {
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

    public ConstructingParser(Source input, boolean preserveWS)
    {
        this.input = input;
        this.preserveWS = preserveWS;
        super();
        ExternalSources.class.$init$(this);
        TokenTests.class.$init$(this);
        MarkupParserCommon.class.$init$(this);
        MarkupParser.class.$init$(this);
    }

    private final Source input;
    private final boolean preserveWS;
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
}
