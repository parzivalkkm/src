// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultValueLoaderDecorator.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, UnmarshallingContext, TagName

public final class DefaultValueLoaderDecorator extends Loader
{

    public DefaultValueLoaderDecorator(Loader l, String defaultValue)
    {
        this.l = l;
        this.defaultValue = defaultValue;
    }

    public void startElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        if(state.getElementDefaultValue() == null)
            state.setElementDefaultValue(defaultValue);
        state.setLoader(l);
        l.startElement(state, ea);
    }

    private final Loader l;
    private final String defaultValue;
}
