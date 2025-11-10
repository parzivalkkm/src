// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Type.java

package org.objectweb.asm;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class Type
{

    private Type(int sort, String valueBuffer, int valueBegin, int valueEnd)
    {
        this.sort = sort;
        this.valueBuffer = valueBuffer;
        this.valueBegin = valueBegin;
        this.valueEnd = valueEnd;
    }

    public static Type getType(String typeDescriptor)
    {
        return getTypeInternal(typeDescriptor, 0, typeDescriptor.length());
    }

    public static Type getType(Class clazz)
    {
        if(clazz.isPrimitive())
        {
            if(clazz == Integer.TYPE)
                return INT_TYPE;
            if(clazz == Void.TYPE)
                return VOID_TYPE;
            if(clazz == Boolean.TYPE)
                return BOOLEAN_TYPE;
            if(clazz == Byte.TYPE)
                return BYTE_TYPE;
            if(clazz == Character.TYPE)
                return CHAR_TYPE;
            if(clazz == Short.TYPE)
                return SHORT_TYPE;
            if(clazz == Double.TYPE)
                return DOUBLE_TYPE;
            if(clazz == Float.TYPE)
                return FLOAT_TYPE;
            if(clazz == Long.TYPE)
                return LONG_TYPE;
            else
                throw new AssertionError();
        } else
        {
            return getType(getDescriptor(clazz));
        }
    }

    public static Type getType(Constructor constructor)
    {
        return getType(getConstructorDescriptor(constructor));
    }

    public static Type getType(Method method)
    {
        return getType(getMethodDescriptor(method));
    }

    public Type getElementType()
    {
        int numDimensions = getDimensions();
        return getTypeInternal(valueBuffer, valueBegin + numDimensions, valueEnd);
    }

    public static Type getObjectType(String internalName)
    {
        return new Type(internalName.charAt(0) != '[' ? 12 : 9, internalName, 0, internalName.length());
    }

    public static Type getMethodType(String methodDescriptor)
    {
        return new Type(11, methodDescriptor, 0, methodDescriptor.length());
    }

    public static transient Type getMethodType(Type returnType, Type argumentTypes[])
    {
        return getType(getMethodDescriptor(returnType, argumentTypes));
    }

    public Type[] getArgumentTypes()
    {
        return getArgumentTypes(getDescriptor());
    }

    public static Type[] getArgumentTypes(String methodDescriptor)
    {
        int numArgumentTypes = 0;
        int currentOffset;
        for(currentOffset = 1; methodDescriptor.charAt(currentOffset) != ')';)
        {
            for(; methodDescriptor.charAt(currentOffset) == '['; currentOffset++);
            if(methodDescriptor.charAt(currentOffset++) == 'L')
            {
                int semiColumnOffset = methodDescriptor.indexOf(';', currentOffset);
                currentOffset = Math.max(currentOffset, semiColumnOffset + 1);
            }
            numArgumentTypes++;
        }

        Type argumentTypes[] = new Type[numArgumentTypes];
        currentOffset = 1;
        int currentArgumentTypeIndex = 0;
        while(methodDescriptor.charAt(currentOffset) != ')') 
        {
            int currentArgumentTypeOffset = currentOffset;
            for(; methodDescriptor.charAt(currentOffset) == '['; currentOffset++);
            if(methodDescriptor.charAt(currentOffset++) == 'L')
            {
                int semiColumnOffset = methodDescriptor.indexOf(';', currentOffset);
                currentOffset = Math.max(currentOffset, semiColumnOffset + 1);
            }
            argumentTypes[currentArgumentTypeIndex++] = getTypeInternal(methodDescriptor, currentArgumentTypeOffset, currentOffset);
        }
        return argumentTypes;
    }

    public static Type[] getArgumentTypes(Method method)
    {
        Class classes[] = method.getParameterTypes();
        Type types[] = new Type[classes.length];
        for(int i = classes.length - 1; i >= 0; i--)
            types[i] = getType(classes[i]);

        return types;
    }

    public Type getReturnType()
    {
        return getReturnType(getDescriptor());
    }

    public static Type getReturnType(String methodDescriptor)
    {
        return getTypeInternal(methodDescriptor, getReturnTypeOffset(methodDescriptor), methodDescriptor.length());
    }

    public static Type getReturnType(Method method)
    {
        return getType(method.getReturnType());
    }

    static int getReturnTypeOffset(String methodDescriptor)
    {
        int currentOffset = 1;
        do
        {
            if(methodDescriptor.charAt(currentOffset) == ')')
                break;
            for(; methodDescriptor.charAt(currentOffset) == '['; currentOffset++);
            if(methodDescriptor.charAt(currentOffset++) == 'L')
            {
                int semiColumnOffset = methodDescriptor.indexOf(';', currentOffset);
                currentOffset = Math.max(currentOffset, semiColumnOffset + 1);
            }
        } while(true);
        return currentOffset + 1;
    }

    private static Type getTypeInternal(String descriptorBuffer, int descriptorBegin, int descriptorEnd)
    {
        switch(descriptorBuffer.charAt(descriptorBegin))
        {
        case 86: // 'V'
            return VOID_TYPE;

        case 90: // 'Z'
            return BOOLEAN_TYPE;

        case 67: // 'C'
            return CHAR_TYPE;

        case 66: // 'B'
            return BYTE_TYPE;

        case 83: // 'S'
            return SHORT_TYPE;

        case 73: // 'I'
            return INT_TYPE;

        case 70: // 'F'
            return FLOAT_TYPE;

        case 74: // 'J'
            return LONG_TYPE;

        case 68: // 'D'
            return DOUBLE_TYPE;

        case 91: // '['
            return new Type(9, descriptorBuffer, descriptorBegin, descriptorEnd);

        case 76: // 'L'
            return new Type(10, descriptorBuffer, descriptorBegin + 1, descriptorEnd - 1);

        case 40: // '('
            return new Type(11, descriptorBuffer, descriptorBegin, descriptorEnd);
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Invalid descriptor: ").append(descriptorBuffer).toString());
    }

    public String getClassName()
    {
        switch(sort)
        {
        case 0: // '\0'
            return "void";

        case 1: // '\001'
            return "boolean";

        case 2: // '\002'
            return "char";

        case 3: // '\003'
            return "byte";

        case 4: // '\004'
            return "short";

        case 5: // '\005'
            return "int";

        case 6: // '\006'
            return "float";

        case 7: // '\007'
            return "long";

        case 8: // '\b'
            return "double";

        case 9: // '\t'
            StringBuilder stringBuilder = new StringBuilder(getElementType().getClassName());
            for(int i = getDimensions(); i > 0; i--)
                stringBuilder.append("[]");

            return stringBuilder.toString();

        case 10: // '\n'
        case 12: // '\f'
            return valueBuffer.substring(valueBegin, valueEnd).replace('/', '.');

        case 11: // '\013'
        default:
            throw new AssertionError();
        }
    }

    public String getInternalName()
    {
        return valueBuffer.substring(valueBegin, valueEnd);
    }

    public static String getInternalName(Class clazz)
    {
        return clazz.getName().replace('.', '/');
    }

    public String getDescriptor()
    {
        if(sort == 10)
            return valueBuffer.substring(valueBegin - 1, valueEnd + 1);
        if(sort == 12)
            return (new StringBuilder()).append('L').append(valueBuffer.substring(valueBegin, valueEnd)).append(';').toString();
        else
            return valueBuffer.substring(valueBegin, valueEnd);
    }

    public static String getDescriptor(Class clazz)
    {
        StringBuilder stringBuilder = new StringBuilder();
        appendDescriptor(clazz, stringBuilder);
        return stringBuilder.toString();
    }

    public static String getConstructorDescriptor(Constructor constructor)
    {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('(');
        Class parameters[] = constructor.getParameterTypes();
        Class aclass[] = parameters;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class parameter = aclass[j];
            appendDescriptor(parameter, stringBuilder);
        }

        return stringBuilder.append(")V").toString();
    }

    public static transient String getMethodDescriptor(Type returnType, Type argumentTypes[])
    {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('(');
        Type atype[] = argumentTypes;
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type argumentType = atype[j];
            argumentType.appendDescriptor(stringBuilder);
        }

        stringBuilder.append(')');
        returnType.appendDescriptor(stringBuilder);
        return stringBuilder.toString();
    }

    public static String getMethodDescriptor(Method method)
    {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('(');
        Class parameters[] = method.getParameterTypes();
        Class aclass[] = parameters;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class parameter = aclass[j];
            appendDescriptor(parameter, stringBuilder);
        }

        stringBuilder.append(')');
        appendDescriptor(method.getReturnType(), stringBuilder);
        return stringBuilder.toString();
    }

    private void appendDescriptor(StringBuilder stringBuilder)
    {
        if(sort == 10)
            stringBuilder.append(valueBuffer, valueBegin - 1, valueEnd + 1);
        else
        if(sort == 12)
            stringBuilder.append('L').append(valueBuffer, valueBegin, valueEnd).append(';');
        else
            stringBuilder.append(valueBuffer, valueBegin, valueEnd);
    }

    private static void appendDescriptor(Class clazz, StringBuilder stringBuilder)
    {
        Class currentClass;
        for(currentClass = clazz; currentClass.isArray(); currentClass = currentClass.getComponentType())
            stringBuilder.append('[');

        if(currentClass.isPrimitive())
        {
            char descriptor;
            if(currentClass == Integer.TYPE)
                descriptor = 'I';
            else
            if(currentClass == Void.TYPE)
                descriptor = 'V';
            else
            if(currentClass == Boolean.TYPE)
                descriptor = 'Z';
            else
            if(currentClass == Byte.TYPE)
                descriptor = 'B';
            else
            if(currentClass == Character.TYPE)
                descriptor = 'C';
            else
            if(currentClass == Short.TYPE)
                descriptor = 'S';
            else
            if(currentClass == Double.TYPE)
                descriptor = 'D';
            else
            if(currentClass == Float.TYPE)
                descriptor = 'F';
            else
            if(currentClass == Long.TYPE)
                descriptor = 'J';
            else
                throw new AssertionError();
            stringBuilder.append(descriptor);
        } else
        {
            stringBuilder.append('L').append(getInternalName(currentClass)).append(';');
        }
    }

    public int getSort()
    {
        return sort != 12 ? sort : 10;
    }

    public int getDimensions()
    {
        int numDimensions;
        for(numDimensions = 1; valueBuffer.charAt(valueBegin + numDimensions) == '['; numDimensions++);
        return numDimensions;
    }

    public int getSize()
    {
        switch(sort)
        {
        case 0: // '\0'
            return 0;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 9: // '\t'
        case 10: // '\n'
        case 12: // '\f'
            return 1;

        case 7: // '\007'
        case 8: // '\b'
            return 2;

        case 11: // '\013'
        default:
            throw new AssertionError();
        }
    }

    public int getArgumentsAndReturnSizes()
    {
        return getArgumentsAndReturnSizes(getDescriptor());
    }

    public static int getArgumentsAndReturnSizes(String methodDescriptor)
    {
        int argumentsSize = 1;
        int currentOffset = 1;
        int currentChar;
        for(currentChar = methodDescriptor.charAt(currentOffset); currentChar != 41; currentChar = methodDescriptor.charAt(currentOffset))
        {
            if(currentChar == 74 || currentChar == 68)
            {
                currentOffset++;
                argumentsSize += 2;
                continue;
            }
            for(; methodDescriptor.charAt(currentOffset) == '['; currentOffset++);
            if(methodDescriptor.charAt(currentOffset++) == 'L')
            {
                int semiColumnOffset = methodDescriptor.indexOf(';', currentOffset);
                currentOffset = Math.max(currentOffset, semiColumnOffset + 1);
            }
            argumentsSize++;
        }

        currentChar = methodDescriptor.charAt(currentOffset + 1);
        if(currentChar == 86)
        {
            return argumentsSize << 2;
        } else
        {
            int returnSize = currentChar != 74 && currentChar != 68 ? 1 : 2;
            return argumentsSize << 2 | returnSize;
        }
    }

    public int getOpcode(int opcode)
    {
        if(opcode == 46 || opcode == 79)
        {
            switch(sort)
            {
            case 1: // '\001'
            case 3: // '\003'
                return opcode + 5;

            case 2: // '\002'
                return opcode + 6;

            case 4: // '\004'
                return opcode + 7;

            case 5: // '\005'
                return opcode;

            case 6: // '\006'
                return opcode + 2;

            case 7: // '\007'
                return opcode + 1;

            case 8: // '\b'
                return opcode + 3;

            case 9: // '\t'
            case 10: // '\n'
            case 12: // '\f'
                return opcode + 4;

            case 0: // '\0'
            case 11: // '\013'
                throw new UnsupportedOperationException();
            }
            throw new AssertionError();
        }
        switch(sort)
        {
        case 0: // '\0'
            if(opcode != 172)
                throw new UnsupportedOperationException();
            else
                return 177;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
            return opcode;

        case 6: // '\006'
            return opcode + 2;

        case 7: // '\007'
            return opcode + 1;

        case 8: // '\b'
            return opcode + 3;

        case 9: // '\t'
        case 10: // '\n'
        case 12: // '\f'
            if(opcode != 21 && opcode != 54 && opcode != 172)
                throw new UnsupportedOperationException();
            else
                return opcode + 4;

        case 11: // '\013'
            throw new UnsupportedOperationException();
        }
        throw new AssertionError();
    }

    public boolean equals(Object object)
    {
        if(this == object)
            return true;
        if(!(object instanceof Type))
            return false;
        Type other = (Type)object;
        if((sort != 12 ? sort : 10) != (other.sort != 12 ? other.sort : 10))
            return false;
        int begin = valueBegin;
        int end = valueEnd;
        int otherBegin = other.valueBegin;
        int otherEnd = other.valueEnd;
        if(end - begin != otherEnd - otherBegin)
            return false;
        int i = begin;
        for(int j = otherBegin; i < end; j++)
        {
            if(valueBuffer.charAt(i) != other.valueBuffer.charAt(j))
                return false;
            i++;
        }

        return true;
    }

    public int hashCode()
    {
        int hashCode = 13 * (sort != 12 ? sort : 10);
        if(sort >= 9)
        {
            int i = valueBegin;
            for(int end = valueEnd; i < end; i++)
                hashCode = 17 * (hashCode + valueBuffer.charAt(i));

        }
        return hashCode;
    }

    public String toString()
    {
        return getDescriptor();
    }

    public static final int VOID = 0;
    public static final int BOOLEAN = 1;
    public static final int CHAR = 2;
    public static final int BYTE = 3;
    public static final int SHORT = 4;
    public static final int INT = 5;
    public static final int FLOAT = 6;
    public static final int LONG = 7;
    public static final int DOUBLE = 8;
    public static final int ARRAY = 9;
    public static final int OBJECT = 10;
    public static final int METHOD = 11;
    private static final int INTERNAL = 12;
    private static final String PRIMITIVE_DESCRIPTORS = "VZCBSIFJD";
    public static final Type VOID_TYPE = new Type(0, "VZCBSIFJD", 0, 1);
    public static final Type BOOLEAN_TYPE = new Type(1, "VZCBSIFJD", 1, 2);
    public static final Type CHAR_TYPE = new Type(2, "VZCBSIFJD", 2, 3);
    public static final Type BYTE_TYPE = new Type(3, "VZCBSIFJD", 3, 4);
    public static final Type SHORT_TYPE = new Type(4, "VZCBSIFJD", 4, 5);
    public static final Type INT_TYPE = new Type(5, "VZCBSIFJD", 5, 6);
    public static final Type FLOAT_TYPE = new Type(6, "VZCBSIFJD", 6, 7);
    public static final Type LONG_TYPE = new Type(7, "VZCBSIFJD", 7, 8);
    public static final Type DOUBLE_TYPE = new Type(8, "VZCBSIFJD", 8, 9);
    private final int sort;
    private final String valueBuffer;
    private final int valueBegin;
    private final int valueEnd;

}
