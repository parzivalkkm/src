// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXExStreamWriterOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.marshaller.NoEscapeHandler;
import com.sun.xml.bind.v2.runtime.unmarshaller.Base64Data;
import javax.xml.stream.XMLStreamException;
import org.jvnet.staxex.XMLStreamWriterEx;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XMLStreamWriterOutput, Pcdata

public final class StAXExStreamWriterOutput extends XMLStreamWriterOutput
{

    public StAXExStreamWriterOutput(XMLStreamWriterEx out)
    {
        super(out, NoEscapeHandler.theInstance);
        this.out = out;
    }

    public void text(Pcdata value, boolean needsSeparatingWhitespace)
        throws XMLStreamException
    {
        if(needsSeparatingWhitespace)
            out.writeCharacters(" ");
        if(!(value instanceof Base64Data))
        {
            out.writeCharacters(value.toString());
        } else
        {
            Base64Data v = (Base64Data)value;
            out.writeBinary(v.getDataHandler());
        }
    }

    private final XMLStreamWriterEx out;
}
