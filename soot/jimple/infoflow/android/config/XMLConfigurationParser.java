// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLConfigurationParser.java

package soot.jimple.infoflow.android.config;

import java.io.*;
import java.util.Stack;
import javax.xml.parsers.*;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.data.CategoryDefinition;
import soot.jimple.infoflow.android.source.parsers.xml.ResourceUtils;

// Referenced classes of package soot.jimple.infoflow.android.config:
//            XMLConstants

public class XMLConfigurationParser
{
    private class SAXHandler extends DefaultHandler
    {

        public void startElement(String uri, String localName, String qName, Attributes attributes)
            throws SAXException
        {
            super.startElement(uri, localName, qName, attributes);
            XMLSection stackElement = parseStack.isEmpty() ? null : (XMLSection)parseStack.peek();
            if(parseStack.isEmpty())
            {
                if(qName.equals("configuration"))
                    parseStack.push(XMLSection.CONFIGURATION);
            } else
            if(stackElement == XMLSection.CONFIGURATION)
            {
                if(qName.equals("inputFiles"))
                    parseStack.push(XMLSection.INPUT_FILES);
                else
                if(qName.equals("sources"))
                {
                    parseStack.push(XMLSection.SOURCES);
                    String strDefaultMode = attributes.getValue("defaultMode");
                    if(strDefaultMode != null && !strDefaultMode.isEmpty())
                        config.getSourceSinkConfig().setSourceFilterMode(soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.valueOf(strDefaultMode));
                } else
                if(qName.equals("sinks"))
                {
                    parseStack.push(XMLSection.SINKS);
                    String strDefaultMode = attributes.getValue("defaultMode");
                    if(strDefaultMode != null && !strDefaultMode.isEmpty())
                        config.getSourceSinkConfig().setSinkFilterMode(soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.valueOf(strDefaultMode));
                } else
                if(qName.equals("androidConfiguration"))
                    parseStack.push(XMLSection.ANDROID_CONFIGURATION);
                else
                if(qName.equals("iccConfiguration"))
                    parseStack.push(XMLSection.ICC_CONFIGURATION);
                else
                if(qName.equals("dataFlowConfiguration"))
                    parseStack.push(XMLSection.DATA_FLOW_CONFIGURATION);
            } else
            if(stackElement == XMLSection.SOURCES)
            {
                if(qName.equals("category"))
                {
                    String strId = attributes.getValue("id");
                    String strCustomId = attributes.getValue("customId");
                    String strMode = attributes.getValue("mode");
                    CategoryDefinition catDef = new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.valueOf(strId), strCustomId);
                    config.getSourceSinkConfig().addSourceCategory(catDef, soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.valueOf(strMode));
                }
            } else
            if(stackElement == XMLSection.SINKS && qName.equals("category"))
            {
                String strId = attributes.getValue("id");
                String strCustomId = attributes.getValue("customId");
                String strMode = attributes.getValue("mode");
                CategoryDefinition catDef = new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.valueOf(strId), strCustomId);
                config.getSourceSinkConfig().addSinkCategory(catDef, soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.valueOf(strMode));
            }
            if(stackElement == XMLSection.INPUT_FILES || stackElement == XMLSection.ANDROID_CONFIGURATION || stackElement == XMLSection.ICC_CONFIGURATION || stackElement == XMLSection.DATA_FLOW_CONFIGURATION || stackElement == XMLSection.SINKS || stackElement == XMLSection.SOURCES)
                currentElement = qName;
        }

        public void endElement(String uri, String localName, String qName)
            throws SAXException
        {
            super.endElement(uri, localName, qName);
            if(currentElement == null || currentElement.isEmpty())
                parseStack.pop();
            currentElement = "";
        }

        public void characters(char ch[], int start, int length)
            throws SAXException
        {
            super.characters(ch, start, length);
            String data = new String(ch, start, length);
            if(!parseStack.isEmpty())
                if(parseStack.peek() == XMLSection.INPUT_FILES)
                {
                    soot.jimple.infoflow.android.InfoflowAndroidConfiguration.AnalysisFileConfiguration fileConfig = config.getAnalysisFileConfig();
                    if(currentElement.equals("targetAPK"))
                        fileConfig.setTargetAPKFile(data);
                    else
                    if(currentElement.equals("sourceSinkFile"))
                        fileConfig.setSourceSinkFile(data);
                    else
                    if(currentElement.equals("androidPlatform"))
                        fileConfig.setAndroidPlatformDir(data);
                    else
                    if(currentElement.equals("outputFile"))
                        fileConfig.setOutputFile(data);
                } else
                if(parseStack.peek() == XMLSection.ANDROID_CONFIGURATION)
                {
                    soot.jimple.infoflow.android.InfoflowAndroidConfiguration.CallbackConfiguration callbackConfig = config.getCallbackConfig();
                    soot.jimple.infoflow.android.InfoflowAndroidConfiguration.SourceSinkConfiguration sourceSinkConfig = config.getSourceSinkConfig();
                    if(currentElement.equals("enableCallbacks"))
                        callbackConfig.setEnableCallbacks(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("filterThreadCallbacks"))
                        callbackConfig.setFilterThreadCallbacks(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("maxCallbacksPerComponent"))
                        callbackConfig.setMaxCallbacksPerComponent(Integer.valueOf(data).intValue());
                    else
                    if(currentElement.equals("maxCallbackDepth"))
                        callbackConfig.setMaxAnalysisCallbackDepth(Integer.valueOf(data).intValue());
                    else
                    if(currentElement.equals("layoutMatchingMode"))
                        sourceSinkConfig.setLayoutMatchingMode(soot.jimple.infoflow.InfoflowConfiguration.LayoutMatchingMode.valueOf(data));
                    else
                    if(currentElement.equals("mergeDexFiles"))
                        config.setMergeDexFiles(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("callbackSourceMode"))
                        sourceSinkConfig.setCallbackSourceMode(soot.jimple.infoflow.InfoflowConfiguration.CallbackSourceMode.valueOf(data));
                    else
                    if(currentElement.equals("callbackAnalysisTimeout"))
                        callbackConfig.setCallbackAnalysisTimeout(Integer.valueOf(data).intValue());
                } else
                if(parseStack.peek() == XMLSection.ICC_CONFIGURATION)
                {
                    soot.jimple.infoflow.android.InfoflowAndroidConfiguration.IccConfiguration iccConfig = config.getIccConfig();
                    if(currentElement.equals("enableICCTracking"))
                        enableIccTracking = Boolean.valueOf(data).booleanValue();
                    else
                    if(currentElement.equals("modelFile"))
                        iccConfig.setIccModel(data);
                    else
                    if(currentElement.equals("purifyResults"))
                        iccConfig.setIccResultsPurify(Boolean.valueOf(data).booleanValue());
                } else
                if(parseStack.peek() == XMLSection.DATA_FLOW_CONFIGURATION)
                {
                    soot.jimple.infoflow.InfoflowConfiguration.PathConfiguration pathConfig = config.getPathConfiguration();
                    soot.jimple.infoflow.InfoflowConfiguration.SolverConfiguration solverConfig = config.getSolverConfiguration();
                    if(currentElement.equals("maxJoinPointAbstractions"))
                        solverConfig.setMaxJoinPointAbstractions(Integer.valueOf(data).intValue());
                    else
                    if(currentElement.equals("maxCalleesPerCallSite"))
                        solverConfig.setMaxCalleesPerCallSite(Integer.valueOf(data).intValue());
                    else
                    if(currentElement.equals("implicitFlowMode"))
                        config.setImplicitFlowMode(soot.jimple.infoflow.InfoflowConfiguration.ImplicitFlowMode.valueOf(data));
                    else
                    if(currentElement.equals("staticFieldTrackingMode"))
                        config.setStaticFieldTrackingMode(soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.valueOf(data));
                    else
                    if(currentElement.equals("enableExceptions"))
                        config.setEnableExceptionTracking(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("enableArrays"))
                        config.setEnableArrayTracking(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("enableReflection"))
                        config.setEnableReflection(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("enableLineNumbers"))
                        config.setEnableLineNumbers(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("enableOriginalNames"))
                        config.setEnableOriginalNames(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("flowSensitiveAliasing"))
                        config.setFlowSensitiveAliasing(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("logSourcesAndSinks"))
                        config.setLogSourcesAndSinks(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("enableArraySizeTainting"))
                        config.setEnableArraySizeTainting(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("pathReconstructionMode"))
                        pathConfig.setPathReconstructionMode(soot.jimple.infoflow.InfoflowConfiguration.PathReconstructionMode.valueOf(data));
                    else
                    if(currentElement.equals("pathAgnosticResults"))
                        InfoflowConfiguration.setPathAgnosticResults(Boolean.valueOf(data).booleanValue());
                    else
                    if(currentElement.equals("maxCallStackSize"))
                        pathConfig.setMaxCallStackSize(Integer.valueOf(data).intValue());
                    else
                    if(currentElement.equals("maxPathLength"))
                        pathConfig.setMaxPathLength(Integer.valueOf(data).intValue());
                    else
                    if(currentElement.equals("maxPathsPerAbstraction"))
                        pathConfig.setMaxPathsPerAbstraction(Integer.valueOf(data).intValue());
                    else
                    if(currentElement.equals("dataFlowTimeout"))
                        config.setDataFlowTimeout(Long.valueOf(data).longValue());
                    else
                    if(currentElement.equals("pathReconstructionTimeout"))
                        pathConfig.setPathReconstructionTimeout(Long.valueOf(data).longValue());
                    else
                    if(currentElement.equals("pathReconstructionTimeout"))
                        pathConfig.setPathReconstructionTimeout(Long.valueOf(data).longValue());
                    else
                    if(currentElement.equals("pathReconstructionBatchSize"))
                        pathConfig.setPathReconstructionBatchSize(Integer.valueOf(data).intValue());
                    else
                    if(currentElement.equals("writeOutputFiles"))
                        config.setWriteOutputFiles(Boolean.valueOf(data).booleanValue());
                }
        }

        public void endDocument()
            throws SAXException
        {
            super.endDocument();
            if(!enableIccTracking)
                config.getIccConfig().setIccModel(null);
        }

        private final InfoflowAndroidConfiguration config;
        private String currentElement;
        private Stack parseStack;
        private boolean enableIccTracking;
        final XMLConfigurationParser this$0;

        public SAXHandler(InfoflowAndroidConfiguration config)
        {
            this$0 = XMLConfigurationParser.this;
            super();
            currentElement = "";
            parseStack = new Stack();
            enableIccTracking = false;
            this.config = config;
        }
    }

    private static final class XMLSection extends Enum
    {

        public static XMLSection[] values()
        {
            return (XMLSection[])$VALUES.clone();
        }

        public static XMLSection valueOf(String name)
        {
            return (XMLSection)Enum.valueOf(soot/jimple/infoflow/android/config/XMLConfigurationParser$XMLSection, name);
        }

        public static final XMLSection CONFIGURATION;
        public static final XMLSection INPUT_FILES;
        public static final XMLSection SOURCES;
        public static final XMLSection SINKS;
        public static final XMLSection ANDROID_CONFIGURATION;
        public static final XMLSection ICC_CONFIGURATION;
        public static final XMLSection DATA_FLOW_CONFIGURATION;
        public static final XMLSection DUMMY;
        private static final XMLSection $VALUES[];

        static 
        {
            CONFIGURATION = new XMLSection("CONFIGURATION", 0);
            INPUT_FILES = new XMLSection("INPUT_FILES", 1);
            SOURCES = new XMLSection("SOURCES", 2);
            SINKS = new XMLSection("SINKS", 3);
            ANDROID_CONFIGURATION = new XMLSection("ANDROID_CONFIGURATION", 4);
            ICC_CONFIGURATION = new XMLSection("ICC_CONFIGURATION", 5);
            DATA_FLOW_CONFIGURATION = new XMLSection("DATA_FLOW_CONFIGURATION", 6);
            DUMMY = new XMLSection("DUMMY", 7);
            $VALUES = (new XMLSection[] {
                CONFIGURATION, INPUT_FILES, SOURCES, SINKS, ANDROID_CONFIGURATION, ICC_CONFIGURATION, DATA_FLOW_CONFIGURATION, DUMMY
            });
        }

        private XMLSection(String s, int i)
        {
            super(s, i);
        }
    }


    public static XMLConfigurationParser fromFile(String fileName)
        throws IOException
    {
        if(!verifyXML(fileName))
        {
            throw new RuntimeException("The XML-File isn't valid");
        } else
        {
            FileInputStream inputStream = new FileInputStream(fileName);
            return fromStream(inputStream);
        }
    }

    public static XMLConfigurationParser fromStream(InputStream inputStream)
        throws IOException
    {
        XMLConfigurationParser pmp = new XMLConfigurationParser(inputStream);
        return pmp;
    }

    private XMLConfigurationParser(InputStream stream)
    {
        xmlStream = stream;
    }

    private static boolean verifyXML(String fileName)
        throws IOException
    {
        SchemaFactory sf;
        StreamSource xsdFile;
        StreamSource xmlFile;
        boolean validXML;
        sf = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
        xsdFile = new StreamSource(ResourceUtils.getResourceStream("schema/FlowDroidConfiguration.xsd"));
        xmlFile = new StreamSource(new File(fileName));
        validXML = false;
        Schema schema = sf.newSchema(xsdFile);
        Validator validator = schema.newValidator();
        try
        {
            validator.validate(xmlFile);
            validXML = true;
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        if(!validXML)
            new IOException("File isn't  valid against the xsd");
        xsdFile.getInputStream().close();
        if(xmlFile.getInputStream() != null)
            xmlFile.getInputStream().close();
        break MISSING_BLOCK_LABEL_167;
        SAXException e;
        e;
        e.printStackTrace();
        xsdFile.getInputStream().close();
        if(xmlFile.getInputStream() != null)
            xmlFile.getInputStream().close();
        break MISSING_BLOCK_LABEL_167;
        Exception exception;
        exception;
        xsdFile.getInputStream().close();
        if(xmlFile.getInputStream() != null)
            xmlFile.getInputStream().close();
        throw exception;
        return validXML;
    }

    public void parse(InfoflowAndroidConfiguration config)
    {
        SAXParserFactory pf = SAXParserFactory.newInstance();
        try
        {
            SAXParser parser = pf.newSAXParser();
            parser.parse(xmlStream, new SAXHandler(config));
        }
        catch(ParserConfigurationException e)
        {
            e.printStackTrace();
        }
        catch(SAXException e)
        {
            e.printStackTrace();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    public void close()
        throws IOException
    {
        xmlStream.close();
    }

    private static final String XSD_FILE_PATH = "schema/FlowDroidConfiguration.xsd";
    private static final String W3C_XML_SCHEMA = "http://www.w3.org/2001/XMLSchema";
    private final InputStream xmlStream;
}
