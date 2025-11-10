// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProxyLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, UnmarshallingContext, TagName

public abstract class ProxyLoader extends Loader
{

    public ProxyLoader()
    {
        super(false);
    }

    public final void startElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        Loader loader = selectLoader(state, ea);
        state.setLoader(loader);
        loader.startElement(state, ea);
    }

    protected abstract Loader selectLoader(UnmarshallingContext.State state, TagName tagname)
        throws SAXException;

    public final void leaveElement(UnmarshallingContext.State state, TagName ea)
    {
        throw new IllegalStateException();
    }
}
