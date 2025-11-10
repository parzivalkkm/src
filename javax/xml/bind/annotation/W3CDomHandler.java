// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   W3CDomHandler.java

package javax.xml.bind.annotation;

import javax.xml.bind.ValidationEventHandler;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;
import org.w3c.dom.*;

// Referenced classes of package javax.xml.bind.annotation:
//            DomHandler

public class W3CDomHandler
    implements DomHandler
{

    public W3CDomHandler()
    {
        builder = null;
    }

    public W3CDomHandler(DocumentBuilder builder)
    {
        if(builder == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            this.builder = builder;
            return;
        }
    }

    public DocumentBuilder getBuilder()
    {
        return builder;
    }

    public void setBuilder(DocumentBuilder builder)
    {
        this.builder = builder;
    }

    public DOMResult createUnmarshaller(ValidationEventHandler errorHandler)
    {
        if(builder == null)
            return new DOMResult();
        else
            return new DOMResult(builder.newDocument());
    }

    public Element getElement(DOMResult r)
    {
        Node n = r.getNode();
        if(n instanceof Document)
            return ((Document)n).getDocumentElement();
        if(n instanceof Element)
            return (Element)n;
        if(n instanceof DocumentFragment)
            return (Element)n.getChildNodes().item(0);
        else
            throw new IllegalStateException(n.toString());
    }

    public Source marshal(Element element, ValidationEventHandler errorHandler)
    {
        return new DOMSource(element);
    }

    public volatile Source marshal(Object obj, ValidationEventHandler validationeventhandler)
    {
        return marshal((Element)obj, validationeventhandler);
    }

    public volatile Object getElement(Result result)
    {
        return getElement((DOMResult)result);
    }

    public volatile Result createUnmarshaller(ValidationEventHandler validationeventhandler)
    {
        return createUnmarshaller(validationeventhandler);
    }

    private DocumentBuilder builder;
}
