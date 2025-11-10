// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XIncludeFilter.scala

package scala.xml.include.sax;

import java.io.*;
import java.net.*;
import java.util.Stack;
import java.util.Vector;
import org.xml.sax.*;
import org.xml.sax.helpers.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.xml.include.*;
import scala.xml.package$;

// Referenced classes of package scala.xml.include.sax:
//            EncodingHeuristics$

public class XIncludeFilter extends XMLFilterImpl
{

    public final String XINCLUDE_NAMESPACE()
    {
        return "http://www.w3.org/2001/XInclude";
    }

    private Stack bases()
    {
        return bases;
    }

    private Stack locators()
    {
        return locators;
    }

    public void setDocumentLocator(Locator locator)
    {
        locators().push(locator);
        String base = locator.getSystemId();
        try
        {
            bases().push(new URL(base));
        }
        catch(MalformedURLException _ex)
        {
            throw new UnsupportedOperationException((new StringBuilder()).append("Unrecognized SYSTEM ID: ").append(base).toString());
        }
        super.setDocumentLocator(locator);
    }

    private int level()
    {
        return level;
    }

    private void level_$eq(int x$1)
    {
        level = x$1;
    }

    public boolean insideIncludeElement()
    {
        return level() != 0;
    }

    public void startElement(String uri, String localName, String qName, Attributes atts1)
    {
label0:
        {
label1:
            {
label2:
                {
                    Attributes atts = atts1;
                    if(level() != 0)
                        break label0;
                    String base = atts1.getValue("http://www.w3.org/XML/1998/namespace", "base");
                    URL parentBase = (URL)bases().peek();
                    URL currentBase = parentBase;
                    String href;
                    String parse;
                    AttributesImpl attsImpl;
                    if(base != null)
                        try
                        {
                            currentBase = new URL(parentBase, base);
                        }
                        catch(MalformedURLException malformedurlexception)
                        {
                            throw new SAXException((new StringBuilder()).append("Malformed base URL: ").append(currentBase).toString(), malformedurlexception);
                        }
                    bases().push(currentBase);
                    if(!uri.equals("http://www.w3.org/2001/XInclude") || !localName.equals("include"))
                        break label1;
                    href = atts1.getValue("href");
                    if(href == null)
                        throw new SAXException("Missing href attribute");
                    parse = atts1.getValue("parse");
                    if(parse == null)
                        parse = "xml";
                    if(parse.equals("text"))
                    {
                        String encoding = atts1.getValue("encoding");
                        includeTextDocument(href, encoding);
                    } else
                    {
                        if(!parse.equals("xml"))
                            break label2;
                        includeXMLDocument(href);
                    }
                    level_$eq(level() + 1);
                    break label0;
                }
                throw new SAXException((new StringBuilder()).append("Illegal value for parse attribute: ").append(parse).toString());
            }
            if(atRoot())
            {
                attsImpl = new AttributesImpl(atts1);
                attsImpl.addAttribute("http://www.w3.org/XML/1998/namespace", "base", "xml:base", "CDATA", currentBase.toExternalForm());
                atts = attsImpl;
                atRoot_$eq(false);
            }
            super.startElement(uri, localName, qName, atts);
        }
    }

    public void endElement(String uri, String localName, String qName)
    {
        if(uri.equals("http://www.w3.org/2001/XInclude") && localName.equals("include"))
            level_$eq(level() - 1);
        else
        if(level() == 0)
        {
            bases().pop();
            super.endElement(uri, localName, qName);
        }
    }

    private int depth()
    {
        return depth;
    }

    private void depth_$eq(int x$1)
    {
        depth = x$1;
    }

    public void startDocument()
    {
        level_$eq(0);
        if(depth() == 0)
            super.startDocument();
        depth_$eq(depth() + 1);
    }

    public void endDocument()
    {
        locators().pop();
        bases().pop();
        depth_$eq(depth() - 1);
        if(depth() == 0)
            super.endDocument();
    }

    public void startPrefixMapping(String prefix, String uri)
    {
        if(level() == 0)
            super.startPrefixMapping(prefix, uri);
    }

    public void endPrefixMapping(String prefix)
    {
        if(level() == 0)
            super.endPrefixMapping(prefix);
    }

    public void characters(char ch[], int start, int length)
    {
        if(level() == 0)
            super.characters(ch, start, length);
    }

    public void ignorableWhitespace(char ch[], int start, int length)
    {
        if(level() == 0)
            super.ignorableWhitespace(ch, start, length);
    }

    public void processingInstruction(String target, String data)
    {
        if(level() == 0)
            super.processingInstruction(target, data);
    }

    public void skippedEntity(String name)
    {
        if(level() == 0)
            super.skippedEntity(name);
    }

