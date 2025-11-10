// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLSerializer.java

package com.sun.xml.bind.v2.runtime;

import com.sun.istack.SAXException2;
import com.sun.xml.bind.CycleRecoverable;
import com.sun.xml.bind.marshaller.NamespacePrefixMapper;
import com.sun.xml.bind.util.ValidationEventLocatorExImpl;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.runtime.output.MTOMXmlOutput;
import com.sun.xml.bind.v2.runtime.output.NamespaceContextImpl;
import com.sun.xml.bind.v2.runtime.output.Pcdata;
import com.sun.xml.bind.v2.runtime.output.XmlOutput;
import com.sun.xml.bind.v2.runtime.property.Property;
import com.sun.xml.bind.v2.runtime.unmarshaller.Base64Data;
import com.sun.xml.bind.v2.runtime.unmarshaller.IntData;
import com.sun.xml.bind.v2.util.CollisionCheckStack;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.*;
import javax.activation.MimeType;
import javax.xml.bind.*;
import javax.xml.bind.annotation.DomHandler;
import javax.xml.bind.annotation.XmlNs;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.bind.helpers.*;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import javax.xml.transform.*;
import javax.xml.transform.sax.SAXResult;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            Coordinator, ContentHandlerAdaptor, JaxBeanInfo, MarshallerImpl, 
//            JAXBContextImpl, NameList, Messages, NamespaceContext2, 
//            LifecycleMethods, Name

public final class XMLSerializer extends Coordinator
{

    XMLSerializer(MarshallerImpl _owner)
    {
        currentProperty = new ThreadLocal();
        textHasAlreadyPrinted = false;
        seenRoot = false;
        marshaller = _owner;
        grammar = marshaller.context;
        nameList = marshaller.context.nameList;
        knownUri2prefixIndexMap = new int[nameList.namespaceURIs.length];
    }

    /**
     * @deprecated Method getCachedBase64DataInstance is deprecated
     */

    public Base64Data getCachedBase64DataInstance()
    {
        return new Base64Data();
    }

    private String getIdFromObject(Object identifiableObject)
        throws SAXException, JAXBException
    {
        return grammar.getBeanInfo(identifiableObject, true).getId(identifiableObject, this);
    }

    private void handleMissingObjectError(String fieldName)
        throws SAXException, IOException, XMLStreamException
    {
        reportMissingObjectError(fieldName);
        endNamespaceDecls(null);
        endAttributes();
    }

    public void reportError(ValidationEvent ve)
        throws SAXException
    {
        ValidationEventHandler handler;
        try
        {
            handler = marshaller.getEventHandler();
        }
        catch(JAXBException e)
        {
            throw new SAXException2(e);
        }
        if(!handler.handleEvent(ve))
        {
            if(ve.getLinkedException() instanceof Exception)
                throw new SAXException2((Exception)ve.getLinkedException());
            else
                throw new SAXException2(ve.getMessage());
        } else
        {
            return;
        }
    }

    public final void reportError(String fieldName, Throwable t)
        throws SAXException
    {
        ValidationEvent ve = new ValidationEventImpl(1, t.getMessage(), getCurrentLocation(fieldName), t);
        reportError(ve);
    }

    public void startElement(Name tagName, Object outerPeer)
    {
        startElement();
        nse.setTagName(tagName, outerPeer);
    }

    public void startElement(String nsUri, String localName, String preferredPrefix, Object outerPeer)
    {
        startElement();
        int idx = nsContext.declareNsUri(nsUri, preferredPrefix, false);
        nse.setTagName(idx, localName, outerPeer);
    }

    public void startElementForce(String nsUri, String localName, String forcedPrefix, Object outerPeer)
    {
        startElement();
        int idx = nsContext.force(nsUri, forcedPrefix);
        nse.setTagName(idx, localName, outerPeer);
    }

    public void endNamespaceDecls(Object innerPeer)
        throws IOException, XMLStreamException
    {
        nsContext.collectionMode = false;
        nse.startElement(out, innerPeer);
    }

