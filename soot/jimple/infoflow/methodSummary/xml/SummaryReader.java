// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryReader.java

package soot.jimple.infoflow.methodSummary.xml;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import javax.xml.stream.*;
import soot.jimple.infoflow.methodSummary.data.sourceSink.*;
import soot.jimple.infoflow.methodSummary.data.summary.*;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;

// Referenced classes of package soot.jimple.infoflow.methodSummary.xml:
//            AbstractXMLReader, XMLConstants, SummaryXMLException

public class SummaryReader extends AbstractXMLReader
{
    private static final class State extends Enum
    {

        public static State[] values()
        {
            return (State[])$VALUES.clone();
        }

        public static State valueOf(String name)
        {
            return (State)Enum.valueOf(soot/jimple/infoflow/methodSummary/xml/SummaryReader$State, name);
        }

        public static final State summary;
        public static final State hierarchy;
        public static final State intf;
        public static final State methods;
        public static final State method;
        public static final State flow;
        public static final State clear;
        public static final State gaps;
        public static final State gap;
        private static final State $VALUES[];

        static 
        {
            summary = new State("summary", 0);
            hierarchy = new State("hierarchy", 1);
            intf = new State("intf", 2);
            methods = new State("methods", 3);
            method = new State("method", 4);
            flow = new State("flow", 5);
            clear = new State("clear", 6);
            gaps = new State("gaps", 7);
            gap = new State("gap", 8);
            $VALUES = (new State[] {
                summary, hierarchy, intf, methods, method, flow, clear, gaps, gap
            });
        }

        private State(String s, int i)
        {
            super(s, i);
        }
    }


    public SummaryReader()
    {
        validateSummariesOnRead = false;
    }

