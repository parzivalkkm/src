// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowableProxy.java

package ch.qos.logback.classic.spi;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.util.OptionHelper;
import java.io.PrintStream;
import java.util.*;

// Referenced classes of package ch.qos.logback.classic.spi:
//            ThrowableProxyUtil, PackagingDataCalculator, StackTraceElementProxy, IThrowableProxy

public class ThrowableProxy
    implements IThrowableProxy
{

    public ThrowableProxy(Throwable throwable)
    {
        this(throwable, Collections.newSetFromMap(new IdentityHashMap()));
    }

    private ThrowableProxy(Throwable circular, boolean isCyclic)
    {
        suppressed = NO_SUPPRESSED;
        calculatedPackageData = false;
        throwable = circular;
        className = circular.getClass().getName();
        message = circular.getMessage();
        stackTraceElementProxyArray = EMPTY_STEP;
        cyclic = true;
    }

    public ThrowableProxy(Throwable throwable, Set alreadyProcessedSet)
    {
        suppressed = NO_SUPPRESSED;
        calculatedPackageData = false;
        this.throwable = throwable;
        className = throwable.getClass().getName();
        message = throwable.getMessage();
        stackTraceElementProxyArray = ThrowableProxyUtil.steArrayToStepArray(throwable.getStackTrace());
        cyclic = false;
        alreadyProcessedSet.add(throwable);
        Throwable nested = throwable.getCause();
        if(nested != null)
            if(alreadyProcessedSet.contains(nested))
            {
                cause = new ThrowableProxy(nested, true);
            } else
            {
                cause = new ThrowableProxy(nested, alreadyProcessedSet);
                cause.commonFrames = ThrowableProxyUtil.findNumberOfCommonFrames(nested.getStackTrace(), stackTraceElementProxyArray);
            }
        Throwable throwableSuppressed[] = throwable.getSuppressed();
        if(OptionHelper.isNotEmtpy(throwableSuppressed))
        {
            List suppressedList = new ArrayList(throwableSuppressed.length);
            Throwable athrowable[] = throwableSuppressed;
            int i = athrowable.length;
            for(int j = 0; j < i; j++)
            {
                Throwable sup = athrowable[j];
                if(alreadyProcessedSet.contains(sup))
                {
                    ThrowableProxy throwableProxy = new ThrowableProxy(sup, true);
                    suppressedList.add(throwableProxy);
                } else
                {
                    ThrowableProxy throwableProxy = new ThrowableProxy(sup, alreadyProcessedSet);
                    throwableProxy.commonFrames = ThrowableProxyUtil.findNumberOfCommonFrames(sup.getStackTrace(), stackTraceElementProxyArray);
                    suppressedList.add(throwableProxy);
                }
            }

            suppressed = (ThrowableProxy[])suppressedList.toArray(new ThrowableProxy[suppressedList.size()]);
        }
    }

    public Throwable getThrowable()
    {
        return throwable;
    }

    public String getMessage()
    {
        return message;
    }

    public String getClassName()
    {
        return className;
    }

    public StackTraceElementProxy[] getStackTraceElementProxyArray()
    {
        return stackTraceElementProxyArray;
    }

    public boolean isCyclic()
    {
        return cyclic;
    }

    public int getCommonFrames()
    {
        return commonFrames;
    }

    public IThrowableProxy getCause()
    {
        return cause;
    }

    public IThrowableProxy[] getSuppressed()
    {
        return suppressed;
    }

    public PackagingDataCalculator getPackagingDataCalculator()
    {
        if(throwable != null && packagingDataCalculator == null)
            packagingDataCalculator = new PackagingDataCalculator();
        return packagingDataCalculator;
    }

    public void calculatePackagingData()
    {
        if(calculatedPackageData)
            return;
        PackagingDataCalculator pdc = getPackagingDataCalculator();
        if(pdc != null)
        {
            calculatedPackageData = true;
            pdc.calculate(this);
        }
    }

    public void fullDump()
    {
        StringBuilder builder = new StringBuilder();
        StackTraceElementProxy astacktraceelementproxy[] = stackTraceElementProxyArray;
        int i = astacktraceelementproxy.length;
        for(int j = 0; j < i; j++)
        {
            StackTraceElementProxy step = astacktraceelementproxy[j];
            String string = step.toString();
            builder.append('\t').append(string);
            ThrowableProxyUtil.subjoinPackagingData(builder, step);
            builder.append(CoreConstants.LINE_SEPARATOR);
        }

        System.out.println(builder.toString());
    }

    static final StackTraceElementProxy EMPTY_STEP[] = new StackTraceElementProxy[0];
    private Throwable throwable;
    private String className;
    private String message;
    StackTraceElementProxy stackTraceElementProxyArray[];
    int commonFrames;
    private ThrowableProxy cause;
    private ThrowableProxy suppressed[];
    private transient PackagingDataCalculator packagingDataCalculator;
    private boolean calculatedPackageData;
    private boolean cyclic;
    private static final ThrowableProxy NO_SUPPRESSED[] = new ThrowableProxy[0];

}
