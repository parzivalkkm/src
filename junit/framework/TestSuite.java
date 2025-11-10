// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestSuite.java

package junit.framework;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.*;
import java.util.*;
import org.junit.internal.MethodSorter;

// Referenced classes of package junit.framework:
//            TestCase, Test, TestResult

public class TestSuite
    implements Test
{

    public static Test createTest(Class theClass, String name)
    {
        Constructor constructor;
        try
        {
            constructor = getTestConstructor(theClass);
        }
        catch(NoSuchMethodException e)
        {
            return warning((new StringBuilder()).append("Class ").append(theClass.getName()).append(" has no public constructor TestCase(String name) or TestCase()").toString());
        }
        Object test;
        try
        {
            if(constructor.getParameterTypes().length == 0)
            {
                test = constructor.newInstance(new Object[0]);
                if(test instanceof TestCase)
                    ((TestCase)test).setName(name);
            } else
            {
                test = constructor.newInstance(new Object[] {
                    name
                });
            }
        }
        catch(InstantiationException e)
        {
            return warning((new StringBuilder()).append("Cannot instantiate test case: ").append(name).append(" (").append(exceptionToString(e)).append(")").toString());
        }
        catch(InvocationTargetException e)
        {
            return warning((new StringBuilder()).append("Exception in constructor: ").append(name).append(" (").append(exceptionToString(e.getTargetException())).append(")").toString());
        }
        catch(IllegalAccessException e)
        {
            return warning((new StringBuilder()).append("Cannot access test case: ").append(name).append(" (").append(exceptionToString(e)).append(")").toString());
        }
        return (Test)test;
    }

    public static Constructor getTestConstructor(Class theClass)
        throws NoSuchMethodException
    {
        try
        {
            return theClass.getConstructor(new Class[] {
                java/lang/String
            });
        }
        catch(NoSuchMethodException e)
        {
            return theClass.getConstructor(new Class[0]);
        }
    }

    public static Test warning(String message)
    {
        return new TestCase("warning", message) {

            protected void runTest()
            {
                fail(message);
            }

            final String val$message;

            
            {
                message = s;
                super(x0);
            }
        }
;
    }

    private static String exceptionToString(Throwable e)
    {
        StringWriter stringWriter = new StringWriter();
        PrintWriter writer = new PrintWriter(stringWriter);
        e.printStackTrace(writer);
        return stringWriter.toString();
    }

    public TestSuite()
    {
        fTests = new Vector(10);
    }

    public TestSuite(Class theClass)
    {
        fTests = new Vector(10);
        addTestsFromTestCase(theClass);
    }

    private void addTestsFromTestCase(Class theClass)
    {
        fName = theClass.getName();
        try
        {
            getTestConstructor(theClass);
        }
        catch(NoSuchMethodException e)
        {
            addTest(warning((new StringBuilder()).append("Class ").append(theClass.getName()).append(" has no public constructor TestCase(String name) or TestCase()").toString()));
            return;
        }
        if(!Modifier.isPublic(theClass.getModifiers()))
        {
            addTest(warning((new StringBuilder()).append("Class ").append(theClass.getName()).append(" is not public").toString()));
            return;
        }
        Class superClass = theClass;
        List names = new ArrayList();
        for(; junit/framework/Test.isAssignableFrom(superClass); superClass = superClass.getSuperclass())
        {
            Method arr$[] = MethodSorter.getDeclaredMethods(superClass);
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Method each = arr$[i$];
                addTestMethod(each, names, theClass);
            }

        }

        if(fTests.size() == 0)
            addTest(warning((new StringBuilder()).append("No tests found in ").append(theClass.getName()).toString()));
    }

    public TestSuite(Class theClass, String name)
    {
        this(theClass);
        setName(name);
    }

    public TestSuite(String name)
    {
        fTests = new Vector(10);
        setName(name);
    }

    public transient TestSuite(Class classes[])
    {
        fTests = new Vector(10);
        Class arr$[] = classes;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Class each = arr$[i$];
            addTest(testCaseForClass(each));
        }

    }

    private Test testCaseForClass(Class each)
    {
        if(junit/framework/TestCase.isAssignableFrom(each))
            return new TestSuite(each.asSubclass(junit/framework/TestCase));
        else
            return warning((new StringBuilder()).append(each.getCanonicalName()).append(" does not extend TestCase").toString());
    }

    public TestSuite(Class classes[], String name)
    {
        this(classes);
        setName(name);
    }

    public void addTest(Test test)
    {
        fTests.add(test);
    }

    public void addTestSuite(Class testClass)
    {
        addTest(new TestSuite(testClass));
    }

    public int countTestCases()
    {
        int count = 0;
        for(Iterator i$ = fTests.iterator(); i$.hasNext();)
        {
            Test each = (Test)i$.next();
            count += each.countTestCases();
        }

        return count;
    }

    public String getName()
    {
        return fName;
    }

    public void run(TestResult result)
    {
        Iterator i$ = fTests.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Test each = (Test)i$.next();
            if(result.shouldStop())
                break;
            runTest(each, result);
        } while(true);
    }

    public void runTest(Test test, TestResult result)
    {
        test.run(result);
    }

    public void setName(String name)
    {
        fName = name;
    }

    public Test testAt(int index)
    {
        return (Test)fTests.get(index);
    }

    public int testCount()
    {
        return fTests.size();
    }

    public Enumeration tests()
    {
        return fTests.elements();
    }

    public String toString()
    {
        if(getName() != null)
            return getName();
        else
            return super.toString();
    }

    private void addTestMethod(Method m, List names, Class theClass)
    {
        String name = m.getName();
        if(names.contains(name))
            return;
        if(!isPublicTestMethod(m))
        {
            if(isTestMethod(m))
                addTest(warning((new StringBuilder()).append("Test method isn't public: ").append(m.getName()).append("(").append(theClass.getCanonicalName()).append(")").toString()));
            return;
        } else
        {
            names.add(name);
            addTest(createTest(theClass, name));
            return;
        }
    }

    private boolean isPublicTestMethod(Method m)
    {
        return isTestMethod(m) && Modifier.isPublic(m.getModifiers());
    }

    private boolean isTestMethod(Method m)
    {
        return m.getParameterTypes().length == 0 && m.getName().startsWith("test") && m.getReturnType().equals(Void.TYPE);
    }

    private String fName;
    private Vector fTests;
}
