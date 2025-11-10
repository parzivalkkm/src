// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Configurator.java

package ch.qos.logback.classic.spi;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.spi.ContextAware;

public interface Configurator
    extends ContextAware
{
    public static final class ExecutionStatus extends Enum
    {

        public static ExecutionStatus[] values()
        {
            return (ExecutionStatus[])$VALUES.clone();
        }

        public static ExecutionStatus valueOf(String name)
        {
            return (ExecutionStatus)Enum.valueOf(ch/qos/logback/classic/spi/Configurator$ExecutionStatus, name);
        }

        private static ExecutionStatus[] $values()
        {
            return (new ExecutionStatus[] {
                NEUTRAL, INVOKE_NEXT_IF_ANY, DO_NOT_INVOKE_NEXT_IF_ANY
            });
        }

        public static final ExecutionStatus NEUTRAL = new ExecutionStatus("NEUTRAL", 0);
        public static final ExecutionStatus INVOKE_NEXT_IF_ANY = new ExecutionStatus("INVOKE_NEXT_IF_ANY", 1);
        public static final ExecutionStatus DO_NOT_INVOKE_NEXT_IF_ANY = new ExecutionStatus("DO_NOT_INVOKE_NEXT_IF_ANY", 2);
        private static final ExecutionStatus $VALUES[] = $values();


        private ExecutionStatus(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract ExecutionStatus configure(LoggerContext loggercontext);
}
