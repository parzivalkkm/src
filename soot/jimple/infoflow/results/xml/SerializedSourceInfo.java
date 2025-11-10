// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializedSourceInfo.java

package soot.jimple.infoflow.results.xml;

import java.util.ArrayList;
import java.util.List;

// Referenced classes of package soot.jimple.infoflow.results.xml:
//            AbstractSerializedSourceSink, SerializedAccessPath, SerializedPathElement

public class SerializedSourceInfo extends AbstractSerializedSourceSink
{

    SerializedSourceInfo(SerializedAccessPath accessPath, String statement, String method)
    {
        this(accessPath, statement, method, null);
    }

    SerializedSourceInfo(SerializedAccessPath accessPath, String statement, String method, List propagationPath)
    {
        super(accessPath, statement, method);
        this.propagationPath = null;
        this.propagationPath = propagationPath;
    }

    void addPathElement(SerializedPathElement pathElement)
    {
        if(propagationPath == null)
            propagationPath = new ArrayList();
        propagationPath.add(pathElement);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (propagationPath != null ? propagationPath.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        SerializedSourceInfo other = (SerializedSourceInfo)obj;
        if(propagationPath == null)
        {
            if(other.propagationPath != null)
                return false;
        } else
        if(!propagationPath.equals(other.propagationPath))
            return false;
        return true;
    }

    public List getPropagationPath()
    {
        return propagationPath;
    }

    public volatile String getMethod()
    {
        return super.getMethod();
    }

    public volatile String getStatement()
    {
        return super.getStatement();
    }

    public volatile SerializedAccessPath getAccessPath()
    {
        return super.getAccessPath();
    }

    private List propagationPath;
}
