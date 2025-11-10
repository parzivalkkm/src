// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResizableDoubleArray.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.util:
//            DoubleArray, MathUtils, FastMath, MathArrays

public class ResizableDoubleArray
    implements DoubleArray, Serializable
{
    public static final class ExpansionMode extends Enum
    {

        public static ExpansionMode[] values()
        {
            return (ExpansionMode[])$VALUES.clone();
        }

        public static ExpansionMode valueOf(String name)
        {
            return (ExpansionMode)Enum.valueOf(org/apache/commons/math3/util/ResizableDoubleArray$ExpansionMode, name);
        }

        public static final ExpansionMode MULTIPLICATIVE;
        public static final ExpansionMode ADDITIVE;
        private static final ExpansionMode $VALUES[];

        static 
        {
            MULTIPLICATIVE = new ExpansionMode("MULTIPLICATIVE", 0);
            ADDITIVE = new ExpansionMode("ADDITIVE", 1);
            $VALUES = (new ExpansionMode[] {
                MULTIPLICATIVE, ADDITIVE
            });
        }

        private ExpansionMode(String s, int i)
        {
            super(s, i);
        }
    }


    public ResizableDoubleArray()
    {
        this(16);
    }

    public ResizableDoubleArray(int initialCapacity)
        throws MathIllegalArgumentException
    {
        this(initialCapacity, 2D);
    }

    public ResizableDoubleArray(double initialArray[])
    {
        this(16, 2D, 2.5D, ExpansionMode.MULTIPLICATIVE, initialArray);
    }

    /**
     * @deprecated Method ResizableDoubleArray is deprecated
     */

    public ResizableDoubleArray(int initialCapacity, float expansionFactor)
        throws MathIllegalArgumentException
    {
        this(initialCapacity, expansionFactor);
    }

    public ResizableDoubleArray(int initialCapacity, double expansionFactor)
        throws MathIllegalArgumentException
    {
        this(initialCapacity, expansionFactor, 0.5D + expansionFactor);
    }

    /**
     * @deprecated Method ResizableDoubleArray is deprecated
     */

    public ResizableDoubleArray(int initialCapacity, float expansionFactor, float contractionCriteria)
        throws MathIllegalArgumentException
    {
        this(initialCapacity, expansionFactor, contractionCriteria);
    }

    public ResizableDoubleArray(int initialCapacity, double expansionFactor, double contractionCriterion)
        throws MathIllegalArgumentException
    {
        this(initialCapacity, expansionFactor, contractionCriterion, ExpansionMode.MULTIPLICATIVE, null);
    }

    /**
     * @deprecated Method ResizableDoubleArray is deprecated
     */

    public ResizableDoubleArray(int initialCapacity, float expansionFactor, float contractionCriteria, int expansionMode)
        throws MathIllegalArgumentException
    {
        this(initialCapacity, expansionFactor, contractionCriteria, expansionMode != 1 ? ExpansionMode.MULTIPLICATIVE : ExpansionMode.ADDITIVE, null);
        setExpansionMode(expansionMode);
    }

    public transient ResizableDoubleArray(int initialCapacity, double expansionFactor, double contractionCriterion, ExpansionMode expansionMode, double data[])
        throws MathIllegalArgumentException
    {
        this.contractionCriterion = 2.5D;
        this.expansionFactor = 2D;
        this.expansionMode = ExpansionMode.MULTIPLICATIVE;
        numElements = 0;
        startIndex = 0;
        if(initialCapacity <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.INITIAL_CAPACITY_NOT_POSITIVE, Integer.valueOf(initialCapacity));
        checkContractExpand(contractionCriterion, expansionFactor);
        this.expansionFactor = expansionFactor;
        this.contractionCriterion = contractionCriterion;
        this.expansionMode = expansionMode;
        internalArray = new double[initialCapacity];
        numElements = 0;
        startIndex = 0;
        if(data != null && data.length > 1)
            addElements(data);
    }

    public ResizableDoubleArray(ResizableDoubleArray original)
        throws NullArgumentException
    {
        contractionCriterion = 2.5D;
        expansionFactor = 2D;
        expansionMode = ExpansionMode.MULTIPLICATIVE;
        numElements = 0;
        startIndex = 0;
        MathUtils.checkNotNull(original);
        copy(original, this);
    }

    public synchronized void addElement(double value)
    {
        if(internalArray.length <= startIndex + numElements)
            expand();
        internalArray[startIndex + numElements++] = value;
    }

    public synchronized void addElements(double values[])
    {
        double tempArray[] = new double[numElements + values.length + 1];
        System.arraycopy(internalArray, startIndex, tempArray, 0, numElements);
        System.arraycopy(values, 0, tempArray, numElements, values.length);
        internalArray = tempArray;
        startIndex = 0;
        numElements += values.length;
    }

    public synchronized double addElementRolling(double value)
    {
        double discarded = internalArray[startIndex];
        if(startIndex + (numElements + 1) > internalArray.length)
            expand();
        startIndex++;
        internalArray[startIndex + (numElements - 1)] = value;
        if(shouldContract())
            contract();
        return discarded;
    }

    public synchronized double substituteMostRecentElement(double value)
        throws MathIllegalStateException
    {
        if(numElements < 1)
        {
            throw new MathIllegalStateException(LocalizedFormats.CANNOT_SUBSTITUTE_ELEMENT_FROM_EMPTY_ARRAY, new Object[0]);
        } else
        {
            int substIndex = startIndex + (numElements - 1);
            double discarded = internalArray[substIndex];
            internalArray[substIndex] = value;
            return discarded;
        }
    }

    /**
     * @deprecated Method checkContractExpand is deprecated
     */

    protected void checkContractExpand(float contraction, float expansion)
        throws MathIllegalArgumentException
    {
        checkContractExpand(contraction, expansion);
    }

    protected void checkContractExpand(double contraction, double expansion)
        throws NumberIsTooSmallException
    {
        if(contraction < expansion)
        {
            NumberIsTooSmallException e = new NumberIsTooSmallException(Double.valueOf(contraction), Integer.valueOf(1), true);
            e.getContext().addMessage(LocalizedFormats.CONTRACTION_CRITERIA_SMALLER_THAN_EXPANSION_FACTOR, new Object[] {
                Double.valueOf(contraction), Double.valueOf(expansion)
            });
            throw e;
        }
        if(contraction <= 1.0D)
        {
            NumberIsTooSmallException e = new NumberIsTooSmallException(Double.valueOf(contraction), Integer.valueOf(1), false);
            e.getContext().addMessage(LocalizedFormats.CONTRACTION_CRITERIA_SMALLER_THAN_ONE, new Object[] {
                Double.valueOf(contraction)
            });
            throw e;
        }
        if(expansion <= 1.0D)
        {
            NumberIsTooSmallException e = new NumberIsTooSmallException(Double.valueOf(contraction), Integer.valueOf(1), false);
            e.getContext().addMessage(LocalizedFormats.EXPANSION_FACTOR_SMALLER_THAN_ONE, new Object[] {
                Double.valueOf(expansion)
            });
            throw e;
        } else
        {
            return;
        }
    }

    public synchronized void clear()
    {
        numElements = 0;
        startIndex = 0;
    }

    public synchronized void contract()
    {
        double tempArray[] = new double[numElements + 1];
        System.arraycopy(internalArray, startIndex, tempArray, 0, numElements);
        internalArray = tempArray;
        startIndex = 0;
    }

    public synchronized void discardFrontElements(int i)
        throws MathIllegalArgumentException
    {
        discardExtremeElements(i, true);
    }

    public synchronized void discardMostRecentElements(int i)
        throws MathIllegalArgumentException
    {
        discardExtremeElements(i, false);
    }

    private synchronized void discardExtremeElements(int i, boolean front)
        throws MathIllegalArgumentException
    {
        if(i > numElements)
            throw new MathIllegalArgumentException(LocalizedFormats.TOO_MANY_ELEMENTS_TO_DISCARD_FROM_ARRAY, new Object[] {
                Integer.valueOf(i), Integer.valueOf(numElements)
            });
        if(i < 0)
            throw new MathIllegalArgumentException(LocalizedFormats.CANNOT_DISCARD_NEGATIVE_NUMBER_OF_ELEMENTS, new Object[] {
                Integer.valueOf(i)
            });
        numElements -= i;
        if(front)
            startIndex += i;
        if(shouldContract())
            contract();
    }

    protected synchronized void expand()
    {
        int newSize = 0;
        if(expansionMode == ExpansionMode.MULTIPLICATIVE)
            newSize = (int)FastMath.ceil((double)internalArray.length * expansionFactor);
        else
            newSize = (int)((long)internalArray.length + FastMath.round(expansionFactor));
        double tempArray[] = new double[newSize];
        System.arraycopy(internalArray, 0, tempArray, 0, internalArray.length);
        internalArray = tempArray;
    }

    private synchronized void expandTo(int size)
    {
        double tempArray[] = new double[size];
        System.arraycopy(internalArray, 0, tempArray, 0, internalArray.length);
        internalArray = tempArray;
    }

    /**
     * @deprecated Method getContractionCriteria is deprecated
     */

    public float getContractionCriteria()
    {
        return (float)getContractionCriterion();
    }

    public double getContractionCriterion()
    {
        return contractionCriterion;
    }

    public synchronized double getElement(int index)
    {
        if(index >= numElements)
            throw new ArrayIndexOutOfBoundsException(index);
        if(index >= 0)
            return internalArray[startIndex + index];
        else
            throw new ArrayIndexOutOfBoundsException(index);
    }

    public synchronized double[] getElements()
    {
        double elementArray[] = new double[numElements];
        System.arraycopy(internalArray, startIndex, elementArray, 0, numElements);
        return elementArray;
    }

    /**
     * @deprecated Method getExpansionFactor is deprecated
     */

    public float getExpansionFactor()
    {
        return (float)expansionFactor;
    }

    /**
     * @deprecated Method getExpansionMode is deprecated
     */

    public int getExpansionMode()
    {
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$util$ResizableDoubleArray$ExpansionMode[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$util$ResizableDoubleArray$ExpansionMode = new int[ExpansionMode.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$util$ResizableDoubleArray$ExpansionMode[ExpansionMode.MULTIPLICATIVE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$util$ResizableDoubleArray$ExpansionMode[ExpansionMode.ADDITIVE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.apache.commons.math3.util.ResizableDoubleArray.ExpansionMode[expansionMode.ordinal()])
        {
        case 1: // '\001'
            return 0;

        case 2: // '\002'
            return 1;
        }
        throw new MathInternalError();
    }

    /**
     * @deprecated Method getInternalLength is deprecated
     */

    synchronized int getInternalLength()
    {
        return internalArray.length;
    }

    public int getCapacity()
    {
        return internalArray.length;
    }

    public synchronized int getNumElements()
    {
        return numElements;
    }

    /**
     * @deprecated Method getInternalValues is deprecated
     */

    public synchronized double[] getInternalValues()
    {
        return internalArray;
    }

    protected double[] getArrayRef()
    {
        return internalArray;
    }

    protected int getStartIndex()
    {
        return startIndex;
    }

    /**
     * @deprecated Method setContractionCriteria is deprecated
     */

    public void setContractionCriteria(float contractionCriteria)
        throws MathIllegalArgumentException
    {
        checkContractExpand(contractionCriteria, getExpansionFactor());
        synchronized(this)
        {
            contractionCriterion = contractionCriteria;
        }
    }

    public double compute(MathArrays.Function f)
    {
        double array[];
        int start;
        int num;
        synchronized(this)
        {
            array = internalArray;
            start = startIndex;
            num = numElements;
        }
        return f.evaluate(array, start, num);
    }

    public synchronized void setElement(int index, double value)
    {
        if(index < 0)
            throw new ArrayIndexOutOfBoundsException(index);
        if(index + 1 > numElements)
            numElements = index + 1;
        if(startIndex + index >= internalArray.length)
            expandTo(startIndex + (index + 1));
        internalArray[startIndex + index] = value;
    }

    /**
     * @deprecated Method setExpansionFactor is deprecated
     */

    public void setExpansionFactor(float expansionFactor)
        throws MathIllegalArgumentException
    {
        checkContractExpand(getContractionCriterion(), expansionFactor);
        synchronized(this)
        {
            this.expansionFactor = expansionFactor;
        }
    }

    /**
     * @deprecated Method setExpansionMode is deprecated
     */

    public void setExpansionMode(int expansionMode)
        throws MathIllegalArgumentException
    {
        if(expansionMode != 0 && expansionMode != 1)
            throw new MathIllegalArgumentException(LocalizedFormats.UNSUPPORTED_EXPANSION_MODE, new Object[] {
                Integer.valueOf(expansionMode), Integer.valueOf(0), "MULTIPLICATIVE_MODE", Integer.valueOf(1), "ADDITIVE_MODE"
            });
        synchronized(this)
        {
            if(expansionMode == 0)
                setExpansionMode(ExpansionMode.MULTIPLICATIVE);
            else
            if(expansionMode == 1)
                setExpansionMode(ExpansionMode.ADDITIVE);
        }
    }

    /**
     * @deprecated Method setExpansionMode is deprecated
     */

    public void setExpansionMode(ExpansionMode expansionMode)
    {
        this.expansionMode = expansionMode;
    }

    /**
     * @deprecated Method setInitialCapacity is deprecated
     */

    protected void setInitialCapacity(int i)
        throws MathIllegalArgumentException
    {
    }

    public synchronized void setNumElements(int i)
        throws MathIllegalArgumentException
    {
        if(i < 0)
            throw new MathIllegalArgumentException(LocalizedFormats.INDEX_NOT_POSITIVE, new Object[] {
                Integer.valueOf(i)
            });
        int newSize = startIndex + i;
        if(newSize > internalArray.length)
            expandTo(newSize);
        numElements = i;
    }

    private synchronized boolean shouldContract()
    {
        if(expansionMode == ExpansionMode.MULTIPLICATIVE)
            return (double)((float)internalArray.length / (float)numElements) > contractionCriterion;
        else
            return (double)(internalArray.length - numElements) > contractionCriterion;
    }

    /**
     * @deprecated Method start is deprecated
     */

    public synchronized int start()
    {
        return startIndex;
    }

    public static void copy(ResizableDoubleArray source, ResizableDoubleArray dest)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(source);
        MathUtils.checkNotNull(dest);
        synchronized(source)
        {
            synchronized(dest)
            {
                dest.contractionCriterion = source.contractionCriterion;
                dest.expansionFactor = source.expansionFactor;
                dest.expansionMode = source.expansionMode;
                dest.internalArray = new double[source.internalArray.length];
                System.arraycopy(source.internalArray, 0, dest.internalArray, 0, dest.internalArray.length);
                dest.numElements = source.numElements;
                dest.startIndex = source.startIndex;
            }
        }
    }

    public synchronized ResizableDoubleArray copy()
    {
        ResizableDoubleArray result = new ResizableDoubleArray();
        copy(this, result);
        return result;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof ResizableDoubleArray))
            return false;
        ResizableDoubleArray resizabledoublearray = this;
        JVM INSTR monitorenter ;
        Object obj = object;
        JVM INSTR monitorenter ;
        boolean result;
        ResizableDoubleArray other;
        result = true;
        other = (ResizableDoubleArray)object;
        result = result && other.contractionCriterion == contractionCriterion;
        result = result && other.expansionFactor == expansionFactor;
        result = result && other.expansionMode == expansionMode;
        result = result && other.numElements == numElements;
        result = result && other.startIndex == startIndex;
        if(!result)
            return false;
        Arrays.equals(internalArray, other.internalArray);
        obj;
        JVM INSTR monitorexit ;
        resizabledoublearray;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
        Exception exception1;
        exception1;
        throw exception1;
    }

    public synchronized int hashCode()
    {
        int hashData[] = new int[6];
        hashData[0] = Double.valueOf(expansionFactor).hashCode();
        hashData[1] = Double.valueOf(contractionCriterion).hashCode();
        hashData[2] = expansionMode.hashCode();
        hashData[3] = Arrays.hashCode(internalArray);
        hashData[4] = numElements;
        hashData[5] = startIndex;
        return Arrays.hashCode(hashData);
    }

    /**
     * @deprecated Field ADDITIVE_MODE is deprecated
     */
    public static final int ADDITIVE_MODE = 1;
    /**
     * @deprecated Field MULTIPLICATIVE_MODE is deprecated
     */
    public static final int MULTIPLICATIVE_MODE = 0;
    private static final long serialVersionUID = 0xcfa0e8f8faaf7845L;
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final double DEFAULT_EXPANSION_FACTOR = 2D;
    private static final double DEFAULT_CONTRACTION_DELTA = 0.5D;
    private double contractionCriterion;
    private double expansionFactor;
    private ExpansionMode expansionMode;
    private double internalArray[];
    private int numElements;
    private int startIndex;
}
