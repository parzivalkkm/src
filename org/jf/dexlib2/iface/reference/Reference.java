// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Reference.java

package org.jf.dexlib2.iface.reference;


public interface Reference
{
    public static class InvalidReferenceException extends Exception
    {

        public String getInvalidReferenceRepresentation()
        {
            return invalidReferenceRepresentation;
        }

        private final String invalidReferenceRepresentation;

        public InvalidReferenceException(String invalidReferenceRepresentation)
        {
            super("Invalid reference");
            this.invalidReferenceRepresentation = invalidReferenceRepresentation;
        }

        public InvalidReferenceException(String invalidReferenceRepresentation, String msg)
        {
            super(msg);
            this.invalidReferenceRepresentation = invalidReferenceRepresentation;
        }

        public InvalidReferenceException(String invalidReferenceRepresentation, String s, Throwable throwable)
        {
            super(s, throwable);
            this.invalidReferenceRepresentation = invalidReferenceRepresentation;
        }

        public InvalidReferenceException(String invalidReferenceRepresentation, Throwable throwable)
        {
            super(throwable);
            this.invalidReferenceRepresentation = invalidReferenceRepresentation;
        }
    }


    public abstract void validateReference()
        throws InvalidReferenceException;
}
