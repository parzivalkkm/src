// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Debugger.java

package heros.fieldsens;

import heros.InterproceduralCFG;
import heros.fieldsens.structs.WrappedFactAtStatement;

// Referenced classes of package heros.fieldsens:
//            FlowFunction, PerAccessPathMethodAnalyzer, Resolver

public interface Debugger
{
    public static class NullDebugger
        implements Debugger
    {

        public void setICFG(InterproceduralCFG interproceduralcfg)
        {
        }

        public void initialSeed(Object obj)
        {
        }

        public void edgeTo(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, WrappedFactAtStatement wrappedfactatstatement)
        {
        }

        public void newResolver(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, Resolver resolver1)
        {
        }

        public void newJob(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, WrappedFactAtStatement wrappedfactatstatement)
        {
        }

        public void jobStarted(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, WrappedFactAtStatement wrappedfactatstatement)
        {
        }

        public void jobFinished(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, WrappedFactAtStatement wrappedfactatstatement)
        {
        }

        public void askedToResolve(Resolver resolver1, FlowFunction.Constraint constraint1)
        {
        }

        public NullDebugger()
        {
        }
    }


    public abstract void setICFG(InterproceduralCFG interproceduralcfg);

    public abstract void initialSeed(Object obj);

    public abstract void edgeTo(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, WrappedFactAtStatement wrappedfactatstatement);

    public abstract void newResolver(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, Resolver resolver);

    public abstract void newJob(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, WrappedFactAtStatement wrappedfactatstatement);

    public abstract void jobStarted(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, WrappedFactAtStatement wrappedfactatstatement);

    public abstract void jobFinished(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, WrappedFactAtStatement wrappedfactatstatement);

    public abstract void askedToResolve(Resolver resolver, FlowFunction.Constraint constraint);
}
