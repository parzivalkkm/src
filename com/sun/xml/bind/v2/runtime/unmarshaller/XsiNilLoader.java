// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XsiNilLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import java.util.Collection;
import javax.xml.bind.JAXBElement;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            ProxyLoader, Loader, TagName, Discarder, 
//            UnmarshallingContext

public class XsiNilLoader extends ProxyLoader
{
    public static final class Array extends XsiNilLoader
    {

        protected void onNil(UnmarshallingContext.State state)
        {
            state.setTarget(null);
        }

        public Array(Loader core)
        {
            super(core);
        }
    }

    public static final class Single extends XsiNilLoader
    {

        protected void onNil(UnmarshallingContext.State state)
            throws SAXException
        {
            try
            {
                acc.set(state.getPrev().getTarget(), null);
                state.getPrev().setNil(true);
            }
            catch(AccessorException e)
            {
                handleGenericException(e, true);
            }
        }

        private final Accessor acc;

        public Single(Loader l, Accessor acc)
        {
            super(l);
            this.acc = acc;
        }
    }


    public XsiNilLoader(Loader defaultLoader)
    {
        this.defaultLoader = defaultLoader;
        if(!$assertionsDisabled && defaultLoader == null)
            throw new AssertionError();
        else
            return;
    }

    protected Loader selectLoader(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        int idx = ea.atts.getIndex("http://www.w3.org/2001/XMLSchema-instance", "nil");
        if(idx != -1)
        {
            Boolean b = DatatypeConverterImpl._parseBoolean(ea.atts.getValue(idx));
            if(b != null && b.booleanValue())
            {
                onNil(state);
                boolean hasOtherAttributes = ea.atts.getLength() - 1 > 0;
                if(!hasOtherAttributes || !(state.getPrev().getTarget() instanceof JAXBElement))
                    return Discarder.INSTANCE;
            }
        }
        return defaultLoader;
    }

    public Collection getExpectedChildElements()
    {
        return defaultLoader.getExpectedChildElements();
    }

    public Collection getExpectedAttributes()
    {
        return defaultLoader.getExpectedAttributes();
    }

    protected void onNil(UnmarshallingContext.State state1)
        throws SAXException
    {
    }

    private final Loader defaultLoader;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/unmarshaller/XsiNilLoader.desiredAssertionStatus();

}
