// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Description.java

package org.junit.runner;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Description
    implements Serializable
{

    public static transient Description createSuiteDescription(String name, Annotation annotations[])
    {
        return new Description(null, name, annotations);
    }

    public static transient Description createSuiteDescription(String name, Serializable uniqueId, Annotation annotations[])
    {
        return new Description(null, name, uniqueId, annotations);
    }

    public static transient Description createTestDescription(String className, String name, Annotation annotations[])
    {
        return new Description(null, formatDisplayName(name, className), annotations);
    }

    public static transient Description createTestDescription(Class clazz, String name, Annotation annotations[])
    {
        return new Description(clazz, formatDisplayName(name, clazz.getName()), annotations);
    }

    public static Description createTestDescription(Class clazz, String name)
    {
        return new Description(clazz, formatDisplayName(name, clazz.getName()), new Annotation[0]);
    }

    public static Description createTestDescription(String className, String name, Serializable uniqueId)
    {
        return new Description(null, formatDisplayName(name, className), uniqueId, new Annotation[0]);
    }

    private static String formatDisplayName(String name, String className)
    {
        return String.format("%s(%s)", new Object[] {
            name, className
        });
    }

    public static Description createSuiteDescription(Class testClass)
    {
        return new Description(testClass, testClass.getName(), testClass.getAnnotations());
    }

    private transient Description(Class clazz, String displayName, Annotation annotations[])
    {
        this(clazz, displayName, ((Serializable) (displayName)), annotations);
    }

    private transient Description(Class testClass, String displayName, Serializable uniqueId, Annotation annotations[])
    {
        fChildren = new ConcurrentLinkedQueue();
        if(displayName == null || displayName.length() == 0)
            throw new IllegalArgumentException("The display name must not be empty.");
        if(uniqueId == null)
        {
            throw new IllegalArgumentException("The unique id must not be null.");
        } else
        {
            fTestClass = testClass;
            fDisplayName = displayName;
            fUniqueId = uniqueId;
            fAnnotations = annotations;
            return;
        }
    }

    public String getDisplayName()
    {
        return fDisplayName;
    }

    public void addChild(Description description)
    {
        fChildren.add(description);
    }

    public ArrayList getChildren()
    {
        return new ArrayList(fChildren);
    }

    public boolean isSuite()
    {
        return !isTest();
    }

    public boolean isTest()
    {
        return fChildren.isEmpty();
    }

    public int testCount()
    {
        if(isTest())
            return 1;
        int result = 0;
        for(Iterator i$ = fChildren.iterator(); i$.hasNext();)
        {
            Description child = (Description)i$.next();
            result += child.testCount();
        }

        return result;
    }

    public int hashCode()
    {
        return fUniqueId.hashCode();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof Description))
        {
            return false;
        } else
        {
            Description d = (Description)obj;
            return fUniqueId.equals(d.fUniqueId);
        }
    }

    public String toString()
    {
        return getDisplayName();
    }

    public boolean isEmpty()
    {
        return equals(EMPTY);
    }

    public Description childlessCopy()
    {
        return new Description(fTestClass, fDisplayName, fAnnotations);
    }

    public Annotation getAnnotation(Class annotationType)
    {
        Annotation arr$[] = fAnnotations;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Annotation each = arr$[i$];
            if(each.annotationType().equals(annotationType))
                return (Annotation)annotationType.cast(each);
        }

        return null;
    }

    public Collection getAnnotations()
    {
        return Arrays.asList(fAnnotations);
    }

    public Class getTestClass()
    {
        if(fTestClass != null)
            return fTestClass;
        String name = getClassName();
        if(name == null)
            return null;
        try
        {
            fTestClass = Class.forName(name, false, getClass().getClassLoader());
            return fTestClass;
        }
        catch(ClassNotFoundException e)
        {
            return null;
        }
    }

    public String getClassName()
    {
        return fTestClass == null ? methodAndClassNamePatternGroupOrDefault(2, toString()) : fTestClass.getName();
    }

    public String getMethodName()
    {
        return methodAndClassNamePatternGroupOrDefault(1, null);
    }

    private String methodAndClassNamePatternGroupOrDefault(int group, String defaultString)
    {
        Matcher matcher = METHOD_AND_CLASS_NAME_PATTERN.matcher(toString());
        return matcher.matches() ? matcher.group(group) : defaultString;
    }

    private static final long serialVersionUID = 1L;
    private static final Pattern METHOD_AND_CLASS_NAME_PATTERN = Pattern.compile("([\\s\\S]*)\\((.*)\\)");
    public static final Description EMPTY = new Description(null, "No Tests", new Annotation[0]);
    public static final Description TEST_MECHANISM = new Description(null, "Test mechanism", new Annotation[0]);
    private final Collection fChildren;
    private final String fDisplayName;
    private final Serializable fUniqueId;
    private final Annotation fAnnotations[];
    private volatile Class fTestClass;

}
