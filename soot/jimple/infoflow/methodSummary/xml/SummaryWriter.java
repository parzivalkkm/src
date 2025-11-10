// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryWriter.java

package soot.jimple.infoflow.methodSummary.xml;

import java.io.*;
import java.util.*;
import javax.xml.stream.*;
import soot.jimple.infoflow.methodSummary.data.sourceSink.*;
import soot.jimple.infoflow.methodSummary.data.summary.*;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.methodSummary.xml:
//            XMLConstants

public class SummaryWriter
{
    private static class SortFlowsComparator
        implements Comparator
    {

        public int compare(MethodFlow o1, MethodFlow o2)
        {
            if(o1.source().isParameter() && !o2.source().isParameter())
                return -1;
            if(o1.source().isParameter() && o2.source().isParameter())
                return o1.source().getParameterIndex() - o2.source().getParameterIndex();
            else
                return 0;
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((MethodFlow)obj, (MethodFlow)obj1);
        }

        private SortFlowsComparator()
        {
        }

    }

    private static class SortMethodsByNameComparator
        implements Comparator
    {

        public int compare(String o1, String o2)
        {
            String name1 = SootMethodRepresentationParser.v().getMethodNameFromSubSignature(o1);
            String name2 = SootMethodRepresentationParser.v().getMethodNameFromSubSignature(o2);
            return name1.compareTo(name2);
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((String)obj, (String)obj1);
        }

        private SortMethodsByNameComparator()
        {
        }

    }


    public SummaryWriter()
    {
    }

    public void write(File file, ClassSummaries summary)
        throws IOException, XMLStreamException
    {
        String className;
        String fileName;
        for(Iterator iterator = summary.getClasses().iterator(); iterator.hasNext(); write(new File(fileName), summary.getClassSummaries(className)))
        {
            className = (String)iterator.next();
            fileName = (new StringBuilder()).append(file.getAbsolutePath()).append(File.separatorChar).append(className).append(".xml").toString();
        }

    }

    public void write(File file, ClassMethodSummaries summary)
        throws XMLStreamException, IOException
    {
        OutputStream out;
        Throwable throwable;
        if(summary.isEmpty())
            return;
        out = new FileOutputStream(file);
        throwable = null;
        try
        {
            XMLOutputFactory factory = XMLOutputFactory.newInstance();
            XMLStreamWriter writer = factory.createXMLStreamWriter(out);
            writer.writeStartDocument();
            writer.writeStartElement("summary");
            writer.writeAttribute("fileFormatVersion", "103");
            if(summary.hasInterfaceInfo())
                writer.writeAttribute("isInterface", summary.isInterface() ? "true" : "false");
            MethodSummaries methodSummaries = summary.getMethodSummaries();
            if(summary.hasInterfaces())
            {
                writer.writeStartElement("hierarchy");
                String superClass = summary.getSuperClass();
                if(superClass != null && !superClass.isEmpty())
                    writer.writeAttribute("superClass", superClass);
                writeInterfaces(summary, writer);
                writer.writeEndElement();
            }
            writer.writeStartElement("methods");
            writeMethodFlows(methodSummaries, writer);
            writer.writeEndElement();
            if(methodSummaries.hasGaps())
            {
                writer.writeStartElement("gaps");
                writeGaps(methodSummaries, writer);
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
        break MISSING_BLOCK_LABEL_307;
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

    private void writeInterfaces(ClassMethodSummaries summary, XMLStreamWriter writer)
        throws XMLStreamException
    {
        for(Iterator iterator = summary.getInterfaces().iterator(); iterator.hasNext(); writer.writeEndElement())
        {
            String intf = (String)iterator.next();
            writer.writeStartElement("interface");
            writer.writeAttribute("name", intf);
        }

    }

    private void writeGaps(MethodSummaries summary, XMLStreamWriter writer)
        throws XMLStreamException
    {
        for(Iterator iterator = summary.getGaps().values().iterator(); iterator.hasNext(); writer.writeEndElement())
        {
            GapDefinition gap = (GapDefinition)iterator.next();
            writer.writeStartElement("gap");
            writer.writeAttribute("num", (new StringBuilder()).append(gap.getID()).append("").toString());
            writer.writeAttribute("id", gap.getSignature());
        }

    }

    private void writeMethodFlows(MethodSummaries summary, XMLStreamWriter writer)
        throws XMLStreamException
    {
        List sortedMethods = new ArrayList(summary.getFlows().keySet());
        sortedMethods.sort(new SortMethodsByNameComparator());
        for(Iterator iterator = sortedMethods.iterator(); iterator.hasNext(); writer.writeEndElement())
        {
            String methodSig = (String)iterator.next();
            writer.writeStartElement("method");
            writer.writeAttribute("id", methodSig);
            if(summary == null || !summary.hasFlows())
                continue;
            writer.writeStartElement("flows");
            List sortedMethodFlows = new ArrayList(summary.getFlows().get(methodSig));
            sortedMethodFlows.sort(new SortFlowsComparator());
            Iterator iterator1 = sortedMethodFlows.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                MethodFlow data = (MethodFlow)iterator1.next();
                if(!data.isCustom())
                {
                    writer.writeStartElement("flow");
                    writer.writeAttribute("isAlias", (new StringBuilder()).append(data.isAlias()).append("").toString());
                    writeFlowSource(writer, data);
                    writeFlowSink(writer, data);
                    writer.writeEndElement();
                }
            } while(true);
            writer.writeEndElement();
        }

    }

    private void writeFlowSink(XMLStreamWriter writer, MethodFlow data)
        throws XMLStreamException
    {
        writer.writeStartElement("to");
        writeAbstractFlowSinkSource(writer, data.sink(), data.methodSig());
        if(data.sink().taintSubFields())
            writer.writeAttribute("taintSubFields", "true");
        writer.writeEndElement();
    }

    private void writeFlowSource(XMLStreamWriter writer, MethodFlow data)
        throws XMLStreamException
    {
        writer.writeStartElement("from");
        writeAbstractFlowSinkSource(writer, data.source(), data.methodSig());
        writer.writeEndElement();
    }

    private void writeAbstractFlowSinkSource(XMLStreamWriter writer, AbstractFlowSinkSource currentFlow, String methodSig)
        throws XMLStreamException
    {
        writer.writeAttribute("sourceSinkType", currentFlow.getType().toString());
        if(!currentFlow.isField() && !currentFlow.isReturn())
            if(currentFlow.isParameter())
                writer.writeAttribute("ParameterIndex", (new StringBuilder()).append(currentFlow.getParameterIndex()).append("").toString());
            else
            if(!currentFlow.isGapBaseObject())
                throw new RuntimeException((new StringBuilder()).append("Unsupported source or sink type ").append(currentFlow.getType()).toString());
        writer.writeAttribute("BaseType", currentFlow.getBaseType());
        if(currentFlow.hasAccessPath())
        {
            AccessPathFragment accessPath = currentFlow.getAccessPath();
            if(accessPath != null && !accessPath.isEmpty())
            {
                writer.writeAttribute("AccessPath", Arrays.toString(accessPath.getFields()));
                writer.writeAttribute("AccessPathTypes", Arrays.toString(accessPath.getFieldTypes()));
            }
        }
        if(currentFlow.getGap() != null)
            writer.writeAttribute("gap", (new StringBuilder()).append(currentFlow.getGap().getID()).append("").toString());
    }

    private final int FILE_FORMAT_VERSION = 103;
}
