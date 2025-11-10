// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceType.java

package org.jf.dexlib2;

import org.jf.dexlib2.iface.reference.CallSiteReference;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodHandleReference;
import org.jf.dexlib2.iface.reference.MethodProtoReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.iface.reference.TypeReference;
import org.jf.util.ExceptionWithContext;

public final class ReferenceType
{
    public static class InvalidReferenceTypeException extends ExceptionWithContext
    {

        public int getReferenceType()
        {
            return referenceType;
        }

        private final int referenceType;

        public InvalidReferenceTypeException(int referenceType)
        {
            super("Invalid reference type: %d", new Object[] {
                Integer.valueOf(referenceType)
            });
            this.referenceType = referenceType;
        }

        public transient InvalidReferenceTypeException(int referenceType, String message, Object formatArgs[])
        {
            super(message, formatArgs);
            this.referenceType = referenceType;
        }
    }


    public static int getReferenceType(Reference reference)
    {
        if(reference instanceof StringReference)
            return 0;
        if(reference instanceof TypeReference)
            return 1;
        if(reference instanceof FieldReference)
            return 2;
        if(reference instanceof MethodReference)
            return 3;
        if(reference instanceof MethodProtoReference)
            return 4;
        if(reference instanceof CallSiteReference)
            return 5;
        if(reference instanceof MethodHandleReference)
            return 6;
        else
            throw new IllegalStateException("Invalid reference");
    }

    public static void validateReferenceType(int referenceType)
    {
        if(referenceType < 0 || referenceType > 4)
            throw new InvalidReferenceTypeException(referenceType);
        else
            return;
    }

    private ReferenceType()
    {
    }

    public static final int STRING = 0;
    public static final int TYPE = 1;
    public static final int FIELD = 2;
    public static final int METHOD = 3;
    public static final int METHOD_PROTO = 4;
    public static final int CALL_SITE = 5;
    public static final int METHOD_HANDLE = 6;
    public static final int NONE = 7;
}
