// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeBuiltinLeafInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.istack.ByteArrayDataSource;
import com.sun.xml.bind.DatatypeConverterImpl;
import com.sun.xml.bind.Util;
import com.sun.xml.bind.WhiteSpaceProcessor;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.TODO;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.model.runtime.RuntimeBuiltinLeafInfo;
import com.sun.xml.bind.v2.runtime.Name;
import com.sun.xml.bind.v2.runtime.NamespaceContext2;
import com.sun.xml.bind.v2.runtime.Transducer;
import com.sun.xml.bind.v2.runtime.XMLSerializer;
import com.sun.xml.bind.v2.runtime.output.Pcdata;
import com.sun.xml.bind.v2.runtime.unmarshaller.Base64Data;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import com.sun.xml.bind.v2.util.ByteArrayOutputStreamEx;
import com.sun.xml.bind.v2.util.DataSourceSource;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.MimeType;
import javax.activation.MimeTypeParseException;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import javax.xml.bind.MarshalException;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.Duration;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.stream.StreamResult;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            BuiltinLeafInfoImpl, Messages

public abstract class RuntimeBuiltinLeafInfoImpl extends BuiltinLeafInfoImpl
    implements RuntimeBuiltinLeafInfo, Transducer
{
    private static class StringImplImpl extends StringImpl
    {

        public String parse(CharSequence text)
        {
            return text.toString();
        }

        public String print(String s)
        {
            return s;
        }

        public final void writeText(XMLSerializer w, String o, String fieldName)
            throws IOException, SAXException, XMLStreamException
        {
            w.text(o, fieldName);
        }

        public final void writeLeafElement(XMLSerializer w, Name tagName, String o, String fieldName)
            throws IOException, SAXException, XMLStreamException
        {
            w.leafElement(tagName, o, fieldName);
        }

        public volatile void writeLeafElement(XMLSerializer xmlserializer, Name name, Object obj, String s)
            throws IOException, SAXException, XMLStreamException, AccessorException
        {
            writeLeafElement(xmlserializer, name, (String)obj, s);
        }

        public volatile void writeText(XMLSerializer xmlserializer, Object obj, String s)
            throws IOException, SAXException, XMLStreamException, AccessorException
        {
            writeText(xmlserializer, (String)obj, s);
        }

        public volatile String print(Object obj)
            throws AccessorException
        {
            return print((String)obj);
        }

        public volatile Object parse(CharSequence charsequence)
            throws AccessorException, SAXException
        {
            return parse(charsequence);
        }

        public volatile CharSequence print(Object obj)
            throws AccessorException
        {
            return print((String)obj);
        }

        public StringImplImpl(Class type, QName typeNames[])
        {
            super(type, typeNames);
        }
    }

    private static class UUIDImpl extends StringImpl
    {

        public UUID parse(CharSequence text)
            throws SAXException
        {
            TODO.checkSpec("JSR222 Issue #42");
            try
            {
                return UUID.fromString(WhiteSpaceProcessor.trim(text).toString());
            }
            catch(IllegalArgumentException e)
            {
                UnmarshallingContext.getInstance().handleError(e);
            }
            return null;
        }

        public String print(UUID v)
        {
            return v.toString();
        }

        public volatile String print(Object obj)
            throws AccessorException
        {
            return print((UUID)obj);
        }

        public volatile Object parse(CharSequence charsequence)
            throws AccessorException, SAXException
        {
            return parse(charsequence);
        }

        public volatile CharSequence print(Object obj)
            throws AccessorException
        {
            return print((UUID)obj);
        }

        public UUIDImpl()
        {
            super(java/util/UUID, new QName[] {
                RuntimeBuiltinLeafInfoImpl.createXS("string")
            });
        }
    }

    private static abstract class PcdataImpl extends RuntimeBuiltinLeafInfoImpl
    {

        public abstract Pcdata print(Object obj)
            throws AccessorException;

        public final void writeText(XMLSerializer w, Object o, String fieldName)
            throws IOException, SAXException, XMLStreamException, AccessorException
        {
            w.text(print(o), fieldName);
        }

        public final void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
            throws IOException, SAXException, XMLStreamException, AccessorException
        {
            w.leafElement(tagName, print(o), fieldName);
        }

        public volatile CharSequence print(Object obj)
            throws AccessorException
        {
            return print(obj);
        }

        protected transient PcdataImpl(Class type, QName typeNames[])
        {
            super(type, typeNames, null);
        }
    }

    private static abstract class StringImpl extends RuntimeBuiltinLeafInfoImpl
    {

        public abstract String print(Object obj)
            throws AccessorException;

        public void writeText(XMLSerializer w, Object o, String fieldName)
            throws IOException, SAXException, XMLStreamException, AccessorException
        {
            w.text(print(o), fieldName);
        }

        public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
            throws IOException, SAXException, XMLStreamException, AccessorException
        {
            w.leafElement(tagName, print(o), fieldName);
        }

        public volatile CharSequence print(Object obj)
            throws AccessorException
        {
            return print(obj);
        }

        protected transient StringImpl(Class type, QName typeNames[])
        {
            super(type, typeNames, null);
        }
    }


    private transient RuntimeBuiltinLeafInfoImpl(Class type, QName typeNames[])
    {
        super(type, typeNames);
        LEAVES.put(type, this);
    }

    public final Class getClazz()
    {
        return (Class)getType();
    }

    public final Transducer getTransducer()
    {
        return this;
    }

    public boolean useNamespace()
    {
        return false;
    }

    public void declareNamespace(Object obj, XMLSerializer xmlserializer)
        throws AccessorException
    {
    }

    public QName getTypeName(Object instance)
    {
        return null;
    }

    private static QName createXS(String typeName)
    {
        return new QName("http://www.w3.org/2001/XMLSchema", typeName);
    }

    private static byte[] decodeBase64(CharSequence text)
    {
        if(text instanceof Base64Data)
        {
            Base64Data base64Data = (Base64Data)text;
            return base64Data.getExact();
        } else
        {
            return DatatypeConverterImpl._parseBase64Binary(text.toString());
        }
    }

    private static void checkXmlGregorianCalendarFieldRef(QName type, XMLGregorianCalendar cal)
        throws MarshalException
    {
        StringBuilder buf = new StringBuilder();
        int bitField = ((Integer)xmlGregorianCalendarFieldRef.get(type)).intValue();
        int l = 1;
        int pos = 0;
        do
        {
            if(bitField == 0)
                break;
            int bit = bitField & 1;
            bitField >>>= 4;
            pos++;
            if(bit == 1)
                switch(pos)
                {
                case 7: // '\007'
                default:
                    break;

                case 1: // '\001'
                    if(cal.getSecond() == 0x80000000)
                        buf.append("  ").append(Messages.XMLGREGORIANCALENDAR_SEC);
                    break;

                case 2: // '\002'
                    if(cal.getMinute() == 0x80000000)
                        buf.append("  ").append(Messages.XMLGREGORIANCALENDAR_MIN);
                    break;

                case 3: // '\003'
                    if(cal.getHour() == 0x80000000)
                        buf.append("  ").append(Messages.XMLGREGORIANCALENDAR_HR);
                    break;

                case 4: // '\004'
                    if(cal.getDay() == 0x80000000)
                        buf.append("  ").append(Messages.XMLGREGORIANCALENDAR_DAY);
                    break;

                case 5: // '\005'
                    if(cal.getMonth() == 0x80000000)
                        buf.append("  ").append(Messages.XMLGREGORIANCALENDAR_MONTH);
                    break;

                case 6: // '\006'
                    if(cal.getYear() == 0x80000000)
                        buf.append("  ").append(Messages.XMLGREGORIANCALENDAR_YEAR);
                    break;
                }
        } while(true);
        if(buf.length() > 0)
            throw new MarshalException((new StringBuilder()).append(Messages.XMLGREGORIANCALENDAR_INVALID.format(new Object[] {
                type.getLocalPart()
            })).append(buf.toString()).toString());
        else
            return;
    }


    private static final Logger logger;
    public static final Map LEAVES = new HashMap();
    public static final RuntimeBuiltinLeafInfoImpl STRING;
    private static final String DATE = "date";
    public static final java.util.List builtinBeanInfos;
    public static final String MAP_ANYURI_TO_URI = "mapAnyUriToUri";
    public static final String USE_OLD_GMONTH_MAPPING = "jaxb.ri.useOldGmonthMapping";
    private static final Map xmlGregorianCalendarFormatString;
    private static final Map xmlGregorianCalendarFieldRef;

    static 
    {
        logger = Util.getClassLogger();
        String MAP_ANYURI_TO_URI_VALUE = (String)AccessController.doPrivileged(new PrivilegedAction() {

            public String run()
            {
                return System.getProperty("mapAnyUriToUri");
            }

            public volatile Object run()
            {
                return run();
            }

        }
);
        QName qnames[] = MAP_ANYURI_TO_URI_VALUE != null ? (new QName[] {
            createXS("string"), createXS("anySimpleType"), createXS("normalizedString"), createXS("token"), createXS("language"), createXS("Name"), createXS("NCName"), createXS("NMTOKEN"), createXS("ENTITY")
        }) : (new QName[] {
            createXS("string"), createXS("anySimpleType"), createXS("normalizedString"), createXS("anyURI"), createXS("token"), createXS("language"), createXS("Name"), createXS("NCName"), createXS("NMTOKEN"), createXS("ENTITY")
        });
        STRING = new StringImplImpl(java/lang/String, qnames);
        ArrayList secondaryList = new ArrayList();
        secondaryList.add(new StringImpl(java/lang/Character, new QName[] {
            createXS("unsignedShort")
        }) {

            public Character parse(CharSequence text)
            {
                return Character.valueOf((char)DatatypeConverterImpl._parseInt(text));
            }

            public String print(Character v)
            {
                return Integer.toString(v.charValue());
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Character)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Character)obj);
            }

        }
);
        secondaryList.add(new StringImpl(java/util/Calendar, new QName[] {
            DatatypeConstants.DATETIME
        }) {

            public Calendar parse(CharSequence text)
            {
                return DatatypeConverterImpl._parseDateTime(text.toString());
            }

            public String print(Calendar v)
            {
                return DatatypeConverterImpl._printDateTime(v);
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Calendar)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Calendar)obj);
            }

        }
);
        secondaryList.add(new StringImpl(java/util/GregorianCalendar, new QName[] {
            DatatypeConstants.DATETIME
        }) {

            public GregorianCalendar parse(CharSequence text)
            {
                return DatatypeConverterImpl._parseDateTime(text.toString());
            }

            public String print(GregorianCalendar v)
            {
                return DatatypeConverterImpl._printDateTime(v);
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((GregorianCalendar)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((GregorianCalendar)obj);
            }

        }
);
        secondaryList.add(new StringImpl(java/util/Date, new QName[] {
            DatatypeConstants.DATETIME
        }) {

            public Date parse(CharSequence text)
            {
                return DatatypeConverterImpl._parseDateTime(text.toString()).getTime();
            }

            public String print(Date v)
            {
                XMLSerializer xs = XMLSerializer.getInstance();
                QName type = xs.getSchemaType();
                GregorianCalendar cal = new GregorianCalendar(0, 0, 0);
                cal.setTime(v);
                if(type != null && "http://www.w3.org/2001/XMLSchema".equals(type.getNamespaceURI()) && "date".equals(type.getLocalPart()))
                    return DatatypeConverterImpl._printDate(cal);
                else
                    return DatatypeConverterImpl._printDateTime(cal);
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Date)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Date)obj);
            }

        }
);
        secondaryList.add(new StringImpl(java/io/File, new QName[] {
            createXS("string")
        }) {

            public File parse(CharSequence text)
            {
                return new File(WhiteSpaceProcessor.trim(text).toString());
            }

            public String print(File v)
            {
                return v.getPath();
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((File)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((File)obj);
            }

        }
);
        secondaryList.add(new StringImpl(java/net/URL, new QName[] {
            createXS("anyURI")
        }) {

            public URL parse(CharSequence text)
                throws SAXException
            {
                TODO.checkSpec("JSR222 Issue #42");
                try
                {
                    return new URL(WhiteSpaceProcessor.trim(text).toString());
                }
                catch(MalformedURLException e)
                {
                    UnmarshallingContext.getInstance().handleError(e);
                }
                return null;
            }

            public String print(URL v)
            {
                return v.toExternalForm();
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((URL)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((URL)obj);
            }

        }
);
        if(MAP_ANYURI_TO_URI_VALUE == null)
            secondaryList.add(new StringImpl(java/net/URI, new QName[] {
                createXS("string")
            }) {

                public URI parse(CharSequence text)
                    throws SAXException
                {
                    try
                    {
                        return new URI(text.toString());
                    }
                    catch(URISyntaxException e)
                    {
                        UnmarshallingContext.getInstance().handleError(e);
                    }
                    return null;
                }

                public String print(URI v)
                {
                    return v.toString();
                }

                public volatile String print(Object obj)
                    throws AccessorException
                {
                    return print((URI)obj);
                }

                public volatile Object parse(CharSequence charsequence)
                    throws AccessorException, SAXException
                {
                    return parse(charsequence);
                }

                public volatile CharSequence print(Object obj)
                    throws AccessorException
                {
                    return print((URI)obj);
                }

            }
);
        secondaryList.add(new StringImpl(java/lang/Class, new QName[] {
            createXS("string")
        }) {

            public Class parse(CharSequence text)
                throws SAXException
            {
                TODO.checkSpec("JSR222 Issue #42");
                String name;
                name = WhiteSpaceProcessor.trim(text).toString();
                ClassLoader cl = UnmarshallingContext.getInstance().classLoader;
                if(cl == null)
                    cl = Thread.currentThread().getContextClassLoader();
                if(cl != null)
                    return cl.loadClass(name);
                try
                {
                    return Class.forName(name);
                }
                catch(ClassNotFoundException e)
                {
                    UnmarshallingContext.getInstance().handleError(e);
                }
                return null;
            }

            public String print(Class v)
            {
                return v.getName();
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Class)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Class)obj);
            }

        }
);
        secondaryList.add(new PcdataImpl(java/awt/Image, new QName[] {
            createXS("base64Binary")
        }) {

            public Image parse(CharSequence text)
                throws SAXException
            {
                InputStream is;
                if(text instanceof Base64Data)
                    is = ((Base64Data)text).getInputStream();
                else
                    is = new ByteArrayInputStream(RuntimeBuiltinLeafInfoImpl.decodeBase64(text));
                BufferedImage bufferedimage = ImageIO.read(is);
                is.close();
                return bufferedimage;
                Exception exception;
                exception;
                is.close();
                throw exception;
                IOException e;
                e;
                UnmarshallingContext.getInstance().handleError(e);
                return null;
            }

            private BufferedImage convertToBufferedImage(Image image)
                throws IOException
            {
                if(image instanceof BufferedImage)
                    return (BufferedImage)image;
                MediaTracker tracker = new MediaTracker(new Component() {

                    final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
                        super();
                    }
                }
);
                tracker.addImage(image, 0);
                try
                {
                    tracker.waitForAll();
                }
                catch(InterruptedException e)
                {
                    throw new IOException(e.getMessage());
                }
                BufferedImage bufImage = new BufferedImage(image.getWidth(null), image.getHeight(null), 2);
                Graphics g = bufImage.createGraphics();
                g.drawImage(image, 0, 0, null);
                return bufImage;
            }

            public Base64Data print(Image v)
            {
                ByteArrayOutputStreamEx imageData = new ByteArrayOutputStreamEx();
                XMLSerializer xs = XMLSerializer.getInstance();
                String mimeType = xs.getXMIMEContentType();
                if(mimeType == null || mimeType.startsWith("image/*"))
                    mimeType = "image/png";
                try
                {
                    Iterator itr = ImageIO.getImageWritersByMIMEType(mimeType);
                    if(itr.hasNext())
                    {
                        ImageWriter w = (ImageWriter)itr.next();
                        ImageOutputStream os = ImageIO.createImageOutputStream(imageData);
                        w.setOutput(os);
                        w.write(convertToBufferedImage(v));
                        os.close();
                        w.dispose();
                    } else
                    {
                        xs.handleEvent(new ValidationEventImpl(1, Messages.NO_IMAGE_WRITER.format(new Object[] {
                            mimeType
                        }), xs.getCurrentLocation(null)));
                        throw new RuntimeException((new StringBuilder()).append("no encoder for MIME type ").append(mimeType).toString());
                    }
                }
                catch(IOException e)
                {
                    xs.handleError(e);
                    throw new RuntimeException(e);
                }
                Base64Data bd = new Base64Data();
                imageData.set(bd, mimeType);
                return bd;
            }

            public volatile Pcdata print(Object obj)
                throws AccessorException
            {
                return print((Image)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Image)obj);
            }

        }
);
        secondaryList.add(new PcdataImpl(javax/activation/DataHandler, new QName[] {
            createXS("base64Binary")
        }) {

            public DataHandler parse(CharSequence text)
            {
                if(text instanceof Base64Data)
                    return ((Base64Data)text).getDataHandler();
                else
                    return new DataHandler(new ByteArrayDataSource(RuntimeBuiltinLeafInfoImpl.decodeBase64(text), UnmarshallingContext.getInstance().getXMIMEContentType()));
            }

            public Base64Data print(DataHandler v)
            {
                Base64Data bd = new Base64Data();
                bd.set(v);
                return bd;
            }

            public volatile Pcdata print(Object obj)
                throws AccessorException
            {
                return print((DataHandler)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((DataHandler)obj);
            }

        }
);
        secondaryList.add(new PcdataImpl(javax/xml/transform/Source, new QName[] {
            createXS("base64Binary")
        }) {

            public Source parse(CharSequence text)
                throws SAXException
            {
                if(text instanceof Base64Data)
                    return new DataSourceSource(((Base64Data)text).getDataHandler());
                try
                {
                    return new DataSourceSource(new ByteArrayDataSource(RuntimeBuiltinLeafInfoImpl.decodeBase64(text), UnmarshallingContext.getInstance().getXMIMEContentType()));
                }
                catch(MimeTypeParseException e)
                {
                    UnmarshallingContext.getInstance().handleError(e);
                }
                return null;
            }

            public Base64Data print(Source v)
            {
                XMLSerializer xs = XMLSerializer.getInstance();
                Base64Data bd = new Base64Data();
                String contentType = xs.getXMIMEContentType();
                MimeType mt = null;
                if(contentType != null)
                    try
                    {
                        mt = new MimeType(contentType);
                    }
                    catch(MimeTypeParseException e)
                    {
                        xs.handleError(e);
                    }
                if(v instanceof DataSourceSource)
                {
                    DataSource ds = ((DataSourceSource)v).getDataSource();
                    String dsct = ds.getContentType();
                    if(dsct != null && (contentType == null || contentType.equals(dsct)))
                    {
                        bd.set(new DataHandler(ds));
                        return bd;
                    }
                }
                String charset = null;
                if(mt != null)
                    charset = mt.getParameter("charset");
                if(charset == null)
                    charset = "UTF-8";
                try
                {
                    ByteArrayOutputStreamEx baos = new ByteArrayOutputStreamEx();
                    Transformer tr = xs.getIdentityTransformer();
                    String defaultEncoding = tr.getOutputProperty("encoding");
                    tr.setOutputProperty("encoding", charset);
                    tr.transform(v, new StreamResult(new OutputStreamWriter(baos, charset)));
                    tr.setOutputProperty("encoding", defaultEncoding);
                    baos.set(bd, (new StringBuilder()).append("application/xml; charset=").append(charset).toString());
                    return bd;
                }
                catch(TransformerException e)
                {
                    xs.handleError(e);
                }
                catch(UnsupportedEncodingException e)
                {
                    xs.handleError(e);
                }
                bd.set(new byte[0], "application/xml");
                return bd;
            }

            public volatile Pcdata print(Object obj)
                throws AccessorException
            {
                return print((Source)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Source)obj);
            }

        }
);
        secondaryList.add(new StringImpl(javax/xml/datatype/XMLGregorianCalendar, new QName[] {
            createXS("anySimpleType"), DatatypeConstants.DATE, DatatypeConstants.DATETIME, DatatypeConstants.TIME, DatatypeConstants.GMONTH, DatatypeConstants.GDAY, DatatypeConstants.GYEAR, DatatypeConstants.GYEARMONTH, DatatypeConstants.GMONTHDAY
        }) {

            public String print(XMLGregorianCalendar cal)
            {
                XMLSerializer xs = XMLSerializer.getInstance();
                QName type = xs.getSchemaType();
                if(type != null)
                    try
                    {
                        RuntimeBuiltinLeafInfoImpl.checkXmlGregorianCalendarFieldRef(type, cal);
                        String format = (String)RuntimeBuiltinLeafInfoImpl.xmlGregorianCalendarFormatString.get(type);
                        if(format != null)
                            return format(format, cal);
                    }
                    catch(MarshalException e)
                    {
                        xs.handleEvent(new ValidationEventImpl(0, e.getMessage(), xs.getCurrentLocation(null)));
                        return "";
                    }
                return cal.toXMLFormat();
            }

            public XMLGregorianCalendar parse(CharSequence lexical)
                throws SAXException
            {
                try
                {
                    return DatatypeConverterImpl.getDatatypeFactory().newXMLGregorianCalendar(lexical.toString().trim());
                }
                catch(Exception e)
                {
                    UnmarshallingContext.getInstance().handleError(e);
                }
                return null;
            }

            private String format(String format, XMLGregorianCalendar value)
            {
                StringBuilder buf = new StringBuilder();
                int fidx = 0;
                int flen = format.length();
label0:
                do
                {
                    do
                    {
                        if(fidx >= flen)
                            break label0;
                        char fch = format.charAt(fidx++);
                        if(fch == '%')
                            break;
                        buf.append(fch);
                    } while(true);
                    switch(format.charAt(fidx++))
                    {
                    case 89: // 'Y'
                        printNumber(buf, value.getEonAndYear(), 4);
                        break;

                    case 77: // 'M'
                        printNumber(buf, value.getMonth(), 2);
                        break;

                    case 68: // 'D'
                        printNumber(buf, value.getDay(), 2);
                        break;

                    case 104: // 'h'
                        printNumber(buf, value.getHour(), 2);
                        break;

                    case 109: // 'm'
                        printNumber(buf, value.getMinute(), 2);
                        break;

                    case 115: // 's'
                        printNumber(buf, value.getSecond(), 2);
                        if(value.getFractionalSecond() != null)
                        {
                            String frac = value.getFractionalSecond().toPlainString();
                            buf.append(frac.substring(1, frac.length()));
                        }
                        break;

                    case 122: // 'z'
                        int offset = value.getTimezone();
                        if(offset == 0)
                            buf.append('Z');
                        else
                        if(offset != 0x80000000)
                        {
                            if(offset < 0)
                            {
                                buf.append('-');
                                offset *= -1;
                            } else
                            {
                                buf.append('+');
                            }
                            printNumber(buf, offset / 60, 2);
                            buf.append(':');
                            printNumber(buf, offset % 60, 2);
                        }
                        break;

                    default:
                        throw new InternalError();
                    }
                } while(true);
                return buf.toString();
            }

            private void printNumber(StringBuilder out, BigInteger number, int nDigits)
            {
                String s = number.toString();
                for(int i = s.length(); i < nDigits; i++)
                    out.append('0');

                out.append(s);
            }

            private void printNumber(StringBuilder out, int number, int nDigits)
            {
                String s = String.valueOf(number);
                for(int i = s.length(); i < nDigits; i++)
                    out.append('0');

                out.append(s);
            }

            public QName getTypeName(XMLGregorianCalendar cal)
            {
                return cal.getXMLSchemaType();
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((XMLGregorianCalendar)obj);
            }

            public volatile QName getTypeName(Object obj)
            {
                return getTypeName((XMLGregorianCalendar)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((XMLGregorianCalendar)obj);
            }

        }
);
        ArrayList primaryList = new ArrayList();
        primaryList.add(STRING);
        primaryList.add(new StringImpl(java/lang/Boolean, new QName[] {
            createXS("boolean")
        }) {

            public Boolean parse(CharSequence text)
            {
                return DatatypeConverterImpl._parseBoolean(text);
            }

            public String print(Boolean v)
            {
                return v.toString();
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Boolean)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Boolean)obj);
            }

        }
);
        primaryList.add(new PcdataImpl([B, new QName[] {
            createXS("base64Binary"), createXS("hexBinary")
        }) {

            public byte[] parse(CharSequence text)
            {
                return RuntimeBuiltinLeafInfoImpl.decodeBase64(text);
            }

            public Base64Data print(byte v[])
            {
                XMLSerializer w = XMLSerializer.getInstance();
                Base64Data bd = new Base64Data();
                String mimeType = w.getXMIMEContentType();
                bd.set(v, mimeType);
                return bd;
            }

            public volatile Pcdata print(Object obj)
                throws AccessorException
            {
                return print((byte[])obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((byte[])obj);
            }

        }
);
        primaryList.add(new StringImpl(java/lang/Byte, new QName[] {
            createXS("byte")
        }) {

            public Byte parse(CharSequence text)
            {
                return Byte.valueOf(DatatypeConverterImpl._parseByte(text));
            }

            public String print(Byte v)
            {
                return DatatypeConverterImpl._printByte(v.byteValue());
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Byte)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Byte)obj);
            }

        }
);
        primaryList.add(new StringImpl(java/lang/Short, new QName[] {
            createXS("short"), createXS("unsignedByte")
        }) {

            public Short parse(CharSequence text)
            {
                return Short.valueOf(DatatypeConverterImpl._parseShort(text));
            }

            public String print(Short v)
            {
                return DatatypeConverterImpl._printShort(v.shortValue());
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Short)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Short)obj);
            }

        }
);
        primaryList.add(new StringImpl(java/lang/Integer, new QName[] {
            createXS("int"), createXS("unsignedShort")
        }) {

            public Integer parse(CharSequence text)
            {
                return Integer.valueOf(DatatypeConverterImpl._parseInt(text));
            }

            public String print(Integer v)
            {
                return DatatypeConverterImpl._printInt(v.intValue());
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Integer)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Integer)obj);
            }

        }
);
        primaryList.add(new StringImpl(java/lang/Long, new QName[] {
            createXS("long"), createXS("unsignedInt")
        }) {

            public Long parse(CharSequence text)
            {
                return Long.valueOf(DatatypeConverterImpl._parseLong(text));
            }

            public String print(Long v)
            {
                return DatatypeConverterImpl._printLong(v.longValue());
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Long)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Long)obj);
            }

        }
);
        primaryList.add(new StringImpl(java/lang/Float, new QName[] {
            createXS("float")
        }) {

            public Float parse(CharSequence text)
            {
                return Float.valueOf(DatatypeConverterImpl._parseFloat(text.toString()));
            }

            public String print(Float v)
            {
                return DatatypeConverterImpl._printFloat(v.floatValue());
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Float)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Float)obj);
            }

        }
);
        primaryList.add(new StringImpl(java/lang/Double, new QName[] {
            createXS("double")
        }) {

            public Double parse(CharSequence text)
            {
                return Double.valueOf(DatatypeConverterImpl._parseDouble(text));
            }

            public String print(Double v)
            {
                return DatatypeConverterImpl._printDouble(v.doubleValue());
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Double)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Double)obj);
            }

        }
);
        primaryList.add(new StringImpl(java/math/BigInteger, new QName[] {
            createXS("integer"), createXS("positiveInteger"), createXS("negativeInteger"), createXS("nonPositiveInteger"), createXS("nonNegativeInteger"), createXS("unsignedLong")
        }) {

            public BigInteger parse(CharSequence text)
            {
                return DatatypeConverterImpl._parseInteger(text);
            }

            public String print(BigInteger v)
            {
                return DatatypeConverterImpl._printInteger(v);
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((BigInteger)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((BigInteger)obj);
            }

        }
);
        primaryList.add(new StringImpl(java/math/BigDecimal, new QName[] {
            createXS("decimal")
        }) {

            public BigDecimal parse(CharSequence text)
            {
                return DatatypeConverterImpl._parseDecimal(text.toString());
            }

            public String print(BigDecimal v)
            {
                return DatatypeConverterImpl._printDecimal(v);
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((BigDecimal)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((BigDecimal)obj);
            }

        }
);
        primaryList.add(new StringImpl(javax/xml/namespace/QName, new QName[] {
            createXS("QName")
        }) {

            public QName parse(CharSequence text)
                throws SAXException
            {
                try
                {
                    return DatatypeConverterImpl._parseQName(text.toString(), UnmarshallingContext.getInstance());
                }
                catch(IllegalArgumentException e)
                {
                    UnmarshallingContext.getInstance().handleError(e);
                }
                return null;
            }

            public String print(QName v)
            {
                return DatatypeConverterImpl._printQName(v, XMLSerializer.getInstance().getNamespaceContext());
            }

            public boolean useNamespace()
            {
                return true;
            }

            public void declareNamespace(QName v, XMLSerializer w)
            {
                w.getNamespaceContext().declareNamespace(v.getNamespaceURI(), v.getPrefix(), false);
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((QName)obj);
            }

            public volatile void declareNamespace(Object obj, XMLSerializer xmlserializer)
                throws AccessorException
            {
                declareNamespace((QName)obj, xmlserializer);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((QName)obj);
            }

        }
);
        if(MAP_ANYURI_TO_URI_VALUE != null)
            primaryList.add(new StringImpl(java/net/URI, new QName[] {
                createXS("anyURI")
            }) {

                public URI parse(CharSequence text)
                    throws SAXException
                {
                    try
                    {
                        return new URI(text.toString());
                    }
                    catch(URISyntaxException e)
                    {
                        UnmarshallingContext.getInstance().handleError(e);
                    }
                    return null;
                }

                public String print(URI v)
                {
                    return v.toString();
                }

                public volatile String print(Object obj)
                    throws AccessorException
                {
                    return print((URI)obj);
                }

                public volatile Object parse(CharSequence charsequence)
                    throws AccessorException, SAXException
                {
                    return parse(charsequence);
                }

                public volatile CharSequence print(Object obj)
                    throws AccessorException
                {
                    return print((URI)obj);
                }

            }
);
        primaryList.add(new StringImpl(javax/xml/datatype/Duration, new QName[] {
            createXS("duration")
        }) {

            public String print(Duration duration)
            {
                return duration.toString();
            }

            public Duration parse(CharSequence lexical)
            {
                TODO.checkSpec("JSR222 Issue #42");
                return DatatypeConverterImpl.getDatatypeFactory().newDuration(lexical.toString());
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Duration)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Duration)obj);
            }

        }
);
        primaryList.add(new StringImpl(java/lang/Void, new QName[0]) {

            public String print(Void value)
            {
                return "";
            }

            public Void parse(CharSequence lexical)
            {
                return null;
            }

            public volatile String print(Object obj)
                throws AccessorException
            {
                return print((Void)obj);
            }

            public volatile Object parse(CharSequence charsequence)
                throws AccessorException, SAXException
            {
                return parse(charsequence);
            }

            public volatile CharSequence print(Object obj)
                throws AccessorException
            {
                return print((Void)obj);
            }

        }
);
        java.util.List l = new ArrayList(secondaryList.size() + primaryList.size() + 1);
        l.addAll(secondaryList);
        try
        {
            l.add(new UUIDImpl());
        }
        catch(LinkageError linkageerror) { }
        l.addAll(primaryList);
        builtinBeanInfos = Collections.unmodifiableList(l);
        xmlGregorianCalendarFormatString = new HashMap();
        Map m = xmlGregorianCalendarFormatString;
        m.put(DatatypeConstants.DATETIME, "%Y-%M-%DT%h:%m:%s%z");
        m.put(DatatypeConstants.DATE, "%Y-%M-%D%z");
        m.put(DatatypeConstants.TIME, "%h:%m:%s%z");
        String oldGmonthMappingProperty = (String)AccessController.doPrivileged(new PrivilegedAction() {

            public String run()
            {
                return System.getProperty("jaxb.ri.useOldGmonthMapping");
            }

            public volatile Object run()
            {
                return run();
            }

        }
);
        if(oldGmonthMappingProperty == null)
        {
            m.put(DatatypeConstants.GMONTH, "--%M%z");
        } else
        {
            if(logger.isLoggable(Level.FINE))
                logger.log(Level.FINE, "Old GMonth mapping used.");
            m.put(DatatypeConstants.GMONTH, "--%M--%z");
        }
        m.put(DatatypeConstants.GDAY, "---%D%z");
        m.put(DatatypeConstants.GYEAR, "%Y%z");
        m.put(DatatypeConstants.GYEARMONTH, "%Y-%M%z");
        m.put(DatatypeConstants.GMONTHDAY, "--%M-%D%z");
        xmlGregorianCalendarFieldRef = new HashMap();
        Map f = xmlGregorianCalendarFieldRef;
        f.put(DatatypeConstants.DATETIME, Integer.valueOf(0x1111111));
        f.put(DatatypeConstants.DATE, Integer.valueOf(0x1111000));
        f.put(DatatypeConstants.TIME, Integer.valueOf(0x1000111));
        f.put(DatatypeConstants.GDAY, Integer.valueOf(0x1001000));
        f.put(DatatypeConstants.GMONTH, Integer.valueOf(0x1010000));
        f.put(DatatypeConstants.GYEAR, Integer.valueOf(0x1100000));
        f.put(DatatypeConstants.GYEARMONTH, Integer.valueOf(0x1110000));
        f.put(DatatypeConstants.GMONTHDAY, Integer.valueOf(0x1011000));
    }




}