    public void endAttributes()
        throws SAXException, IOException, XMLStreamException
    {
        if(!seenRoot)
        {
            seenRoot = true;
            if(schemaLocation != null || noNsSchemaLocation != null)
            {
                int p = nsContext.getPrefixIndex("http://www.w3.org/2001/XMLSchema-instance");
                if(schemaLocation != null)
                    out.attribute(p, "schemaLocation", schemaLocation);
                if(noNsSchemaLocation != null)
                    out.attribute(p, "noNamespaceSchemaLocation", noNsSchemaLocation);
            }
        }
        out.endStartTag();
    }

    public void endElement()
        throws SAXException, IOException, XMLStreamException
    {
        nse.endElement(out);
        nse = nse.pop();
        textHasAlreadyPrinted = false;
    }

    public void leafElement(Name tagName, String data, String fieldName)
        throws SAXException, IOException, XMLStreamException
    {
        if(seenRoot)
        {
            textHasAlreadyPrinted = false;
            nse = nse.push();
            out.beginStartTag(tagName);
            out.endStartTag();
            if(data != null)
                try
                {
                    out.text(data, false);
                }
                catch(IllegalArgumentException e)
                {
                    throw new IllegalArgumentException(Messages.ILLEGAL_CONTENT.format(new Object[] {
                        fieldName, e.getMessage()
                    }));
                }
            out.endTag(tagName);
            nse = nse.pop();
        } else
        {
            startElement(tagName, null);
            endNamespaceDecls(null);
            endAttributes();
            try
            {
                out.text(data, false);
            }
            catch(IllegalArgumentException e)
            {
                throw new IllegalArgumentException(Messages.ILLEGAL_CONTENT.format(new Object[] {
                    fieldName, e.getMessage()
                }));
            }
            endElement();
        }
    }

    public void leafElement(Name tagName, Pcdata data, String fieldName)
        throws SAXException, IOException, XMLStreamException
    {
        if(seenRoot)
        {
            textHasAlreadyPrinted = false;
            nse = nse.push();
            out.beginStartTag(tagName);
            out.endStartTag();
            if(data != null)
                out.text(data, false);
            out.endTag(tagName);
            nse = nse.pop();
        } else
        {
            startElement(tagName, null);
            endNamespaceDecls(null);
            endAttributes();
            out.text(data, false);
            endElement();
        }
    }

    public void leafElement(Name tagName, int data, String fieldName)
        throws SAXException, IOException, XMLStreamException
    {
        intData.reset(data);
        leafElement(tagName, ((Pcdata) (intData)), fieldName);
    }

    public void text(String text, String fieldName)
        throws SAXException, IOException, XMLStreamException
    {
        if(text == null)
        {
            reportMissingObjectError(fieldName);
            return;
        } else
        {
            out.text(text, textHasAlreadyPrinted);
            textHasAlreadyPrinted = true;
            return;
        }
    }

    public void text(Pcdata text, String fieldName)
        throws SAXException, IOException, XMLStreamException
    {
        if(text == null)
        {
            reportMissingObjectError(fieldName);
            return;
        } else
        {
            out.text(text, textHasAlreadyPrinted);
            textHasAlreadyPrinted = true;
            return;
        }
    }

    public void attribute(String uri, String local, String value)
        throws SAXException
    {
        int prefix;
        if(uri.length() == 0)
            prefix = -1;
        else
            prefix = nsContext.getPrefixIndex(uri);
        try
        {
            out.attribute(prefix, local, value);
        }
        catch(IOException e)
        {
            throw new SAXException2(e);
        }
        catch(XMLStreamException e)
        {
            throw new SAXException2(e);
        }
    }

    public void attribute(Name name, CharSequence value)
        throws IOException, XMLStreamException
    {
        out.attribute(name, value.toString());
    }

    public NamespaceContext2 getNamespaceContext()
    {
        return nsContext;
    }

    public String onID(Object owner, String value)
    {
        objectsWithId.add(owner);
        return value;
    }

    public String onIDREF(Object obj)
        throws SAXException
    {
        String id;
        try
        {
            id = getIdFromObject(obj);
        }
        catch(JAXBException e)
        {
            reportError(null, e);
            return null;
        }
        idReferencedObjects.add(obj);
        if(id == null)
            reportError(new NotIdentifiableEventImpl(1, Messages.NOT_IDENTIFIABLE.format(new Object[0]), new ValidationEventLocatorImpl(obj)));
        return id;
    }

