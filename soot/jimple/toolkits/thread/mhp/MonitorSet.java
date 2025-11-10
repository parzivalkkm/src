// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MonitorSet.java

package soot.jimple.toolkits.thread.mhp;

import java.io.PrintStream;
import java.util.Iterator;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            MonitorDepth

public class MonitorSet extends ArraySparseSet
{

    MonitorSet()
    {
    }

    public Object getMonitorDepth(String objName)
    {
        for(Iterator it = iterator(); it.hasNext();)
        {
            Object obj = it.next();
            if(obj instanceof MonitorDepth)
            {
                MonitorDepth md = (MonitorDepth)obj;
                if(md.getObjName().equals(objName))
                    return md;
            }
        }

        return null;
    }

    public MonitorSet clone()
    {
        MonitorSet newSet = new MonitorSet();
        newSet.union(this);
        return newSet;
    }

    public void union(MonitorSet monitorset)
    {
    }

    public void intersection(MonitorSet other, MonitorSet dest)
    {
        if(other.contains("&"))
            copy(dest);
        else
        if(contains("&"))
        {
            other.copy(dest);
        } else
        {
            Iterator it = iterator();
            do
            {
                if(!it.hasNext())
                    break;
                Object o = it.next();
                if(o instanceof MonitorDepth)
                {
                    MonitorDepth md = (MonitorDepth)o;
                    Object obj = dest.getMonitorDepth(md.getObjName());
                    if(obj != null)
                    {
                        if(md.getDepth() != ((MonitorDepth)obj).getDepth())
                            throw new RuntimeException("stmt inside different monitor depth !");
                        dest.add(obj);
                    }
                }
            } while(true);
        }
    }

    public void test()
    {
        System.out.println("====MonitorSet===");
        for(Iterator it = iterator(); it.hasNext();)
        {
            Object obj = it.next();
            if(obj instanceof MonitorDepth)
            {
                MonitorDepth md = (MonitorDepth)obj;
                System.out.println((new StringBuilder()).append("obj: ").append(md.getObjName()).toString());
                System.out.println((new StringBuilder()).append("depth: ").append(md.getDepth()).toString());
            } else
            {
                System.out.println(obj);
            }
        }

        System.out.println("====MonitorSet end====");
    }

    public volatile ArraySparseSet clone()
    {
        return clone();
    }

    public volatile AbstractFlowSet clone()
    {
        return clone();
    }

    public volatile FlowSet clone()
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }
}
