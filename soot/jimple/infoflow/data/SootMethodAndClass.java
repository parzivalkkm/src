// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootMethodAndClass.java

package soot.jimple.infoflow.data;

import java.util.*;
import soot.*;

// Referenced classes of package soot.jimple.infoflow.data:
//            AbstractMethodAndClass

public class SootMethodAndClass extends AbstractMethodAndClass
{

    public SootMethodAndClass(String methodName, String className, String returnType, List parameters)
    {
        super(methodName, className, returnType, parameters);
        hashCode = 0;
    }

    public SootMethodAndClass(String methodName, String className, String returnType, String parameters)
    {
        super(methodName, className, returnType, parameterFromString(parameters));
        hashCode = 0;
    }

    private static List parameterFromString(String parameters)
    {
        if(parameters != null && !parameters.isEmpty())
            return Arrays.asList(parameters.split(","));
        else
            return new ArrayList();
    }

    public SootMethodAndClass(SootMethod sm)
    {
        super(sm.getName(), sm.getDeclaringClass().getName(), sm.getReturnType().toString(), parameterFromMethod(sm));
        hashCode = 0;
    }

    private static List parameterFromMethod(SootMethod sm)
    {
        ArrayList parameters = new ArrayList();
        Type p;
        for(Iterator iterator = sm.getParameterTypes().iterator(); iterator.hasNext(); parameters.add(p.toString()))
            p = (Type)iterator.next();

        return parameters;
    }

    public SootMethodAndClass(SootMethodAndClass methodAndClass)
    {
        super(methodAndClass.methodName, methodAndClass.className, methodAndClass.returnType, new ArrayList(methodAndClass.parameters));
        hashCode = 0;
    }

    public boolean equals(Object another)
    {
        if(super.equals(another))
            return true;
        if(!(another instanceof SootMethodAndClass))
            return false;
        SootMethodAndClass otherMethod = (SootMethodAndClass)another;
        if(!methodName.equals(otherMethod.methodName))
            return false;
        if(!parameters.equals(otherMethod.parameters))
            return false;
        return className.equals(otherMethod.className);
    }

    public int hashCode()
    {
        if(hashCode == 0)
            hashCode = methodName.hashCode() + className.hashCode() * 5;
        return hashCode + parameters.hashCode() * 7;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(className);
        sb.append(": ");
        sb.append(returnType);
        sb.append(" ");
        sb.append(methodName);
        sb.append("(");
        boolean isFirst = true;
        for(Iterator iterator = parameters.iterator(); iterator.hasNext();)
        {
            String param = (String)iterator.next();
            if(!isFirst)
                sb.append(",");
            sb.append(param);
            isFirst = false;
        }

        sb.append(")>");
        return sb.toString();
    }

    private int hashCode;
}
