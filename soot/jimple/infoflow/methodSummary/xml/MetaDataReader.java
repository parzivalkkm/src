// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MetaDataReader.java

package soot.jimple.infoflow.methodSummary.xml;

import java.io.*;
import java.util.Set;
import javax.xml.stream.*;
import soot.jimple.infoflow.methodSummary.data.summary.SummaryMetaData;

// Referenced classes of package soot.jimple.infoflow.methodSummary.xml:
//            AbstractXMLReader, XMLMetaDataConstants, SummaryXMLException

public class MetaDataReader extends AbstractXMLReader
{
    private static final class State extends Enum
    {

        public static State[] values()
        {
            return (State[])$VALUES.clone();
        }

        public static State valueOf(String name)
        {
            return (State)Enum.valueOf(soot/jimple/infoflow/methodSummary/xml/MetaDataReader$State, name);
        }

        public static final State summaryMetaData;
        public static final State exclusiveModels;
        public static final State exclusiveModel;
        public static final State hierarchy;
        public static final State clazz;
        private static final State $VALUES[];

        static 
        {
            summaryMetaData = new State("summaryMetaData", 0);
            exclusiveModels = new State("exclusiveModels", 1);
            exclusiveModel = new State("exclusiveModel", 2);
            hierarchy = new State("hierarchy", 3);
            clazz = new State("clazz", 4);
            $VALUES = (new State[] {
                summaryMetaData, exclusiveModels, exclusiveModel, hierarchy, clazz
            });
        }

        private State(String s, int i)
        {
            super(s, i);
        }
    }


    public MetaDataReader()
    {
    }

    public SummaryMetaData read(Reader reader)
        throws XMLStreamException, SummaryXMLException, IOException
    {
        SummaryMetaData metaData;
        XMLStreamReader xmlreader;
        metaData = new SummaryMetaData();
        xmlreader = null;
        SummaryMetaData summarymetadata;
label0:
        {
            XMLInputFactory factory = XMLInputFactory.newInstance();
            factory.setProperty("javax.xml.stream.isSupportingExternalEntities", Boolean.valueOf(false));
            factory.setProperty("javax.xml.stream.supportDTD", Boolean.valueOf(false));
            xmlreader = factory.createXMLStreamReader(reader);
            String name = "";
            String type = "";
            String superclass = "";
            State state = State.summaryMetaData;
label1:
            do
            {
                while(xmlreader.hasNext()) 
                {
                    xmlreader.next();
                    if(xmlreader.hasName())
                    {
                        String localName = xmlreader.getLocalName();
                        if(localName.equals("exclusiveModels") && xmlreader.isStartElement())
                        {
                            if(state == State.summaryMetaData)
                                state = State.exclusiveModels;
                            else
                                throw new SummaryXMLException();
                        } else
                        if(localName.equals("exclusiveModel") && xmlreader.isStartElement())
                        {
                            if(state == State.exclusiveModels)
                            {
                                state = State.exclusiveModel;
                                name = getAttributeByName(xmlreader, "name");
                                type = getAttributeByName(xmlreader, "type");
                            } else
                            {
                                throw new SummaryXMLException();
                            }
                        } else
                        if(localName.equals("exclusiveModel") && xmlreader.isEndElement())
                        {
                            if(state == State.exclusiveModel)
                            {
                                state = State.exclusiveModels;
                                if(type != null && name != null && !name.isEmpty())
                                {
                                    String s = type;
                                    byte byte0 = -1;
                                    switch(s.hashCode())
                                    {
                                    case 94742904: 
                                        if(s.equals("class"))
                                            byte0 = 0;
                                        break;

                                    case -807062458: 
                                        if(s.equals("package"))
                                            byte0 = 1;
                                        break;
                                    }
                                    switch(byte0)
                                    {
                                    case 0: // '\0'
                                        metaData.getExclusiveClasses().add(name);
                                        break;

                                    case 1: // '\001'
                                        metaData.getExclusivePackages().add(name);
                                        break;
                                    }
                                    continue label1;
                                }
                            } else
                            {
                                throw new SummaryXMLException();
                            }
                        } else
                        {
                            if(localName.equals("exclusiveModels") && xmlreader.isEndElement())
                            {
                                if(state == State.exclusiveModels)
                                    state = State.summaryMetaData;
                                else
                                    throw new SummaryXMLException();
                            } else
                            if(localName.equals("hierarchy") && xmlreader.isStartElement())
                            {
                                if(state == State.summaryMetaData)
                                    state = State.hierarchy;
                                else
                                    throw new SummaryXMLException();
                            } else
                            if(localName.equals("class") && xmlreader.isStartElement())
                            {
                                if(state == State.hierarchy)
                                {
                                    state = State.clazz;
                                    name = getAttributeByName(xmlreader, "name");
                                    superclass = getAttributeByName(xmlreader, "superClass");
                                } else
                                {
                                    throw new SummaryXMLException();
                                }
                            } else
                            if(localName.equals("class") && xmlreader.isEndElement())
                            {
                                if(state == State.clazz)
                                {
                                    state = State.hierarchy;
                                    metaData.setSuperclass(name, superclass);
                                } else
                                {
                                    throw new SummaryXMLException();
                                }
                            } else
                            if(localName.equals("hierarchy") && xmlreader.isEndElement())
                                if(state == State.hierarchy)
                                    state = State.summaryMetaData;
                                else
                                    throw new SummaryXMLException();
                            continue label1;
                        }
                    }
                }
                summarymetadata = metaData;
                break label0;
            } while(true);
        }
        if(xmlreader != null)
            xmlreader.close();
        return summarymetadata;
        Exception exception;
        exception;
        if(xmlreader != null)
            xmlreader.close();
        throw exception;
    }

    public SummaryMetaData read(File fileName)
        throws XMLStreamException, SummaryXMLException, IOException
    {
        FileReader rdr = null;
        rdr = new FileReader(fileName);
        if(!verifyXML(rdr, "schema/SummaryMetaData.xsd"))
            throw new RuntimeException("The XML-File isn't valid");
        if(rdr != null)
            rdr.close();
        break MISSING_BLOCK_LABEL_52;
        Exception exception;
        exception;
        if(rdr != null)
            rdr.close();
        throw exception;
        return read(((Reader) (new FileReader(fileName))));
    }

    private static final String XSD_FILE_PATH = "schema/SummaryMetaData.xsd";
}
