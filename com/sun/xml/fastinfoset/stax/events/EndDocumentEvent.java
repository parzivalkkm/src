// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EndDocumentEvent.java

package com.sun.xml.fastinfoset.stax.events;

import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.EndDocument;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase

public class EndDocumentEvent extends EventBase
    implements EndDocument
{

    public EndDocumentEvent()
    {
        super(8);
    }

    public String toString()
    {
        return "<? EndDocument ?>";
    }
}
