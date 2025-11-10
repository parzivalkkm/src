// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackagingDataCalculator.java

package ch.qos.logback.classic.spi;

import java.net.URL;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.HashMap;

// Referenced classes of package ch.qos.logback.classic.spi:
//            IThrowableProxy, STEUtil, StackTraceElementProxy, ClassPackagingData

public class PackagingDataCalculator
{

    public PackagingDataCalculator()
    {
        cache = new HashMap();
    }

    public void calculate(IThrowableProxy tp)
    {
        for(; tp != null; tp = tp.getCause())
        {
            populateFrames(tp.getStackTraceElementProxyArray());
            IThrowableProxy suppressed[] = tp.getSuppressed();
            if(suppressed == null)
                continue;
            IThrowableProxy aithrowableproxy[] = suppressed;
            int i = aithrowableproxy.length;
            for(int j = 0; j < i; j++)
            {
                IThrowableProxy current = aithrowableproxy[j];
                populateFrames(current.getStackTraceElementProxyArray());
            }

        }

    }

    void populateFrames(StackTraceElementProxy stepArray[])
    {
        Throwable t = new Throwable("local stack reference");
        StackTraceElement localSTEArray[] = t.getStackTrace();
        int commonFrames = STEUtil.findNumberOfCommonFrames(localSTEArray, stepArray);
        int localFirstCommon = localSTEArray.length - commonFrames;
        int stepFirstCommon = stepArray.length - commonFrames;
        ClassLoader lastExactClassLoader = null;
        ClassLoader firsExactClassLoader = null;
        int missfireCount = 0;
        for(int i = 0; i < commonFrames; i++)
        {
            Class callerClass = null;
            if(!GET_CALLER_CLASS_METHOD_AVAILABLE);
            StackTraceElementProxy step = stepArray[stepFirstCommon + i];
            String stepClassname = step.ste.getClassName();
            if(callerClass != null && stepClassname.equals(callerClass.getName()))
            {
                lastExactClassLoader = callerClass.getClassLoader();
                if(firsExactClassLoader == null)
                    firsExactClassLoader = lastExactClassLoader;
                ClassPackagingData pi = calculateByExactType(callerClass);
                step.setClassPackagingData(pi);
            } else
            {
                missfireCount++;
                ClassPackagingData pi = computeBySTEP(step, lastExactClassLoader);
                step.setClassPackagingData(pi);
            }
        }

        populateUncommonFrames(commonFrames, stepArray, firsExactClassLoader);
    }

    void populateUncommonFrames(int commonFrames, StackTraceElementProxy stepArray[], ClassLoader firstExactClassLoader)
    {
        int uncommonFrames = stepArray.length - commonFrames;
        for(int i = 0; i < uncommonFrames; i++)
        {
            StackTraceElementProxy step = stepArray[i];
            ClassPackagingData pi = computeBySTEP(step, firstExactClassLoader);
            step.setClassPackagingData(pi);
        }

    }

    private ClassPackagingData calculateByExactType(Class type)
    {
        String className = type.getName();
        ClassPackagingData cpd = (ClassPackagingData)cache.get(className);
        if(cpd != null)
        {
            return cpd;
        } else
        {
            String version = getImplementationVersion(type);
            String codeLocation = getCodeLocation(type);
            cpd = new ClassPackagingData(codeLocation, version);
            cache.put(className, cpd);
            return cpd;
        }
    }

    private ClassPackagingData computeBySTEP(StackTraceElementProxy step, ClassLoader lastExactClassLoader)
    {
        String className = step.ste.getClassName();
        ClassPackagingData cpd = (ClassPackagingData)cache.get(className);
        if(cpd != null)
        {
            return cpd;
        } else
        {
            Class type = bestEffortLoadClass(lastExactClassLoader, className);
            String version = getImplementationVersion(type);
            String codeLocation = getCodeLocation(type);
            cpd = new ClassPackagingData(codeLocation, version, false);
            cache.put(className, cpd);
            return cpd;
        }
    }

    String getImplementationVersion(Class type)
    {
        if(type == null)
            return "na";
        Package aPackage = type.getPackage();
        if(aPackage != null)
        {
            String v = aPackage.getImplementationVersion();
            if(v == null)
                return "na";
            else
                return v;
        } else
        {
            return "na";
        }
    }

    String getCodeLocation(Class type)
    {
        String locationStr;
        if(type == null)
            break MISSING_BLOCK_LABEL_62;
        CodeSource codeSource = type.getProtectionDomain().getCodeSource();
        if(codeSource == null)
            break MISSING_BLOCK_LABEL_62;
        URL resource = codeSource.getLocation();
        if(resource == null)
            break MISSING_BLOCK_LABEL_62;
        locationStr = resource.toString();
        String result = getCodeLocation(locationStr, '/');
        if(result != null)
            return result;
        try
        {
            return getCodeLocation(locationStr, '\\');
        }
        catch(Exception exception) { }
        return "na";
    }

    private String getCodeLocation(String locationStr, char separator)
    {
        int idx = locationStr.lastIndexOf(separator);
        if(isFolder(idx, locationStr))
        {
            idx = locationStr.lastIndexOf(separator, idx - 1);
            return locationStr.substring(idx + 1);
        }
        if(idx > 0)
            return locationStr.substring(idx + 1);
        else
            return null;
    }

    private boolean isFolder(int idx, String text)
    {
        return idx != -1 && idx + 1 == text.length();
    }

    private Class loadClass(ClassLoader cl, String className)
    {
        if(cl == null)
            return null;
        try
        {
            return cl.loadClass(className);
        }
        catch(ClassNotFoundException e1)
        {
            return null;
        }
        catch(NoClassDefFoundError e1)
        {
            return null;
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }

    private Class bestEffortLoadClass(ClassLoader lastGuaranteedClassLoader, String className)
    {
        Class result = loadClass(lastGuaranteedClassLoader, className);
        if(result != null)
            return result;
        ClassLoader tccl = Thread.currentThread().getContextClassLoader();
        if(tccl != lastGuaranteedClassLoader)
            result = loadClass(tccl, className);
        if(result != null)
            return result;
        try
        {
            return Class.forName(className);
        }
        catch(ClassNotFoundException e1)
        {
            return null;
        }
        catch(NoClassDefFoundError e1)
        {
            return null;
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }

    static final StackTraceElementProxy STEP_ARRAY_TEMPLATE[] = new StackTraceElementProxy[0];
    HashMap cache;
    private static boolean GET_CALLER_CLASS_METHOD_AVAILABLE = false;

}
