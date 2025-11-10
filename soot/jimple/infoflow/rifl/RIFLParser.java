// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RIFLParser.java

package soot.jimple.infoflow.rifl;

import java.io.*;
import java.util.List;
import java.util.Stack;
import javax.xml.parsers.*;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package soot.jimple.infoflow.rifl:
//            RIFLDocument, RIFLConstants

public class RIFLParser
{
    private static final class RIFLState extends Enum
    {

        public static RIFLState[] values()
        {
            return (RIFLState[])$VALUES.clone();
        }

        public static RIFLState valueOf(String name)
        {
            return (RIFLState)Enum.valueOf(soot/jimple/infoflow/rifl/RIFLParser$RIFLState, name);
        }

        public static final RIFLState RiflSpec;
        public static final RIFLState InterfaceSpec;
        public static final RIFLState Assignable;
        public static final RIFLState Source;
        public static final RIFLState Sink;
        public static final RIFLState ReturnValue;
        public static final RIFLState Parameter;
        public static final RIFLState Field;
        public static final RIFLState Category;
        public static final RIFLState Domains;
        public static final RIFLState Domain;
        public static final RIFLState FlowRelation;
        public static final RIFLState Flow;
        public static final RIFLState DomainAssignments;
        public static final RIFLState Assign;
        private static final RIFLState $VALUES[];

        static 
        {
            RiflSpec = new RIFLState("RiflSpec", 0);
            InterfaceSpec = new RIFLState("InterfaceSpec", 1);
            Assignable = new RIFLState("Assignable", 2);
            Source = new RIFLState("Source", 3);
            Sink = new RIFLState("Sink", 4);
            ReturnValue = new RIFLState("ReturnValue", 5);
            Parameter = new RIFLState("Parameter", 6);
            Field = new RIFLState("Field", 7);
            Category = new RIFLState("Category", 8);
            Domains = new RIFLState("Domains", 9);
            Domain = new RIFLState("Domain", 10);
            FlowRelation = new RIFLState("FlowRelation", 11);
            Flow = new RIFLState("Flow", 12);
            DomainAssignments = new RIFLState("DomainAssignments", 13);
            Assign = new RIFLState("Assign", 14);
            $VALUES = (new RIFLState[] {
                RiflSpec, InterfaceSpec, Assignable, Source, Sink, ReturnValue, Parameter, Field, Category, Domains, 
                Domain, FlowRelation, Flow, DomainAssignments, Assign
            });
        }

        private RIFLState(String s, int i)
        {
            super(s, i);
        }
    }


    public RIFLParser()
    {
    }

