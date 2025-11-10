// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLConfigurationWriter.java

package soot.jimple.infoflow.android.config;

import java.io.*;
import java.util.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.data.CategoryDefinition;

// Referenced classes of package soot.jimple.infoflow.android.config:
//            XMLConstants

public class XMLConfigurationWriter
{

    public XMLConfigurationWriter(InfoflowAndroidConfiguration config)
    {
        this.config = config;
    }

    public String write()
    {
        try
        {
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.newDocument();
            Element rootElement = document.createElement("configuration");
            document.appendChild(rootElement);
            writeAnalysisFileConfig(document, rootElement);
            writeSourceSinkConfig(document, rootElement);
            writeAndroidConfig(document, rootElement);
            writeIccConfig(document, rootElement);
            writeDataFlowConfig(document, rootElement);
            StringWriter stringWriter = new StringWriter();
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(stringWriter);
            transformer.transform(source, result);
            return stringWriter.toString();
        }
        catch(ParserConfigurationException ex)
        {
            throw new RuntimeException(ex);
        }
        catch(TransformerConfigurationException ex)
        {
            throw new RuntimeException(ex);
        }
        catch(TransformerException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    private void writeDataFlowConfig(Document document, Element parentElement)
    {
        Element dataFlowConfigTag = document.createElement("dataFlowConfiguration");
        parentElement.appendChild(dataFlowConfigTag);
        soot.jimple.infoflow.InfoflowConfiguration.PathConfiguration pathConfig = config.getPathConfiguration();
        soot.jimple.infoflow.InfoflowConfiguration.SolverConfiguration solverConfig = config.getSolverConfiguration();
        appendSimpleTag(document, dataFlowConfigTag, "maxJoinPointAbstractions", Integer.toString(solverConfig.getMaxJoinPointAbstractions()));
        appendSimpleTag(document, dataFlowConfigTag, "maxCalleesPerCallSite", Integer.toString(solverConfig.getMaxCalleesPerCallSite()));
        appendSimpleTag(document, dataFlowConfigTag, "implicitFlowMode", config.getImplicitFlowMode().toString());
        appendSimpleTag(document, dataFlowConfigTag, "staticFieldTrackingMode", config.getStaticFieldTrackingMode().toString());
        appendSimpleTag(document, dataFlowConfigTag, "enableExceptions", Boolean.toString(config.getEnableExceptionTracking()));
        appendSimpleTag(document, dataFlowConfigTag, "enableArrays", Boolean.toString(config.getEnableArrayTracking()));
        appendSimpleTag(document, dataFlowConfigTag, "enableReflection", Boolean.toString(config.getEnableReflection()));
        appendSimpleTag(document, dataFlowConfigTag, "flowSensitiveAliasing", Boolean.toString(config.getFlowSensitiveAliasing()));
        appendSimpleTag(document, dataFlowConfigTag, "logSourcesAndSinks", Boolean.toString(config.getLogSourcesAndSinks()));
        appendSimpleTag(document, dataFlowConfigTag, "enableArraySizeTainting", Boolean.toString(config.getEnableArraySizeTainting()));
        appendSimpleTag(document, dataFlowConfigTag, "pathReconstructionMode", pathConfig.getPathReconstructionMode().toString());
        appendSimpleTag(document, dataFlowConfigTag, "pathAgnosticResults", Boolean.toString(InfoflowConfiguration.getPathAgnosticResults()));
        appendSimpleTag(document, dataFlowConfigTag, "maxCallStackSize", Integer.toString(pathConfig.getMaxCallStackSize()));
        appendSimpleTag(document, dataFlowConfigTag, "maxPathLength", Integer.toString(pathConfig.getMaxPathLength()));
        appendSimpleTag(document, dataFlowConfigTag, "maxPathsPerAbstraction", Integer.toString(pathConfig.getMaxPathsPerAbstraction()));
        appendSimpleTag(document, dataFlowConfigTag, "dataFlowTimeout", Long.toString(config.getDataFlowTimeout()));
        appendSimpleTag(document, dataFlowConfigTag, "pathReconstructionTimeout", Long.toString(pathConfig.getPathReconstructionTimeout()));
        appendSimpleTag(document, dataFlowConfigTag, "pathReconstructionBatchSize", Integer.toString(pathConfig.getPathReconstructionBatchSize()));
        appendSimpleTag(document, dataFlowConfigTag, "writeOutputFiles", Boolean.toString(config.getWriteOutputFiles()));
    }

    private void writeIccConfig(Document document, Element parentElement)
    {
        Element iccConfigTag = document.createElement("iccConfiguration");
        parentElement.appendChild(iccConfigTag);
        soot.jimple.infoflow.android.InfoflowAndroidConfiguration.IccConfiguration iccConfig = config.getIccConfig();
        appendSimpleTag(document, iccConfigTag, "enableICCTracking", Boolean.toString(iccConfig.isIccEnabled()));
        appendSimpleTag(document, iccConfigTag, "modelFile", iccConfig.getIccModel());
        appendSimpleTag(document, iccConfigTag, "purifyResults", Boolean.toString(iccConfig.isIccResultsPurifyEnabled()));
    }

    private void writeAndroidConfig(Document document, Element parentElement)
    {
        Element androidConfigTag = document.createElement("androidConfiguration");
        parentElement.appendChild(androidConfigTag);
        soot.jimple.infoflow.android.InfoflowAndroidConfiguration.CallbackConfiguration callbackConfig = config.getCallbackConfig();
        soot.jimple.infoflow.android.InfoflowAndroidConfiguration.SourceSinkConfiguration sourceSinkConfig = config.getSourceSinkConfig();
        appendSimpleTag(document, androidConfigTag, "enableCallbacks", Boolean.toString(callbackConfig.getEnableCallbacks()));
        appendSimpleTag(document, androidConfigTag, "filterThreadCallbacks", Boolean.toString(callbackConfig.getFilterThreadCallbacks()));
        appendSimpleTag(document, androidConfigTag, "maxCallbacksPerComponent", Integer.toString(callbackConfig.getMaxCallbacksPerComponent()));
        appendSimpleTag(document, androidConfigTag, "maxCallbackDepth", Integer.toString(callbackConfig.getMaxAnalysisCallbackDepth()));
        appendSimpleTag(document, androidConfigTag, "layoutMatchingMode", sourceSinkConfig.getLayoutMatchingMode().toString());
        appendSimpleTag(document, androidConfigTag, "mergeDexFiles", Boolean.toString(config.getMergeDexFiles()));
        appendSimpleTag(document, androidConfigTag, "callbackSourceMode", sourceSinkConfig.getCallbackSourceMode().toString());
        appendSimpleTag(document, androidConfigTag, "callbackAnalysisTimeout", Integer.toString(callbackConfig.getCallbackAnalysisTimeout()));
    }

    private void writeSourceSinkConfig(Document document, Element parentElement)
    {
        Element sourceSpecTag = document.createElement("sources");
        parentElement.appendChild(sourceSpecTag);
        sourceSpecTag.setAttribute("defaultMode", config.getSourceSinkConfig().getSourceFilterMode().toString());
        writeCategoryConfig(document, sourceSpecTag, config.getSourceSinkConfig().getSourceCategoriesAndModes());
        Element sinkSpecTag = document.createElement("sinks");
        parentElement.appendChild(sinkSpecTag);
        sinkSpecTag.setAttribute("defaultMode", config.getSourceSinkConfig().getSinkFilterMode().toString());
        writeCategoryConfig(document, sinkSpecTag, config.getSourceSinkConfig().getSinkCategoriesAndModes());
    }

    private void writeCategoryConfig(Document document, Element parentElement, Map categorySpec)
    {
        Iterator iterator = categorySpec.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            CategoryDefinition def = (CategoryDefinition)iterator.next();
            if((config.getSourceSinkConfig().getSourceFilterMode() != soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.UseAllButExcluded || categorySpec.get(def) != soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Include) && (config.getSourceSinkConfig().getSourceFilterMode() != soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.UseOnlyIncluded || categorySpec.get(def) != soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Exclude))
            {
                Element categoryTag = document.createElement("category");
                parentElement.appendChild(categoryTag);
                categoryTag.setAttribute("id", def.getSystemCategory().toString());
                if(def.getCustomCategory() != null && !def.getCustomCategory().isEmpty())
                    categoryTag.setAttribute("customId", def.getCustomCategory());
                categoryTag.setAttribute("mode", ((soot.jimple.infoflow.InfoflowConfiguration.CategoryMode)categorySpec.get(def)).toString());
            }
        } while(true);
    }

    private void writeAnalysisFileConfig(Document document, Element parentElement)
    {
        Element inputFileTag = document.createElement("inputFiles");
        parentElement.appendChild(inputFileTag);
        appendSimpleTag(document, inputFileTag, "targetAPK", config.getAnalysisFileConfig().getTargetAPKFile());
        appendSimpleTag(document, inputFileTag, "sourceSinkFile", config.getAnalysisFileConfig().getSourceSinkFile());
        appendSimpleTag(document, inputFileTag, "androidPlatform", config.getAnalysisFileConfig().getAndroidPlatformDir());
        appendSimpleTag(document, inputFileTag, "outputFile", config.getAnalysisFileConfig().getOutputFile());
    }

    private void appendSimpleTag(Document document, Element parentElement, String tagName, String contents)
    {
        Element newElement = document.createElement(tagName);
        parentElement.appendChild(newElement);
        newElement.setTextContent(contents);
    }

    public void write(String fileName)
        throws IOException
    {
        String xmlData;
        PrintWriter pw;
        xmlData = write();
        pw = null;
        pw = new PrintWriter(fileName);
        pw.write(xmlData);
        if(pw != null)
            pw.close();
        break MISSING_BLOCK_LABEL_45;
        Exception exception;
        exception;
        if(pw != null)
            pw.close();
        throw exception;
    }

    private final InfoflowAndroidConfiguration config;
}
