// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ODEIntegrator.java

package org.apache.commons.math3.ode;

import java.util.Collection;
import org.apache.commons.math3.analysis.solvers.UnivariateSolver;
import org.apache.commons.math3.ode.events.EventHandler;
import org.apache.commons.math3.ode.sampling.StepHandler;

public interface ODEIntegrator
{

    public abstract String getName();

    public abstract void addStepHandler(StepHandler stephandler);

    public abstract Collection getStepHandlers();

    public abstract void clearStepHandlers();

    public abstract void addEventHandler(EventHandler eventhandler, double d, double d1, int i);

    public abstract void addEventHandler(EventHandler eventhandler, double d, double d1, int i, UnivariateSolver univariatesolver);

    public abstract Collection getEventHandlers();

    public abstract void clearEventHandlers();

    public abstract double getCurrentStepStart();

    public abstract double getCurrentSignedStepsize();

    public abstract void setMaxEvaluations(int i);

    public abstract int getMaxEvaluations();

    public abstract int getEvaluations();
}