    public void childAsRoot(Object obj)
        throws JAXBException, IOException, SAXException, XMLStreamException
    {
        JaxBeanInfo beanInfo = grammar.getBeanInfo(obj, true);
        cycleDetectionStack.pushNocheck(obj);
        boolean lookForLifecycleMethods = beanInfo.lookForLifecycleMethods();
        if(lookForLifecycleMethods)
            fireBeforeMarshalEvents(beanInfo, obj);
        beanInfo.serializeRoot(obj, this);
        if(lookForLifecycleMethods)
            fireAfterMarshalEvents(beanInfo, obj);
        cycleDetectionStack.pop();
    }

    private Object pushObject(Object obj, String fieldName)
        throws SAXException
    {
        if(!cycleDetectionStack.push(obj))
            return obj;
        if(obj instanceof CycleRecoverable)
        {
            obj = ((CycleRecoverable)obj).onCycleDetected(new com.sun.xml.bind.CycleRecoverable.Context() {

                public Marshaller getMarshaller()
                {
                    return marshaller;
                }

                final XMLSerializer this$0;

            
            {
                this.this$0 = XMLSerializer.this;
                super();
            }
            }
);
            if(obj != null)
            {
                cycleDetectionStack.pop();
                return pushObject(obj, fieldName);
            } else
            {
                return null;
            }
        } else
        {
            reportError(new ValidationEventImpl(1, Messages.CYCLE_IN_MARSHALLER.format(new Object[] {
                cycleDetectionStack.getCycleString()
            }), getCurrentLocation(fieldName), null));
            return null;
        }
    }

    public final void childAsSoleContent(Object child, String fieldName)
        throws SAXException, IOException, XMLStreamException
    {
        if(child == null)
        {
            handleMissingObjectError(fieldName);
        } else
        {
            child = pushObject(child, fieldName);
            if(child == null)
            {
                endNamespaceDecls(null);
                endAttributes();
                cycleDetectionStack.pop();
            }
            JaxBeanInfo beanInfo;
            try
            {
                beanInfo = grammar.getBeanInfo(child, true);
            }
            catch(JAXBException e)
            {
                reportError(fieldName, e);
                endNamespaceDecls(null);
                endAttributes();
                cycleDetectionStack.pop();
                return;
            }
            boolean lookForLifecycleMethods = beanInfo.lookForLifecycleMethods();
            if(lookForLifecycleMethods)
                fireBeforeMarshalEvents(beanInfo, child);
            beanInfo.serializeURIs(child, this);
            endNamespaceDecls(child);
            beanInfo.serializeAttributes(child, this);
            endAttributes();
            beanInfo.serializeBody(child, this);
            if(lookForLifecycleMethods)
                fireAfterMarshalEvents(beanInfo, child);
            cycleDetectionStack.pop();
        }
    }

