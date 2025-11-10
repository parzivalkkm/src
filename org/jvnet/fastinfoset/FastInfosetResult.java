// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastInfosetResult.java

package org.jvnet.fastinfoset;

import com.sun.xml.fastinfoset.sax.SAXDocumentSerializer;
import java.io.OutputStream;
import javax.xml.transform.sax.SAXResult;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

public class FastInfosetResult extends SAXResult
{

    public FastInfosetResult(OutputStream outputStream)
    {
        _outputStream = outputStream;
    }

    public ContentHandler getHandler()
    {
        ContentHandler handler = super.getHandler();
        if(handler == null)
        {
            handler = new SAXDocumentSerializer();
            setHandler(handler);
        }
        ((SAXDocumentSerializer)handler).setOutputStream(_outputStream);
        return handler;
    }

    public LexicalHandler getLexicalHandler()
    {
        return (LexicalHandler)getHandler();
    }

    public OutputStream getOutputStream()
    {
        return _outputStream;
    }

    public void setOutputStream(OutputStream outputStream)
    {
        _outputStream = outputStream;
    }

    OutputStream _outputStream;
}
