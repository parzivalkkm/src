// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListTransducedAccessorImpl.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.xml.bind.WhiteSpaceProcessor;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.runtime.Transducer;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            DefaultTransducedAccessor, ListIterator, Accessor, Lister

public final class ListTransducedAccessorImpl extends DefaultTransducedAccessor
{

    public ListTransducedAccessorImpl(Transducer xducer, Accessor acc, Lister lister)
    {
        this.xducer = xducer;
        this.lister = lister;
        this.acc = acc;
    }

    public boolean useNamespace()
    {
        return xducer.useNamespace();
    }

    public void declareNamespace(Object bean, XMLSerializer w)
        throws AccessorException, SAXException
    {
        Object list = acc.get(bean);
        if(list != null)
        {
            ListIterator itr = lister.iterator(list, w);
            do
            {
                if(!itr.hasNext())
                    break;
                try
                {
                    Object item = itr.next();
                    if(item != null)
                        xducer.declareNamespace(item, w);
                }
                catch(JAXBException e)
                {
                    w.reportError(null, e);
                }
            } while(true);
        }
    }

    public String print(Object o)
        throws AccessorException, SAXException
    {
        Object list = acc.get(o);
        if(list == null)
            return null;
        StringBuilder buf = new StringBuilder();
        XMLSerializer w = XMLSerializer.getInstance();
        ListIterator itr = lister.iterator(list, w);
        do
        {
            if(!itr.hasNext())
                break;
            try
            {
                Object item = itr.next();
                if(item != null)
                {
                    if(buf.length() > 0)
                        buf.append(' ');
                    buf.append(xducer.print(item));
                }
            }
            catch(JAXBException e)
            {
                w.reportError(null, e);
            }
        } while(true);
        return buf.toString();
    }

    private void processValue(Object bean, CharSequence s)
        throws AccessorException, SAXException
    {
        Object pack = lister.startPacking(bean, acc);
        int idx = 0;
        int len = s.length();
        do
        {
            int p;
            for(p = idx; p < len && !WhiteSpaceProcessor.isWhiteSpace(s.charAt(p)); p++);
            CharSequence token = s.subSequence(idx, p);
            if(!token.equals(""))
                lister.addToPack(pack, xducer.parse(token));
            if(p == len)
                break;
            for(; p < len && WhiteSpaceProcessor.isWhiteSpace(s.charAt(p)); p++);
            if(p == len)
                break;
            idx = p;
        } while(true);
        lister.endPacking(pack, bean, acc);
    }

    public void parse(Object bean, CharSequence lexical)
        throws AccessorException, SAXException
    {
        processValue(bean, lexical);
    }

    public boolean hasValue(Object bean)
        throws AccessorException
    {
        return acc.get(bean) != null;
    }

    public volatile CharSequence print(Object obj)
        throws AccessorException, SAXException
    {
        return print(obj);
    }

    private final Transducer xducer;
    private final Lister lister;
    private final Accessor acc;
}
