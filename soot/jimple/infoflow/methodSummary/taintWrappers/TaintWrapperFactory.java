// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaintWrapperFactory.java

package soot.jimple.infoflow.methodSummary.taintWrappers;

import java.io.*;
import java.net.URISyntaxException;
import java.util.*;
import javax.xml.stream.XMLStreamException;
import soot.jimple.infoflow.methodSummary.data.provider.EagerSummaryProvider;
import soot.jimple.infoflow.methodSummary.data.provider.LazySummaryProvider;

// Referenced classes of package soot.jimple.infoflow.methodSummary.taintWrappers:
//            SummaryTaintWrapper

public class TaintWrapperFactory
{

    public TaintWrapperFactory()
    {
    }

    public static SummaryTaintWrapper createTaintWrapper(Collection files)
        throws FileNotFoundException, XMLStreamException
    {
        List fs = new LinkedList();
        String s;
        for(Iterator iterator = files.iterator(); iterator.hasNext(); fs.add(new File(s)))
            s = (String)iterator.next();

        return new SummaryTaintWrapper(new LazySummaryProvider(fs));
    }

    public static SummaryTaintWrapper createTaintWrapperEager(Collection files)
        throws FileNotFoundException, XMLStreamException
    {
        List fs = new LinkedList();
        String s;
        for(Iterator iterator = files.iterator(); iterator.hasNext(); fs.add(new File(s)))
            s = (String)iterator.next();

        return new SummaryTaintWrapper(new EagerSummaryProvider(fs));
    }

    public static SummaryTaintWrapper createTaintWrapper(String f)
        throws FileNotFoundException, XMLStreamException
    {
        return createTaintWrapper(((Collection) (Collections.singletonList(f))));
    }

    public static SummaryTaintWrapper createTaintWrapper()
        throws URISyntaxException, IOException
    {
        return new SummaryTaintWrapper(new LazySummaryProvider("/summariesManual"));
    }

    public static SummaryTaintWrapper createTaintWrapperEager()
        throws URISyntaxException, IOException
    {
        return new SummaryTaintWrapper(new EagerSummaryProvider("/summariesManual"));
    }

    public static SummaryTaintWrapper createTaintWrapperEager(String f)
        throws FileNotFoundException, XMLStreamException
    {
        return createTaintWrapperEager(((Collection) (Collections.singletonList(f))));
    }

    public static SummaryTaintWrapper createTaintWrapper(File f)
    {
        return new SummaryTaintWrapper(new LazySummaryProvider(f));
    }

    public static final String DEFAULT_SUMMARY_DIR = "/summariesManual";
}
