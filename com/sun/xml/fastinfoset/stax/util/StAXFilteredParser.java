// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXFilteredParser.java

package com.sun.xml.fastinfoset.stax.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import javax.xml.stream.*;

// Referenced classes of package com.sun.xml.fastinfoset.stax.util:
//            StAXParserWrapper

public class StAXFilteredParser extends StAXParserWrapper
{

    public StAXFilteredParser()
    {
    }

    public StAXFilteredParser(XMLStreamReader reader, StreamFilter filter)
    {
        super(reader);
        _filter = filter;
    }

    public void setFilter(StreamFilter filter)
    {
        _filter = filter;
    }

    public int next()
        throws XMLStreamException
    {
        if(hasNext())
            return super.next();
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.noMoreItems"));
    }

    public boolean hasNext()
        throws XMLStreamException
    {
        for(; super.hasNext(); super.next())
            if(_filter.accept(getReader()))
                return true;

        return false;
    }

    private StreamFilter _filter;
}
