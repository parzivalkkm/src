// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarshallerImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.JAXBRIContext;
import com.sun.xml.bind.marshaller.*;
import com.sun.xml.bind.v2.runtime.output.C14nXmlOutput;
import com.sun.xml.bind.v2.runtime.output.ForkXmlOutput;
import com.sun.xml.bind.v2.runtime.output.IndentingUTF8XmlOutput;
import com.sun.xml.bind.v2.runtime.output.NamespaceContextImpl;
import com.sun.xml.bind.v2.runtime.output.SAXOutput;
import com.sun.xml.bind.v2.runtime.output.UTF8XmlOutput;
import com.sun.xml.bind.v2.runtime.output.XMLEventWriterOutput;
import com.sun.xml.bind.v2.runtime.output.XMLStreamWriterOutput;
import com.sun.xml.bind.v2.runtime.output.XmlOutput;
import com.sun.xml.bind.v2.util.FatalAdapter;
import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.bind.*;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.bind.helpers.AbstractMarshallerImpl;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.*;
import javax.xml.transform.Result;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.stream.StreamResult;
import javax.xml.validation.Schema;
import javax.xml.validation.ValidatorHandler;
import org.w3c.dom.Node;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.XMLFilterImpl;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            XMLSerializer, StAXPostInitAction, DomPostInitAction, JAXBContextImpl, 
//            AssociationMap, Messages, JaxBeanInfo, Name

