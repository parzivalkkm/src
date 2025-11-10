// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   App.java

package soot.jimple.infoflow.android.iccta;

import java.io.PrintStream;
import java.util.*;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            LoggingPoint, Intent, Ic3Data

public class App
{

    public App(String analysisName, String appName, Object metadata)
    {
        loggingPoints = new HashSet();
        this.analysisName = analysisName;
        this.appName = appName;
        this.metadata = metadata;
    }

    public App(String analysisName, String appName)
    {
        this(analysisName, appName, null);
    }

    public String getAppName()
    {
        return appName;
    }

    public String getAnalysisName()
    {
        return analysisName;
    }

    public Set getLoggingPoints()
    {
        if(seal)
            return Collections.unmodifiableSet(loggingPoints);
        else
            return loggingPoints;
    }

    public void setLoggingPoints(Set loggingPoints)
    {
        this.loggingPoints = loggingPoints;
    }

    public int getAnalysisTime()
    {
        return analysisTime;
    }

    public void setAnalysisTime(int analysisTime)
    {
        this.analysisTime = analysisTime;
    }

    public void dump()
    {
        for(Iterator iterator = loggingPoints.iterator(); iterator.hasNext();)
        {
            LoggingPoint loggingPoint = (LoggingPoint)iterator.next();
            System.out.println("----------------------------");
            System.out.println((new StringBuilder()).append(loggingPoint.getCallerMethodSignature()).append("/").append(loggingPoint.getCalleeMethodSignature()).toString());
            Iterator iterator1 = loggingPoint.getIntents().iterator();
            while(iterator1.hasNext()) 
            {
                Intent intent = (Intent)iterator1.next();
                System.out.println((new StringBuilder()).append("  Component: ").append(intent.getComponent()).toString());
                System.out.println((new StringBuilder()).append("  Categories: ").append(intent.getCategories()).toString());
                System.out.println((new StringBuilder()).append("  Action: ").append(intent.getAction()).toString());
            }
        }

        System.out.println((new StringBuilder()).append("Analysis time: ").append(analysisTime).toString());
    }

    public int getResultCount()
    {
        int c = 0;
        for(Iterator iterator = loggingPoints.iterator(); iterator.hasNext();)
        {
            LoggingPoint lp = (LoggingPoint)iterator.next();
            c += lp.getIntents().size();
        }

        return c;
    }

    public Object getMetadata()
    {
        return metadata;
    }

    public int getSatisfiedLPs()
    {
        int satisfied = 0;
        Iterator iterator = loggingPoints.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            LoggingPoint c = (LoggingPoint)iterator.next();
            if(!c.getIntents().isEmpty())
                satisfied++;
        } while(true);
        return satisfied;
    }

    public void seal()
    {
        seal = true;
        LoggingPoint p;
        for(Iterator iterator = getLoggingPoints().iterator(); iterator.hasNext(); p.seal())
            p = (LoggingPoint)iterator.next();

    }

    public Set getIntents()
    {
        Set intents = new HashSet();
        LoggingPoint p;
        for(Iterator iterator = getLoggingPoints().iterator(); iterator.hasNext(); intents.addAll(p.getIntents()))
            p = (LoggingPoint)iterator.next();

        return intents;
    }

    public void setComponentList(List componentsList)
    {
        Ic3Data.Application.Component c;
        for(Iterator iterator = componentsList.iterator(); iterator.hasNext(); c.setApp(this))
            c = (Ic3Data.Application.Component)iterator.next();

        this.componentsList = componentsList;
    }

    public List getComponentList()
    {
        return componentsList;
    }

    private Set loggingPoints;
    private int analysisTime;
    private String analysisName;
    private String appName;
    private Object metadata;
    private boolean seal;
    private List componentsList;
}
