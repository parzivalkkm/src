// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XsiTypeLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import com.sun.xml.bind.v2.runtime.JaxBeanInfo;
import java.util.*;
import javax.xml.namespace.QName;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, TagName, UnmarshallingContext, Messages, 
//            UnmarshallerImpl

public class XsiTypeLoader extends Loader
{

    public XsiTypeLoader(JaxBeanInfo defaultBeanInfo)
    {
        super(true);
        this.defaultBeanInfo = defaultBeanInfo;
    }

    public void startElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        JaxBeanInfo beanInfo = parseXsiType(state, ea, defaultBeanInfo);
        if(beanInfo == null)
            beanInfo = defaultBeanInfo;
        Loader loader = beanInfo.getLoader(null, false);
        state.setLoader(loader);
        loader.startElement(state, ea);
    }

    static JaxBeanInfo parseXsiType(UnmarshallingContext.State state, TagName ea, JaxBeanInfo defaultBeanInfo)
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
            {
                reportError(Messages.NOT_A_QNAME.format(new Object[] {
                    value
                }), true);
            } else
            {
                if(defaultBeanInfo != null && defaultBeanInfo.getTypeNames().contains(type))
                    return defaultBeanInfo;
                beanInfo = context.getJAXBContext().getGlobalType(type);
                if(beanInfo == null && context.parent.hasEventHandler() && context.shouldErrorBeReported())
                {
                    String nearest = context.getJAXBContext().getNearestTypeName(type);
                    if(nearest != null)
                        reportError(Messages.UNRECOGNIZED_TYPE_NAME_MAYBE.format(new Object[] {
                            type, nearest
                        }), true);
                    else
                        reportError(Messages.UNRECOGNIZED_TYPE_NAME.format(new Object[] {
                            type
                        }), true);
                }
            }
        }
        return beanInfo;
    }

    public Collection getExpectedAttributes()
    {
        Collection expAttrs = new HashSet();
        expAttrs.addAll(super.getExpectedAttributes());
        expAttrs.add(XsiTypeQNAME);
        return Collections.unmodifiableCollection(expAttrs);
    }

    private final JaxBeanInfo defaultBeanInfo;
    static final QName XsiTypeQNAME = new QName("http://www.w3.org/2001/XMLSchema-instance", "type");

}
