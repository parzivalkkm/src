// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowResultsReader.java

package soot.jimple.infoflow.results.xml;

import java.io.*;
import java.util.*;
import javax.xml.stream.*;
import soot.jimple.infoflow.results.InfoflowPerformanceData;

// Referenced classes of package soot.jimple.infoflow.results.xml:
//            SerializedInfoflowResults, SerializedAccessPath, SerializedSinkInfo, SerializedSourceInfo, 
//            SerializedPathElement, XmlConstants

public class InfoflowResultsReader
{
    private static final class State extends Enum
    {

        public static State[] values()
        {
            return (State[])$VALUES.clone();
        }

        public static State valueOf(String name)
        {
            return (State)Enum.valueOf(soot/jimple/infoflow/results/xml/InfoflowResultsReader$State, name);
        }

        public static final State init;
        public static final State dataFlowResults;
        public static final State results;
        public static final State result;
        public static final State fields;
        public static final State field;
        public static final State sources;
        public static final State source;
        public static final State sink;
        public static final State taintPath;
        public static final State pathElement;
        public static final State accessPath;
        public static final State performanceData;
        public static final State performanceEntry;
        private static final State $VALUES[];

        static 
        {
            init = new State("init", 0);
            dataFlowResults = new State("dataFlowResults", 1);
            results = new State("results", 2);
            result = new State("result", 3);
            fields = new State("fields", 4);
            field = new State("field", 5);
            sources = new State("sources", 6);
            source = new State("source", 7);
            sink = new State("sink", 8);
            taintPath = new State("taintPath", 9);
            pathElement = new State("pathElement", 10);
            accessPath = new State("accessPath", 11);
            performanceData = new State("performanceData", 12);
            performanceEntry = new State("performanceEntry", 13);
            $VALUES = (new State[] {
                init, dataFlowResults, results, result, fields, field, sources, source, sink, taintPath, 
                pathElement, accessPath, performanceData, performanceEntry
            });
        }

        private State(String s, int i)
        {
            super(s, i);
        }
    }


    public InfoflowResultsReader()
    {
    }

