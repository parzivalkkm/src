// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldVector.java

package org.apache.commons.math3.linear;

import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.linear:
//            FieldMatrix

public interface FieldVector
{

    public abstract Field getField();

    public abstract FieldVector copy();

    public abstract FieldVector add(FieldVector fieldvector)
        throws DimensionMismatchException;

    public abstract FieldVector subtract(FieldVector fieldvector)
        throws DimensionMismatchException;

    public abstract FieldVector mapAdd(FieldElement fieldelement)
        throws NullArgumentException;

    public abstract FieldVector mapAddToSelf(FieldElement fieldelement)
        throws NullArgumentException;

    public abstract FieldVector mapSubtract(FieldElement fieldelement)
        throws NullArgumentException;

    public abstract FieldVector mapSubtractToSelf(FieldElement fieldelement)
        throws NullArgumentException;

    public abstract FieldVector mapMultiply(FieldElement fieldelement)
        throws NullArgumentException;

    public abstract FieldVector mapMultiplyToSelf(FieldElement fieldelement)
        throws NullArgumentException;

    public abstract FieldVector mapDivide(FieldElement fieldelement)
        throws NullArgumentException, MathArithmeticException;

    public abstract FieldVector mapDivideToSelf(FieldElement fieldelement)
        throws NullArgumentException, MathArithmeticException;

    public abstract FieldVector mapInv()
        throws MathArithmeticException;

    public abstract FieldVector mapInvToSelf()
        throws MathArithmeticException;

    public abstract FieldVector ebeMultiply(FieldVector fieldvector)
        throws DimensionMismatchException;

    public abstract FieldVector ebeDivide(FieldVector fieldvector)
        throws DimensionMismatchException, MathArithmeticException;

    /**
     * @deprecated Method getData is deprecated
     */

    public abstract FieldElement[] getData();

    public abstract FieldElement dotProduct(FieldVector fieldvector)
        throws DimensionMismatchException;

    public abstract FieldVector projection(FieldVector fieldvector)
        throws DimensionMismatchException, MathArithmeticException;

    public abstract FieldMatrix outerProduct(FieldVector fieldvector);

    public abstract FieldElement getEntry(int i)
        throws OutOfRangeException;

    public abstract void setEntry(int i, FieldElement fieldelement)
        throws OutOfRangeException;

    public abstract int getDimension();

    public abstract FieldVector append(FieldVector fieldvector);

    public abstract FieldVector append(FieldElement fieldelement);

    public abstract FieldVector getSubVector(int i, int j)
        throws OutOfRangeException, NotPositiveException;

    public abstract void setSubVector(int i, FieldVector fieldvector)
        throws OutOfRangeException;

    public abstract void set(FieldElement fieldelement);

    public abstract FieldElement[] toArray();
}