    public void read(Reader reader, ClassMethodSummaries summaries)
        throws XMLStreamException, SummaryXMLException, IOException
    {
        XMLStreamReader xmlreader = null;
        XMLInputFactory factory = XMLInputFactory.newInstance();
        factory.setProperty("javax.xml.stream.isSupportingExternalEntities", Boolean.valueOf(false));
        factory.setProperty("javax.xml.stream.supportDTD", Boolean.valueOf(false));
        xmlreader = factory.createXMLStreamReader(reader);
        MethodSummaries summary = summaries.getMethodSummaries();
        Map sourceAttributes = new HashMap();
        Map sinkAttributes = new HashMap();
        Map clearAttributes = new HashMap();
        String currentMethod = "";
        int currentID = -1;
        boolean isAlias = false;
        Boolean typeChecking = null;
        Boolean ignoreTypes = null;
        Boolean cutSubfields = null;
        State state = State.summary;
        do
        {
            if(!xmlreader.hasNext())
                break;
            xmlreader.next();
            if(xmlreader.hasName())
            {
                String localName = xmlreader.getLocalName();
                if(localName.equals("summary") && xmlreader.isStartElement())
                {
                    String isInterface = getAttributeByName(xmlreader, "isInterface");
                    if(isInterface != null && !isInterface.isEmpty())
                        summaries.setInterface(isInterface.equals("true"));
                } else
                if(localName.equals("methods") && xmlreader.isStartElement())
                {
                    if(state == State.summary)
                        state = State.methods;
                    else
                        throw new SummaryXMLException();
                } else
                if(localName.equals("method") && xmlreader.isStartElement())
                {
                    if(state == State.methods)
                    {
                        currentMethod = getAttributeByName(xmlreader, "id");
                        if(currentMethod.contains(":"))
                            currentMethod = currentMethod.substring(currentMethod.indexOf(":") + 1);
                        String sIsExcluded = getAttributeByName(xmlreader, "isExcluded");
                        if(sIsExcluded != null && sIsExcluded.equals("true"))
                            summary.addExcludedMethod(currentMethod);
                        state = State.method;
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("method") && xmlreader.isEndElement())
                {
                    if(state == State.method)
                        state = State.methods;
                    else
                        throw new SummaryXMLException();
                } else
                if(localName.equals("flow") && xmlreader.isStartElement())
                {
                    if(state == State.method)
                    {
                        sourceAttributes.clear();
                        sinkAttributes.clear();
                        state = State.flow;
                        String sAlias = getAttributeByName(xmlreader, "isAlias");
                        isAlias = sAlias != null && sAlias.equals("true");
                        String sTypeChecking = getAttributeByName(xmlreader, "typeChecking");
                        if(sTypeChecking != null && !sTypeChecking.isEmpty())
                            typeChecking = Boolean.valueOf(sTypeChecking.equals("true"));
                        String sCutSubfields = getAttributeByName(xmlreader, "cutSubfields");
                        if(sCutSubfields != null && !sCutSubfields.isEmpty())
                            cutSubfields = Boolean.valueOf(sCutSubfields.equals("true"));
                        String sIgnoreTypes = getAttributeByName(xmlreader, "ignoreTypes");
                        if(sIgnoreTypes != null && !sIgnoreTypes.isEmpty())
                            ignoreTypes = Boolean.valueOf(sIgnoreTypes.equals("true"));
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("clear") && xmlreader.isStartElement())
                {
                    if(state == State.method)
                    {
                        clearAttributes.clear();
                        for(int i = 0; i < xmlreader.getAttributeCount(); i++)
                            clearAttributes.put(xmlreader.getAttributeLocalName(i), xmlreader.getAttributeValue(i));

                        state = State.clear;
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("from") && xmlreader.isStartElement())
                {
                    if(state == State.flow)
                    {
                        int i = 0;
                        while(i < xmlreader.getAttributeCount()) 
                        {
                            sourceAttributes.put(xmlreader.getAttributeLocalName(i), xmlreader.getAttributeValue(i));
                            i++;
                        }
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("to") && xmlreader.isStartElement())
                {
                    if(state == State.flow)
                    {
                        int i = 0;
                        while(i < xmlreader.getAttributeCount()) 
                        {
                            sinkAttributes.put(xmlreader.getAttributeLocalName(i), xmlreader.getAttributeValue(i));
                            i++;
                        }
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("flow") && xmlreader.isEndElement())
                {
                    if(state == State.flow)
                    {
                        state = State.method;
                        MethodFlow flow = new MethodFlow(currentMethod, createSource(summary, sourceAttributes), createSink(summary, sinkAttributes), isAlias, typeChecking, ignoreTypes, cutSubfields);
                        summary.addFlow(flow);
                        isAlias = false;
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("clear") && xmlreader.isEndElement())
                {
                    if(state == State.clear)
                    {
                        state = State.method;
                        MethodClear clear = new MethodClear(currentMethod, createClear(summary, clearAttributes));
                        summary.addClear(clear);
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("methods") && xmlreader.isEndElement())
                {
                    if(state == State.methods)
                        state = State.summary;
                    else
                        throw new SummaryXMLException();
                } else
                if(localName.equals("gaps") && xmlreader.isStartElement())
                {
                    if(state == State.summary)
                        state = State.gaps;
                    else
                        throw new SummaryXMLException();
                } else
                if(localName.equals("gaps") && xmlreader.isEndElement())
                {
                    if(state == State.gaps)
                        state = State.summary;
                    else
                        throw new SummaryXMLException();
                } else
                if(localName.equals("gap") && xmlreader.isStartElement())
                {
                    if(state == State.gaps)
                    {
                        currentMethod = getAttributeByName(xmlreader, "id");
                        currentID = Integer.valueOf(getAttributeByName(xmlreader, "num")).intValue();
                        summary.getOrCreateGap(currentID, currentMethod);
                        state = State.gap;
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("gap") && xmlreader.isEndElement())
                {
                    if(state == State.gap)
                        state = State.gaps;
                    else
                        throw new SummaryXMLException();
                } else
                if(localName.equals("hierarchy") && xmlreader.isStartElement())
                {
                    if(state == State.summary)
                    {
                        summaries.setSuperClass(getAttributeByName(xmlreader, "superClass"));
                        state = State.hierarchy;
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("hierarchy") && xmlreader.isEndElement())
                {
                    if(state == State.hierarchy)
                        state = State.summary;
                    else
                        throw new SummaryXMLException();
                } else
                if(localName.equals("interface") && xmlreader.isStartElement())
                {
                    if(state == State.hierarchy)
                    {
                        summaries.addInterface(getAttributeByName(xmlreader, "name"));
                        state = State.intf;
                    } else
                    {
                        throw new SummaryXMLException();
                    }
                } else
                if(localName.equals("interface") && xmlreader.isEndElement())
                    if(state == State.intf)
                        state = State.hierarchy;
                    else
                        throw new SummaryXMLException();
            }
        } while(true);
        if(validateSummariesOnRead)
            summary.validate();
        if(xmlreader != null)
            xmlreader.close();
        break MISSING_BLOCK_LABEL_1472;
        Exception exception;
        exception;
        if(xmlreader != null)
            xmlreader.close();
        throw exception;
    }

    public void read(File fileName, ClassMethodSummaries summaries)
        throws XMLStreamException, SummaryXMLException, IOException
    {
        FileReader rdr;
        Throwable throwable;
        if(fileName.getName().contains("ByteArrayInputS"))
            System.out.println();
        if(!validateSummariesOnRead)
            break MISSING_BLOCK_LABEL_137;
        rdr = new FileReader(fileName);
        throwable = null;
        try
        {
            if(!verifyXML(rdr, "schema/ClassSummary.xsd"))
                throw new RuntimeException("The XML-File isn't valid");
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(rdr != null)
            if(throwable != null)
                try
                {
                    rdr.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                rdr.close();
        break MISSING_BLOCK_LABEL_137;
        Exception exception;
        exception;
        if(rdr != null)
            if(throwable != null)
                try
                {
                    rdr.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                rdr.close();
        throw exception;
        read(((Reader) (new FileReader(fileName))), summaries);
        return;
    }

    private FlowSource createSource(MethodSummaries summary, Map attributes)
        throws SummaryXMLException
    {
        if(isField(attributes))
            return new FlowSource(SourceSinkType.Field, getBaseType(attributes), new AccessPathFragment(getAccessPath(attributes), getAccessPathTypes(attributes)), getGapDefinition(attributes, summary), isMatchStrict(attributes));
        if(isParameter(attributes))
            return new FlowSource(SourceSinkType.Parameter, parameterIdx(attributes), getBaseType(attributes), new AccessPathFragment(getAccessPath(attributes), getAccessPathTypes(attributes)), getGapDefinition(attributes, summary), isMatchStrict(attributes));
        if(isGapBaseObject(attributes))
            return new FlowSource(SourceSinkType.GapBaseObject, getBaseType(attributes), getGapDefinition(attributes, summary), isMatchStrict(attributes));
        if(isReturn(attributes))
        {
            GapDefinition gap = getGapDefinition(attributes, summary);
            if(gap == null)
                throw new SummaryXMLException("Return values can only be sources if they have a gap specification");
            else
                return new FlowSource(SourceSinkType.Return, getBaseType(attributes), new AccessPathFragment(getAccessPath(attributes), getAccessPathTypes(attributes)), getGapDefinition(attributes, summary), isMatchStrict(attributes));
        } else
        {
            throw new SummaryXMLException("Invalid flow source definition");
        }
    }

    private FlowSink createSink(MethodSummaries summary, Map attributes)
        throws SummaryXMLException
    {
        if(isField(attributes))
            return new FlowSink(SourceSinkType.Field, getBaseType(attributes), new AccessPathFragment(getAccessPath(attributes), getAccessPathTypes(attributes)), taintSubFields(attributes), getGapDefinition(attributes, summary), isMatchStrict(attributes));
        if(isParameter(attributes))
            return new FlowSink(SourceSinkType.Parameter, parameterIdx(attributes), getBaseType(attributes), new AccessPathFragment(getAccessPath(attributes), getAccessPathTypes(attributes)), taintSubFields(attributes), getGapDefinition(attributes, summary), isMatchStrict(attributes));
        if(isReturn(attributes))
            return new FlowSink(SourceSinkType.Return, getBaseType(attributes), new AccessPathFragment(getAccessPath(attributes), getAccessPathTypes(attributes)), taintSubFields(attributes), getGapDefinition(attributes, summary), isMatchStrict(attributes));
        if(isGapBaseObject(attributes))
            return new FlowSink(SourceSinkType.GapBaseObject, -1, getBaseType(attributes), false, getGapDefinition(attributes, summary), Boolean.valueOf(isMatchStrict(attributes)));
        else
            throw new SummaryXMLException();
    }

    private FlowClear createClear(MethodSummaries summary, Map attributes)
        throws SummaryXMLException
    {
        if(isField(attributes))
            return new FlowClear(SourceSinkType.Field, getBaseType(attributes), new AccessPathFragment(getAccessPath(attributes), getAccessPathTypes(attributes)), getGapDefinition(attributes, summary));
        if(isParameter(attributes))
            return new FlowClear(SourceSinkType.Parameter, parameterIdx(attributes), getBaseType(attributes), new AccessPathFragment(getAccessPath(attributes), getAccessPathTypes(attributes)), getGapDefinition(attributes, summary));
        if(isGapBaseObject(attributes))
            return new FlowClear(SourceSinkType.GapBaseObject, getBaseType(attributes), getGapDefinition(attributes, summary));
        else
            throw new SummaryXMLException("Invalid flow clear definition");
    }

    private boolean isReturn(Map attributes)
    {
        if(attributes != null)
        {
            String attr = (String)attributes.get("sourceSinkType");
            return attr != null && attr.equals(SourceSinkType.Return.toString());
        } else
        {
            return false;
        }
    }

    private boolean isField(Map attributes)
    {
        if(attributes != null)
        {
            String attr = (String)attributes.get("sourceSinkType");
            return attr != null && attr.equals(SourceSinkType.Field.toString());
        } else
        {
            return false;
        }
    }

    private String[] getAccessPath(Map attributes)
    {
        String ap = (String)attributes.get("AccessPath");
        if(ap != null && ap.length() > 3)
        {
            String res[] = ap.substring(1, ap.length() - 1).split(",");
            for(int i = 0; i < res.length; i++)
            {
                String curElement = res[i].trim();
                if(!curElement.startsWith("<"))
                    curElement = (new StringBuilder()).append("<").append(curElement).toString();
                if(!curElement.endsWith(">"))
                    curElement = (new StringBuilder()).append(curElement).append(">").toString();
                res[i] = curElement;
            }

            return res;
        } else
        {
            return null;
        }
    }

    private String[] getAccessPathTypes(Map attributes)
    {
        String ap = (String)attributes.get("AccessPathTypes");
        if(ap != null && ap.length() > 3)
        {
            String res[] = ap.substring(1, ap.length() - 1).split(",");
            for(int i = 0; i < res.length; i++)
                res[i] = res[i].trim();

            return res;
        } else
        {
            return null;
        }
    }

    private boolean isMatchStrict(Map attributes)
    {
        String str = (String)attributes.get("matchStrict");
        if(str != null && !str.isEmpty())
            return Boolean.valueOf(str).booleanValue();
        else
            return false;
    }

    private boolean isParameter(Map attributes)
    {
        return ((String)attributes.get("sourceSinkType")).equals(SourceSinkType.Parameter.toString());
    }

    private boolean isGapBaseObject(Map attributes)
    {
        return attributes != null && ((String)attributes.get("sourceSinkType")).equals(SourceSinkType.GapBaseObject.toString());
    }

    private int parameterIdx(Map attributes)
    {
        String strIdx = (String)attributes.get("ParameterIndex");
        if(strIdx == null || strIdx.isEmpty())
            throw new RuntimeException("Parameter index not specified");
        else
            return Integer.parseInt(strIdx);
    }

    private String getBaseType(Map attributes)
    {
        return (String)attributes.get("BaseType");
    }

    private boolean taintSubFields(Map attributes)
    {
        String val = (String)attributes.get("taintSubFields");
        return val != null && val.equals("true");
    }

    private GapDefinition getGapDefinition(Map attributes, MethodSummaries summary)
    {
        String id = (String)attributes.get("gap");
        if(id == null || id.isEmpty())
            return null;
        GapDefinition gap = summary.getGap(Integer.parseInt(id));
        if(gap != null)
            return gap;
        else
            return summary.createTemporaryGap(Integer.parseInt(id));
    }

    public void setValidateSummariesOnRead(boolean validateSummariesOnRead)
    {
        this.validateSummariesOnRead = validateSummariesOnRead;
    }

    private static final String XSD_FILE_PATH = "schema/ClassSummary.xsd";
    private boolean validateSummariesOnRead;
}
