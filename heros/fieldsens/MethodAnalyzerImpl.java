// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAnalyzerImpl.java

package heros.fieldsens;

import heros.fieldsens.structs.WrappedFact;
import heros.fieldsens.structs.WrappedFactAtStatement;
import heros.utilities.DefaultValueMap;

// Referenced classes of package heros.fieldsens:
//            PerAccessPathMethodAnalyzer, MethodAnalyzer, CallEdge, Context, 
//            Debugger

public class MethodAnalyzerImpl
    implements MethodAnalyzer
{

    MethodAnalyzerImpl(Object method, Context context, Debugger debugger)
    {
        perSourceAnalyzer = new DefaultValueMap() {

            protected PerAccessPathMethodAnalyzer createItem(Object key)
            {
                return new PerAccessPathMethodAnalyzer(method, key, context, debugger);
            }

            protected volatile Object createItem(Object obj)
            {
                return createItem(obj);
            }

            final MethodAnalyzerImpl this$0;

            
            {
                this.this$0 = MethodAnalyzerImpl.this;
                super();
            }
        }
;
        this.method = method;
        this.context = context;
        this.debugger = debugger;
    }

    public void addIncomingEdge(CallEdge incEdge)
    {
        WrappedFact calleeSourceFact = incEdge.getCalleeSourceFact();
        PerAccessPathMethodAnalyzer analyzer = (PerAccessPathMethodAnalyzer)perSourceAnalyzer.getOrCreate(calleeSourceFact.getFact());
        analyzer.addIncomingEdge(incEdge);
    }

    public void addInitialSeed(Object startPoint, Object val)
    {
        ((PerAccessPathMethodAnalyzer)perSourceAnalyzer.getOrCreate(val)).addInitialSeed(startPoint);
    }

    public void addUnbalancedReturnFlow(WrappedFactAtStatement target, Object callSite)
    {
        ((PerAccessPathMethodAnalyzer)perSourceAnalyzer.getOrCreate(context.zeroValue)).scheduleUnbalancedReturnEdgeTo(target);
    }

    private Object method;
    private DefaultValueMap perSourceAnalyzer;
    private Context context;
    private Debugger debugger;



}
