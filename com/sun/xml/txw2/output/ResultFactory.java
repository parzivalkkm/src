// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResultFactory.java

package com.sun.xml.txw2.output;

import javax.xml.transform.Result;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.stream.StreamResult;

// Referenced classes of package com.sun.xml.txw2.output:
//            SaxSerializer, DomSerializer, StreamSerializer, TXWResult, 
//            TXWSerializer, XmlSerializer

public abstract class ResultFactory
{

    private ResultFactory()
    {
    }

    public static XmlSerializer createSerializer(Result result)
    {
        if(result instanceof SAXResult)
            return new SaxSerializer((SAXResult)result);
        if(result instanceof DOMResult)
            return new DomSerializer((DOMResult)result);
        if(result instanceof StreamResult)
            return new StreamSerializer((StreamResult)result);
        if(result instanceof TXWResult)
            return new TXWSerializer(((TXWResult)result).getWriter());
        else
            throw new UnsupportedOperationException((new StringBuilder()).append("Unsupported Result type: ").append(result.getClass().getName()).toString());
    }
}