    private String getLocation()
    {
        Locator locator = (Locator)locators().peek();
        String publicID = "";
        String systemID = "";
        int column = -1;
        int line = -1;
        if(locator != null)
        {
            publicID = locator.getPublicId();
            systemID = locator.getSystemId();
            line = locator.getLineNumber();
            column = locator.getColumnNumber();
        }
        return (new StringBuilder()).append(" in document included from ").append(publicID).append(" at ").append(systemID).append(" at line ").append(BoxesRunTime.boxToInteger(line)).append(", column ").append(BoxesRunTime.boxToInteger(column)).toString();
    }

    private void includeTextDocument(String url, String encoding1)
    {
        String encoding = encoding1;
        if(encoding1 == null || encoding1.trim().equals(""))
            encoding = "UTF-8";
        URL source;
        try
        {
            URL base = (URL)bases().peek();
            source = new URL(base, url);
        }
        catch(MalformedURLException malformedurlexception)
        {
            UnavailableResourceException ex = new UnavailableResourceException((new StringBuilder()).append("Unresolvable URL ").append(url).append(getLocation()).toString());
            ex.setRootCause(malformedurlexception);
            throw new SAXException((new StringBuilder()).append("Unresolvable URL ").append(url).append(getLocation()).toString(), ex);
        }
        try
        {
            URLConnection uc = source.openConnection();
            BufferedInputStream in = new BufferedInputStream(uc.getInputStream());
            String encodingFromHeader = uc.getContentEncoding();
            String contentType = uc.getContentType();
            if(encodingFromHeader == null)
            {
                if(contentType != null && ((contentType = contentType.toLowerCase()).equals("text/xml") || contentType.equals("application/xml") || contentType.startsWith("text/") && contentType.endsWith("+xml") || contentType.startsWith("application/") && contentType.endsWith("+xml")))
                    encoding = EncodingHeuristics$.MODULE$.readEncodingFromStream(in);
            } else
            {
                encoding = encodingFromHeader;
            }
            InputStreamReader reader = new InputStreamReader(in, encoding);
            char c[] = new char[1024];
            int charsRead;
            do
                if((charsRead = reader.read(c, 0, 1024)) > 0)
                    characters(c, 0, charsRead);
            while(charsRead != -1);
            return;
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            throw new SAXException((new StringBuilder()).append("Unsupported encoding: ").append(encoding).append(getLocation()).toString(), unsupportedencodingexception);
        }
        catch(IOException ioexception)
        {
            throw new SAXException((new StringBuilder()).append("Document not found: ").append(source.toExternalForm()).append(getLocation()).toString(), ioexception);
        }
    }

    private boolean atRoot()
    {
        return atRoot;
    }

    private void atRoot_$eq(boolean x$1)
    {
        atRoot = x$1;
    }

    private void includeXMLDocument(String url)
    {
        URL source = new URL((URL)bases().peek(), url);
        MalformedURLException malformedurlexception;
        UnavailableResourceException ex;
        EntityResolver resolver;
        XMLReader parser;
        int previousLevel;
        try
        {
            parser = XMLReaderFactory.createXMLReader();
            break MISSING_BLOCK_LABEL_115;
        }
        catch(SAXException _ex) { }
        catch(IOException ioexception)
        {
            throw new SAXException((new StringBuilder()).append("Document not found: ").append(source.toExternalForm()).append(getLocation()).toString(), ioexception);
        }
        break MISSING_BLOCK_LABEL_104;
        malformedurlexception;
        ex = new UnavailableResourceException((new StringBuilder()).append("Unresolvable URL ").append(url).append(getLocation()).toString());
        ex.setRootCause(malformedurlexception);
        throw new SAXException((new StringBuilder()).append("Unresolvable URL ").append(url).append(getLocation()).toString(), ex);
        parser = XMLReaderFactory.createXMLReader(package$.MODULE$.XercesClassName());
        parser.setContentHandler(this);
        resolver = getEntityResolver();
        if(resolver != null)
            parser.setEntityResolver(resolver);
        previousLevel = level();
        level_$eq(0);
        if(bases().contains(source))
        {
            throw new SAXException("Circular XInclude Reference", new CircularIncludeException((new StringBuilder()).append("Circular XInclude Reference to ").append(source).append(getLocation()).toString()));
        } else
        {
            bases().push(source);
            atRoot_$eq(true);
            parser.parse(source.toExternalForm());
            level_$eq(previousLevel);
            bases().pop();
            return;
        }
        JVM INSTR pop ;
        System.err.println("Could not find an XML parser");
        return;
    }

    public XIncludeFilter()
    {
        level = 0;
        depth = 0;
        atRoot = false;
    }

    private final String XINCLUDE_NAMESPACE;
    private final Stack bases = new Stack();
    private final Stack locators = new Stack();
    private int level;
    private int depth;
    private boolean atRoot;
}
