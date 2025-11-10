// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WildcardLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.v2.model.core.WildcardMode;
import javax.xml.bind.annotation.DomHandler;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            ProxyLoader, DomLoader, UnmarshallingContext, Discarder, 
//            TagName, Loader

public final class WildcardLoader extends ProxyLoader
{

    public WildcardLoader(DomHandler dom, WildcardMode mode)
    {
        this.dom = new DomLoader(dom);
        this.mode = mode;
    }

    protected Loader selectLoader(UnmarshallingContext.State state, TagName tag)
        throws SAXException
    {
        UnmarshallingContext context = state.getContext();
        if(mode.allowTypedObject)
        {
            Loader l = context.selectRootLoader(state, tag);
            if(l != null)
                return l;
        }
        if(mode.allowDom)
            return dom;
        else
            return Discarder.INSTANCE;
    }

    private final DomLoader dom;
    private final WildcardMode mode;
}
