// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JacobianMatrices.java

package org.apache.commons.math3.ode;

import java.lang.reflect.Array;
import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.ode:
//            ParameterConfiguration, UnknownParameterException, MainStateJacobianProvider, ExpandableStatefulODE, 
//            ParameterizedODE, FirstOrderDifferentialEquations, ParameterJacobianProvider, ParameterJacobianWrapper, 
//            SecondaryEquations

public class JacobianMatrices
{
    public static class MismatchedEquations extends MathIllegalArgumentException
    {

        private static final long serialVersionUID = 0x1330546L;

        public MismatchedEquations()
        {
            super(LocalizedFormats.UNMATCHED_ODE_IN_EXPANDED_SET, new Object[0]);
        }
    }

    private static class MainStateJacobianWrapper
        implements MainStateJacobianProvider
    {

        public int getDimension()
        {
            return ode.getDimension();
        }

        public void computeDerivatives(double t, double y[], double yDot[])
            throws MaxCountExceededException, DimensionMismatchException
        {
            ode.computeDerivatives(t, y, yDot);
        }

        public void computeMainStateJacobian(double t, double y[], double yDot[], double dFdY[][])
            throws MaxCountExceededException, DimensionMismatchException
        {
            int n = ode.getDimension();
            double tmpDot[] = new double[n];
            for(int j = 0; j < n; j++)
            {
                double savedYj = y[j];
                y[j] += hY[j];
                ode.computeDerivatives(t, y, tmpDot);
                for(int i = 0; i < n; i++)
                    dFdY[i][j] = (tmpDot[i] - yDot[i]) / hY[j];

                y[j] = savedYj;
            }

        }

        private final FirstOrderDifferentialEquations ode;
        private final double hY[];


        public MainStateJacobianWrapper(FirstOrderDifferentialEquations ode, double hY[])
            throws DimensionMismatchException
        {
            this.ode = ode;
            this.hY = (double[])hY.clone();
            if(hY.length != ode.getDimension())
                throw new DimensionMismatchException(ode.getDimension(), hY.length);
            else
                return;
        }
    }

    private class JacobiansSecondaryEquations
        implements SecondaryEquations
    {

        public int getDimension()
        {
            return stateDim * (stateDim + paramDim);
        }

        public void computeDerivatives(double t, double y[], double yDot[], double z[], double zDot[])
            throws MaxCountExceededException, DimensionMismatchException
        {
            if(dirtyParameter && paramDim != 0)
            {
                jacobianProviders.add(new ParameterJacobianWrapper(jode, pode, selectedParameters));
                dirtyParameter = false;
            }
            double dFdY[][] = new double[stateDim][stateDim];
            jode.computeMainStateJacobian(t, y, yDot, dFdY);
            for(int i = 0; i < stateDim; i++)
            {
                double dFdYi[] = dFdY[i];
                for(int j = 0; j < stateDim; j++)
                {
                    double s = 0.0D;
                    int startIndex = j;
                    int zIndex = startIndex;
                    for(int l = 0; l < stateDim; l++)
                    {
                        s += dFdYi[l] * z[zIndex];
                        zIndex += stateDim;
                    }

                    zDot[startIndex + i * stateDim] = s;
                }

            }

            if(paramDim != 0)
            {
                double dFdP[] = new double[stateDim];
                int startIndex = stateDim * stateDim;
                ParameterConfiguration arr$[] = selectedParameters;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    ParameterConfiguration param = arr$[i$];
                    boolean found = false;
                    for(int k = 0; !found && k < jacobianProviders.size(); k++)
                    {
                        ParameterJacobianProvider provider = (ParameterJacobianProvider)jacobianProviders.get(k);
                        if(!provider.isSupported(param.getParameterName()))
                            continue;
                        provider.computeParameterJacobian(t, y, yDot, param.getParameterName(), dFdP);
                        for(int i = 0; i < stateDim; i++)
                        {
                            double dFdYi[] = dFdY[i];
                            int zIndex = startIndex;
                            double s = dFdP[i];
                            for(int l = 0; l < stateDim; l++)
                            {
                                s += dFdYi[l] * z[zIndex];
                                zIndex++;
                            }

                            zDot[startIndex + i] = s;
                        }

                        found = true;
                    }

                    if(!found)
                        Arrays.fill(zDot, startIndex, startIndex + stateDim, 0.0D);
                    startIndex += stateDim;
                }

            }
        }

        final JacobianMatrices this$0;

