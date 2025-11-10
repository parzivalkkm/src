// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResizableDoubleArray.java

package org.apache.commons.math.util;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.util:
//            DoubleArray

public class ResizableDoubleArray
    implements DoubleArray, Serializable
{

    public ResizableDoubleArray()
    {
        contractionCriteria = 2.5F;
        expansionFactor = 2.0F;
        expansionMode = 0;
        initialCapacity = 16;
        numElements = 0;
        startIndex = 0;
        internalArray = new double[initialCapacity];
    }

    public ResizableDoubleArray(int initialCapacity)
    {
        contractionCriteria = 2.5F;
        expansionFactor = 2.0F;
        expansionMode = 0;
        this.initialCapacity = 16;
        numElements = 0;
        startIndex = 0;
        setInitialCapacity(initialCapacity);
        internalArray = new double[this.initialCapacity];
    }

    public ResizableDoubleArray(int initialCapacity, float expansionFactor)
    {
        contractionCriteria = 2.5F;
        this.expansionFactor = 2.0F;
        expansionMode = 0;
        this.initialCapacity = 16;
        numElements = 0;
        startIndex = 0;
        this.expansionFactor = expansionFactor;
        setInitialCapacity(initialCapacity);
        internalArray = new double[initialCapacity];
        setContractionCriteria(expansionFactor + 0.5F);
    }

    public ResizableDoubleArray(int initialCapacity, float expansionFactor, float contractionCriteria)
    {
        this.contractionCriteria = 2.5F;
        this.expansionFactor = 2.0F;
        expansionMode = 0;
        this.initialCapacity = 16;
        numElements = 0;
        startIndex = 0;
        this.expansionFactor = expansionFactor;
        setContractionCriteria(contractionCriteria);
        setInitialCapacity(initialCapacity);
        internalArray = new double[initialCapacity];
    }

    public ResizableDoubleArray(int initialCapacity, float expansionFactor, float contractionCriteria, int expansionMode)
    {
        this.contractionCriteria = 2.5F;
        this.expansionFactor = 2.0F;
        this.expansionMode = 0;
        this.initialCapacity = 16;
        numElements = 0;
        startIndex = 0;
        this.expansionFactor = expansionFactor;
        setContractionCriteria(contractionCriteria);
        setInitialCapacity(initialCapacity);
        setExpansionMode(expansionMode);
        internalArray = new double[initialCapacity];
    }

    public ResizableDoubleArray(ResizableDoubleArray original)
    {
        contractionCriteria = 2.5F;
        expansionFactor = 2.0F;
        expansionMode = 0;
        initialCapacity = 16;
        numElements = 0;
        startIndex = 0;
        copy(original, this);
    }

    public synchronized void addElement(double value)
    {
        numElements++;
        if(startIndex + numElements > internalArray.length)
            expand();
        internalArray[startIndex + (numElements - 1)] = value;
        if(shouldContract())
            contract();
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
    {
        if(numElements < 1)
        {
            throw MathRuntimeException.createArrayIndexOutOfBoundsException("cannot substitute an element from an empty array", new Object[0]);
        } else
        {
            double discarded = internalArray[startIndex + (numElements - 1)];
            internalArray[startIndex + (numElements - 1)] = value;
            return discarded;
        }
    }

    protected void checkContractExpand(float contraction, float expansion)
    {
        if(contraction < expansion)
            throw MathRuntimeException.createIllegalArgumentException("contraction criteria ({0}) smaller than the expansion factor ({1}).  This would lead to a never ending loop of expansion and contraction as a newly expanded internal storage array would immediately satisfy the criteria for contraction", new Object[] {
                Float.valueOf(contraction), Float.valueOf(expansion)
            });
        if((double)contraction <= 1.0D)
            throw MathRuntimeException.createIllegalArgumentException("contraction criteria smaller than one ({0}).  This would lead to a never ending loop of expansion and contraction as an internal storage array length equal to the number of elements would satisfy the contraction criteria.", new Object[] {
                Float.valueOf(contraction)
            });
        if((double)expansion <= 1.0D)
            throw MathRuntimeException.createIllegalArgumentException("expansion factor smaller than one ({0})", new Object[] {
                Float.valueOf(expansion)
            });
        else
            return;
    }

    public synchronized void clear()
    {
        numElements = 0;
        startIndex = 0;
        internalArray = new double[initialCapacity];
    }

    public synchronized void contract()
    {
        double tempArray[] = new double[numElements + 1];
        System.arraycopy(internalArray, startIndex, tempArray, 0, numElements);
        internalArray = tempArray;
        startIndex = 0;
    }

    public synchronized void discardFrontElements(int i)
    {
        discardExtremeElements(i, true);
    }

    public synchronized void discardMostRecentElements(int i)
    {
        discardExtremeElements(i, false);
    }

    private synchronized void discardExtremeElements(int i, boolean front)
    {
        if(i > numElements)
            throw MathRuntimeException.createIllegalArgumentException("cannot discard {0} elements from a {1} elements array", new Object[] {
                Integer.valueOf(i), Integer.valueOf(numElements)
            });
        if(i < 0)
            throw MathRuntimeException.createIllegalArgumentException("cannot discard a negative number of elements ({0})", new Object[] {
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
        if(expansionMode == 0)
            newSize = (int)Math.ceil((float)internalArray.length * expansionFactor);
        else
            newSize = internalArray.length + Math.round(expansionFactor);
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

    public float getContractionCriteria()
    {
        return contractionCriteria;
    }

    public synchronized double getElement(int index)
    {
        if(index >= numElements)
            throw MathRuntimeException.createArrayIndexOutOfBoundsException("the index specified: {0} is larger than the current maximal index {1}", new Object[] {
                Integer.valueOf(index), Integer.valueOf(numElements - 1)
            });
        if(index >= 0)
            return internalArray[startIndex + index];
        else
            throw MathRuntimeException.createArrayIndexOutOfBoundsException("elements cannot be retrieved from a negative array index {0}", new Object[] {
                Integer.valueOf(index)
            });
    }

    public synchronized double[] getElements()
    {
        double elementArray[] = new double[numElements];
        System.arraycopy(internalArray, startIndex, elementArray, 0, numElements);
        return elementArray;
    }

    public float getExpansionFactor()
    {
        return expansionFactor;
    }

    public int getExpansionMode()
    {
        return expansionMode;
    }

    synchronized int getInternalLength()
    {
        return internalArray.length;
    }

    public synchronized int getNumElements()
    {
        return numElements;
    }

    /**
     * @deprecated Method getValues is deprecated
     */

    public synchronized double[] getValues()
    {
        return internalArray;
    }

    public synchronized double[] getInternalValues()
    {
        return internalArray;
    }

    public void setContractionCriteria(float contractionCriteria)
    {
        checkContractExpand(contractionCriteria, getExpansionFactor());
        synchronized(this)
        {
            this.contractionCriteria = contractionCriteria;
        }
    }

    public synchronized void setElement(int index, double value)
    {
        if(index < 0)
            throw MathRuntimeException.createArrayIndexOutOfBoundsException("cannot set an element at a negative index {0}", new Object[] {
                Integer.valueOf(index)
            });
        if(index + 1 > numElements)
            numElements = index + 1;
        if(startIndex + index >= internalArray.length)
            expandTo(startIndex + (index + 1));
        internalArray[startIndex + index] = value;
    }

    public void setExpansionFactor(float expansionFactor)
    {
        checkContractExpand(getContractionCriteria(), expansionFactor);
        synchronized(this)
        {
            this.expansionFactor = expansionFactor;
        }
    }

    public void setExpansionMode(int expansionMode)
    {
        if(expansionMode != 0 && expansionMode != 1)
            throw MathRuntimeException.createIllegalArgumentException("unsupported expansion mode {0}, supported modes are {1} ({2}) and {3} ({4})", new Object[] {
                Integer.valueOf(expansionMode), Integer.valueOf(0), "MULTIPLICATIVE_MODE", Integer.valueOf(1), "ADDITIVE_MODE"
            });
        synchronized(this)
        {
            this.expansionMode = expansionMode;
        }
    }

    protected void setInitialCapacity(int initialCapacity)
    {
        if(initialCapacity > 0)
            synchronized(this)
            {
                this.initialCapacity = initialCapacity;
            }
        else
            throw MathRuntimeException.createIllegalArgumentException("initial capacity ({0}) is not positive", new Object[] {
                Integer.valueOf(initialCapacity)
            });
    }

    public synchronized void setNumElements(int i)
    {
        if(i < 0)
            throw MathRuntimeException.createIllegalArgumentException("index ({0}) is not positive", new Object[] {
                Integer.valueOf(i)
            });
        if(startIndex + i > internalArray.length)
            expandTo(startIndex + i);
        numElements = i;
    }

    private synchronized boolean shouldContract()
    {
        if(expansionMode == 0)
            return (float)internalArray.length / (float)numElements > contractionCriteria;
        else
            return (float)(internalArray.length - numElements) > contractionCriteria;
    }

    public synchronized int start()
    {
        return startIndex;
    }

    public static void copy(ResizableDoubleArray source, ResizableDoubleArray dest)
    {
        synchronized(source)
        {
            synchronized(dest)
            {
                dest.initialCapacity = source.initialCapacity;
                dest.contractionCriteria = source.contractionCriteria;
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
        result = result && other.initialCapacity == initialCapacity;
        result = result && other.contractionCriteria == contractionCriteria;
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
        int hashData[] = new int[7];
        hashData[0] = (new Float(expansionFactor)).hashCode();
        hashData[1] = (new Float(contractionCriteria)).hashCode();
        hashData[2] = expansionMode;
        hashData[3] = Arrays.hashCode(internalArray);
        hashData[4] = initialCapacity;
        hashData[5] = numElements;
        hashData[6] = startIndex;
        return Arrays.hashCode(hashData);
    }

    public static final int ADDITIVE_MODE = 1;
    public static final int MULTIPLICATIVE_MODE = 0;
    private static final long serialVersionUID = 0xcfa0e8f8faaf7845L;
    protected float contractionCriteria;
    protected float expansionFactor;
    protected int expansionMode;
    protected int initialCapacity;
    protected double internalArray[];
    protected int numElements;
    protected int startIndex;
}
