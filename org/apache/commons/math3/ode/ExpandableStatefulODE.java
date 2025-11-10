// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExpandableStatefulODE.java

package org.apache.commons.math3.ode;

import java.util.*;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MaxCountExceededException;

// Referenced classes of package org.apache.commons.math3.ode:
//            EquationsMapper, FirstOrderDifferentialEquations, SecondaryEquations

public class ExpandableStatefulODE
{
    private static class SecondaryComponent
    {

        private final SecondaryEquations equation;
        private final EquationsMapper mapper;
        private final double state[];
        private final double stateDot[];





        public SecondaryComponent(SecondaryEquations equation, int firstIndex)
        {
            int n = equation.getDimension();
            this.equation = equation;
            mapper = new EquationsMapper(firstIndex, n);
            state = new double[n];
            stateDot = new double[n];
        }
    }


    public ExpandableStatefulODE(FirstOrderDifferentialEquations primary)
    {
        int n = primary.getDimension();
        this.primary = primary;
        primaryMapper = new EquationsMapper(0, n);
        time = (0.0D / 0.0D);
        primaryState = new double[n];
        primaryStateDot = new double[n];
        components = new ArrayList();
    }

    public FirstOrderDifferentialEquations getPrimary()
    {
        return primary;
    }

    public int getTotalDimension()
    {
        if(components.isEmpty())
        {
            return primaryMapper.getDimension();
        } else
        {
            EquationsMapper lastMapper = ((SecondaryComponent)components.get(components.size() - 1)).mapper;
            return lastMapper.getFirstIndex() + lastMapper.getDimension();
        }
    }

    public void computeDerivatives(double t, double y[], double yDot[])
        throws MaxCountExceededException, DimensionMismatchException
    {
        primaryMapper.extractEquationData(y, primaryState);
        primary.computeDerivatives(t, primaryState, primaryStateDot);
        SecondaryComponent component;
        for(Iterator i$ = components.iterator(); i$.hasNext(); component.mapper.insertEquationData(component.stateDot, yDot))
        {
            component = (SecondaryComponent)i$.next();
            component.mapper.extractEquationData(y, component.state);
            component.equation.computeDerivatives(t, primaryState, primaryStateDot, component.state, component.stateDot);
        }

        primaryMapper.insertEquationData(primaryStateDot, yDot);
    }

    public int addSecondaryEquations(SecondaryEquations secondary)
    {
        int firstIndex;
        if(components.isEmpty())
        {
            components = new ArrayList();
            firstIndex = primary.getDimension();
        } else
        {
            SecondaryComponent last = (SecondaryComponent)components.get(components.size() - 1);
            firstIndex = last.mapper.getFirstIndex() + last.mapper.getDimension();
        }
        components.add(new SecondaryComponent(secondary, firstIndex));
        return components.size() - 1;
    }

    public EquationsMapper getPrimaryMapper()
    {
        return primaryMapper;
    }

    public EquationsMapper[] getSecondaryMappers()
    {
        EquationsMapper mappers[] = new EquationsMapper[components.size()];
        for(int i = 0; i < mappers.length; i++)
            mappers[i] = ((SecondaryComponent)components.get(i)).mapper;

        return mappers;
    }

    public void setTime(double time)
    {
        this.time = time;
    }

    public double getTime()
    {
        return time;
    }

    public void setPrimaryState(double primaryState[])
        throws DimensionMismatchException
    {
        if(primaryState.length != this.primaryState.length)
        {
            throw new DimensionMismatchException(primaryState.length, this.primaryState.length);
        } else
        {
            System.arraycopy(primaryState, 0, this.primaryState, 0, primaryState.length);
            return;
        }
    }

    public double[] getPrimaryState()
    {
        return (double[])primaryState.clone();
    }

    public double[] getPrimaryStateDot()
    {
        return (double[])primaryStateDot.clone();
    }

    public void setSecondaryState(int index, double secondaryState[])
        throws DimensionMismatchException
    {
        double localArray[] = ((SecondaryComponent)components.get(index)).state;
        if(secondaryState.length != localArray.length)
        {
            throw new DimensionMismatchException(secondaryState.length, localArray.length);
        } else
        {
            System.arraycopy(secondaryState, 0, localArray, 0, secondaryState.length);
            return;
        }
    }

    public double[] getSecondaryState(int index)
    {
        return (double[])((SecondaryComponent)components.get(index)).state.clone();
    }

    public double[] getSecondaryStateDot(int index)
    {
        return (double[])((SecondaryComponent)components.get(index)).stateDot.clone();
    }

    public void setCompleteState(double completeState[])
        throws DimensionMismatchException
    {
        if(completeState.length != getTotalDimension())
            throw new DimensionMismatchException(completeState.length, getTotalDimension());
        primaryMapper.extractEquationData(completeState, primaryState);
        SecondaryComponent component;
        for(Iterator i$ = components.iterator(); i$.hasNext(); component.mapper.extractEquationData(completeState, component.state))
            component = (SecondaryComponent)i$.next();

    }

    public double[] getCompleteState()
        throws DimensionMismatchException
    {
        double completeState[] = new double[getTotalDimension()];
        primaryMapper.insertEquationData(primaryState, completeState);
        SecondaryComponent component;
        for(Iterator i$ = components.iterator(); i$.hasNext(); component.mapper.insertEquationData(component.state, completeState))
            component = (SecondaryComponent)i$.next();

        return completeState;
    }

    private final FirstOrderDifferentialEquations primary;
    private final EquationsMapper primaryMapper;
    private double time;
    private final double primaryState[];
    private final double primaryStateDot[];
    private List components;
}
