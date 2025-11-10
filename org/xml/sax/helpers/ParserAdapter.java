// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;
import org.xml.sax.*;

// Referenced classes of package org.xml.sax.helpers:
//            AttributesImpl, NamespaceSupport, ParserFactory

public class ParserAdapter
    implements XMLReader, DocumentHandler
{
    final class AttributeListAdapter
        implements Attributes
    {

        void setAttributeList(AttributeList attributelist)
        {
            qAtts = attributelist;
        }

        public int getLength()
        {
            return qAtts.getLength();
        }

        public String getURI(int i)
        {
            return "";
        }

        public String getLocalName(int i)
        {
            return "";
        }

        public String getQName(int i)
        {
            return qAtts.getName(i).intern();
        }

        public String getType(int i)
        {
            return qAtts.getType(i).intern();
        }

        public String getValue(int i)
        {
            return qAtts.getValue(i);
        }

        public int getIndex(String s, String s1)
        {
            return -1;
        }

        public int getIndex(String s)
        {
            int i = atts.getLength();
            for(int j = 0; j < i; j++)
                if(qAtts.getName(j).equals(s))
                    return j;

            return -1;
        }

        public String getType(String s, String s1)
        {
            return null;
        }

        public String getType(String s)
        {
            return qAtts.getType(s).intern();
        }

        public String getValue(String s, String s1)
        {
            return null;
        }

        public String getValue(String s)
        {
            return qAtts.getValue(s);
        }

        private AttributeList qAtts;

        AttributeListAdapter()
        {
        }
    }


    public ParserAdapter()
        throws SAXException
    {
        parsing = false;
        nameParts = new String[3];
        parser = null;
        atts = null;
        namespaces = true;
        prefixes = false;
        uris = false;
        entityResolver = null;
        dtdHandler = null;
        contentHandler = null;
        errorHandler = null;
        String s = System.getProperty("org.xml.sax.parser");
        try
        {
            setup(ParserFactory.makeParser());
        }
        catch(ClassNotFoundException classnotfoundexception)
        {
            throw new SAXException("Cannot find SAX1 driver class " + s, classnotfoundexception);
        }
        catch(IllegalAccessException illegalaccessexception)
        {
            throw new SAXException("SAX1 driver class " + s + " found but cannot be loaded", illegalaccessexception);
        }
        catch(InstantiationException instantiationexception)
        {
            throw new SAXException("SAX1 driver class " + s + " loaded but cannot be instantiated", instantiationexception);
        }
        catch(ClassCastException classcastexception)
        {
            throw new SAXException("SAX1 driver class " + s + " does not implement org.xml.sax.Parser");
        }
        catch(NullPointerException nullpointerexception)
        {
            throw new SAXException("System property org.xml.sax.parser not specified");
        }
    }

    public ParserAdapter(Parser parser1)
    {
        parsing = false;
        nameParts = new String[3];
        parser = null;
        atts = null;
        namespaces = true;
        prefixes = false;
        uris = false;
        entityResolver = null;
        dtdHandler = null;
        contentHandler = null;
        errorHandler = null;
        setup(parser1);
    }

    private void setup(Parser parser1)
    {
        if(parser1 == null)
        {
            throw new NullPointerException("Parser argument must not be null");
        } else
        {
            parser = parser1;
            atts = new AttributesImpl();
            nsSupport = new NamespaceSupport();
            attAdapter = new AttributeListAdapter();
            return;
        }
    }

    public void setFeature(String s, boolean flag)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s.equals("http://xml.org/sax/features/namespaces"))
        {
            checkNotParsing("feature", s);
            namespaces = flag;
            if(!namespaces && !prefixes)
                prefixes = true;
        } else
        if(s.equals("http://xml.org/sax/features/namespace-prefixes"))
        {
            checkNotParsing("feature", s);
            prefixes = flag;
            if(!prefixes && !namespaces)
                namespaces = true;
        } else
        if(s.equals("http://xml.org/sax/features/xmlns-uris"))
        {
            checkNotParsing("feature", s);
            uris = flag;
        } else
        {
            throw new SAXNotRecognizedException("Feature: " + s);
        }
    }

    public boolean getFeature(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(s.equals("http://xml.org/sax/features/namespaces"))
            return namespaces;
        if(s.equals("http://xml.org/sax/features/namespace-prefixes"))
            return prefixes;
        if(s.equals("http://xml.org/sax/features/xmlns-uris"))
            return uris;
        else
            throw new SAXNotRecognizedException("Feature: " + s);
    }

    public void setProperty(String s, Object obj)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        throw new SAXNotRecognizedException("Property: " + s);
    }

    public Object getProperty(String s)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        throw new SAXNotRecognizedException("Property: " + s);
    }

    public void setEntityResolver(EntityResolver entityresolver)
    {
        entityResolver = entityresolver;
    }

    public EntityResolver getEntityResolver()
    {
        return entityResolver;
    }

    public void setDTDHandler(DTDHandler dtdhandler)
    {
        dtdHandler = dtdhandler;
    }

    public DTDHandler getDTDHandler()
    {
        return dtdHandler;
    }

    public void setContentHandler(ContentHandler contenthandler)
    {
        contentHandler = contenthandler;
    }

    public ContentHandler getContentHandler()
    {
        return contentHandler;
    }

    public void setErrorHandler(ErrorHandler errorhandler)
    {
        errorHandler = errorhandler;
    }

    public ErrorHandler getErrorHandler()
    {
        return errorHandler;
    }

    public void parse(String s)
        throws IOException, SAXException
    {
        parse(new InputSource(s));
    }

    public void parse(InputSource inputsource)
        throws IOException, SAXException
    {
        if(parsing)
            throw new SAXException("Parser is already in use");
        setupParser();
        parsing = true;
        try
        {
            parser.parse(inputsource);
        }
        finally
        {
            parsing = false;
        }
        parsing = false;
    }

    public void setDocumentLocator(Locator locator1)
    {
        locator = locator1;
        if(contentHandler != null)
            contentHandler.setDocumentLocator(locator1);
    }

    public void startDocument()
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.startDocument();
    }

    public void endDocument()
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.endDocument();
    }

    public void startElement(String s, AttributeList attributelist)
        throws SAXException
    {
        Vector vector = null;
        if(!namespaces)
        {
            if(contentHandler != null)
            {
                attAdapter.setAttributeList(attributelist);
                contentHandler.startElement("", "", s.intern(), attAdapter);
            }
            return;
        }
        nsSupport.pushContext();
        int i = attributelist.getLength();
        for(int j = 0; j < i; j++)
        {
            String s1 = attributelist.getName(j);
            if(!s1.startsWith("xmlns"))
                continue;
            int i1 = s1.indexOf(':');
            String s2;
            if(i1 == -1 && s1.length() == 5)
            {
                s2 = "";
            } else
            {
                if(i1 != 5)
                    continue;
                s2 = s1.substring(i1 + 1);
            }
            String s5 = attributelist.getValue(j);
            if(!nsSupport.declarePrefix(s2, s5))
                reportError("Illegal Namespace prefix: " + s2);
            else
            if(contentHandler != null)
                contentHandler.startPrefixMapping(s2, s5);
        }

        atts.clear();
        for(int k = 0; k < i; k++)
        {
            String s3 = attributelist.getName(k);
            String s4 = attributelist.getType(k);
            String s6 = attributelist.getValue(k);
            if(s3.startsWith("xmlns"))
            {
                int j1 = s3.indexOf(':');
                String s7;
                if(j1 == -1 && s3.length() == 5)
                    s7 = "";
                else
                if(j1 != 5)
                    s7 = null;
                else
                    s7 = s3.substring(6);
                if(s7 != null)
                {
                    if(prefixes)
                        if(uris)
                            atts.addAttribute("http://www.w3.org/XML/1998/namespace", s7, s3.intern(), s4, s6);
                        else
                            atts.addAttribute("", "", s3.intern(), s4, s6);
                    continue;
                }
            }
            try
            {
                String as1[] = processName(s3, true, true);
                atts.addAttribute(as1[0], as1[1], as1[2], s4, s6);
            }
            catch(SAXException saxexception)
            {
                if(vector == null)
                    vector = new Vector();
                vector.addElement(saxexception);
                atts.addAttribute("", s3, s3, s4, s6);
            }
        }

        if(vector != null && errorHandler != null)
        {
            for(int l = 0; l < vector.size(); l++)
                errorHandler.error((SAXParseException)vector.elementAt(l));

        }
        if(contentHandler != null)
        {
            String as[] = processName(s, false, false);
            contentHandler.startElement(as[0], as[1], as[2], atts);
        }
    }

    public void endElement(String s)
        throws SAXException
    {
        if(!namespaces)
        {
            if(contentHandler != null)
                contentHandler.endElement("", "", s.intern());
            return;
        }
        String as[] = processName(s, false, false);
        if(contentHandler != null)
        {
            contentHandler.endElement(as[0], as[1], as[2]);
            String s1;
            for(Enumeration enumeration = nsSupport.getDeclaredPrefixes(); enumeration.hasMoreElements(); contentHandler.endPrefixMapping(s1))
                s1 = (String)enumeration.nextElement();

        }
        nsSupport.popContext();
    }

    public void characters(char ac[], int i, int j)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.characters(ac, i, j);
    }

    public void ignorableWhitespace(char ac[], int i, int j)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.ignorableWhitespace(ac, i, j);
    }

    public void processingInstruction(String s, String s1)
        throws SAXException
    {
        if(contentHandler != null)
            contentHandler.processingInstruction(s, s1);
    }

    private void setupParser()
    {
        if(!prefixes && !namespaces)
            throw new IllegalStateException();
        nsSupport.reset();
        if(uris)
            nsSupport.setNamespaceDeclUris(true);
        if(entityResolver != null)
            parser.setEntityResolver(entityResolver);
        if(dtdHandler != null)
            parser.setDTDHandler(dtdHandler);
        if(errorHandler != null)
            parser.setErrorHandler(errorHandler);
        parser.setDocumentHandler(this);
        locator = null;
    }

    private String[] processName(String s, boolean flag, boolean flag1)
        throws SAXException
    {
        String as[] = nsSupport.processName(s, nameParts, flag);
        if(as == null)
        {
            if(flag1)
                throw makeException("Undeclared prefix: " + s);
            reportError("Undeclared prefix: " + s);
            as = new String[3];
            as[0] = as[1] = "";
            as[2] = s.intern();
        }
        return as;
    }

    void reportError(String s)
        throws SAXException
    {
        if(errorHandler != null)
            errorHandler.error(makeException(s));
    }

    private SAXParseException makeException(String s)
    {
        if(locator != null)
            return new SAXParseException(s, locator);
        else
            return new SAXParseException(s, null, null, -1, -1);
    }

    private void checkNotParsing(String s, String s1)
        throws SAXNotSupportedException
    {
        if(parsing)
            throw new SAXNotSupportedException("Cannot change " + s + ' ' + s1 + " while parsing");
        else
            return;
    }

    private static final String FEATURES = "http://xml.org/sax/features/";
    private static final String NAMESPACES = "http://xml.org/sax/features/namespaces";
    private static final String NAMESPACE_PREFIXES = "http://xml.org/sax/features/namespace-prefixes";
    private static final String XMLNS_URIs = "http://xml.org/sax/features/xmlns-uris";
    private NamespaceSupport nsSupport;
    private AttributeListAdapter attAdapter;
    private boolean parsing;
    private String nameParts[];
    private Parser parser;
    private AttributesImpl atts;
    private boolean namespaces;
    private boolean prefixes;
    private boolean uris;
    Locator locator;
    EntityResolver entityResolver;
    DTDHandler dtdHandler;
    ContentHandler contentHandler;
    ErrorHandler errorHandler;

}
