// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldSensitiveIFDSSolver.java

package heros.fieldsens;

import heros.InterproceduralCFG;
import heros.utilities.DefaultValueMap;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package heros.fieldsens:
//            MethodAnalyzerImpl, MethodAnalyzer, IFDSTabulationProblem, FactMergeHandler, 
//            Debugger, Scheduler, Context

public class FieldSensitiveIFDSSolver
{

    public FieldSensitiveIFDSSolver(IFDSTabulationProblem tabulationProblem, FactMergeHandler factHandler, Debugger debugger, Scheduler scheduler)
    {
        methodAnalyzers = new DefaultValueMap() {

            protected MethodAnalyzer createItem(Object key)
            {
                return createMethodAnalyzer(key);
            }

            protected volatile Object createItem(Object obj)
            {
                return createItem(obj);
            }

            final FieldSensitiveIFDSSolver this$0;

            
            {
                this.this$0 = FieldSensitiveIFDSSolver.this;
                super();
            }
        }
;
        this.tabulationProblem = tabulationProblem;
        this.scheduler = scheduler;
        this.debugger = ((Debugger) (debugger != null ? debugger : ((Debugger) (new Debugger.NullDebugger()))));
        this.debugger.setICFG(tabulationProblem.interproceduralCFG());
        context = initContext(tabulationProblem, factHandler);
        submitInitialSeeds();
    }

    private Context initContext(IFDSTabulationProblem tabulationProblem, FactMergeHandler factHandler)
    {
        return new Context(tabulationProblem, scheduler, factHandler) {

            public MethodAnalyzer getAnalyzer(Object method)
            {
                if(method == null)
                    throw new IllegalArgumentException("Method must be not null");
                else
                    return (MethodAnalyzer)methodAnalyzers.getOrCreate(method);
            }

            final FieldSensitiveIFDSSolver this$0;

            
            {
                this.this$0 = FieldSensitiveIFDSSolver.this;
                super(tabulationProblem, scheduler, factHandler);
            }
        }
;
    }

    protected MethodAnalyzer createMethodAnalyzer(Object method)
    {
        return new MethodAnalyzerImpl(method, context, debugger);
    }

    private void submitInitialSeeds()
    {
        for(Iterator iterator = tabulationProblem.initialSeeds().entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry seed = (java.util.Map.Entry)iterator.next();
            Object startPoint = seed.getKey();
            MethodAnalyzer analyzer = (MethodAnalyzer)methodAnalyzers.getOrCreate(tabulationProblem.interproceduralCFG().getMethodOf(startPoint));
            Iterator iterator1 = ((Set)seed.getValue()).iterator();
            while(iterator1.hasNext()) 
            {
                Object val = iterator1.next();
                analyzer.addInitialSeed(startPoint, val);
                debugger.initialSeed(startPoint);
            }
        }

    }

    protected static final Logger logger = LoggerFactory.getLogger(heros/fieldsens/FieldSensitiveIFDSSolver);
    private DefaultValueMap methodAnalyzers;
    private IFDSTabulationProblem tabulationProblem;
    protected Context context;
    protected Debugger debugger;
    private Scheduler scheduler;


}