        private JacobiansSecondaryEquations()
        {
            this$0 = JacobianMatrices.this;
            super();
        }

    }


    public transient JacobianMatrices(FirstOrderDifferentialEquations fode, double hY[], String parameters[])
        throws DimensionMismatchException
    {
        this(((MainStateJacobianProvider) (new MainStateJacobianWrapper(fode, hY))), parameters);
    }

    public transient JacobianMatrices(MainStateJacobianProvider jode, String parameters[])
    {
        efode = null;
        index = -1;
        this.jode = jode;
        pode = null;
        stateDim = jode.getDimension();
        if(parameters == null)
        {
            selectedParameters = null;
            paramDim = 0;
        } else
        {
            selectedParameters = new ParameterConfiguration[parameters.length];
            for(int i = 0; i < parameters.length; i++)
                selectedParameters[i] = new ParameterConfiguration(parameters[i], (0.0D / 0.0D));

            paramDim = parameters.length;
        }
        dirtyParameter = false;
        jacobianProviders = new ArrayList();
        matricesData = new double[(stateDim + paramDim) * stateDim];
        for(int i = 0; i < stateDim; i++)
            matricesData[i * (stateDim + 1)] = 1.0D;

    }

    public void registerVariationalEquations(ExpandableStatefulODE expandable)
        throws DimensionMismatchException, MismatchedEquations
    {
        FirstOrderDifferentialEquations ode = ((FirstOrderDifferentialEquations) ((jode instanceof MainStateJacobianWrapper) ? ((MainStateJacobianWrapper)jode).ode : ((FirstOrderDifferentialEquations) (jode))));
        if(expandable.getPrimary() != ode)
        {
            throw new MismatchedEquations();
        } else
        {
            efode = expandable;
            index = efode.addSecondaryEquations(new JacobiansSecondaryEquations());
            efode.setSecondaryState(index, matricesData);
            return;
        }
    }

    public void addParameterJacobianProvider(ParameterJacobianProvider provider)
    {
        jacobianProviders.add(provider);
    }

    public void setParameterizedODE(ParameterizedODE parameterizedOde)
    {
        pode = parameterizedOde;
        dirtyParameter = true;
    }

    public void setParameterStep(String parameter, double hP)
        throws UnknownParameterException
    {
        ParameterConfiguration arr$[] = selectedParameters;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            ParameterConfiguration param = arr$[i$];
            if(parameter.equals(param.getParameterName()))
            {
                param.setHP(hP);
                dirtyParameter = true;
                return;
            }
        }

        throw new UnknownParameterException(parameter);
    }

    public void setInitialMainStateJacobian(double dYdY0[][])
        throws DimensionMismatchException
    {
        checkDimension(stateDim, dYdY0);
        checkDimension(stateDim, dYdY0[0]);
        int i = 0;
        double arr$[][] = dYdY0;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double row[] = arr$[i$];
            System.arraycopy(row, 0, matricesData, i, stateDim);
            i += stateDim;
        }

        if(efode != null)
            efode.setSecondaryState(index, matricesData);
    }

    public void setInitialParameterJacobian(String pName, double dYdP[])
        throws UnknownParameterException, DimensionMismatchException
    {
        checkDimension(stateDim, dYdP);
        int i = stateDim * stateDim;
        ParameterConfiguration arr$[] = selectedParameters;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            ParameterConfiguration param = arr$[i$];
            if(pName.equals(param.getParameterName()))
            {
                System.arraycopy(dYdP, 0, matricesData, i, stateDim);
                if(efode != null)
                    efode.setSecondaryState(index, matricesData);
                return;
            }
            i += stateDim;
        }

        throw new UnknownParameterException(pName);
    }

    public void getCurrentMainSetJacobian(double dYdY0[][])
    {
        double p[] = efode.getSecondaryState(index);
        int j = 0;
        for(int i = 0; i < stateDim; i++)
        {
            System.arraycopy(p, j, dYdY0[i], 0, stateDim);
            j += stateDim;
        }

    }

    public void getCurrentParameterJacobian(String pName, double dYdP[])
    {
        double p[] = efode.getSecondaryState(index);
        int i = stateDim * stateDim;
        ParameterConfiguration arr$[] = selectedParameters;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            ParameterConfiguration param = arr$[i$];
            if(param.getParameterName().equals(pName))
            {
                System.arraycopy(p, i, dYdP, 0, stateDim);
                return;
            }
            i += stateDim;
        }

    }

    private void checkDimension(int expected, Object array)
        throws DimensionMismatchException
    {
        int arrayDimension = array != null ? Array.getLength(array) : 0;
        if(arrayDimension != expected)
            throw new DimensionMismatchException(arrayDimension, expected);
        else
            return;
    }

    private ExpandableStatefulODE efode;
    private int index;
    private MainStateJacobianProvider jode;
    private ParameterizedODE pode;
    private int stateDim;
    private ParameterConfiguration selectedParameters[];
    private List jacobianProviders;
    private int paramDim;
    private boolean dirtyParameter;
    private double matricesData[];








}
