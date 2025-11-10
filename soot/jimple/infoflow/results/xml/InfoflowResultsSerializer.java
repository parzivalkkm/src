// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowResultsSerializer.java

package soot.jimple.infoflow.results.xml;

import java.io.*;
import java.util.Iterator;
import java.util.Set;
import javax.xml.stream.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.results.*;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkCategory;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.results.xml:
//            XmlConstants

public class InfoflowResultsSerializer
{

    public InfoflowResultsSerializer(InfoflowConfiguration config)
    {
        this(null, config);
    }

    public InfoflowResultsSerializer(IInfoflowCFG cfg, InfoflowConfiguration config)
    {
        serializeTaintPath = true;
        startTime = 0L;
        icfg = cfg;
        this.config = config;
    }

    public void serialize(InfoflowResults results, String fileName)
        throws XMLStreamException, IOException
    {
        OutputStream out;
        Throwable throwable;
        startTime = System.currentTimeMillis();
        out = new FileOutputStream(fileName);
        throwable = null;
        try
        {
            XMLOutputFactory factory = XMLOutputFactory.newInstance();
            XMLStreamWriter writer = factory.createXMLStreamWriter(out, "UTF-8");
            writer.writeStartDocument("UTF-8", "1.0");
            writer.writeStartElement("DataFlowResults");
            writer.writeAttribute("FileFormatVersion", "102");
            writer.writeAttribute("TerminationState", terminationStateToString(results.getTerminationState()));
            if(results != null && !results.isEmpty())
            {
                writer.writeStartElement("Results");
                writeDataFlows(results, writer);
                writer.writeEndElement();
            }
            InfoflowPerformanceData performanceData = results.getPerformanceData();
            if(performanceData != null && !performanceData.isEmpty())
            {
                writer.writeStartElement("PerformanceData");
                writePerformanceData(performanceData, writer);
                writer.writeEndElement();
            }
            writer.writeEndDocument();
            writer.close();
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(out != null)
            if(throwable != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                out.close();
        break MISSING_BLOCK_LABEL_254;
        Exception exception;
        exception;
        if(out != null)
            if(throwable != null)
                try
                {
                    out.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                out.close();
        throw exception;
    }

    private String terminationStateToString(int terminationState)
    {
        switch(terminationState)
        {
        case 0: // '\0'
            return "Success";

        case 1: // '\001'
            return "DataFlowTimeout";

        case 2: // '\002'
            return "DataFlowOutOfMemory";

        case 4: // '\004'
            return "PathReconstructionTimeout";

        case 8: // '\b'
            return "PathReconstructionOfMemory";

        case 3: // '\003'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        default:
            return "Unknown";
        }
    }

    private void writePerformanceData(InfoflowPerformanceData performanceData, XMLStreamWriter writer)
        throws XMLStreamException
    {
        writePerformanceEntry("CallgraphConstructionSeconds", performanceData.getCallgraphConstructionSeconds(), writer);
        writePerformanceEntry("TaintPropagationSeconds", performanceData.getTaintPropagationSeconds(), writer);
        writePerformanceEntry("PathReconstructionSeconds", performanceData.getPathReconstructionSeconds(), writer);
        writePerformanceEntry("TotalRuntimeSeconds", performanceData.getTotalRuntimeSeconds(), writer);
        writePerformanceEntry("MaxMemoryConsumption", performanceData.getMaxMemoryConsumption(), writer);
        writePerformanceEntry("SourceCount", performanceData.getSourceCount(), writer);
        writePerformanceEntry("SinkCount", performanceData.getSinkCount(), writer);
    }

    private void writePerformanceEntry(String entryName, int entryValue, XMLStreamWriter writer)
        throws XMLStreamException
    {
        if(entryValue > 0)
        {
            writer.writeStartElement("PerformanceEntry");
            writer.writeAttribute("Name", entryName);
            writer.writeAttribute("Value", (new StringBuilder()).append(entryValue).append("").toString());
            writer.writeEndElement();
        }
    }

    protected void writeDataFlows(InfoflowResults results, XMLStreamWriter writer)
        throws XMLStreamException
    {
        for(Iterator iterator = results.getResults().keySet().iterator(); iterator.hasNext(); writer.writeEndElement())
        {
            ResultSinkInfo sink = (ResultSinkInfo)iterator.next();
            writer.writeStartElement("Result");
            writeSinkInfo(sink, writer);
            writer.writeStartElement("Sources");
            ResultSourceInfo src;
            for(Iterator iterator1 = results.getResults().get(sink).iterator(); iterator1.hasNext(); writeSourceInfo(src, writer))
                src = (ResultSourceInfo)iterator1.next();

            writer.writeEndElement();
        }

    }

    private void writeSourceInfo(ResultSourceInfo source, XMLStreamWriter writer)
        throws XMLStreamException
    {
        writer.writeStartElement("Source");
        writer.writeAttribute("Statement", source.getStmt().toString());
        if(config.getEnableLineNumbers())
            writer.writeAttribute("LineNumber", String.valueOf(source.getStmt().getJavaSourceStartLineNumber()));
        if(source.getDefinition().getCategory() != null)
            writer.writeAttribute("Category", source.getDefinition().getCategory().getHumanReadableDescription());
        if(icfg != null)
            writer.writeAttribute("Method", ((SootMethod)icfg.getMethodOf(source.getStmt())).getSignature());
        writeAdditionalSourceInfo(source, writer);
        writeAccessPath(source.getAccessPath(), writer);
        if(serializeTaintPath && source.getPath() != null)
        {
            writer.writeStartElement("TaintPath");
            for(int i = 0; i < source.getPath().length; i++)
            {
                writer.writeStartElement("PathElement");
                Stmt curStmt = source.getPath()[i];
                writer.writeAttribute("Statement", curStmt.toString());
                if(icfg != null)
                    writer.writeAttribute("Method", ((SootMethod)icfg.getMethodOf(curStmt)).getSignature());
                AccessPath curAP = source.getPathAccessPaths()[i];
                writeAccessPath(curAP, writer);
                writer.writeEndElement();
            }

            writer.writeEndElement();
        }
        writer.writeEndElement();
    }

    protected void writeAdditionalSourceInfo(ResultSourceInfo resultsourceinfo, XMLStreamWriter xmlstreamwriter)
        throws XMLStreamException
    {
    }

    private void writeSinkInfo(ResultSinkInfo sink, XMLStreamWriter writer)
        throws XMLStreamException
    {
        writer.writeStartElement("Sink");
        writer.writeAttribute("Statement", sink.getStmt().toString());
        if(config.getEnableLineNumbers())
            writer.writeAttribute("LineNumber", String.valueOf(sink.getStmt().getJavaSourceStartLineNumber()));
        if(sink.getDefinition().getCategory() != null)
            writer.writeAttribute("Category", sink.getDefinition().getCategory().getHumanReadableDescription());
        if(icfg != null)
            writer.writeAttribute("Method", ((SootMethod)icfg.getMethodOf(sink.getStmt())).getSignature());
        writeAdditionalSinkInfo(sink, writer);
        writeAccessPath(sink.getAccessPath(), writer);
        writer.writeEndElement();
    }

    protected void writeAdditionalSinkInfo(ResultSinkInfo resultsinkinfo, XMLStreamWriter xmlstreamwriter)
        throws XMLStreamException
    {
    }

    protected void writeAccessPath(AccessPath accessPath, XMLStreamWriter writer)
        throws XMLStreamException
    {
        writer.writeStartElement("AccessPath");
        if(accessPath.getPlainValue() != null)
            writer.writeAttribute("Value", accessPath.getPlainValue().toString());
        if(accessPath.getBaseType() != null)
            writer.writeAttribute("Type", accessPath.getBaseType().toString());
        writer.writeAttribute("TaintSubFields", accessPath.getTaintSubFields() ? "true" : "false");
        if(accessPath.getFieldCount() > 0)
        {
            writer.writeStartElement("Fields");
            for(int i = 0; i < accessPath.getFieldCount(); i++)
            {
                writer.writeStartElement("Field");
                writer.writeAttribute("Value", accessPath.getFields()[i].toString());
                writer.writeAttribute("Type", accessPath.getFieldTypes()[i].toString());
                writer.writeEndElement();
            }

            writer.writeEndElement();
        }
        writer.writeEndElement();
    }

    public void setSerializeTaintPath(boolean serialize)
    {
        serializeTaintPath = serialize;
    }

    public static final int FILE_FORMAT_VERSION = 102;
    protected boolean serializeTaintPath;
    protected IInfoflowCFG icfg;
    protected InfoflowConfiguration config;
    protected long startTime;
}
