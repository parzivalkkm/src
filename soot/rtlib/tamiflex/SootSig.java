// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootSig.java

package soot.rtlib.tamiflex;

import java.lang.reflect.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SootSig
{

    public SootSig()
    {
    }

    public static String sootSignature(Constructor c)
    {
        String res = (String)constrCache.get(c);
        if(res == null)
        {
            String paramTypes[] = classesToTypeNames(c.getParameterTypes());
            res = sootSignature(c.getDeclaringClass().getName(), "void", "<init>", paramTypes);
            constrCache.put(c, res);
        }
        return res;
    }

    public static String sootSignature(Object receiver, Method m)
    {
        Class receiverClass = Modifier.isStatic(m.getModifiers()) ? m.getDeclaringClass() : receiver.getClass();
        try
        {
            Method resolved = null;
            Class c = receiverClass;
            do
                try
                {
                    resolved = c.getDeclaredMethod(m.getName(), m.getParameterTypes());
                }
                catch(NoSuchMethodException e)
                {
                    c = c.getSuperclass();
                }
            while(resolved == null && c != null);
            if(resolved == null)
            {
                Error error = new Error((new StringBuilder()).append("Method not found : ").append(m).append(" in class ").append(receiverClass).append(" and super classes.").toString());
                logger.error(error.getMessage(), error);
            }
            String res = (String)methodCache.get(resolved);
            if(res == null)
            {
                String paramTypes[] = classesToTypeNames(resolved.getParameterTypes());
                res = sootSignature(resolved.getDeclaringClass().getName(), getTypeName(resolved.getReturnType()), resolved.getName(), paramTypes);
                methodCache.put(resolved, res);
            }
            return res;
        }
        catch(Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    private static String[] classesToTypeNames(Class params[])
    {
        String paramTypes[] = new String[params.length];
        int i = 0;
        Class aclass[] = params;
        int j = aclass.length;
        for(int k = 0; k < j; k++)
        {
            Class type = aclass[k];
            paramTypes[i] = getTypeName(type);
            i++;
        }

        return paramTypes;
    }

    private static String getTypeName(Class type)
    {
        if(type.isArray())
            try
            {
                Class cl = type;
                int dimensions = 0;
                for(; cl.isArray(); cl = cl.getComponentType())
                    dimensions++;

                StringBuilder sb = new StringBuilder();
                sb.append(cl.getName());
                for(int i = 0; i < dimensions; i++)
                    sb.append("[]");

                return sb.toString();
            }
            catch(Throwable throwable) { }
        return type.getName();
    }

    private static transient String sootSignature(String declaringClass, String returnType, String name, String paramTypes[])
    {
        StringBuilder b = new StringBuilder();
        b.append('<');
        b.append(declaringClass);
        b.append(": ");
        b.append(returnType);
        b.append(' ');
        b.append(name);
        b.append('(');
        int i = 0;
        String as[] = paramTypes;
        int j = as.length;
        for(int k = 0; k < j; k++)
        {
            String type = as[k];
            i++;
            b.append(type);
            if(i < paramTypes.length)
                b.append(',');
        }

        b.append(")>");
        return b.toString();
    }

    public static String sootSignature(Field f)
    {
        StringBuilder b = new StringBuilder();
        b.append('<');
        b.append(getTypeName(f.getDeclaringClass()));
        b.append(": ");
        b.append(getTypeName(f.getType()));
        b.append(' ');
        b.append(f.getName());
        b.append('>');
        return b.toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/rtlib/tamiflex/SootSig);
    private static Map constrCache = new ConcurrentHashMap();
    private static Map methodCache = new ConcurrentHashMap();

}
