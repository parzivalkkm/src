// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Computer.java

package org.junit.runner;

import org.junit.runners.Suite;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.RunnerBuilder;

// Referenced classes of package org.junit.runner:
//            Runner

public class Computer
{

    public Computer()
    {
    }

    public static Computer serial()
    {
        return new Computer();
    }

    public Runner getSuite(final RunnerBuilder builder, Class classes[])
        throws InitializationError
    {
        return new Suite(new RunnerBuilder() {

            public Runner runnerForClass(Class testClass)
                throws Throwable
            {
                return getRunner(builder, testClass);
            }

            final RunnerBuilder val$builder;
            final Computer this$0;

            
                throws Throwable
            {
                this$0 = Computer.this;
                builder = runnerbuilder;
                super();
            }
        }
, classes);
    }

    protected Runner getRunner(RunnerBuilder builder, Class testClass)
        throws Throwable
    {
        return builder.runnerForClass(testClass);
    }
}
