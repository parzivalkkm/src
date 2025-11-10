// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DummyStepHandler.java

package org.apache.commons.math.ode.sampling;


// Referenced classes of package org.apache.commons.math.ode.sampling:
//            StepHandler, StepInterpolator

public class DummyStepHandler
    implements StepHandler
{
    private static class LazyHolder
    {

        private static final DummyStepHandler INSTANCE = new DummyStepHandler();



        private LazyHolder()
        {
        }
    }


    private DummyStepHandler()
    {
    }

    public static DummyStepHandler getInstance()
    {
        return LazyHolder.INSTANCE;
    }

    public boolean requiresDenseOutput()
    {
        return false;
    }

    public void reset()
    {
    }

    public void handleStep(StepInterpolator stepinterpolator, boolean flag)
    {
    }

    private Object readResolve()
    {
        return LazyHolder.INSTANCE;
    }

}
