// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializedSinkInfo.java

package soot.jimple.infoflow.results.xml;


// Referenced classes of package soot.jimple.infoflow.results.xml:
//            AbstractSerializedSourceSink, SerializedAccessPath

public class SerializedSinkInfo extends AbstractSerializedSourceSink
{

    SerializedSinkInfo(SerializedAccessPath accessPath, String statement, String method)
    {
        super(accessPath, statement, method);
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

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }
}
