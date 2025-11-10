// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stats.java

package polyglot.frontend;

import java.util.*;
import polyglot.main.Report;

// Referenced classes of package polyglot.frontend:
//            ExtensionInfo

public class Stats
{
    protected static class Times
    {

        long inclusive;
        long exclusive;

        protected Times()
        {
        }
    }


    public Stats(ExtensionInfo ext)
    {
        passTimes = new HashMap();
        keys = new ArrayList(20);
        this.ext = ext;
    }

    public void resetPassTimes(Object key)
    {
        passTimes.remove(key);
    }

    public long passTime(Object key, boolean inclusive)
    {
        Times t = (Times)passTimes.get(key);
        if(t == null)
            return 0L;
        else
            return inclusive ? t.inclusive : t.exclusive;
    }

    public void accumPassTimes(Object key, long in, long ex)
    {
        Times t = (Times)passTimes.get(key);
        if(t == null)
        {
            keys.add(key);
            t = new Times();
            passTimes.put(key, t);
        }
        t.inclusive += in;
        t.exclusive += ex;
    }

    public void report()
    {
        if(Report.should_report("time", 1))
        {
            Report.report(1, "\nStatistics for " + ext.compilerName() + " (" + ext.getClass().getName() + ")");
            Report.report(1, "Pass Inclusive Exclusive");
            Report.report(1, "---- --------- ---------");
            Object key;
            Times t;
            for(Iterator i = keys.iterator(); i.hasNext(); Report.report(1, key.toString() + " " + t.inclusive + " " + t.exclusive))
            {
                key = i.next();
                t = (Times)passTimes.get(key);
            }

        }
    }

    protected ExtensionInfo ext;
    protected Map passTimes;
    protected List keys;
}
