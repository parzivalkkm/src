// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StructureLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.Util;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.api.JAXBRIContext;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.property.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor;
import com.sun.xml.bind.v2.util.QNameMap;
import java.util.*;
import javax.xml.namespace.QName;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, ChildLoader, UnmarshallingContext, TagName, 
//            Messages

public final class StructureLoader extends Loader
{

    public StructureLoader(ClassBeanInfoImpl beanInfo)
    {
        super(true);
        this.beanInfo = beanInfo;
    }

    public void init(JAXBContextImpl context, ClassBeanInfoImpl beanInfo, Accessor attWildcard)
    {
        UnmarshallerChain chain = new UnmarshallerChain(context);
        for(ClassBeanInfoImpl bi = beanInfo; bi != null; bi = bi.superClazz)
        {
            for(int i = bi.properties.length - 1; i >= 0; i--)
            {
                Property p = bi.properties[i];
                static class _cls1
                {

                    static final int $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[];

                    static 
                    {
                        $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind = new int[PropertyKind.values().length];
                        try
                        {
                            $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.ATTRIBUTE.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror) { }
                        try
                        {
                            $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.ELEMENT.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror1) { }
                        try
                        {
                            $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.REFERENCE.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError nosuchfielderror2) { }
                        try
                        {
                            $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.MAP.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError nosuchfielderror3) { }
                        try
                        {
                            $SwitchMap$com$sun$xml$bind$v2$model$core$PropertyKind[PropertyKind.VALUE.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError nosuchfielderror4) { }
                    }
                }

                switch(_cls1..SwitchMap.com.sun.xml.bind.v2.model.core.PropertyKind[p.getKind().ordinal()])
                {
                case 1: // '\001'
                    if(attUnmarshallers == null)
                        attUnmarshallers = new QNameMap();
                    AttributeProperty ap = (AttributeProperty)p;
                    attUnmarshallers.put(ap.attName.toQName(), ap.xacc);
                    break;

                case 2: // '\002'
                case 3: // '\003'
                case 4: // '\004'
                case 5: // '\005'
                    p.buildChildElementUnmarshallers(chain, childUnmarshallers);
                    break;
                }
            }

        }

        frameSize = chain.getScopeSize();
        textHandler = (ChildLoader)childUnmarshallers.get(StructureLoaderBuilder.TEXT_HANDLER);
        catchAll = (ChildLoader)childUnmarshallers.get(StructureLoaderBuilder.CATCH_ALL);
        if(attWildcard != null)
        {
            attCatchAll = attWildcard;
            if(attUnmarshallers == null)
                attUnmarshallers = EMPTY;
        } else
        {
            attCatchAll = null;
        }
    }

    public void startElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        UnmarshallingContext context;
        Object child;
        Attributes atts;
        int i;
        context = state.getContext();
        if(!$assertionsDisabled && beanInfo.isImmutable())
            throw new AssertionError();
        child = context.getInnerPeer();
        if(child != null && beanInfo.jaxbType != child.getClass())
            child = null;
        if(child != null)
            beanInfo.reset(child, context);
        if(child == null)
            child = context.createInstance(beanInfo);
        context.recordInnerPeer(child);
        state.setTarget(child);
        fireBeforeUnmarshal(beanInfo, child, state);
        context.startScope(frameSize);
        if(attUnmarshallers == null)
            break MISSING_BLOCK_LABEL_432;
        atts = ea.atts;
        i = 0;
_L3:
        if(i >= atts.getLength()) goto _L2; else goto _L1
_L1:
        String auri;
        String alocal;
        String avalue;
        TransducedAccessor xacc;
        auri = atts.getURI(i);
        alocal = atts.getLocalName(i);
        if("".equals(alocal))
            alocal = atts.getQName(i);
        avalue = atts.getValue(i);
        xacc = (TransducedAccessor)attUnmarshallers.get(auri, alocal);
        String qname;
        if(xacc != null)
        {
            xacc.parse(child, avalue);
            continue; /* Loop/switch isn't completed */
        }
        if(attCatchAll == null)
            continue; /* Loop/switch isn't completed */
        qname = atts.getQName(i);
        if(atts.getURI(i).equals("http://www.w3.org/2001/XMLSchema-instance"))
            continue; /* Loop/switch isn't completed */
        Object o;
        Map map;
        o = state.getTarget();
        map = (Map)attCatchAll.get(o);
        if(map != null)
            break MISSING_BLOCK_LABEL_361;
        if(attCatchAll.valueType.isAssignableFrom(java/util/HashMap))
        {
            map = new HashMap();
        } else
        {
            context.handleError(Messages.UNABLE_TO_CREATE_MAP.format(new Object[] {
                attCatchAll.valueType
            }));
            return;
        }
        attCatchAll.set(o, map);
        int idx = qname.indexOf(':');
        String prefix;
        if(idx < 0)
            prefix = "";
        else
            prefix = qname.substring(0, idx);
        map.put(new QName(auri, alocal, prefix), avalue);
        continue; /* Loop/switch isn't completed */
        AccessorException e;
        e;
        handleGenericException(e, true);
        i++;
          goto _L3
_L2:
    }

    public void childElement(UnmarshallingContext.State state, TagName arg)
        throws SAXException
    {
        ChildLoader child = (ChildLoader)childUnmarshallers.get(arg.uri, arg.local);
        if(child == null)
        {
            Boolean backupWithParentNamespace = state.getContext().getJAXBContext().backupWithParentNamespace;
            backupWithParentNamespace = Boolean.valueOf(backupWithParentNamespace == null ? Boolean.parseBoolean(Util.getSystemProperty("com.sun.xml.bind.backupWithParentNamespace")) : backupWithParentNamespace.booleanValue());
            if(beanInfo != null && beanInfo.getTypeNames() != null && backupWithParentNamespace.booleanValue())
            {
                Iterator typeNamesIt = beanInfo.getTypeNames().iterator();
                QName parentQName = null;
                if(typeNamesIt != null && typeNamesIt.hasNext() && catchAll == null)
                {
                    parentQName = (QName)typeNamesIt.next();
                    String parentUri = parentQName.getNamespaceURI();
                    child = (ChildLoader)childUnmarshallers.get(parentUri, arg.local);
                }
            }
            if(child == null)
            {
                child = catchAll;
                if(child == null)
                {
                    super.childElement(state, arg);
                    return;
                }
            }
        }
        state.setLoader(child.loader);
        state.setReceiver(child.receiver);
    }

    public Collection getExpectedChildElements()
    {
        return childUnmarshallers.keySet();
    }

    public Collection getExpectedAttributes()
    {
        return attUnmarshallers.keySet();
    }

    public void text(UnmarshallingContext.State state, CharSequence text)
        throws SAXException
    {
        if(textHandler != null)
            textHandler.loader.text(state, text);
    }

    public void leaveElement(UnmarshallingContext.State state, TagName ea)
        throws SAXException
    {
        state.getContext().endScope(frameSize);
        fireAfterUnmarshal(beanInfo, state.getTarget(), state.getPrev());
    }

    public JaxBeanInfo getBeanInfo()
    {
        return beanInfo;
    }

    private final QNameMap childUnmarshallers = new QNameMap();
    private ChildLoader catchAll;
    private ChildLoader textHandler;
    private QNameMap attUnmarshallers;
    private Accessor attCatchAll;
    private final JaxBeanInfo beanInfo;
    private int frameSize;
    private static final QNameMap EMPTY = new QNameMap();
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/unmarshaller/StructureLoader.desiredAssertionStatus();

}
