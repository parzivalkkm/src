// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeafPropertyXsiLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor;
import java.util.Collection;
import javax.xml.namespace.QName;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, LeafPropertyLoader, TagName, UnmarshallingContext

public final class LeafPropertyXsiLoader extends Loader
{

    public LeafPropertyXsiLoader(Loader defaultLoader, TransducedAccessor xacc, Accessor acc)
    {
        this.defaultLoader = defaultLoader;
        expectText = true;
        this.xacc = xacc;
        this.acc = acc;
    }

    public void startElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        Loader loader = selectLoader(state, ea);
        state.setLoader(loader);
        loader.startElement(state, ea);
    }

    protected Loader selectLoader(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        UnmarshallingContext context = state.getContext();
        JaxBeanInfo beanInfo = null;
        Attributes atts = ea.atts;
        int idx = atts.getIndex("http://www.w3.org/2001/XMLSchema-instance", "type");
        if(idx >= 0)
        {
            String value = atts.getValue(idx);
            QName type = DatatypeConverterImpl._parseQName(value, context);
            if(type == null)
                return defaultLoader;
            beanInfo = context.getJAXBContext().getGlobalType(type);
            if(beanInfo == null)
                return defaultLoader;
            ClassBeanInfoImpl cbii;
            try
            {
                cbii = (ClassBeanInfoImpl)beanInfo;
            }
            catch(ClassCastException cce)
            {
                return defaultLoader;
            }
            if(null == cbii.getTransducer())
                return defaultLoader;
            else
                return new LeafPropertyLoader(new com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor.CompositeTransducedAccessorImpl(state.getContext().getJAXBContext(), cbii.getTransducer(), acc));
        } else
        {
            return defaultLoader;
        }
    }

    public Collection getExpectedChildElements()
    {
        return defaultLoader.getExpectedChildElements();
    }

    public Collection getExpectedAttributes()
    {
        return defaultLoader.getExpectedAttributes();
    }

    private final Loader defaultLoader;
    private final TransducedAccessor xacc;
    private final Accessor acc;
}