    public final void childAsXsiType(Object child, String fieldName, JaxBeanInfo expected, boolean nillable)
        throws SAXException, IOException, XMLStreamException
    {
        if(child == null)
        {
            handleMissingObjectError(fieldName);
        } else
        {
            child = pushObject(child, fieldName);
            if(child == null)
            {
                endNamespaceDecls(null);
                endAttributes();
                return;
            }
            boolean asExpected = child.getClass() == expected.jaxbType;
            JaxBeanInfo actual = expected;
            QName actualTypeName = null;
            if(asExpected && actual.lookForLifecycleMethods())
                fireBeforeMarshalEvents(actual, child);
            if(!asExpected)
            {
                try
                {
                    actual = grammar.getBeanInfo(child, true);
                    if(actual.lookForLifecycleMethods())
                        fireBeforeMarshalEvents(actual, child);
                }
                catch(JAXBException e)
                {
                    reportError(fieldName, e);
                    endNamespaceDecls(null);
                    endAttributes();
                    return;
                }
                if(actual == expected)
                {
                    asExpected = true;
                } else
                {
                    actualTypeName = actual.getTypeName(child);
                    if(actualTypeName == null)
                    {
                        reportError(new ValidationEventImpl(1, Messages.SUBSTITUTED_BY_ANONYMOUS_TYPE.format(new Object[] {
                            expected.jaxbType.getName(), child.getClass().getName(), actual.jaxbType.getName()
                        }), getCurrentLocation(fieldName)));
                    } else
                    {
                        getNamespaceContext().declareNamespace("http://www.w3.org/2001/XMLSchema-instance", "xsi", true);
                        getNamespaceContext().declareNamespace(actualTypeName.getNamespaceURI(), null, false);
                    }
                }
            }
            actual.serializeURIs(child, this);
            if(nillable)
                getNamespaceContext().declareNamespace("http://www.w3.org/2001/XMLSchema-instance", "xsi", true);
            endNamespaceDecls(child);
            if(!asExpected)
                attribute("http://www.w3.org/2001/XMLSchema-instance", "type", DatatypeConverter.printQName(actualTypeName, getNamespaceContext()));
            actual.serializeAttributes(child, this);
            boolean nilDefined = actual.isNilIncluded();
            if(nillable && !nilDefined)
                attribute("http://www.w3.org/2001/XMLSchema-instance", "nil", "true");
            endAttributes();
            actual.serializeBody(child, this);
            if(actual.lookForLifecycleMethods())
                fireAfterMarshalEvents(actual, child);
            cycleDetectionStack.pop();
        }
    }

    private void fireAfterMarshalEvents(JaxBeanInfo beanInfo, Object currentTarget)
    {
        if(beanInfo.hasAfterMarshalMethod())
        {
            Method m = beanInfo.getLifecycleMethods().afterMarshal;
            fireMarshalEvent(currentTarget, m);
        }
        javax.xml.bind.Marshaller.Listener externalListener = marshaller.getListener();
        if(externalListener != null)
            externalListener.afterMarshal(currentTarget);
    }

    private void fireBeforeMarshalEvents(JaxBeanInfo beanInfo, Object currentTarget)
    {
        if(beanInfo.hasBeforeMarshalMethod())
        {
            Method m = beanInfo.getLifecycleMethods().beforeMarshal;
            fireMarshalEvent(currentTarget, m);
        }
        javax.xml.bind.Marshaller.Listener externalListener = marshaller.getListener();
        if(externalListener != null)
            externalListener.beforeMarshal(currentTarget);
    }

    private void fireMarshalEvent(Object target, Method m)
    {
        try
        {
            m.invoke(target, new Object[] {
                marshaller
            });
        }
        catch(Exception e)
        {
            throw new IllegalStateException(e);
        }
    }