    public SerializedInfoflowResults readResults(String fileName)
        throws XMLStreamException, IOException
    {
        SerializedInfoflowResults results;
        InfoflowPerformanceData perfData;
        XMLStreamReader reader;
        results = new SerializedInfoflowResults();
        perfData = null;
        reader = null;
        InputStream in;
        Throwable throwable;
        in = new FileInputStream(fileName);
        throwable = null;
        SerializedInfoflowResults serializedinfoflowresults;
        try
        {
label0:
            {
                XMLInputFactory factory = XMLInputFactory.newInstance();
                factory.setProperty("javax.xml.stream.isSupportingExternalEntities", Boolean.valueOf(false));
                factory.setProperty("javax.xml.stream.supportDTD", Boolean.valueOf(false));
                reader = factory.createXMLStreamReader(in);
                String statement = null;
                String method = null;
                String apValue = null;
                String apValueType = null;
                boolean apTaintSubFields = false;
                List apFields = new ArrayList();
                List apTypes = new ArrayList();
                SerializedAccessPath ap = null;
                SerializedSinkInfo sink = null;
                SerializedSourceInfo source = null;
                List pathElements = new ArrayList();
                Stack stateStack = new Stack();
                stateStack.push(State.init);
label1:
                do
                {
                    while(reader.hasNext()) 
                    {
                        reader.next();
                        if(reader.hasName())
                            if(reader.getLocalName().equals("DataFlowResults") && reader.isStartElement() && stateStack.peek() == State.init)
                            {
                                stateStack.push(State.dataFlowResults);
                                results.setFileFormatVersion(int2Str(getAttributeByName(reader, "FileFormatVersion")));
                            } else
                            if(reader.getLocalName().equals("Results") && reader.isStartElement() && stateStack.peek() == State.dataFlowResults)
                                stateStack.push(State.results);
                            else
                            if(reader.getLocalName().equals("Result") && reader.isStartElement() && stateStack.peek() == State.results)
                                stateStack.push(State.result);
                            else
                            if(reader.getLocalName().equals("Sink") && reader.isStartElement() && stateStack.peek() == State.result)
                            {
                                stateStack.push(State.sink);
                                statement = getAttributeByName(reader, "Statement");
                                method = getAttributeByName(reader, "Method");
                            } else
                            if(reader.getLocalName().equals("AccessPath") && reader.isStartElement())
                            {
                                stateStack.push(State.accessPath);
                                apValue = getAttributeByName(reader, "Value");
                                apValueType = getAttributeByName(reader, "Type");
                                apTaintSubFields = getAttributeByName(reader, "TaintSubFields").equals("true");
                                apFields.clear();
                                apTypes.clear();
                            } else
                            if(reader.getLocalName().equals("Fields") && reader.isStartElement() && stateStack.peek() == State.accessPath)
                                stateStack.push(State.fields);
                            else
                            if(reader.getLocalName().equals("Field") && reader.isStartElement() && stateStack.peek() == State.fields)
                            {
                                stateStack.push(State.field);
                                String value = getAttributeByName(reader, "Value");
                                String type = getAttributeByName(reader, "Type");
                                if(value != null && !value.isEmpty() && type != null && !type.isEmpty())
                                {
                                    apFields.add(value);
                                    apTypes.add(value);
                                }
                            } else
                            if(reader.getLocalName().equals("Sources") && reader.isStartElement() && stateStack.peek() == State.result)
                                stateStack.push(State.sources);
                            else
                            if(reader.getLocalName().equals("Source") && reader.isStartElement() && stateStack.peek() == State.sources)
                            {
                                stateStack.push(State.source);
                                statement = getAttributeByName(reader, "Statement");
                                method = getAttributeByName(reader, "Method");
                            } else
                            if(reader.getLocalName().equals("TaintPath") && reader.isStartElement() && stateStack.peek() == State.source)
                            {
                                stateStack.push(State.taintPath);
                                pathElements.clear();
                            } else
                            if(reader.getLocalName().equals("PathElement") && reader.isStartElement() && stateStack.peek() == State.source)
                            {
                                stateStack.push(State.taintPath);
                                statement = getAttributeByName(reader, "Statement");
                                method = getAttributeByName(reader, "Method");
                            } else
                            if(reader.getLocalName().equals("PerformanceData") && reader.isStartElement() && stateStack.peek() == State.dataFlowResults)
                            {
                                stateStack.push(State.performanceData);
                            } else
                            {
                                if(reader.getLocalName().equals("PerformanceEntry") && reader.isStartElement() && stateStack.peek() == State.performanceData)
                                {
                                    stateStack.push(State.performanceEntry);
                                    if(perfData == null)
                                        perfData = results.getOrCreatePerformanceData();
                                    String perfName = getAttributeByName(reader, "Name");
                                    String perfValue = getAttributeByName(reader, "Value");
                                    String s = perfName;
                                    byte byte0 = -1;
                                    switch(s.hashCode())
                                    {
                                    case 293470398: 
                                        if(s.equals("CallgraphConstructionSeconds"))
                                            byte0 = 0;
                                        break;

                                    case -191487978: 
                                        if(s.equals("PathReconstructionSeconds"))
                                            byte0 = 1;
                                        break;

                                    case -1865765643: 
                                        if(s.equals("TaintPropagationSeconds"))
                                            byte0 = 2;
                                        break;

                                    case -308709429: 
                                        if(s.equals("TotalRuntimeSeconds"))
                                            byte0 = 3;
                                        break;

                                    case 990193398: 
                                        if(s.equals("MaxMemoryConsumption"))
                                            byte0 = 4;
                                        break;

                                    case 1557232020: 
                                        if(s.equals("SourceCount"))
                                            byte0 = 5;
                                        break;

                                    case 586401308: 
                                        if(s.equals("SinkCount"))
                                            byte0 = 6;
                                        break;
                                    }
                                    switch(byte0)
                                    {
                                    case 0: // '\0'
                                        perfData.setCallgraphConstructionSeconds(Integer.parseInt(perfValue));
                                        break;

                                    case 1: // '\001'
                                        perfData.setPathReconstructionSeconds(Integer.parseInt(perfValue));
                                        break;

                                    case 2: // '\002'
                                        perfData.setTaintPropagationSeconds(Integer.parseInt(perfValue));
                                        break;

                                    case 3: // '\003'
                                        perfData.setTotalRuntimeSeconds(Integer.parseInt(perfValue));
                                        break;

                                    case 4: // '\004'
                                        perfData.setMaxMemoryConsumption(Integer.parseInt(perfValue));
                                        break;

                                    case 5: // '\005'
                                        perfData.setSourceCount(Integer.parseInt(perfValue));
                                        break;

                                    case 6: // '\006'
                                        perfData.setSinkCount(Integer.parseInt(perfValue));
                                        break;
                                    }
                                } else
                                if(reader.isEndElement())
                                {
                                    stateStack.pop();
                                    if(reader.getLocalName().equals("AccessPath"))
                                        ap = new SerializedAccessPath(apValue, apValueType, apTaintSubFields, (String[])apFields.toArray(new String[apFields.size()]), (String[])apTypes.toArray(new String[apTypes.size()]));
                                    else
                                    if(reader.getLocalName().equals("Sink"))
                                        sink = new SerializedSinkInfo(ap, statement, method);
                                    else
                                    if(reader.getLocalName().equals("Source"))
                                    {
                                        source = new SerializedSourceInfo(ap, statement, method, pathElements);
                                        results.addResult(source, sink);
                                    } else
                                    if(reader.getLocalName().equals("PathElement"))
                                        pathElements.add(new SerializedPathElement(ap, statement, method));
                                }
                                continue label1;
                            }
                    }
                    serializedinfoflowresults = results;
                    break label0;
                } while(true);
            }
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(in != null)
            if(throwable != null)
                try
                {
                    in.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                in.close();
        if(reader != null)
            reader.close();
        return serializedinfoflowresults;
        Exception exception;
        exception;
        if(in != null)
            if(throwable != null)
                try
                {
                    in.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                in.close();
        throw exception;
        Exception exception1;
        exception1;
        if(reader != null)
            reader.close();
        throw exception1;
    }

    private int int2Str(String value)
    {
        if(value == null || value.isEmpty())
            return -1;
        else
            return Integer.valueOf(value).intValue();
    }

    private String getAttributeByName(XMLStreamReader reader, String id)
    {
        for(int i = 0; i < reader.getAttributeCount(); i++)
            if(reader.getAttributeLocalName(i).equals(id))
                return reader.getAttributeValue(i);

        return "";
    }
}
