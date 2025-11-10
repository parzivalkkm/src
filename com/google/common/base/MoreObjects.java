// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MoreObjects.java

package com.google.common.base;

import java.util.Arrays;

// Referenced classes of package com.google.common.base:
//            Preconditions

public final class MoreObjects
{
    public static final class ToStringHelper
    {
        private static final class ValueHolder
        {

            String name;
            Object value;
            ValueHolder next;

            private ValueHolder()
            {
            }

        }


        public ToStringHelper omitNullValues()
        {
            omitNullValues = true;
            return this;
        }

        public ToStringHelper add(String name, Object value)
        {
            return addHolder(name, value);
        }

        public ToStringHelper add(String name, boolean value)
        {
            return addHolder(name, String.valueOf(value));
        }

        public ToStringHelper add(String name, char value)
        {
            return addHolder(name, String.valueOf(value));
        }

        public ToStringHelper add(String name, double value)
        {
            return addHolder(name, String.valueOf(value));
        }

        public ToStringHelper add(String name, float value)
        {
            return addHolder(name, String.valueOf(value));
        }

        public ToStringHelper add(String name, int value)
        {
            return addHolder(name, String.valueOf(value));
        }

        public ToStringHelper add(String name, long value)
        {
            return addHolder(name, String.valueOf(value));
        }

        public ToStringHelper addValue(Object value)
        {
            return addHolder(value);
        }

        public ToStringHelper addValue(boolean value)
        {
            return addHolder(String.valueOf(value));
        }

        public ToStringHelper addValue(char value)
        {
            return addHolder(String.valueOf(value));
        }

        public ToStringHelper addValue(double value)
        {
            return addHolder(String.valueOf(value));
        }

        public ToStringHelper addValue(float value)
        {
            return addHolder(String.valueOf(value));
        }

        public ToStringHelper addValue(int value)
        {
            return addHolder(String.valueOf(value));
        }

        public ToStringHelper addValue(long value)
        {
            return addHolder(String.valueOf(value));
        }

        public String toString()
        {
            boolean omitNullValuesSnapshot = omitNullValues;
            String nextSeparator = "";
            StringBuilder builder = (new StringBuilder(32)).append(className).append('{');
            for(ValueHolder valueHolder = holderHead.next; valueHolder != null; valueHolder = valueHolder.next)
            {
                Object value = valueHolder.value;
                if(omitNullValuesSnapshot && value == null)
                    continue;
                builder.append(nextSeparator);
                nextSeparator = ", ";
                if(valueHolder.name != null)
                    builder.append(valueHolder.name).append('=');
                if(value != null && value.getClass().isArray())
                {
                    Object objectArray[] = {
                        value
                    };
                    String arrayString = Arrays.deepToString(objectArray);
                    builder.append(arrayString, 1, arrayString.length() - 1);
                } else
                {
                    builder.append(value);
                }
            }

            return builder.append('}').toString();
        }

        private ValueHolder addHolder()
        {
            ValueHolder valueHolder = new ValueHolder();
            holderTail = holderTail.next = valueHolder;
            return valueHolder;
        }

        private ToStringHelper addHolder(Object value)
        {
            ValueHolder valueHolder = addHolder();
            valueHolder.value = value;
            return this;
        }

        private ToStringHelper addHolder(String name, Object value)
        {
            ValueHolder valueHolder = addHolder();
            valueHolder.value = value;
            valueHolder.name = (String)Preconditions.checkNotNull(name);
            return this;
        }

        private final String className;
        private final ValueHolder holderHead;
        private ValueHolder holderTail;
        private boolean omitNullValues;

        private ToStringHelper(String className)
        {
            holderHead = new ValueHolder();
            holderTail = holderHead;
            omitNullValues = false;
            this.className = (String)Preconditions.checkNotNull(className);
        }

    }


    public static Object firstNonNull(Object first, Object second)
    {
        if(first != null)
            return first;
        if(second != null)
            return second;
        else
            throw new NullPointerException("Both parameters are null");
    }

    public static ToStringHelper toStringHelper(Object self)
    {
        return new ToStringHelper(self.getClass().getSimpleName());
    }

    public static ToStringHelper toStringHelper(Class clazz)
    {
        return new ToStringHelper(clazz.getSimpleName());
    }

    public static ToStringHelper toStringHelper(String className)
    {
        return new ToStringHelper(className);
    }

    private MoreObjects()
    {
    }
}
