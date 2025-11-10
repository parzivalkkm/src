// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallGraphInfo.java

package soot.jimple.toolkits.annotation.callgraph;

import java.util.ArrayList;
import soot.SootMethod;

public class CallGraphInfo
{

    public CallGraphInfo(SootMethod sm, ArrayList outputs, ArrayList inputs)
    {
        this.inputs = new ArrayList();
        this.outputs = new ArrayList();
        setCenter(sm);
        setOutputs(outputs);
        setInputs(inputs);
    }

    public void setCenter(SootMethod sm)
    {
        center = sm;
    }

    public SootMethod getCenter()
    {
        return center;
    }

    public ArrayList getInputs()
    {
        return inputs;
    }

    public void setInputs(ArrayList list)
    {
        inputs = list;
    }

    public ArrayList getOutputs()
    {
        return outputs;
    }

    public void setOutputs(ArrayList list)
    {
        outputs = list;
    }

    private ArrayList inputs;
    private ArrayList outputs;
    private SootMethod center;
}
