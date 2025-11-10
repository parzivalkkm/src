// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassMethodSummaries.java

package soot.jimple.infoflow.methodSummary.data.summary;

import java.util.HashSet;
import java.util.Set;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.summary:
//            MethodSummaries

public class ClassMethodSummaries
{

    public ClassMethodSummaries(String className)
    {
        interfaces = new HashSet();
        isInterface = null;
        isExclusiveForClass = true;
        this.className = className;
        methodSummaries = new MethodSummaries();
    }

    public ClassMethodSummaries(String className, MethodSummaries methodSummaries)
    {
        interfaces = new HashSet();
        isInterface = null;
        isExclusiveForClass = true;
        this.className = className;
        this.methodSummaries = methodSummaries;
    }

    public String getClassName()
    {
        return className;
    }

    public MethodSummaries getMethodSummaries()
    {
        return methodSummaries;
    }

    public boolean isEmpty()
    {
        return (methodSummaries == null || methodSummaries.isEmpty()) && !hasInterfaces() && !hasSuperclass() && isInterface == null;
    }

    public ClassMethodSummaries filterForMethod(String signature)
    {
        if(isEmpty())
        {
            return null;
        } else
        {
            MethodSummaries summaries = methodSummaries.filterForMethod(signature);
            return summaries != null ? new ClassMethodSummaries(className, summaries) : null;
        }
    }

    public boolean merge(MethodSummaries toMerge)
    {
        return methodSummaries.merge(toMerge);
    }

    public void validate()
    {
        if(className == null || className.isEmpty())
        {
            throw new RuntimeException("No class name given");
        } else
        {
            methodSummaries.validate();
            return;
        }
    }

    public boolean merge(ClassMethodSummaries methodFlows)
    {
        if(methodFlows == null || methodFlows.isEmpty())
            return false;
        String otherClassName = methodFlows.getClassName();
        if(otherClassName == null && className != null)
            throw new RuntimeException("Class name mismatch");
        if(otherClassName != null && className == null)
            throw new RuntimeException("Class name mismatch");
        if(otherClassName != null && !otherClassName.equals(className))
            throw new RuntimeException("Class name mismatch");
        if(hasSuperclass() && methodFlows.hasSuperclass() && !superClass.equals(methodFlows.getSuperClass()))
            throw new RuntimeException("Class name mismatch");
        boolean hasNewData = false;
        if(methodFlows.hasSuperclass() && !hasSuperclass())
        {
            setSuperClass(methodFlows.getSuperClass());
            hasNewData = true;
        }
        if(methodSummaries.merge(methodFlows.getMethodSummaries()))
            hasNewData = true;
        if(methodFlows.hasInterfaces() && interfaces.addAll(methodFlows.getInterfaces()))
            hasNewData = true;
        if(isInterface == null && methodFlows.isInterface != null)
            isInterface = methodFlows.isInterface;
        return hasNewData;
    }

    public boolean hasClears()
    {
        return methodSummaries.hasClears();
    }

    public Set getAllClears()
    {
        return methodSummaries.getAllClears();
    }

    public int getFlowCount()
    {
        return methodSummaries.getFlowCount();
    }

    public boolean isExclusiveForClass()
    {
        return isExclusiveForClass;
    }

    public void setExclusiveForClass(boolean isExclusiveForClass)
    {
        this.isExclusiveForClass = isExclusiveForClass;
    }

    public Set getInterfaces()
    {
        return interfaces;
    }

    public void addInterface(String className)
    {
        interfaces.add(className);
    }

    public boolean hasInterfaces()
    {
        return interfaces != null && !interfaces.isEmpty();
    }

    public boolean hasSuperclass()
    {
        return superClass != null && !superClass.isEmpty();
    }

    public String toString()
    {
        return String.format("Summaries for %s", new Object[] {
            className
        });
    }

    public String getSuperClass()
    {
        return superClass;
    }

    public void setSuperClass(String superClass)
    {
        this.superClass = superClass;
    }

    public boolean isInterface()
    {
        return isInterface != null && isInterface.booleanValue();
    }

    public boolean hasInterfaceInfo()
    {
        return isInterface != null;
    }

    public void setInterface(boolean isInterface)
    {
        this.isInterface = Boolean.valueOf(isInterface);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (className != null ? className.hashCode() : 0);
        result = 31 * result + (interfaces != null ? interfaces.hashCode() : 0);
        result = 31 * result + (isExclusiveForClass ? 1231 : '\u04D5');
        result = 31 * result + (isInterface != null ? isInterface.hashCode() : 0);
        result = 31 * result + (methodSummaries != null ? methodSummaries.hashCode() : 0);
        result = 31 * result + (superClass != null ? superClass.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        ClassMethodSummaries other = (ClassMethodSummaries)obj;
        if(className == null)
        {
            if(other.className != null)
                return false;
        } else
        if(!className.equals(other.className))
            return false;
        if(interfaces == null)
        {
            if(other.interfaces != null)
                return false;
        } else
        if(!interfaces.equals(other.interfaces))
            return false;
        if(isExclusiveForClass != other.isExclusiveForClass)
            return false;
        if(isInterface == null)
        {
            if(other.isInterface != null)
                return false;
        } else
        if(!isInterface.equals(other.isInterface))
            return false;
        if(methodSummaries == null)
        {
            if(other.methodSummaries != null)
                return false;
        } else
        if(!methodSummaries.equals(other.methodSummaries))
            return false;
        if(superClass == null)
        {
            if(other.superClass != null)
                return false;
        } else
        if(!superClass.equals(other.superClass))
            return false;
        return true;
    }

    private final String className;
    private final MethodSummaries methodSummaries;
    private final Set interfaces;
    private String superClass;
    private Boolean isInterface;
    private boolean isExclusiveForClass;
}
