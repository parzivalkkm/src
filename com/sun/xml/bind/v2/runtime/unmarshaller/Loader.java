// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Loader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.v2.runtime.JaxBeanInfo;
import java.util.*;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.namespace.QName;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            UnmarshallingContext, Discarder, UnmarshallerImpl, TagName, 
//            Messages, LocatorEx

public abstract class Loader
{

    protected Loader(boolean expectText)
    {
        this.expectText = expectText;
    }

    protected Loader()
    {
    }

    public void startElement(UnmarshallingContext.State state1, TagName tagname)
        throws SAXException
    {
    }

    public void childElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        reportUnexpectedChildElement(ea, true);
        state.setLoader(Discarder.INSTANCE);
        state.setReceiver(null);
    }

    protected final void reportUnexpectedChildElement(TagName ea, boolean canRecover)
        throws SAXException
    {
        if(canRecover)
        {
            UnmarshallingContext context = UnmarshallingContext.getInstance();
            if(!context.parent.hasEventHandler() || !context.shouldErrorBeReported())
                return;
        }
        if(ea.uri != ea.uri.intern() || ea.local != ea.local.intern())
            reportError(Messages.UNINTERNED_STRINGS.format(new Object[0]), canRecover);
        else
            reportError(Messages.UNEXPECTED_ELEMENT.format(new Object[] {
                ea.uri, ea.local, computeExpectedElements()
            }), canRecover);
    }

    public Collection getExpectedChildElements()
    {
        return Collections.emptyList();
    }

    public Collection getExpectedAttributes()
    {
        return Collections.emptyList();
    }

    public void text(UnmarshallingContext.State state, CharSequence text)
        throws SAXException
    {
        text = text.toString().replace('\r', ' ').replace('\n', ' ').replace('\t', ' ').trim();
        reportError(Messages.UNEXPECTED_TEXT.format(new Object[] {
            text
        }), true);
    }

    public final boolean expectText()
    {
        return expectText;
    }

    public void leaveElement(UnmarshallingContext.State state1, TagName tagname)
        throws SAXException
    {
    }

    private String computeExpectedElements()
    {
        StringBuilder r = new StringBuilder();
        QName n;
        for(Iterator iterator = getExpectedChildElements().iterator(); iterator.hasNext(); r.append("<{").append(n.getNamespaceURI()).append('}').append(n.getLocalPart()).append('>'))
        {
            n = (QName)iterator.next();
            if(r.length() != 0)
                r.append(',');
        }

        if(r.length() == 0)
            return "(none)";
        else
            return r.toString();
    }

    protected final void fireBeforeUnmarshal(JaxBeanInfo beanInfo, Object child, UnmarshallingContext.State state)
        throws SAXException
    {
        if(beanInfo.lookForLifecycleMethods())
        {
            UnmarshallingContext context = state.getContext();
            javax.xml.bind.Unmarshaller.Listener listener = context.parent.getListener();
            if(beanInfo.hasBeforeUnmarshalMethod())
                beanInfo.invokeBeforeUnmarshalMethod(context.parent, child, state.getPrev().getTarget());
            if(listener != null)
                listener.beforeUnmarshal(child, state.getPrev().getTarget());
        }
    }

    protected final void fireAfterUnmarshal(JaxBeanInfo beanInfo, Object child, UnmarshallingContext.State state)
        throws SAXException
    {
        if(beanInfo.lookForLifecycleMethods())
        {
            UnmarshallingContext context = state.getContext();
            javax.xml.bind.Unmarshaller.Listener listener = context.parent.getListener();
            if(beanInfo.hasAfterUnmarshalMethod())
                beanInfo.invokeAfterUnmarshalMethod(context.parent, child, state.getTarget());
            if(listener != null)
                listener.afterUnmarshal(child, state.getTarget());
        }
    }

    protected static void handleGenericException(Exception e)
        throws SAXException
    {
        handleGenericException(e, false);
    }

    public static void handleGenericException(Exception e, boolean canRecover)
        throws SAXException
    {
        reportError(e.getMessage(), e, canRecover);
    }

    public static void handleGenericError(Error e)
        throws SAXException
    {
        reportError(e.getMessage(), false);
    }

    protected static void reportError(String msg, boolean canRecover)
        throws SAXException
    {
        reportError(msg, null, canRecover);
    }

    public static void reportError(String msg, Exception nested, boolean canRecover)
        throws SAXException
    {
        UnmarshallingContext context = UnmarshallingContext.getInstance();
        context.handleEvent(new ValidationEventImpl(canRecover ? 1 : 2, msg, context.getLocator().getLocation(), nested), canRecover);
    }

    protected static void handleParseConversionException(UnmarshallingContext.State state, Exception e)
        throws SAXException
    {
        state.getContext().handleError(e);
    }

    protected boolean expectText;
}