    public void attWildcardAsURIs(Map attributes, String fieldName)
    {
        if(attributes == null)
            return;
        Iterator iterator = attributes.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
            QName n = (QName)e.getKey();
            String nsUri = n.getNamespaceURI();
            if(nsUri.length() > 0)
            {
                String p = n.getPrefix();
                if(p.length() == 0)
                    p = null;
                nsContext.declareNsUri(nsUri, p, true);
            }
        } while(true);
    }

    public void attWildcardAsAttributes(Map attributes, String fieldName)
        throws SAXException
    {
        if(attributes == null)
            return;
        java.util.Map.Entry e;
        QName n;
        for(Iterator iterator = attributes.entrySet().iterator(); iterator.hasNext(); attribute(n.getNamespaceURI(), n.getLocalPart(), (String)e.getValue()))
        {
            e = (java.util.Map.Entry)iterator.next();
            n = (QName)e.getKey();
        }

    }

    public final void writeXsiNilTrue()
        throws SAXException, IOException, XMLStreamException
    {
        getNamespaceContext().declareNamespace("http://www.w3.org/2001/XMLSchema-instance", "xsi", true);
        endNamespaceDecls(null);
        attribute("http://www.w3.org/2001/XMLSchema-instance", "nil", "true");
        endAttributes();
    }

    public void writeDom(Object element, DomHandler domHandler, Object parentBean, String fieldName)
        throws SAXException
    {
        Source source = domHandler.marshal(element, this);
        if(contentHandlerAdapter == null)
            contentHandlerAdapter = new ContentHandlerAdaptor(this);
        try
        {
            getIdentityTransformer().transform(source, new SAXResult(contentHandlerAdapter));
        }
        catch(TransformerException e)
        {
            reportError(fieldName, e);
        }
    }

    public Transformer getIdentityTransformer()
    {
        if(identityTransformer == null)
            identityTransformer = JAXBContextImpl.createTransformer(grammar.disableSecurityProcessing);
        return identityTransformer;
    }

    public void setPrefixMapper(NamespacePrefixMapper prefixMapper)
    {
        nsContext.setPrefixMapper(prefixMapper);
    }

    public void startDocument(XmlOutput out, boolean fragment, String schemaLocation, String noNsSchemaLocation)
        throws IOException, SAXException, XMLStreamException
    {
        pushCoordinator();
        nsContext.reset();
        nse = nsContext.getCurrent();
        if(attachmentMarshaller != null && attachmentMarshaller.isXOPPackage())
            out = new MTOMXmlOutput(out);
        this.out = out;
        objectsWithId.clear();
        idReferencedObjects.clear();
        textHasAlreadyPrinted = false;
        seenRoot = false;
        this.schemaLocation = schemaLocation;
        this.noNsSchemaLocation = noNsSchemaLocation;
        this.fragment = fragment;
        inlineBinaryFlag = false;
        expectedMimeType = null;
        cycleDetectionStack.reset();
        out.startDocument(this, fragment, knownUri2prefixIndexMap, nsContext);
    }

    public void endDocument()
        throws IOException, SAXException, XMLStreamException
    {
        out.endDocument(fragment);
    }

    public void close()
    {
        out = null;
        clearCurrentProperty();
        popCoordinator();
    }

    public void addInscopeBinding(String nsUri, String prefix)
    {
        nsContext.put(nsUri, prefix);
    }

    public String getXMIMEContentType()
    {
        String v = grammar.getXMIMEContentType(cycleDetectionStack.peek());
        if(v != null)
            return v;
        if(expectedMimeType != null)
            return expectedMimeType.toString();
        else
            return null;
    }

    private void startElement()
    {
        nse = nse.push();
        if(!seenRoot)
        {
            if(grammar.getXmlNsSet() != null)
            {
                XmlNs xmlNs;
                for(Iterator iterator = grammar.getXmlNsSet().iterator(); iterator.hasNext(); nsContext.declareNsUri(xmlNs.namespaceURI(), xmlNs.prefix() != null ? xmlNs.prefix() : "", xmlNs.prefix() != null))
                    xmlNs = (XmlNs)iterator.next();

            }
            String knownUris[] = nameList.namespaceURIs;
            for(int i = 0; i < knownUris.length; i++)
                knownUri2prefixIndexMap[i] = nsContext.declareNsUri(knownUris[i], null, nameList.nsUriCannotBeDefaulted[i]);

            String uris[] = nsContext.getPrefixMapper().getPreDeclaredNamespaceUris();
            if(uris != null)
            {
                String as[] = uris;
                int j = as.length;
                for(int k = 0; k < j; k++)
                {
                    String uri = as[k];
                    if(uri != null)
                        nsContext.declareNsUri(uri, null, false);
                }

            }
            String pairs[] = nsContext.getPrefixMapper().getPreDeclaredNamespaceUris2();
            if(pairs != null)
            {
                for(int i = 0; i < pairs.length; i += 2)
                {
                    String prefix = pairs[i];
                    String nsUri = pairs[i + 1];
                    if(prefix != null && nsUri != null)
                        nsContext.put(nsUri, prefix);
                }

            }
            if(schemaLocation != null || noNsSchemaLocation != null)
                nsContext.declareNsUri("http://www.w3.org/2001/XMLSchema-instance", "xsi", true);
        }
        nsContext.collectionMode = true;
        textHasAlreadyPrinted = false;
    }

    public MimeType setExpectedMimeType(MimeType expectedMimeType)
    {
        MimeType old = this.expectedMimeType;
        this.expectedMimeType = expectedMimeType;
        return old;
    }

    public boolean setInlineBinaryFlag(boolean value)
    {
        boolean old = inlineBinaryFlag;
        inlineBinaryFlag = value;
        return old;
    }

    public boolean getInlineBinaryFlag()
    {
        return inlineBinaryFlag;
    }

    public QName setSchemaType(QName st)
    {
        QName old = schemaType;
        schemaType = st;
        return old;
    }

    public QName getSchemaType()
    {
        return schemaType;
    }

    public void setObjectIdentityCycleDetection(boolean val)
    {
        cycleDetectionStack.setUseIdentity(val);
    }

    public boolean getObjectIdentityCycleDetection()
    {
        return cycleDetectionStack.getUseIdentity();
    }

    void reconcileID()
        throws SAXException
    {
        idReferencedObjects.removeAll(objectsWithId);
        for(Iterator iterator = idReferencedObjects.iterator(); iterator.hasNext();)
        {
            Object idObj = iterator.next();
            try
            {
                String id = getIdFromObject(idObj);
                reportError(new NotIdentifiableEventImpl(1, Messages.DANGLING_IDREF.format(new Object[] {
                    id
                }), new ValidationEventLocatorImpl(idObj)));
            }
            catch(JAXBException jaxbexception) { }
        }

        idReferencedObjects.clear();
        objectsWithId.clear();
    }

    public boolean handleError(Exception e)
    {
        return handleError(e, cycleDetectionStack.peek(), null);
    }

    public boolean handleError(Exception e, Object source, String fieldName)
    {
        return handleEvent(new ValidationEventImpl(1, e.getMessage(), new ValidationEventLocatorExImpl(source, fieldName), e));
    }

    public boolean handleEvent(ValidationEvent event)
    {
        try
        {
            return marshaller.getEventHandler().handleEvent(event);
        }
        catch(JAXBException e)
        {
            throw new Error(e);
        }
    }

    private void reportMissingObjectError(String fieldName)
        throws SAXException
    {
        reportError(new ValidationEventImpl(1, Messages.MISSING_OBJECT.format(new Object[] {
            fieldName
        }), getCurrentLocation(fieldName), new NullPointerException()));
    }

    public void errorMissingId(Object obj)
        throws SAXException
    {
        reportError(new ValidationEventImpl(1, Messages.MISSING_ID.format(new Object[] {
            obj
        }), new ValidationEventLocatorImpl(obj)));
    }

    public ValidationEventLocator getCurrentLocation(String fieldName)
    {
        return new ValidationEventLocatorExImpl(cycleDetectionStack.peek(), fieldName);
    }

    protected ValidationEventLocator getLocation()
    {
        return getCurrentLocation(null);
    }

    public Property getCurrentProperty()
    {
        return (Property)currentProperty.get();
    }

    public void clearCurrentProperty()
    {
        if(currentProperty != null)
            currentProperty.remove();
    }

    public static XMLSerializer getInstance()
    {
        return (XMLSerializer)Coordinator._getInstance();
    }

    public final JAXBContextImpl grammar;
    private XmlOutput out;
    public final NameList nameList;
    public final int knownUri2prefixIndexMap[];
    private final NamespaceContextImpl nsContext = new NamespaceContextImpl(this);
    private com.sun.xml.bind.v2.runtime.output.NamespaceContextImpl.Element nse;
    ThreadLocal currentProperty;
    private boolean textHasAlreadyPrinted;
    private boolean seenRoot;
    private final MarshallerImpl marshaller;
    private final Set idReferencedObjects = new HashSet();
    private final Set objectsWithId = new HashSet();
    private final CollisionCheckStack cycleDetectionStack = new CollisionCheckStack();
    private String schemaLocation;
    private String noNsSchemaLocation;
    private Transformer identityTransformer;
    private ContentHandlerAdaptor contentHandlerAdapter;
    private boolean fragment;
    private Base64Data base64Data;
    private final IntData intData = new IntData();
    public AttachmentMarshaller attachmentMarshaller;
    private MimeType expectedMimeType;
    private boolean inlineBinaryFlag;
    private QName schemaType;

}
