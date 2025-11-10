// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallData.java

package soot.jimple.toolkits.annotation.callgraph;

import java.util.ArrayList;
import java.util.HashMap;

public class CallData
{

    public CallData()
    {
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer();
        sb.append("Data: ");
        sb.append(data);
        return sb.toString();
    }

    public void addChild(CallData cd)
    {
        children.add(cd);
    }

    public void addOutput(CallData cd)
    {
        if(!outputs.contains(cd))
            outputs.add(cd);
    }

    public void setData(String d)
    {
        data = d;
    }

    public String getData()
    {
        return data;
    }

    public ArrayList getChildren()
    {
        return children;
    }

    public ArrayList getOutputs()
    {
        return outputs;
    }

    public void addToMap(Object key, CallData val)
    {
        map.put(key, val);
    }

    public HashMap getMap()
    {
        return map;
    }

    private final HashMap map = new HashMap();
    private final ArrayList children = new ArrayList();
    private final ArrayList outputs = new ArrayList();
    private String data;
}
