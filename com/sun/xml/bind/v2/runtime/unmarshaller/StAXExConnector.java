// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXExConnector.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import javax.xml.stream.XMLStreamException;
import org.jvnet.staxex.Base64Data;
import org.jvnet.staxex.XMLStreamReaderEx;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            StAXStreamConnector, Base64Data, XmlVisitor

final class StAXExConnector extends StAXStreamConnector
{

    public StAXExConnector(XMLStreamReaderEx in, XmlVisitor visitor)
    {
        super(in, visitor);
        this.in = in;
    }

    protected void handleCharacters()
        throws XMLStreamException, SAXException
    {
        if(predictor.expectText())
        {
            CharSequence pcdata = in.getPCDATA();
            if(pcdata instanceof Base64Data)
            {
                Base64Data bd = (Base64Data)pcdata;
                com.sun.xml.bind.v2.runtime.unmarshaller.Base64Data binary = new com.sun.xml.bind.v2.runtime.unmarshaller.Base64Data();
                if(!bd.hasData())
                    binary.set(bd.getDataHandler());
                else
                    binary.set(bd.get(), bd.getDataLen(), bd.getMimeType());
                visitor.text(binary);
                textReported = true;
            } else
            {
                buffer.append(pcdata);
            }
        }
    }

    private final XMLStreamReaderEx in;
}