public final class MarshallerImpl extends AbstractMarshallerImpl
    implements ValidationEventHandler
{

    public MarshallerImpl(JAXBContextImpl c, AssociationMap assoc)
    {
        indent = "    ";
        prefixMapper = null;
        escapeHandler = null;
        header = null;
        externalListener = null;
        context = c;
        c14nSupport = context.c14nSupport;
        try
        {
            setEventHandler(this);
        }
        catch(JAXBException e)
        {
            throw new AssertionError(e);
        }
    }

    public JAXBContextImpl getContext()
    {
        return context;
    }

    public void marshal(Object obj, OutputStream out, NamespaceContext inscopeNamespace)
        throws JAXBException
    {
        write(obj, createWriter(out), new StAXPostInitAction(inscopeNamespace, serializer));
    }

    public void marshal(Object obj, XMLStreamWriter writer)
        throws JAXBException
    {
        write(obj, XMLStreamWriterOutput.create(writer, context, escapeHandler), new StAXPostInitAction(writer, serializer));
    }

    public void marshal(Object obj, XMLEventWriter writer)
        throws JAXBException
    {
        write(obj, new XMLEventWriterOutput(writer), new StAXPostInitAction(writer, serializer));
    }

    public void marshal(Object obj, XmlOutput output)
        throws JAXBException
    {
        write(obj, output, null);
    }

    final XmlOutput createXmlOutput(Result result)
        throws JAXBException
    {
        if(result instanceof SAXResult)
            return new SAXOutput(((SAXResult)result).getHandler());
        if(result instanceof DOMResult)
        {
            Node node = ((DOMResult)result).getNode();
            if(node == null)
            {
                org.w3c.dom.Document doc = JAXBContextImpl.createDom(getContext().disableSecurityProcessing);
                ((DOMResult)result).setNode(doc);
                return new SAXOutput(new SAX2DOMEx(doc));
            } else
            {
                return new SAXOutput(new SAX2DOMEx(node));
            }
        }
        if(result instanceof StreamResult)
        {
            StreamResult sr = (StreamResult)result;
            if(sr.getWriter() != null)
                return createWriter(sr.getWriter());
            if(sr.getOutputStream() != null)
                return createWriter(sr.getOutputStream());
            if(sr.getSystemId() != null)
            {
                String fileURL = sr.getSystemId();
                try
                {
                    fileURL = (new URI(fileURL)).getPath();
                }
                catch(URISyntaxException urisyntaxexception) { }
                try
                {
                    FileOutputStream fos = new FileOutputStream(fileURL);
                    if(!$assertionsDisabled && toBeClosed != null)
                    {
                        throw new AssertionError();
                    } else
                    {
                        toBeClosed = fos;
                        return createWriter(fos);
                    }
                }
                catch(IOException e)
                {
                    throw new MarshalException(e);
                }
            }
        }
        throw new MarshalException(Messages.UNSUPPORTED_RESULT.format(new Object[0]));
    }

    final Runnable createPostInitAction(Result result)
    {
        if(result instanceof DOMResult)
        {
            Node node = ((DOMResult)result).getNode();
            return new DomPostInitAction(node, serializer);
        } else
        {
            return null;
        }
    }

    public void marshal(Object target, Result result)
        throws JAXBException
    {
        write(target, createXmlOutput(result), createPostInitAction(result));
    }

    protected final void write(Name rootTagName, JaxBeanInfo bi, Object obj, XmlOutput out, Runnable postInitAction)
        throws JAXBException
    {
        try
        {
            prewrite(out, true, postInitAction);
            serializer.startElement(rootTagName, null);
            if(bi.jaxbType == java/lang/Void || bi.jaxbType == Void.TYPE)
            {
                serializer.endNamespaceDecls(null);
                serializer.endAttributes();
            } else
            if(obj == null)
                serializer.writeXsiNilTrue();
            else
                serializer.childAsXsiType(obj, "root", bi, false);
            serializer.endElement();
            postwrite();
        }
        catch(SAXException e)
        {
            throw new MarshalException(e);
        }
        catch(IOException e)
        {
            throw new MarshalException(e);
        }
        catch(XMLStreamException e)
        {
            throw new MarshalException(e);
        }
        serializer.close();
        break MISSING_BLOCK_LABEL_150;
        Exception exception;
        exception;
        serializer.close();
        throw exception;
        cleanUp();
        break MISSING_BLOCK_LABEL_166;
        Exception exception1;
        exception1;
        cleanUp();
        throw exception1;
    }

    private void write(Object obj, XmlOutput out, Runnable postInitAction)
        throws JAXBException
    {
        if(obj == null)
            throw new IllegalArgumentException(Messages.NOT_MARSHALLABLE.format(new Object[0]));
        if(schema != null)
        {
            ValidatorHandler validator = schema.newValidatorHandler();
            validator.setErrorHandler(new FatalAdapter(serializer));
            XMLFilterImpl f = new XMLFilterImpl() {

                public void startPrefixMapping(String prefix, String uri)
                    throws SAXException
                {
                    super.startPrefixMapping(prefix.intern(), uri.intern());
                }

                final MarshallerImpl this$0;

            
            {
                this.this$0 = MarshallerImpl.this;
                super();
            }
            }
;
            f.setContentHandler(validator);
            out = new ForkXmlOutput(new SAXOutput(f) {

                public void startDocument(XMLSerializer serializer, boolean fragment, int nsUriIndex2prefixIndex[], NamespaceContextImpl nsContext)
                    throws SAXException, IOException, XMLStreamException
                {
                    super.startDocument(serializer, false, nsUriIndex2prefixIndex, nsContext);
                }

                public void endDocument(boolean fragment)
                    throws SAXException, IOException, XMLStreamException
                {
                    super.endDocument(false);
                }

                final MarshallerImpl this$0;

            
            {
                this.this$0 = MarshallerImpl.this;
                super(out);
            }
            }
, out);
        }
        try
        {
            prewrite(out, isFragment(), postInitAction);
            serializer.childAsRoot(obj);
            postwrite();
        }
        catch(SAXException e)
        {
            throw new MarshalException(e);
        }
        catch(IOException e)
        {
            throw new MarshalException(e);
        }
        catch(XMLStreamException e)
        {
            throw new MarshalException(e);
        }
        serializer.close();
        break MISSING_BLOCK_LABEL_170;
        Exception exception;
        exception;
        serializer.close();
        throw exception;
        cleanUp();
        break MISSING_BLOCK_LABEL_186;
        Exception exception1;
        exception1;
        cleanUp();
        throw exception1;
    }

    private void cleanUp()
    {
        if(toBeFlushed != null)
            try
            {
                toBeFlushed.flush();
            }
            catch(IOException e)
            {
                LOGGER.log(Level.SEVERE, e.getMessage(), e);
            }
        if(toBeClosed != null)
            try
            {
                toBeClosed.close();
            }
            catch(IOException e)
            {
                LOGGER.log(Level.SEVERE, e.getMessage(), e);
            }
        toBeFlushed = null;
        toBeClosed = null;
    }

    private void prewrite(XmlOutput out, boolean fragment, Runnable postInitAction)
        throws IOException, SAXException, XMLStreamException
    {
        serializer.startDocument(out, fragment, getSchemaLocation(), getNoNSSchemaLocation());
        if(postInitAction != null)
            postInitAction.run();
        if(prefixMapper != null)
        {
            String decls[] = prefixMapper.getContextualNamespaceDecls();
            if(decls != null)
            {
                for(int i = 0; i < decls.length; i += 2)
                {
                    String prefix = decls[i];
                    String nsUri = decls[i + 1];
                    if(nsUri != null && prefix != null)
                        serializer.addInscopeBinding(nsUri, prefix);
                }

            }
        }
        serializer.setPrefixMapper(prefixMapper);
    }

    private void postwrite()
        throws IOException, SAXException, XMLStreamException
    {
        serializer.endDocument();
        serializer.reconcileID();
    }

    CharacterEscapeHandler getEscapeHandler()
    {
        return escapeHandler;
    }

    protected CharacterEscapeHandler createEscapeHandler(String encoding)
    {
        if(escapeHandler != null)
            return escapeHandler;
        if(encoding.startsWith("UTF"))
            return MinimumEscapeHandler.theInstance;
        try
        {
            return new NioEscapeHandler(getJavaEncoding(encoding));
        }
        catch(Throwable e)
        {
            return DumbEscapeHandler.theInstance;
        }
    }

    public XmlOutput createWriter(Writer w, String encoding)
    {
        if(!(w instanceof BufferedWriter))
            w = new BufferedWriter(w);
        if(!$assertionsDisabled && toBeFlushed != null)
            throw new AssertionError();
        toBeFlushed = w;
        CharacterEscapeHandler ceh = createEscapeHandler(encoding);
        XMLWriter xw;
        if(isFormattedOutput())
        {
            DataWriter d = new DataWriter(w, encoding, ceh);
            d.setIndentStep(indent);
            xw = d;
        } else
        {
            xw = new XMLWriter(w, encoding, ceh);
        }
        xw.setXmlDecl(!isFragment());
        xw.setHeader(header);
        return new SAXOutput(xw);
    }

    public XmlOutput createWriter(Writer w)
    {
        return createWriter(w, getEncoding());
    }

    public XmlOutput createWriter(OutputStream os)
        throws JAXBException
    {
        return createWriter(os, getEncoding());
    }

    public XmlOutput createWriter(OutputStream os, String encoding)
        throws JAXBException
    {
        if(encoding.equals("UTF-8"))
        {
            com.sun.xml.bind.v2.runtime.output.Encoded table[] = context.getUTF8NameTable();
            CharacterEscapeHandler ceh = createEscapeHandler(encoding);
            UTF8XmlOutput out;
            if(isFormattedOutput())
                out = new IndentingUTF8XmlOutput(os, indent, table, ceh);
            else
            if(c14nSupport)
                out = new C14nXmlOutput(os, table, context.c14nSupport, ceh);
            else
                out = new UTF8XmlOutput(os, table, ceh);
            if(header != null)
                out.setHeader(header);
            return out;
        }
        try
        {
            return createWriter(((Writer) (new OutputStreamWriter(os, getJavaEncoding(encoding)))), encoding);
        }
        catch(UnsupportedEncodingException e)
        {
            throw new MarshalException(Messages.UNSUPPORTED_ENCODING.format(new Object[] {
                encoding
            }), e);
        }
    }

    public Object getProperty(String name)
        throws PropertyException
    {
        if("com.sun.xml.bind.indentString".equals(name))
            return indent;
        if("com.sun.xml.bind.characterEscapeHandler".equals(name) || "com.sun.xml.bind.marshaller.CharacterEscapeHandler".equals(name))
            return escapeHandler;
        if("com.sun.xml.bind.namespacePrefixMapper".equals(name))
            return prefixMapper;
        if("com.sun.xml.bind.xmlDeclaration".equals(name))
            return Boolean.valueOf(!isFragment());
        if("com.sun.xml.bind.xmlHeaders".equals(name))
            return header;
        if("com.sun.xml.bind.c14n".equals(name))
            return Boolean.valueOf(c14nSupport);
        if("com.sun.xml.bind.objectIdentitityCycleDetection".equals(name))
            return Boolean.valueOf(serializer.getObjectIdentityCycleDetection());
        else
            return super.getProperty(name);
    }

    public void setProperty(String name, Object value)
        throws PropertyException
    {
        if("com.sun.xml.bind.indentString".equals(name))
        {
            checkString(name, value);
            indent = (String)value;
            return;
        }
        if("com.sun.xml.bind.characterEscapeHandler".equals(name) || "com.sun.xml.bind.marshaller.CharacterEscapeHandler".equals(name))
            if(!(value instanceof CharacterEscapeHandler))
            {
                throw new PropertyException(Messages.MUST_BE_X.format(new Object[] {
                    name, com/sun/xml/bind/marshaller/CharacterEscapeHandler.getName(), value.getClass().getName()
                }));
            } else
            {
                escapeHandler = (CharacterEscapeHandler)value;
                return;
            }
        if("com.sun.xml.bind.namespacePrefixMapper".equals(name))
            if(!(value instanceof NamespacePrefixMapper))
            {
                throw new PropertyException(Messages.MUST_BE_X.format(new Object[] {
                    name, com/sun/xml/bind/marshaller/NamespacePrefixMapper.getName(), value.getClass().getName()
                }));
            } else
            {
                prefixMapper = (NamespacePrefixMapper)value;
                return;
            }
        if("com.sun.xml.bind.xmlDeclaration".equals(name))
        {
            checkBoolean(name, value);
            super.setProperty("jaxb.fragment", Boolean.valueOf(!((Boolean)value).booleanValue()));
            return;
        }
        if("com.sun.xml.bind.xmlHeaders".equals(name))
        {
            checkString(name, value);
            header = (String)value;
            return;
        }
        if("com.sun.xml.bind.c14n".equals(name))
        {
            checkBoolean(name, value);
            c14nSupport = ((Boolean)value).booleanValue();
            return;
        }
        if("com.sun.xml.bind.objectIdentitityCycleDetection".equals(name))
        {
            checkBoolean(name, value);
            serializer.setObjectIdentityCycleDetection(((Boolean)value).booleanValue());
            return;
        } else
        {
            super.setProperty(name, value);
            return;
        }
    }

    private void checkBoolean(String name, Object value)
        throws PropertyException
    {
        if(!(value instanceof Boolean))
            throw new PropertyException(Messages.MUST_BE_X.format(new Object[] {
                name, java/lang/Boolean.getName(), value.getClass().getName()
            }));
        else
            return;
    }

    private void checkString(String name, Object value)
        throws PropertyException
    {
        if(!(value instanceof String))
            throw new PropertyException(Messages.MUST_BE_X.format(new Object[] {
                name, java/lang/String.getName(), value.getClass().getName()
            }));
        else
            return;
    }

    public void setAdapter(Class type, XmlAdapter adapter)
    {
        if(type == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            serializer.putAdapter(type, adapter);
            return;
        }
    }

    public XmlAdapter getAdapter(Class type)
    {
        if(type == null)
            throw new IllegalArgumentException();
        if(serializer.containsAdapter(type))
            return serializer.getAdapter(type);
        else
            return null;
    }

    public void setAttachmentMarshaller(AttachmentMarshaller am)
    {
        serializer.attachmentMarshaller = am;
    }

    public AttachmentMarshaller getAttachmentMarshaller()
    {
        return serializer.attachmentMarshaller;
    }

    public Schema getSchema()
    {
        return schema;
    }

    public void setSchema(Schema s)
    {
        schema = s;
    }

    public boolean handleEvent(ValidationEvent event)
    {
        return false;
    }

    public javax.xml.bind.Marshaller.Listener getListener()
    {
        return externalListener;
    }

    public void setListener(javax.xml.bind.Marshaller.Listener listener)
    {
        externalListener = listener;
    }

    private static final Logger LOGGER = Logger.getLogger(com/sun/xml/bind/v2/runtime/MarshallerImpl.getName());
    private String indent;
    private NamespacePrefixMapper prefixMapper;
    private CharacterEscapeHandler escapeHandler;
    private String header;
    final JAXBContextImpl context;
    protected final XMLSerializer serializer = new XMLSerializer(this);
    private Schema schema;
    private javax.xml.bind.Marshaller.Listener externalListener;
    private boolean c14nSupport;
    private Flushable toBeFlushed;
    private Closeable toBeClosed;
    protected static final String INDENT_STRING = "com.sun.xml.bind.indentString";
    protected static final String PREFIX_MAPPER = "com.sun.xml.bind.namespacePrefixMapper";
    protected static final String ENCODING_HANDLER = "com.sun.xml.bind.characterEscapeHandler";
    protected static final String ENCODING_HANDLER2 = "com.sun.xml.bind.marshaller.CharacterEscapeHandler";
    protected static final String XMLDECLARATION = "com.sun.xml.bind.xmlDeclaration";
    protected static final String XML_HEADERS = "com.sun.xml.bind.xmlHeaders";
    protected static final String C14N = "com.sun.xml.bind.c14n";
    protected static final String OBJECT_IDENTITY_CYCLE_DETECTION = "com.sun.xml.bind.objectIdentitityCycleDetection";
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/MarshallerImpl.desiredAssertionStatus();

}
