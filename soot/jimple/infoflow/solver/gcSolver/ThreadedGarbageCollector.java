// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadedGarbageCollector.java

package soot.jimple.infoflow.solver.gcSolver;

import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.util.ConcurrentHashMultiMap;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            AbstractReferenceCountingGarbageCollector, IGCReferenceProvider

public class ThreadedGarbageCollector extends AbstractReferenceCountingGarbageCollector
{
    private class GCThread extends Thread
    {

        public void run()
        {
_L2:
            do
            {
                if(finished)
                    break MISSING_BLOCK_LABEL_46;
                gcImmediate();
            } while(sleepTimeSeconds <= 0);
            Thread.sleep(sleepTimeSeconds * 1000);
            if(true) goto _L2; else goto _L1
_L1:
            InterruptedException e;
            e;
        }

        public void finish()
        {
            finished = true;
            interrupt();
        }

        private boolean finished;
        final ThreadedGarbageCollector this$0;

        public GCThread()
        {
            this$0 = ThreadedGarbageCollector.this;
            super();
            finished = false;
            setName("IFDS Garbage Collector");
        }
    }


    public ThreadedGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions, IGCReferenceProvider referenceProvider)
    {
        super(icfg, jumpFunctions, referenceProvider);
        sleepTimeSeconds = 10;
    }

    public ThreadedGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions)
    {
        super(icfg, jumpFunctions);
        sleepTimeSeconds = 10;
    }

    protected void initialize()
    {
        super.initialize();
        gcThread = new GCThread();
        gcThread.start();
    }

    public void gc()
    {
    }

    public void notifySolverTerminated()
    {
        gcThread.finish();
    }

    public void setSleepTimeSeconds(int sleepTimeSeconds)
    {
        this.sleepTimeSeconds = sleepTimeSeconds;
    }

    private int sleepTimeSeconds;
    private GCThread gcThread;

}
