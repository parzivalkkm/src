// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReportMissingSummaryWrapper.java

package soot.jimple.infoflow.methodSummary.taintWrappers;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import soot.SootClass;
import soot.SootMethod;
import soot.jimple.infoflow.methodSummary.data.provider.IMethodSummaryProvider;

// Referenced classes of package soot.jimple.infoflow.methodSummary.taintWrappers:
//            SummaryTaintWrapper

public class ReportMissingSummaryWrapper extends SummaryTaintWrapper
{

    public ReportMissingSummaryWrapper(IMethodSummaryProvider flows)
    {
        super(flows);
        classSummariesMissing = new ConcurrentHashMap();
    }

    protected void reportMissingMethod(SootMethod method)
    {
        count(method.getDeclaringClass(), classSummariesMissing);
    }

    private static void count(Object item, Map map)
    {
        AtomicInteger ai = new AtomicInteger();
        AtomicInteger old = (AtomicInteger)map.putIfAbsent(item, ai);
        if(old != null)
            ai = old;
        ai.incrementAndGet();
    }

    public void writeResults(File file)
        throws IOException, ParserConfigurationException, TransformerException
    {
        Map sortedClassSummariesMissing = sortMap(classSummariesMissing);
        DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
        Document doc = docBuilder.newDocument();
        Element rootElement = doc.createElement("MissingSummaries");
        doc.appendChild(rootElement);
        Element classes = doc.createElement("Classes");
        Element clazz;
        for(Iterator iterator = sortedClassSummariesMissing.entrySet().iterator(); iterator.hasNext(); classes.appendChild(clazz))
        {
            java.util.Map.Entry i = (java.util.Map.Entry)iterator.next();
            clazz = doc.createElement("Class");
            clazz.setAttribute("Name", ((SootClass)i.getKey()).getName());
            clazz.setAttribute("Count", String.valueOf(i.getValue()));
        }

        rootElement.appendChild(classes);
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(file);
        transformer.transform(source, result);
    }

    private static Map sortMap(Map input)
    {
        Map res = new TreeMap(new Comparator(input) {

            public int compare(Object o1, Object o2)
            {
                return -Integer.compare(((AtomicInteger)input.get(o1)).get(), ((AtomicInteger)input.get(o2)).get());
            }

            final Map val$input;

            
            {
                input = map;
                super();
            }
        }
);
        java.util.Map.Entry i;
        for(Iterator iterator = input.entrySet().iterator(); iterator.hasNext(); res.put(i.getKey(), Integer.valueOf(((AtomicInteger)i.getValue()).get())))
            i = (java.util.Map.Entry)iterator.next();

        return res;
    }

    ConcurrentHashMap classSummariesMissing;
}
