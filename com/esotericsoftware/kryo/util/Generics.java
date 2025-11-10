// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Generics.java

package com.esotericsoftware.kryo.util;

import java.lang.reflect.*;
import java.util.ArrayList;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            GenericsUtil, Util, IntArray

public interface Generics
{
    public static class GenericType
    {

        private void initialize(Class fromClass, Class toClass, Type context)
        {
            if(context instanceof ParameterizedType)
            {
                ParameterizedType paramType = (ParameterizedType)context;
                Class rawType = (Class)paramType.getRawType();
                type = rawType;
                Type actualArgs[] = paramType.getActualTypeArguments();
                int n = actualArgs.length;
                arguments = new GenericType[n];
                for(int i = 0; i < n; i++)
                    arguments[i] = new GenericType(fromClass, toClass, actualArgs[i]);

            } else
            if(context instanceof GenericArrayType)
            {
                int dimensions = 1;
                do
                {
                    context = ((GenericArrayType)context).getGenericComponentType();
                    if(!(context instanceof GenericArrayType))
                        break;
                    dimensions++;
                } while(true);
                initialize(fromClass, toClass, context);
                Type componentType = GenericsUtil.resolveType(fromClass, toClass, context);
                if(componentType instanceof Class)
                    if(dimensions == 1)
                        type = Array.newInstance((Class)componentType, 0).getClass();
                    else
                        type = Array.newInstance((Class)componentType, new int[dimensions]).getClass();
            } else
            {
                type = GenericsUtil.resolveType(fromClass, toClass, context);
            }
        }

        public Class resolve(Generics generics)
        {
            if(type instanceof Class)
                return (Class)type;
            else
                return generics.resolveTypeVariable((TypeVariable)type);
        }

        public Type getType()
        {
            return type;
        }

        public GenericType[] getTypeParameters()
        {
            return arguments;
        }

        public String toString()
        {
            StringBuilder buffer = new StringBuilder(32);
            boolean array = false;
            if(type instanceof Class)
            {
                Class c = (Class)type;
                array = c.isArray();
                buffer.append((array ? Util.getElementClass(c) : c).getSimpleName());
                if(arguments != null)
                {
                    buffer.append('<');
                    int i = 0;
                    for(int n = arguments.length; i < n; i++)
                    {
                        if(i > 0)
                            buffer.append(", ");
                        buffer.append(arguments[i].toString());
                    }

                    buffer.append('>');
                }
            } else
            {
                buffer.append(type.toString());
            }
            if(array)
            {
                int i = 0;
                for(int n = Util.getDimensionCount((Class)type); i < n; i++)
                    buffer.append("[]");

            }
            return buffer.toString();
        }

        Type type;
        GenericType arguments[];

        public GenericType(Class fromClass, Class toClass, Type context)
        {
            initialize(fromClass, toClass, context);
        }
    }

    public static class GenericsHierarchy
    {

        public String toString()
        {
            StringBuilder buffer = new StringBuilder();
            buffer.append("[");
            int counts[] = this.counts;
            TypeVariable parameters[] = this.parameters;
            int i = 0;
            int p = 0;
            for(int n = counts.length; i < n; i++)
            {
                int count = counts[i];
                for(int nn = p + count; p < nn; p++)
                {
                    if(buffer.length() > 1)
                        buffer.append(", ");
                    GenericDeclaration declaration = parameters[p].getGenericDeclaration();
                    if(declaration instanceof Class)
                        buffer.append(((Class)declaration).getSimpleName());
                    else
                        buffer.append(declaration);
                    buffer.append('<');
                    buffer.append(parameters[p].getName());
                    buffer.append('>');
                }

            }

            buffer.append("]");
            return buffer.toString();
        }

        final int total;
        final int rootTotal;
        final int counts[];
        final TypeVariable parameters[];

        public GenericsHierarchy(Class type)
        {
            IntArray counts = new IntArray();
            ArrayList parameters = new ArrayList();
            int total = 0;
            Class current = type;
            do
            {
                TypeVariable params[] = current.getTypeParameters();
                int i = 0;
                for(int n = params.length; i < n; i++)
                {
                    TypeVariable param = params[i];
                    parameters.add(param);
                    counts.add(1);
                    Class currentSuper = current;
                    do
                    {
                        Type genericSuper = currentSuper.getGenericSuperclass();
                        currentSuper = currentSuper.getSuperclass();
                        if(!(genericSuper instanceof ParameterizedType))
                            break;
                        TypeVariable superParams[] = currentSuper.getTypeParameters();
                        Type superArgs[] = ((ParameterizedType)genericSuper).getActualTypeArguments();
                        int ii = 0;
                        int nn = superArgs.length;
                        while(ii < nn) 
                        {
                            Type superArg = superArgs[ii];
                            if(superArg == param)
                            {
                                param = superParams[ii];
                                parameters.add(param);
                                counts.incr(counts.size - 1, 1);
                            }
                            ii++;
                        }
                    } while(true);
                    total += counts.peek();
                }

                current = current.getSuperclass();
            } while(current != null);
            this.total = total;
            rootTotal = type.getTypeParameters().length;
            this.counts = counts.toArray();
            this.parameters = (TypeVariable[])parameters.toArray(new TypeVariable[parameters.size()]);
        }
    }


    public abstract void pushGenericType(GenericType generictype);

    public abstract void popGenericType();

    public abstract GenericType[] nextGenericTypes();

    public abstract Class nextGenericClass();

    public abstract int pushTypeVariables(GenericsHierarchy genericshierarchy, GenericType agenerictype[]);

    public abstract void popTypeVariables(int i);

    public abstract Class resolveTypeVariable(TypeVariable typevariable);

    public abstract int getGenericTypesSize();
}
