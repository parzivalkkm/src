// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultPathBuilderFactory.java

package soot.jimple.infoflow.data.pathBuilders;

import java.util.Set;
import java.util.concurrent.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            BatchPathBuilder, RecursivePathBuilder, ContextInsensitivePathBuilder, ContextInsensitiveSourceFinder, 
//            EmptyPathBuilder, IPathBuilderFactory, IAbstractionPathBuilder, ContextSensitivePathBuilder

public class DefaultPathBuilderFactory
    implements IPathBuilderFactory
{
    private static class ShutdownBatchPathBuilder extends BatchPathBuilder
    {

        public void computeTaintPaths(Set res)
        {
            super.computeTaintPaths(res);
            ((RepeatableContextSensitivePathBuilder)innerBuilder).shutdown();
            break MISSING_BLOCK_LABEL_31;
            Exception exception;
            exception;
            ((RepeatableContextSensitivePathBuilder)innerBuilder).shutdown();
            throw exception;
        }

        public ShutdownBatchPathBuilder(InfoflowManager manager, RepeatableContextSensitivePathBuilder innerBuilder)
        {
            super(manager, innerBuilder);
        }
    }

    private static class RepeatableContextSensitivePathBuilder extends ContextSensitivePathBuilder
    {

        protected void onTaintPathsComputed()
        {
        }

        public RepeatableContextSensitivePathBuilder(InfoflowManager manager)
        {
            super(manager);
        }
    }


    public DefaultPathBuilderFactory(soot.jimple.infoflow.InfoflowConfiguration.PathConfiguration config)
    {
        pathConfiguration = config;
    }

    private InterruptableExecutor createExecutor(int maxThreadNum)
    {
        int numThreads = Runtime.getRuntime().availableProcessors();
        InterruptableExecutor executor = new InterruptableExecutor(maxThreadNum != -1 ? Math.min(maxThreadNum, numThreads) : numThreads, 0x7fffffff, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        executor.setThreadFactory(new ThreadFactory() {

            public Thread newThread(Runnable r)
            {
                Thread thr = new Thread(r, "Path reconstruction");
                return thr;
            }

            final DefaultPathBuilderFactory this$0;

            
            {
                this.this$0 = DefaultPathBuilderFactory.this;
                super();
            }
        }
);
        return executor;
    }

    public IAbstractionPathBuilder createPathBuilder(InfoflowManager manager, int maxThreadNum)
    {
        return createPathBuilder(manager, createExecutor(maxThreadNum));
    }

    public IAbstractionPathBuilder createPathBuilder(InfoflowManager manager, InterruptableExecutor executor)
    {
        static class _cls2
        {

            static final int $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathBuildingAlgorithm[];

            static 
            {
                $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathBuildingAlgorithm = new int[soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathBuildingAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.Recursive.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathBuildingAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.ContextSensitive.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathBuildingAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.ContextInsensitive.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathBuildingAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.ContextInsensitiveSourceFinder.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$PathBuildingAlgorithm[soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.None.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
            }
        }

        switch(_cls2..SwitchMap.soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm[pathConfiguration.getPathBuildingAlgorithm().ordinal()])
        {
        case 1: // '\001'
            return new BatchPathBuilder(manager, new RecursivePathBuilder(manager, executor));

        case 2: // '\002'
            return new ShutdownBatchPathBuilder(manager, new RepeatableContextSensitivePathBuilder(manager));

        case 3: // '\003'
            return new BatchPathBuilder(manager, new ContextInsensitivePathBuilder(manager, executor));

        case 4: // '\004'
            return new BatchPathBuilder(manager, new ContextInsensitiveSourceFinder(manager, executor));

        case 5: // '\005'
            return new EmptyPathBuilder();
        }
        throw new RuntimeException("Unsupported path building algorithm");
    }

    public boolean supportsPathReconstruction()
    {
        switch(_cls2..SwitchMap.soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm[pathConfiguration.getPathBuildingAlgorithm().ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
            return true;

        case 4: // '\004'
        case 5: // '\005'
            return false;
        }
        throw new RuntimeException("Unsupported path building algorithm");
    }

    public boolean isContextSensitive()
    {
        return pathConfiguration.getPathBuildingAlgorithm() == soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.ContextSensitive;
    }

    private final soot.jimple.infoflow.InfoflowConfiguration.PathConfiguration pathConfiguration;
}
