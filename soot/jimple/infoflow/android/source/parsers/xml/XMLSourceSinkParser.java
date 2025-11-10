// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLSourceSinkParser.java

package soot.jimple.infoflow.android.source.parsers.xml;

import java.io.*;
import java.util.*;
import javax.xml.parsers.SAXParser;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.SAXException;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.data.AndroidMethod;
import soot.jimple.infoflow.data.AbstractMethodAndClass;
import soot.jimple.infoflow.sourcesSinks.definitions.*;

// Referenced classes of package soot.jimple.infoflow.android.source.parsers.xml:
//            AbstractXMLSourceSinkParser, ResourceUtils

public class XMLSourceSinkParser extends AbstractXMLSourceSinkParser
    implements ISourceSinkDefinitionProvider
{

    public static XMLSourceSinkParser fromFile(String fileName)
        throws IOException
    {
        return fromFile(fileName, null);
    }

    public static XMLSourceSinkParser fromFile(String fileName, AbstractXMLSourceSinkParser.ICategoryFilter categoryFilter)
        throws IOException
    {
        InputStream is;
        Throwable throwable;
        logger.info(String.format("Loading sources and sinks from %s...", new Object[] {
            fileName
        }));
        is = getStream(fileName);
        throwable = null;
        try
        {
            verifyXML(is);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(is != null)
            if(throwable != null)
                try
                {
                    is.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                is.close();
        break MISSING_BLOCK_LABEL_108;
        Exception exception;
        exception;
        if(is != null)
            if(throwable != null)
                try
                {
                    is.close();
                }
                catch(Throwable throwable5)
                {
                    throwable.addSuppressed(throwable5);
                }
            else
                is.close();
        throw exception;
        InputStream inputStream;
        inputStream = getStream(fileName);
        throwable = null;
        XMLSourceSinkParser xmlsourcesinkparser;
        try
        {
            xmlsourcesinkparser = fromStream(inputStream, categoryFilter);
        }
        catch(Throwable throwable3)
        {
            throwable = throwable3;
            throw throwable3;
        }
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable4)
                {
                    throwable.addSuppressed(throwable4);
                }
            else
                inputStream.close();
        return xmlsourcesinkparser;
        Exception exception1;
        exception1;
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable6)
                {
                    throwable.addSuppressed(throwable6);
                }
            else
                inputStream.close();
        throw exception1;
    }

    protected static InputStream getStream(String fileName)
        throws IOException
    {
        File f = new File(fileName);
        if(f.exists())
            return new FileInputStream(f);
        else
            return ResourceUtils.getResourceStream(fileName);
    }

    public static XMLSourceSinkParser fromStream(InputStream inputStream)
        throws IOException
    {
        return fromStream(inputStream, null);
    }

    public static XMLSourceSinkParser fromStream(InputStream inputStream, AbstractXMLSourceSinkParser.ICategoryFilter categoryFilter)
        throws IOException
    {
        XMLSourceSinkParser pmp = new XMLSourceSinkParser(categoryFilter);
        pmp.parseInputStream(inputStream);
        return pmp;
    }

    protected XMLSourceSinkParser(AbstractXMLSourceSinkParser.ICategoryFilter categoryFilter)
    {
        sourcesAndSinks = new HashMap();
        this.categoryFilter = categoryFilter;
    }

    protected void buildSourceSinkLists()
    {
        Iterator iterator = sourcesAndSinks.values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ISourceSinkDefinition def = (ISourceSinkDefinition)iterator.next();
            ISourceSinkDefinition sourceDef = def.getSourceOnlyDefinition();
            if(sourceDef != null && !sourceDef.isEmpty())
            {
                if(sourceDef instanceof MethodSourceSinkDefinition)
                {
                    MethodSourceSinkDefinition methodSrc = (MethodSourceSinkDefinition)sourceDef;
                    if(methodSrc.getMethod() instanceof AndroidMethod)
                    {
                        AndroidMethod am = (AndroidMethod)methodSrc.getMethod();
                        am.setSourceSinkType(am.getSourceSinkType().addType(SourceSinkType.Source));
                    }
                }
                sources.add(sourceDef);
            }
            ISourceSinkDefinition sinkDef = def.getSinkOnlyDefinition();
            if(sinkDef != null && !sinkDef.isEmpty())
            {
                if(sourceDef instanceof MethodSourceSinkDefinition)
                {
                    MethodSourceSinkDefinition methodSink = (MethodSourceSinkDefinition)sourceDef;
                    if(methodSink.getMethod() instanceof AndroidMethod)
                    {
                        AndroidMethod am = (AndroidMethod)methodSink.getMethod();
                        am.setSourceSinkType(am.getSourceSinkType().addType(SourceSinkType.Sink));
                    }
                }
                sinks.add(sinkDef);
            }
        } while(true);
        logger.info(String.format("Loaded %d sources and %d sinks from the XML file", new Object[] {
            Integer.valueOf(sources.size()), Integer.valueOf(sinks.size())
        }));
    }

    private static void verifyXML(InputStream inp)
        throws IOException
    {
        SchemaFactory sf;
        StreamSource xsdFile;
        StreamSource xmlFile;
        sf = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
        xsdFile = new StreamSource(ResourceUtils.getResourceStream((new StringBuilder()).append(InfoflowConfiguration.getBaseDirectory()).append("schema/SourcesAndSinks.xsd").toString()));
        xmlFile = new StreamSource(inp);
        try
        {
            Schema schema = sf.newSchema(xsdFile);
            Validator validator = schema.newValidator();
            try
            {
                validator.validate(xmlFile);
            }
            catch(IOException e)
            {
                throw new IOException("File isn't  valid against the xsd", e);
            }
        }
        catch(SAXException e)
        {
            throw new IOException("File isn't  valid against the xsd", e);
        }
        xsdFile.getInputStream().close();
        xmlFile.getInputStream().close();
        break MISSING_BLOCK_LABEL_134;
        Exception exception;
        exception;
        xsdFile.getInputStream().close();
        xmlFile.getInputStream().close();
        throw exception;
    }

    protected ISourceSinkDefinition createMethodSourceSinkDefinition(AbstractMethodAndClass method, Set baseAPs, Set paramAPs[], Set returnAPs, soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType callType, ISourceSinkCategory category)
    {
        if(method instanceof AndroidMethod)
        {
            AndroidMethod amethod = (AndroidMethod)method;
            return new MethodSourceSinkDefinition(amethod, baseAPs, paramAPs, returnAPs, callType, category);
        } else
        {
            return null;
        }
    }

    protected IAccessPathBasedSourceSinkDefinition createFieldSourceSinkDefinition(String signature, Set baseAPs, List paramAPs)
    {
        return new FieldSourceSinkDefinition(signature, baseAPs);
    }

    protected void runParse(SAXParser parser, InputStream stream)
    {
        try
        {
            parser.parse(stream, new AbstractXMLSourceSinkParser.SAXHandler(this, categoryFilter));
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    protected volatile ISourceSinkDefinition createFieldSourceSinkDefinition(String s, Set set, List list)
    {
        return createFieldSourceSinkDefinition(s, set, list);
    }

    public volatile Collection getAllMethods()
    {
        return super.getAllMethods();
    }

    public volatile Collection getSinks()
    {
        return super.getSinks();
    }

    public volatile Collection getSources()
    {
        return super.getSources();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/android/source/parsers/xml/XMLSourceSinkParser);
    protected static final String XSD_FILE_PATH = "schema/SourcesAndSinks.xsd";
    protected static final String W3C_XML_SCHEMA = "http://www.w3.org/2001/XMLSchema";

}
