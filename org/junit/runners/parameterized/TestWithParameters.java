// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestWithParameters.java

package org.junit.runners.parameterized;

import java.util.*;
import org.junit.runners.model.TestClass;

public class TestWithParameters
{

    public TestWithParameters(String name, TestClass testClass, List parameters)
    {
        notNull(name, "The name is missing.");
        notNull(testClass, "The test class is missing.");
        notNull(parameters, "The parameters are missing.");
        this.name = name;
        this.testClass = testClass;
        this.parameters = Collections.unmodifiableList(new ArrayList(parameters));
    }

    public String getName()
    {
        return name;
    }

    public TestClass getTestClass()
    {
        return testClass;
    }

    public List getParameters()
    {
        return parameters;
    }

    public int hashCode()
    {
        int prime = 14747;
        int result = prime + name.hashCode();
        result = prime * result + testClass.hashCode();
        return prime * result + parameters.hashCode();
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
        {
            return false;
        } else
        {
            TestWithParameters other = (TestWithParameters)obj;
            return name.equals(other.name) && parameters.equals(other.parameters) && testClass.equals(other.testClass);
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append(testClass.getName()).append(" '").append(name).append("' with parameters ").append(parameters).toString();
    }

    private static void notNull(Object value, String message)
    {
        if(value == null)
            throw new NullPointerException(message);
        else
            return;
    }

    private final String name;
    private final TestClass testClass;
    private final List parameters;
}
