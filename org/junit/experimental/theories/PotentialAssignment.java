// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PotentialAssignment.java

package org.junit.experimental.theories;


public abstract class PotentialAssignment
{
    public static class CouldNotGenerateValueException extends Exception
    {

        private static final long serialVersionUID = 1L;

        public CouldNotGenerateValueException()
        {
        }

        public CouldNotGenerateValueException(Throwable e)
        {
            super(e);
        }
    }


    public PotentialAssignment()
    {
    }

    public static PotentialAssignment forValue(String name, Object value)
    {
        return new PotentialAssignment(value, name) {

            public Object getValue()
            {
                return value;
            }

            public String toString()
            {
                return String.format("[%s]", new Object[] {
                    value
                });
            }

            public String getDescription()
            {
                String valueString;
                if(value == null)
                    valueString = "null";
                else
                    try
                    {
                        valueString = String.format("\"%s\"", new Object[] {
                            value
                        });
                    }
                    catch(Throwable e)
                    {
                        valueString = String.format("[toString() threw %s: %s]", new Object[] {
                            e.getClass().getSimpleName(), e.getMessage()
                        });
                    }
                return String.format("%s <from %s>", new Object[] {
                    valueString, name
                });
            }

            final Object val$value;
            final String val$name;

            
            {
                value = obj;
                name = s;
                super();
            }
        }
;
    }

    public abstract Object getValue()
        throws CouldNotGenerateValueException;

    public abstract String getDescription()
        throws CouldNotGenerateValueException;
}
