// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Report.java

package polyglot.main;

import java.io.PrintStream;
import java.util.*;

public class Report
{

    public Report()
    {
    }

    public static boolean should_report(String topic, int level)
    {
        if(noReporting)
            return false;
        else
            return should_report(((Collection) (Collections.singletonList(topic))), level);
    }

    public static boolean should_report(String topics[], int level)
    {
        if(noReporting)
            return false;
        else
            return should_report(((Collection) (Arrays.asList(topics))), level);
    }

    public static boolean should_report(Collection topics, int level)
    {
label0:
        {
            if(noReporting)
                return false;
            Iterator i;
            String topic;
            for(i = should_report.iterator(); i.hasNext();)
            {
                topic = (String)i.next();
                if(level(topic) >= level)
                    return true;
            }

            if(topics == null)
                break label0;
            i = topics.iterator();
            do
            {
                if(!i.hasNext())
                    break label0;
                topic = (String)i.next();
            } while(level(topic) < level);
            return true;
        }
        return false;
    }

    public static void addTopic(String topic, int level)
    {
        Integer i = (Integer)reportTopics.get(topic);
        if(i == null || i.intValue() < level)
            reportTopics.put(topic, new Integer(level));
        noReporting = false;
    }

    protected static int level(String name)
    {
        Object i = reportTopics.get(name);
        if(i == null)
            return 0;
        else
            return ((Integer)i).intValue();
    }

    public static void report(int level, String message)
    {
        for(int j = 1; j < level; j++)
            System.err.print("  ");

        System.err.println(message);
    }

    public static final Collection topics;
    public static final Stack should_report;
    protected static final Map reportTopics = new HashMap();
    static boolean noReporting = true;
    public static final String cfg = "cfg";
    public static final String context = "context";
    public static final String dataflow = "dataflow";
    public static final String errors = "errors";
    public static final String frontend = "frontend";
    public static final String imports = "imports";
    public static final String loader = "loader";
    public static final String resolver = "resolver";
    public static final String serialize = "serialize";
    public static final String time = "time";
    public static final String types = "types";
    public static final String visit = "visit";
    public static final String verbose = "verbose";
    public static final String debug = "debug";

    static 
    {
        topics = new HashSet();
        should_report = new Stack();
        topics.add("cfg");
        topics.add("context");
        topics.add("dataflow");
        topics.add("errors");
        topics.add("frontend");
        topics.add("imports");
        topics.add("loader");
        topics.add("resolver");
        topics.add("serialize");
        topics.add("time");
        topics.add("types");
        topics.add("visit");
        topics.add("verbose");
        topics.add("debug");
        should_report.push("verbose");
    }
}
