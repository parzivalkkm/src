// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodHandleType.java

package org.jf.dexlib2;

import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import org.jf.util.ExceptionWithContext;

public class MethodHandleType
{
    public static class InvalidMethodHandleTypeException extends ExceptionWithContext
    {

        public int getMethodHandleType()
        {
            return methodHandleType;
        }

        private final int methodHandleType;

        public InvalidMethodHandleTypeException(int methodHandleType)
        {
            super("Invalid method handle type: %d", new Object[] {
                Integer.valueOf(methodHandleType)
            });
            this.methodHandleType = methodHandleType;
        }

        public transient InvalidMethodHandleTypeException(int methodHandleType, String message, Object formatArgs[])
        {
            super(message, formatArgs);
            this.methodHandleType = methodHandleType;
        }
    }


    public MethodHandleType()
    {
    }

    public static String toString(int methodHandleType)
    {
        String val = (String)methodHandleTypeNames.get(Integer.valueOf(methodHandleType));
        if(val == null)
            throw new InvalidMethodHandleTypeException(methodHandleType);
        else
            return val;
    }

    public static int getMethodHandleType(String methodHandleType)
    {
        Integer ret = (Integer)methodHandleTypeNames.inverse().get(methodHandleType);
        if(ret == null)
            throw new ExceptionWithContext("Invalid method handle type: %s", new Object[] {
                methodHandleType
            });
        else
            return ret.intValue();
    }

    public static final int STATIC_PUT = 0;
    public static final int STATIC_GET = 1;
    public static final int INSTANCE_PUT = 2;
    public static final int INSTANCE_GET = 3;
    public static final int INVOKE_STATIC = 4;
    public static final int INVOKE_INSTANCE = 5;
    public static final int INVOKE_CONSTRUCTOR = 6;
    public static final int INVOKE_DIRECT = 7;
    public static final int INVOKE_INTERFACE = 8;
    private static final BiMap methodHandleTypeNames = (new com.google.common.collect.ImmutableBiMap.Builder()).put(Integer.valueOf(0), "static-put").put(Integer.valueOf(1), "static-get").put(Integer.valueOf(2), "instance-put").put(Integer.valueOf(3), "instance-get").put(Integer.valueOf(4), "invoke-static").put(Integer.valueOf(5), "invoke-instance").put(Integer.valueOf(6), "invoke-constructor").put(Integer.valueOf(7), "invoke-direct").put(Integer.valueOf(8), "invoke-interface").build();

}
