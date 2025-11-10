// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMethodAndClass.java

package soot.jimple.infoflow.data;

import java.util.List;

public abstract class AbstractMethodAndClass
{

    public AbstractMethodAndClass(String methodName, String className, String returnType, List parameters)
    {
        subSignature = null;
        signature = null;
        this.methodName = methodName;
        this.className = className;
        this.returnType = returnType;
        this.parameters = parameters;
    }

    public String getMethodName()
    {
        return methodName;
    }

    public String getClassName()
    {
        return className;
    }

    public String getReturnType()
    {
        return returnType;
    }

    public List getParameters()
    {
        return parameters;
    }

    public String getSubSignature()
    {
        if(subSignature != null)
            return subSignature;
        StringBuilder sb = new StringBuilder(10 + returnType.length() + methodName.length() + parameters.size() * 30);
        if(!returnType.isEmpty())
        {
            sb.append(returnType);
            sb.append(" ");
        }
        sb.append(methodName);
        sb.append("(");
        for(int i = 0; i < parameters.size(); i++)
        {
            if(i > 0)
                sb.append(",");
            sb.append(((String)parameters.get(i)).trim());
        }

        sb.append(")");
        subSignature = sb.toString();
        return subSignature;
    }

    public String getSignature()
    {
        if(signature != null)
            return signature;
        StringBuilder sb = new StringBuilder(10 + className.length() + returnType.length() + methodName.length() + parameters.size() * 30);
        sb.append("<");
        sb.append(className);
        sb.append(": ");
        if(!returnType.isEmpty())
        {
            sb.append(returnType);
            sb.append(" ");
        }
        sb.append(methodName);
        sb.append("(");
        for(int i = 0; i < parameters.size(); i++)
        {
            if(i > 0)
                sb.append(",");
            sb.append(((String)parameters.get(i)).trim());
        }

        sb.append(")>");
        signature = sb.toString();
        return signature;
    }

    protected final String methodName;
    protected final String className;
    protected final String returnType;
    protected final List parameters;
    private String subSignature;
    private String signature;
}
