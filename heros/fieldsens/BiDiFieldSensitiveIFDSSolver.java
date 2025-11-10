// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BiDiFieldSensitiveIFDSSolver.java

package heros.fieldsens;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package heros.fieldsens:
//            FieldSensitiveIFDSSolver, Scheduler, IFDSTabulationProblem, FactMergeHandler, 
//            Debugger, SourceStmtAnnotatedMethodAnalyzer, MethodAnalyzer

public class BiDiFieldSensitiveIFDSSolver
{
    private static class SynchronizerImpl
        implements SourceStmtAnnotatedMethodAnalyzer.Synchronizer
    {

        public void synchronizeOnStmt(Object stmt, Runnable job)
        {
            leakedSources.add(stmt);
            if(otherSynchronizer.leakedSources.contains(stmt))
            {
                job.run();
                Runnable runnable;
                for(Iterator iterator = otherSynchronizer.pausedJobs.get(stmt).iterator(); iterator.hasNext(); runnable.run())
                    runnable = (Runnable)iterator.next();

                otherSynchronizer.pausedJobs.removeAll(stmt);
            } else
            {
                pausedJobs.put(stmt, job);
            }
        }

        private SynchronizerImpl otherSynchronizer;
        private Set leakedSources;
        private HashMultimap pausedJobs;


        private SynchronizerImpl()
        {
            leakedSources = Sets.newHashSet();
            pausedJobs = HashMultimap.create();
        }

    }


    public BiDiFieldSensitiveIFDSSolver(IFDSTabulationProblem forwardProblem, IFDSTabulationProblem backwardProblem, FactMergeHandler factHandler, Debugger debugger, Scheduler scheduler)
    {
        this.scheduler = scheduler;
        forwardSynchronizer = new SynchronizerImpl();
        backwardSynchronizer = new SynchronizerImpl();
        forwardSynchronizer.otherSynchronizer = backwardSynchronizer;
        backwardSynchronizer.otherSynchronizer = forwardSynchronizer;
        forwardSolver = createSolver(forwardProblem, factHandler, debugger, forwardSynchronizer);
        backwardSolver = createSolver(backwardProblem, factHandler, debugger, backwardSynchronizer);
    }

    private FieldSensitiveIFDSSolver createSolver(final IFDSTabulationProblem problem, FactMergeHandler factHandler, Debugger debugger, SynchronizerImpl synchronizer)
    {
        return new FieldSensitiveIFDSSolver(factHandler, debugger, scheduler, synchronizer) {

            protected MethodAnalyzer createMethodAnalyzer(Object method)
            {
                return new SourceStmtAnnotatedMethodAnalyzer(method, context, synchronizer, debugger);
            }

            final SynchronizerImpl val$synchronizer;
            final BiDiFieldSensitiveIFDSSolver this$0;

            
            {
                this.this$0 = BiDiFieldSensitiveIFDSSolver.this;
                synchronizer = synchronizerimpl;
                super(tabulationProblem, factHandler, debugger, scheduler);
            }
        }
;
    }

    private FieldSensitiveIFDSSolver forwardSolver;
    private FieldSensitiveIFDSSolver backwardSolver;
    private Scheduler scheduler;
    private SynchronizerImpl forwardSynchronizer;
    private SynchronizerImpl backwardSynchronizer;
}