    public RIFLDocument parseRIFL(File riflFile)
        throws SAXException, IOException
    {
        if(!riflFile.exists())
            throw new FileNotFoundException((new StringBuilder()).append("RIFL file ").append(riflFile).append(" not found").toString());
        final RIFLDocument doc = new RIFLDocument();
        try
        {
            SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
            parser.parse(riflFile, new DefaultHandler() {

                public void startDocument()
                    throws SAXException
                {
                    super.startDocument();
                    stateStack.push(RIFLState.RiflSpec);
                }

                public void startElement(String uri, String localName, String qName, Attributes attributes)
                    throws SAXException
                {
                    super.startElement(uri, localName, qName, attributes);
                    RIFLState curState = (RIFLState)stateStack.peek();
                    if(curState == RIFLState.RiflSpec && (qName.equalsIgnoreCase("interfacespec") || localName.equalsIgnoreCase("interfacespec")))
                        stateStack.push(RIFLState.InterfaceSpec);
                    else
                    if(curState == RIFLState.InterfaceSpec && (qName.equalsIgnoreCase("assignable") || localName.equalsIgnoreCase("assignable")))
                    {
                        stateStack.push(RIFLState.Assignable);
                        assignableHandle = attributes.getValue("handle");
                    } else
                    if((curState == RIFLState.Source || curState == RIFLState.Sink) && (qName.equalsIgnoreCase("parameter") || localName.equalsIgnoreCase("parameter")))
                    {
                        stateStack.push(RIFLState.Parameter);
                        int parameterIdx = Integer.parseInt(attributes.getValue("parameter"));
                        String className = attributes.getValue("class");
                        String methodSig = attributes.getValue("method");
                        RIFLDocument.SourceSinkType type = getSourceSinkTypeFromState(curState);
                        RIFLDocument.SourceSinkSpec newSpec = new RIFLDocument.JavaParameterSpec(doc, type, className, methodSig, parameterIdx);
                        if(sourceSinkSpec == null)
                            sourceSinkSpec = newSpec;
                        else
                        if(sourceSinkSpec instanceof RIFLDocument.Category)
                            ((RIFLDocument.Category)sourceSinkSpec).getElements().add(newSpec);
                    } else
                    if((curState == RIFLState.Source || curState == RIFLState.Sink) && (qName.equalsIgnoreCase("returnvalue") || localName.equalsIgnoreCase("returnvalue")))
                    {
                        stateStack.push(RIFLState.Field);
                        String className = attributes.getValue("class");
                        String methodSig = attributes.getValue("method");
                        RIFLDocument.SourceSinkType type = getSourceSinkTypeFromState(curState);
                        RIFLDocument.SourceSinkSpec newSpec = new RIFLDocument.JavaReturnValueSpec(doc, type, className, methodSig);
                        if(sourceSinkSpec == null)
                            sourceSinkSpec = newSpec;
                        else
                        if(sourceSinkSpec instanceof RIFLDocument.Category)
                            ((RIFLDocument.Category)sourceSinkSpec).getElements().add(newSpec);
                    } else
                    if(curState == RIFLState.Assignable && (qName.equalsIgnoreCase("category") || localName.equalsIgnoreCase("category")))
                        stateStack.push(RIFLState.Category);
                    else
                    if(curState == RIFLState.Category && (qName.equalsIgnoreCase("category") || localName.equalsIgnoreCase("category")))
                    {
                        stateStack.push(RIFLState.Category);
                        sourceSinkSpec = new RIFLDocument.Category(doc, attributes.getValue("name"));
                    } else
                    if(curState == RIFLState.Category && (qName.equalsIgnoreCase("source") || localName.equalsIgnoreCase("source")))
                        stateStack.push(RIFLState.Source);
                    else
                    if(curState == RIFLState.Category && (qName.equalsIgnoreCase("sink") || localName.equalsIgnoreCase("sink")))
                        stateStack.push(RIFLState.Sink);
                    else
                    if(curState == RIFLState.RiflSpec && (qName.equalsIgnoreCase("domains") || localName.equalsIgnoreCase("domains")))
                        stateStack.push(RIFLState.Domains);
                    else
                    if(curState == RIFLState.Domains && (qName.equalsIgnoreCase("domain") || localName.equalsIgnoreCase("domain")))
                    {
                        stateStack.push(RIFLState.Domain);
                        doc.getDomains().add(new RIFLDocument.DomainSpec(doc, attributes.getValue("name")));
                    } else
                    if(curState == RIFLState.RiflSpec && (qName.equalsIgnoreCase("flowrelation") || localName.equalsIgnoreCase("flowrelation")))
                        stateStack.push(RIFLState.FlowRelation);
                    else
                    if(curState == RIFLState.FlowRelation && (qName.equalsIgnoreCase("flow") || localName.equalsIgnoreCase("flow")))
                    {
                        stateStack.push(RIFLState.Flow);
                        String fromDomain = attributes.getValue("from");
                        String toDomain = attributes.getValue("to");
                        doc.getFlowPolicy().add(new RIFLDocument.FlowPair(doc, doc.getDomainByName(fromDomain), doc.getDomainByName(toDomain)));
                    } else
                    if(curState == RIFLState.RiflSpec && (qName.equalsIgnoreCase("domainassignment") || localName.equalsIgnoreCase("domainassignment")))
                        stateStack.push(RIFLState.DomainAssignments);
                    else
                    if(curState == RIFLState.DomainAssignments && (qName.equalsIgnoreCase("assign") || localName.equalsIgnoreCase("assign")))
                    {
                        stateStack.push(RIFLState.Assign);
                        String assignableName = attributes.getValue("handle");
                        String domainName = attributes.getValue("domain");
                        doc.getDomainAssignment().add(new RIFLDocument.DomainAssignment(doc, doc.getInterfaceSpec().getElementByHandle(assignableName), doc.getDomainByName(domainName)));
                    }
                }

                private RIFLDocument.SourceSinkType getSourceSinkTypeFromState(RIFLState curState)
                {
                    static class _cls2
                    {

                        static final int $SwitchMap$soot$jimple$infoflow$rifl$RIFLParser$RIFLState[];

                        static 
                        {
                            $SwitchMap$soot$jimple$infoflow$rifl$RIFLParser$RIFLState = new int[RIFLState.values().length];
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$rifl$RIFLParser$RIFLState[RIFLState.Source.ordinal()] = 1;
                            }
                            catch(NoSuchFieldError nosuchfielderror) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$rifl$RIFLParser$RIFLState[RIFLState.Sink.ordinal()] = 2;
                            }
                            catch(NoSuchFieldError nosuchfielderror1) { }
                        }
                    }

                    switch(_cls2..SwitchMap.soot.jimple.infoflow.rifl.RIFLParser.RIFLState[curState.ordinal()])
                    {
                    case 1: // '\001'
                        return RIFLDocument.SourceSinkType.Source;

                    case 2: // '\002'
                        return RIFLDocument.SourceSinkType.Sink;
                    }
                    throw new RuntimeException((new StringBuilder()).append("Invalid source/sink type: ").append(curState).toString());
                }

                public void endElement(String uri, String localName, String qName)
                    throws SAXException
                {
                    super.endElement(uri, localName, qName);
                    RIFLState curState = (RIFLState)stateStack.pop();
                    if(curState == RIFLState.Assignable)
                    {
                        assignable = new RIFLDocument.Assignable(doc, assignableHandle, sourceSinkSpec);
                        doc.getInterfaceSpec().getSourcesSinks().add(assignable);
                        sourceSinkSpec = null;
                    }
                }

                private Stack stateStack;
                private String assignableHandle;
                private RIFLDocument.Assignable assignable;
                private RIFLDocument.SourceSinkSpec sourceSinkSpec;
                final RIFLDocument val$doc;
                final RIFLParser this$0;

            
            {
                this.this$0 = RIFLParser.this;
                doc = rifldocument;
                super();
                stateStack = new Stack();
                assignableHandle = "";
                assignable = null;
                sourceSinkSpec = null;
            }
            }
);
            return doc;
        }
        catch(ParserConfigurationException ex)
        {
            return null;
        }
    }
}
