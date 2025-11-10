// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessingPhase.java

package ch.qos.logback.core.model.processor;


public final class ProcessingPhase extends Enum
{

    public static ProcessingPhase[] values()
    {
        return (ProcessingPhase[])$VALUES.clone();
    }

    public static ProcessingPhase valueOf(String name)
    {
        return (ProcessingPhase)Enum.valueOf(ch/qos/logback/core/model/processor/ProcessingPhase, name);
    }

    private ProcessingPhase(String s, int i)
    {
        super(s, i);
    }

    private static ProcessingPhase[] $values()
    {
        return (new ProcessingPhase[] {
            FIRST, DEPENDENCY_ANALYSIS, SECOND
        });
    }

    public static final ProcessingPhase FIRST = new ProcessingPhase("FIRST", 0);
    public static final ProcessingPhase DEPENDENCY_ANALYSIS = new ProcessingPhase("DEPENDENCY_ANALYSIS", 1);
    public static final ProcessingPhase SECOND = new ProcessingPhase("SECOND", 2);
    private static final ProcessingPhase $VALUES[] = $values();

}
