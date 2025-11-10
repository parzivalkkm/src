// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform.sax;

import javax.xml.transform.Result;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

public class SAXResult
    implements Result
{

    public SAXResult()
    {
    }

    public SAXResult(ContentHandler contenthandler)
    {
        setHandler(contenthandler);
    }

    public void setHandler(ContentHandler contenthandler)
    {
        handler = contenthandler;
    }

    public ContentHandler getHandler()
    {
        return handler;
    }

    public void setLexicalHandler(LexicalHandler lexicalhandler)
    {
        lexhandler = lexicalhandler;
    }

    public LexicalHandler getLexicalHandler()
    {
        return lexhandler;
    }

    public void setSystemId(String s)
    {
        systemId = s;
    }

    public String getSystemId()
    {
        return systemId;
    }

    public static final String FEATURE = "http://javax.xml.transform.sax.SAXResult/feature";
    private ContentHandler handler;
    private LexicalHandler lexhandler;
    private String systemId;
}
