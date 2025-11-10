// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemoryWarningSystem.java

package soot.jimple.infoflow.memory;

import java.lang.management.*;
import java.text.MessageFormat;
import java.util.*;
import javax.management.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.util.ThreadUtils;

public class MemoryWarningSystem
{
    public static interface OnMemoryThresholdReached
    {

        public abstract void onThresholdReached(long l, long l1);
    }


    public MemoryWarningSystem()
    {
        isClosed = false;
    }

    private static long triggerNotification()
    {
        long maxMemory;
        long usedMemory;
        Runtime runtime;
        maxMemory = tenuredGenPool.getUsage().getMax();
        usedMemory = tenuredGenPool.getUsage().getUsed();
        runtime = Runtime.getRuntime();
        long usedMem = runtime.totalMemory() - runtime.freeMemory();
        TreeSet treeset = warningSystems;
        JVM INSTR monitorenter ;
        for(Iterator it = warningSystems.iterator(); it.hasNext();)
        {
            MemoryWarningSystem ws = (MemoryWarningSystem)it.next();
            if(ws.threshold <= usedMemory)
            {
                logger.info((new StringBuilder()).append("Triggering memory warning at ").append(usedMem / 1000L / 1000L).append(" MB (").append(maxMemory / 1000L / 1000L).append(" MB max, ").append(usedMemory / 1000L / 1000L).append(" in watched memory pool)...").toString());
                OnMemoryThresholdReached listener;
                for(Iterator iterator = ws.listeners.iterator(); iterator.hasNext(); listener.onThresholdReached(usedMemory, maxMemory))
                    listener = (OnMemoryThresholdReached)iterator.next();

                it.remove();
            } else
            {
                tenuredGenPool.setUsageThreshold(ws.threshold);
                return ws.threshold;
            }
        }

        -1L;
        treeset;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    protected void finalize()
        throws Throwable
    {
        close();
        super.finalize();
    }

    public void addListener(OnMemoryThresholdReached listener)
    {
        listeners.add(listener);
    }

    public static MemoryPoolMXBean findTenuredGenPool()
    {
        List usablePools = new ArrayList();
        for(Iterator iterator = ManagementFactory.getMemoryPoolMXBeans().iterator(); iterator.hasNext();)
        {
            MemoryPoolMXBean pool = (MemoryPoolMXBean)iterator.next();
            if(pool.getType() == MemoryType.HEAP && pool.isUsageThresholdSupported())
            {
                usablePools.add(pool);
                if(pool.getName().equals("Tenured Gen"))
                    return pool;
            }
        }

        if(!usablePools.isEmpty())
            return (MemoryPoolMXBean)usablePools.get(0);
        else
            throw new AssertionError("Could not find tenured space");
    }

    public void setWarningThreshold(double percentage)
    {
        if(percentage <= 0.0D || percentage > 1.0D)
            throw new IllegalArgumentException("Percentage not in range");
        long maxMemory = tenuredGenPool.getUsage().getMax();
        long warningThreshold = (long)((double)maxMemory * percentage);
        synchronized(warningSystems)
        {
            warningSystems.remove(this);
            this.threshold = warningThreshold;
            logger.info(MessageFormat.format("Registered a memory warning system for {0} MiB", new Object[] {
                Double.valueOf((double)this.threshold / 1024D / 1024D)
            }));
            warningSystems.add(this);
            MemoryUsage usage = tenuredGenPool.getUsage();
            long threshold = ((MemoryWarningSystem)warningSystems.iterator().next()).threshold;
            boolean useOwnImplementation = !tenuredGenPool.isUsageThresholdSupported();
            if(!useOwnImplementation && usage != null && usage.getUsed() > threshold)
                tenuredGenPool.setUsageThreshold(threshold);
            else
                useOwnImplementation = true;
            if(useOwnImplementation && thrLowMemoryWarningThread == null)
            {
                thrLowMemoryWarningThread = ThreadUtils.createGenericThread(new Runnable() {

                    public void run()
                    {
_L3:
label0:
                        {
                            synchronized(MemoryWarningSystem.warningSystems)
                            {
                                if(!MemoryWarningSystem.warningSystems.isEmpty())
                                    break label0;
                                MemoryWarningSystem.thrLowMemoryWarningThread = null;
                            }
                            return;
                        }
                        MemoryWarningSystem l = (MemoryWarningSystem)MemoryWarningSystem.warningSystems.iterator().next();
                        treeset1;
                        JVM INSTR monitorexit ;
                          goto _L1
                        exception1;
                        throw exception1;
_L1:
                        long nextThreshold;
                        MemoryUsage usage;
label1:
                        {
                            nextThreshold = l.threshold;
                            usage = MemoryWarningSystem.tenuredGenPool.getUsage();
                            if(usage == null)
                            {
                                MemoryWarningSystem.logger.warn(MessageFormat.format("Memory usage of {0} could not be estimated", new Object[] {
                                    MemoryWarningSystem.tenuredGenPool.getName()
                                }));
                                return;
                            }
                            long used = usage.getUsed();
                            if(used < l.threshold)
                                break MISSING_BLOCK_LABEL_165;
                            nextThreshold = MemoryWarningSystem.triggerNotification();
                            if(nextThreshold != -1L)
                                break MISSING_BLOCK_LABEL_165;
                            synchronized(MemoryWarningSystem.warningSystems)
                            {
                                if(!MemoryWarningSystem.warningSystems.isEmpty())
                                    break label1;
                                MemoryWarningSystem.thrLowMemoryWarningThread = null;
                            }
                            return;
                        }
                        treeset2;
                        JVM INSTR monitorexit ;
                        break MISSING_BLOCK_LABEL_165;
                        exception2;
                        throw exception2;
                        long used = usage.getUsed();
                        long missing = nextThreshold - used;
                        if(missing > 0L)
                            try
                            {
                                long wait = (long)(((double)missing / (double)MemoryWarningSystem.tenuredGenPool.getUsage().getMax()) * 500D);
                                Thread.sleep(wait);
                            }
                            catch(InterruptedException interruptedexception) { }
                        if(true) goto _L3; else goto _L2
_L2:
                    }

                    final MemoryWarningSystem this$0;

            
            {
                this.this$0 = MemoryWarningSystem.this;
                super();
            }
                }
, "Low memory monitor", true);
                thrLowMemoryWarningThread.setPriority(1);
                thrLowMemoryWarningThread.start();
            }
        }
    }

    public void close()
    {
        if(isClosed)
            return;
        logger.info("Shutting down the memory warning system...");
        synchronized(warningSystems)
        {
            warningSystems.remove(this);
        }
        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        try
        {
            ((NotificationEmitter)memoryBean).removeNotificationListener(memoryListener);
        }
        catch(ListenerNotFoundException listenernotfoundexception) { }
        isClosed = true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/memory/MemoryWarningSystem);
    private static final MemoryPoolMXBean tenuredGenPool = findTenuredGenPool();
    private final Set listeners = new HashSet();
    private static final NotificationListener memoryListener;
    private boolean isClosed;
    private long threshold;
    private static Thread thrLowMemoryWarningThread;
    private static TreeSet warningSystems = new TreeSet(new Comparator() {

        public int compare(MemoryWarningSystem o1, MemoryWarningSystem o2)
        {
            return Long.compare(o1.threshold, o2.threshold);
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((MemoryWarningSystem)obj, (MemoryWarningSystem)obj1);
        }

    }
);

    static 
    {
        memoryListener = new NotificationListener() {

            public void handleNotification(Notification notification, Object handback)
            {
                if(notification.getType().equals("java.management.memory.threshold.exceeded"))
                    MemoryWarningSystem.triggerNotification();
            }

        }
;
        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        ((NotificationEmitter)memoryBean).addNotificationListener(memoryListener, new NotificationFilter() {

            public boolean isNotificationEnabled(Notification notification)
            {
                return notification.getType().equals("java.management.memory.threshold.exceeded");
            }

            private static final long serialVersionUID = 0xcbe2ec5a574f4d41L;

        }
, null);
    }






}
