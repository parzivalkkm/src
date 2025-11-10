// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConflictingFieldRefException.java

package soot;


// Referenced classes of package soot:
//            SootField, Type

public class ConflictingFieldRefException extends RuntimeException
{

    public ConflictingFieldRefException(SootField existingField, Type requestedType)
    {
        this.existingField = existingField;
        this.requestedType = requestedType;
    }

    public String toString()
    {
        return String.format("Existing field %s does not match expected field type %s", new Object[] {
            existingField.toString(), requestedType.toString()
        });
    }

    private static final long serialVersionUID = 0xdf5cdbe0d8cb52f0L;
    private final SootField existingField;
    private final Type requestedType;
}
