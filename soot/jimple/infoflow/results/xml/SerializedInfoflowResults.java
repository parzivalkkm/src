// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializedInfoflowResults.java

package soot.jimple.infoflow.results.xml;

import java.util.Iterator;
import java.util.Set;
import soot.jimple.infoflow.results.InfoflowPerformanceData;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.results.xml:
//            SerializedSinkInfo, SerializedSourceInfo

public class SerializedInfoflowResults
{

    SerializedInfoflowResults()
    {
        fileFormatVersion = -1;
        performanceData = null;
    }

    void setFileFormatVersion(int version)
    {
        fileFormatVersion = version;
    }

    void addResult(SerializedSourceInfo source, SerializedSinkInfo sink)
    {
        results.put(sink, source);
    }

    public int getResultCount()
    {
        int cnt = 0;
        for(Iterator iterator = results.keySet().iterator(); iterator.hasNext();)
        {
            SerializedSinkInfo sink = (SerializedSinkInfo)iterator.next();
            Set sources = results.get(sink);
            cnt += sources != null ? sources.size() : 0;
        }

        return cnt;
    }

    public InfoflowPerformanceData getPerformanceData()
    {
        return performanceData;
    }

    InfoflowPerformanceData getOrCreatePerformanceData()
    {
        if(performanceData == null)
            performanceData = new InfoflowPerformanceData();
        return performanceData;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + fileFormatVersion;
        result = 31 * result + (performanceData != null ? performanceData.hashCode() : 0);
        result = 31 * result + (results != null ? results.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        SerializedInfoflowResults other = (SerializedInfoflowResults)obj;
        if(fileFormatVersion != other.fileFormatVersion)
            return false;
        if(performanceData == null)
        {
            if(other.performanceData != null)
                return false;
        } else
        if(!performanceData.equals(other.performanceData))
            return false;
        if(results == null)
        {
            if(other.results != null)
                return false;
        } else
        if(!results.equals(other.results))
            return false;
        return true;
    }

    public boolean isEmpty()
    {
        return results.isEmpty();
    }

    public int getFileFormatVersion()
    {
        return fileFormatVersion;
    }

    public MultiMap getResults()
    {
        return results;
    }

    private int fileFormatVersion;
    private final MultiMap results = new HashMultiMap();
    private InfoflowPerformanceData performanceData;
}
