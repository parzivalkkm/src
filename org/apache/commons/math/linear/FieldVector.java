// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldVector.java

package org.apache.commons.math.linear;

import org.apache.commons.math.Field;
import org.apache.commons.math.FieldElement;

// Referenced classes of package org.apache.commons.math.linear:
//            MatrixIndexException, FieldMatrix

public interface FieldVector
{

    public abstract Field getField();

    public abstract FieldVector copy();

    public abstract FieldVector add(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldVector add(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldVector subtract(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldVector subtract(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldVector mapAdd(FieldElement fieldelement);

    public abstract FieldVector mapAddToSelf(FieldElement fieldelement);

    public abstract FieldVector mapSubtract(FieldElement fieldelement);

    public abstract FieldVector mapSubtractToSelf(FieldElement fieldelement);

    public abstract FieldVector mapMultiply(FieldElement fieldelement);

    public abstract FieldVector mapMultiplyToSelf(FieldElement fieldelement);

    public abstract FieldVector mapDivide(FieldElement fieldelement);

    public abstract FieldVector mapDivideToSelf(FieldElement fieldelement);

    public abstract FieldVector mapInv();

    public abstract FieldVector mapInvToSelf();

    public abstract FieldVector ebeMultiply(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldVector ebeMultiply(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldVector ebeDivide(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldVector ebeDivide(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldElement[] getData();

    public abstract FieldElement dotProduct(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldElement dotProduct(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldVector projection(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldVector projection(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldMatrix outerProduct(FieldVector fieldvector)
        throws IllegalArgumentException;

    public abstract FieldMatrix outerProduct(FieldElement afieldelement[])
        throws IllegalArgumentException;

    public abstract FieldElement getEntry(int i)
        throws MatrixIndexException;

    public abstract void setEntry(int i, FieldElement fieldelement)
        throws MatrixIndexException;

    public abstract int getDimension();

    public abstract FieldVector append(FieldVector fieldvector);

    public abstract FieldVector append(FieldElement fieldelement);

    public abstract FieldVector append(FieldElement afieldelement[]);

    public abstract FieldVector getSubVector(int i, int j)
        throws MatrixIndexException;

    public abstract void setSubVector(int i, FieldVector fieldvector)
        throws MatrixIndexException;

    public abstract void setSubVector(int i, FieldElement afieldelement[])
        throws MatrixIndexException;

    public abstract void set(FieldElement fieldelement);

    public abstract FieldElement[] toArray();
}
