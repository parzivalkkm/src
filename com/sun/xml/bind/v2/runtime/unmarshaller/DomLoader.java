// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DomLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import javax.xml.bind.annotation.DomHandler;
import javax.xml.transform.Result;
import javax.xml.transform.sax.TransformerHandler;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, UnmarshallingContext, TagName

public class DomLoader extends Loader
{
    private final class State
    {

        public Object getElement()
        {
            return dom.getElement(result);
        }

        private void declarePrefixes(UnmarshallingContext context, String prefixes[])
            throws SAXException
        {
            for(int i = prefixes.length - 1; i >= 0; i--)
            {
                String nsUri = context.getNamespaceURI(prefixes[i]);
                if(nsUri == null)
                    throw new IllegalStateException((new StringBuilder()).append("prefix '").append(prefixes[i]).append("' isn't bound").toString());
                handler.startPrefixMapping(prefixes[i], nsUri);
            }

        }

        private void undeclarePrefixes(String prefixes[])
            throws SAXException
        {
            for(int i = prefixes.length - 1; i >= 0; i--)
                handler.endPrefixMapping(prefixes[i]);

        }

        private TransformerHandler handler;
        private final Result result;
        int depth;
        final DomLoader this$0;




        public State(UnmarshallingContext context)
            throws SAXException
        {
            this$0 = DomLoader.this;
            super();
            handler = null;
            depth = 1;
            handler = JAXBContextImpl.createTransformerHandler(context.getJAXBContext().disableSecurityProcessing);
            result = dom.createUnmarshaller(context);
            handler.setResult(result);
            try
            {
                handler.setDocumentLocator(context.getLocator());
                handler.startDocument();
                declarePrefixes(context, context.getAllDeclaredPrefixes());
            }
            catch(SAXException e)
            {
                context.handleError(e);
                throw e;
            }
        }
    }


    public DomLoader(DomHandler dom)
    {
        super(true);
        this.dom = dom;
    }

    public void startElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        UnmarshallingContext context = state.getContext();
        if(state.getTarget() == null)
            state.setTarget(new State(context));
        State s = (State)state.getTarget();
        try
        {
            s.declarePrefixes(context, context.getNewlyDeclaredPrefixes());
            s.handler.startElement(ea.uri, ea.local, ea.getQname(), ea.atts);
        }
        catch(SAXException e)
        {
            context.handleError(e);
            throw e;
        }
    }

    public void childElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        state.setLoader(this);
        State s = (State)state.getPrev().getTarget();
        s.depth++;
        state.setTarget(s);
    }

    public void text(UnmarshallingContext.State state, CharSequence text)
        throws SAXException
    {
        if(text.length() == 0)
            return;
        try
        {
            State s = (State)state.getTarget();
            s.handler.characters(text.toString().toCharArray(), 0, text.length());
        }
        catch(SAXException e)
        {
            state.getContext().handleError(e);
            throw e;
        }
    }

    public void leaveElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        State s = (State)state.getTarget();
        UnmarshallingContext context = state.getContext();
        try
        {
            s.handler.endElement(ea.uri, ea.local, ea.getQname());
            s.undeclarePrefixes(context.getNewlyDeclaredPrefixes());
        }
        catch(SAXException e)
        {
            context.handleError(e);
            throw e;
        }
        if(--s.depth == 0)
        {
            try
            {
                s.undeclarePrefixes(context.getAllDeclaredPrefixes());
                s.handler.endDocument();
            }
            catch(SAXException e)
            {
                context.handleError(e);
                throw e;
            }
            state.setTarget(s.getElement());
        }
    }

    private final DomHandler dom;

}
