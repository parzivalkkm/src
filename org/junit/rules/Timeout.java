// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Timeout.java

package org.junit.rules;

import java.util.concurrent.TimeUnit;
import org.junit.internal.runners.statements.FailOnTimeout;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

// Referenced classes of package org.junit.rules:
//            TestRule

public class Timeout
    implements TestRule
{
    public static class Builder
    {

        public Builder withTimeout(long timeout, TimeUnit unit)
        {
            this.timeout = timeout;
            timeUnit = unit;
            return this;
        }

        protected long getTimeout()
        {
            return timeout;
        }

        protected TimeUnit getTimeUnit()
        {
            return timeUnit;
        }

        public Builder withLookingForStuckThread(boolean enable)
        {
            lookForStuckThread = enable;
            return this;
        }

        protected boolean getLookingForStuckThread()
        {
            return lookForStuckThread;
        }

        public Timeout build()
        {
            return new Timeout(this);
        }

        private boolean lookForStuckThread;
        private long timeout;
        private TimeUnit timeUnit;

        protected Builder()
        {
            lookForStuckThread = false;
            timeout = 0L;
            timeUnit = TimeUnit.SECONDS;
        }
    }


    public static Builder builder()
    {
        return new Builder();
    }

    /**
     * @deprecated Method Timeout is deprecated
     */

    public Timeout(int millis)
    {
        this(millis, TimeUnit.MILLISECONDS);
    }

    public Timeout(long timeout, TimeUnit timeUnit)
    {
        this.timeout = timeout;
        this.timeUnit = timeUnit;
        lookForStuckThread = false;
    }

    protected Timeout(Builder builder)
    {
        timeout = builder.getTimeout();
        timeUnit = builder.getTimeUnit();
        lookForStuckThread = builder.getLookingForStuckThread();
    }

    public static Timeout millis(long millis)
    {
        return new Timeout(millis, TimeUnit.MILLISECONDS);
    }

    public static Timeout seconds(long seconds)
    {
        return new Timeout(seconds, TimeUnit.SECONDS);
    }

    protected final long getTimeout(TimeUnit unit)
    {
        return unit.convert(timeout, timeUnit);
    }

    protected final boolean getLookingForStuckThread()
    {
        return lookForStuckThread;
    }

    protected Statement createFailOnTimeoutStatement(Statement statement)
        throws Exception
    {
        return FailOnTimeout.builder().withTimeout(timeout, timeUnit).withLookingForStuckThread(lookForStuckThread).build(statement);
    }

    public Statement apply(Statement base, Description description)
    {
        try
        {
            return createFailOnTimeoutStatement(base);
        }
        catch(final Exception e)
        {
            return new Statement() {

                public void evaluate()
                    throws Throwable
                {
                    throw new RuntimeException("Invalid parameters for Timeout", e);
                }

                final Exception val$e;
                final Timeout this$0;

            
            {
                this$0 = Timeout.this;
                e = exception;
                super();
            }
            }
;
        }
    }

    private final long timeout;
    private final TimeUnit timeUnit;
    private final boolean lookForStuckThread;
}
