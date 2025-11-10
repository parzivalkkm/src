// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RIFLWriter.java

package soot.jimple.infoflow.rifl;

import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

// Referenced classes of package soot.jimple.infoflow.rifl:
//            RIFLConstants, RIFLDocument

public class RIFLWriter
{

    public RIFLWriter(RIFLDocument document)
    {
        this.document = document;
    }

    public String write()
    {
        try
        {
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            Document document = documentBuilder.newDocument();
            Element rootElement = document.createElement("riflspec");
            document.appendChild(rootElement);
            writeInterfaceSpec(document, rootElement);
            writeDomains(document, rootElement);
            writeDomainAssignment(document, rootElement);
            writeFlowPolicy(document, rootElement);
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

    private void writeInterfaceSpec(Document document, Element rootElement)
    {
        Element attackerIO = document.createElement("interfacespec");
        rootElement.appendChild(attackerIO);
        RIFLDocument.Assignable assign;
        for(Iterator iterator = this.document.getInterfaceSpec().getSourcesSinks().iterator(); iterator.hasNext(); writeAssignable(assign, document, attackerIO))
            assign = (RIFLDocument.Assignable)iterator.next();

    }

    private void writeAssignable(RIFLDocument.Assignable assign, Document document, Element rootElement)
    {
        Element attackerIO = document.createElement("assignable");
        rootElement.appendChild(attackerIO);
        attackerIO.setAttribute("handle", assign.getHandle());
        writeSourceSinkSpec(assign.getElement(), document, attackerIO);
    }

    private void writeSourceSinkSpec(RIFLDocument.SourceSinkSpec spec, Document document, Element parentElement)
    {
        Element containerElement = null;
        static class _cls1
        {

            static final int $SwitchMap$soot$jimple$infoflow$rifl$RIFLDocument$SourceSinkType[];

            static 
            {
                $SwitchMap$soot$jimple$infoflow$rifl$RIFLDocument$SourceSinkType = new int[RIFLDocument.SourceSinkType.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$rifl$RIFLDocument$SourceSinkType[RIFLDocument.SourceSinkType.Source.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$rifl$RIFLDocument$SourceSinkType[RIFLDocument.SourceSinkType.Sink.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$rifl$RIFLDocument$SourceSinkType[RIFLDocument.SourceSinkType.Category.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
            }
        }

        switch(_cls1..SwitchMap.soot.jimple.infoflow.rifl.RIFLDocument.SourceSinkType[spec.getType().ordinal()])
        {
        case 1: // '\001'
            containerElement = document.createElement("source");
            break;

        case 2: // '\002'
            containerElement = document.createElement("sink");
            break;

        case 3: // '\003'
            containerElement = document.createElement("category");
            break;

        default:
            throw new RuntimeException("Invalid source/sink type");
        }
        parentElement.appendChild(containerElement);
        if(spec instanceof RIFLDocument.JavaParameterSpec)
            writeJavaParameterSpec((RIFLDocument.JavaParameterSpec)spec, document, containerElement);
        else
        if(spec instanceof RIFLDocument.JavaFieldSpec)
            writeJavaFieldSpec((RIFLDocument.JavaFieldSpec)spec, document, containerElement);
        else
        if(spec instanceof RIFLDocument.JavaReturnValueSpec)
            writeJavaReturnValueSpec((RIFLDocument.JavaReturnValueSpec)spec, document, containerElement);
        else
        if(spec instanceof RIFLDocument.Category)
            writeCategory((RIFLDocument.Category)spec, document, containerElement);
        else
            throw new RuntimeException("Unsupported source or sink specification type");
    }

    private void writeJavaParameterSpec(RIFLDocument.JavaParameterSpec spec, Document document, Element parentElement)
    {
        Element parameter = document.createElement("parameter");
        parentElement.appendChild(parameter);
        parameter.setAttribute("class", spec.getClassName());
        parameter.setAttribute("method", spec.getHalfSignature());
        parameter.setAttribute("parameter", Integer.toString(spec.getParamIdx()));
    }

    private void writeJavaFieldSpec(RIFLDocument.JavaFieldSpec spec, Document document, Element parentElement)
    {
        Element parameter = document.createElement("field");
        parentElement.appendChild(parameter);
        parameter.setAttribute("class", spec.getClassName());
        parameter.setAttribute("field", spec.getFieldName());
    }

    private void writeJavaReturnValueSpec(RIFLDocument.JavaReturnValueSpec spec, Document document, Element parentElement)
    {
        Element parameter = document.createElement("returnvalue");
        parentElement.appendChild(parameter);
        parameter.setAttribute("class", spec.getClassName());
        parameter.setAttribute("method", spec.getHalfSignature());
    }

    private void writeCategory(RIFLDocument.Category category, Document document, Element parentElement)
    {
        Element categoryElement = document.createElement("category");
        parentElement.appendChild(categoryElement);
        categoryElement.setAttribute("name", category.getName());
        RIFLDocument.SourceSinkSpec element;
        for(Iterator iterator = category.getElements().iterator(); iterator.hasNext(); writeSourceSinkSpec(element, document, categoryElement))
            element = (RIFLDocument.SourceSinkSpec)iterator.next();

    }

    private void writeDomains(Document document, Element rootElement)
    {
        Element domains = document.createElement("domains");
        rootElement.appendChild(domains);
        RIFLDocument.DomainSpec spec;
        for(Iterator iterator = this.document.getDomains().iterator(); iterator.hasNext(); writeDomainSpec(spec, document, domains))
            spec = (RIFLDocument.DomainSpec)iterator.next();

    }

    private void writeDomainSpec(RIFLDocument.DomainSpec spec, Document document, Element parentElement)
    {
        Element categoryDomain = document.createElement("domain");
        parentElement.appendChild(categoryDomain);
        categoryDomain.setAttribute("name", spec.getName());
    }

    private void writeDomainAssignment(Document document, Element rootElement)
    {
        Element domainAssignment = document.createElement("domainassignment");
        rootElement.appendChild(domainAssignment);
        RIFLDocument.DomainAssignment spec;
        for(Iterator iterator = this.document.getDomainAssignment().iterator(); iterator.hasNext(); writeDomainAssignment(spec, document, domainAssignment))
            spec = (RIFLDocument.DomainAssignment)iterator.next();

    }

    private void writeDomainAssignment(RIFLDocument.DomainAssignment pair, Document document, Element rootElement)
    {
        Element pairElement = document.createElement("assign");
        rootElement.appendChild(pairElement);
        pairElement.setAttribute("handle", pair.getSourceOrSink().getHandle());
        pairElement.setAttribute("domain", pair.getDomain().getName());
    }

    private void writeFlowPolicy(Document document, Element rootElement)
    {
        Element flowPolicy = document.createElement("flowrelation");
        rootElement.appendChild(flowPolicy);
        RIFLDocument.FlowPair pair;
        for(Iterator iterator = this.document.getFlowPolicy().iterator(); iterator.hasNext(); writeFlowPair(pair, document, flowPolicy))
            pair = (RIFLDocument.FlowPair)iterator.next();

    }

    private void writeFlowPair(RIFLDocument.FlowPair pair, Document document, Element parentElement)
    {
        Element flowPair = document.createElement("flow");
        parentElement.appendChild(flowPair);
        flowPair.setAttribute("from", pair.getFirstDomain().getName());
        flowPair.setAttribute("to", pair.getSecondDomain().getName());
    }

    public RIFLDocument getDocument()
    {
        return document;
    }

    private final RIFLDocument document;
}
