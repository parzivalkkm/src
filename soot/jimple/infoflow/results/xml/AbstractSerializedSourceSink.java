// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSerializedSourceSink.java

package soot.jimple.infoflow.results.xml;


// Referenced classes of package soot.jimple.infoflow.results.xml:
//            SerializedAccessPath

class AbstractSerializedSourceSink
{

    protected AbstractSerializedSourceSink(SerializedAccessPath ap, String statement, String method)
    {
        accessPath = ap;
        this.statement = statement;
        this.method = method;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (accessPath != null ? accessPath.hashCode() : 0);
        result = 31 * result + (statement != null ? statement.hashCode() : 0);
        result = 31 * result + (method != null ? method.hashCode() : 0);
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
        AbstractSerializedSourceSink other = (AbstractSerializedSourceSink)obj;
        if(accessPath == null)
        {
            if(other.accessPath != null)
                return false;
        } else
        if(!accessPath.equals(other.accessPath))
            return false;
        if(statement == null)
        {
            if(other.statement != null)
                return false;
        } else
        if(!statement.equals(other.statement))
            return false;
        if(method == null)
        {
            if(other.method != null)
                return false;
        } else
        if(!method.equals(other.method))
            return false;
        return true;
    }

    public SerializedAccessPath getAccessPath()
    {
        return accessPath;
    }

    public String getStatement()
    {
        return statement;
    }

    public String getMethod()
    {
        return method;
    }

    private final SerializedAccessPath accessPath;
    private final String statement;
    private final String method;
}
