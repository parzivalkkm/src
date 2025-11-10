// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseTestRunner.java

package junit.runner;

import java.io.*;
import java.lang.reflect.*;
import java.text.NumberFormat;
import java.util.Properties;
import junit.framework.*;

public abstract class BaseTestRunner
    implements TestListener
{

    public BaseTestRunner()
    {
        fLoading = true;
    }

    public synchronized void startTest(Test test)
    {
        testStarted(test.toString());
    }

    protected static void setPreferences(Properties preferences)
    {
        fPreferences = preferences;
    }

    protected static Properties getPreferences()
    {
        if(fPreferences == null)
        {
            fPreferences = new Properties();
            fPreferences.put("loading", "true");
            fPreferences.put("filterstack", "true");
            readPreferences();
        }
        return fPreferences;
    }

    public static void savePreferences()
        throws IOException
    {
        FileOutputStream fos = new FileOutputStream(getPreferencesFile());
        getPreferences().store(fos, "");
        fos.close();
        break MISSING_BLOCK_LABEL_34;
        Exception exception;
        exception;
        fos.close();
        throw exception;
    }

    public static void setPreference(String key, String value)
    {
        getPreferences().put(key, value);
    }

    public synchronized void endTest(Test test)
    {
        testEnded(test.toString());
    }

    public synchronized void addError(Test test, Throwable e)
    {
        testFailed(1, test, e);
    }

    public synchronized void addFailure(Test test, AssertionFailedError e)
    {
        testFailed(2, test, e);
    }

    public abstract void testStarted(String s);

    public abstract void testEnded(String s);

    public abstract void testFailed(int i, Test test, Throwable throwable);

    public Test getTest(String suiteClassName)
    {
        if(suiteClassName.length() <= 0)
        {
            clearStatus();
            return null;
        }
        Class testClass = null;
        try
        {
            testClass = loadSuiteClass(suiteClassName);
        }
        catch(ClassNotFoundException e)
        {
            String clazz = e.getMessage();
            if(clazz == null)
                clazz = suiteClassName;
            runFailed((new StringBuilder()).append("Class not found \"").append(clazz).append("\"").toString());
            return null;
        }
        catch(Exception e)
        {
            runFailed((new StringBuilder()).append("Error: ").append(e.toString()).toString());
            return null;
        }
        Method suiteMethod = null;
        try
        {
            suiteMethod = testClass.getMethod("suite", new Class[0]);
        }
        catch(Exception e)
        {
            clearStatus();
            return new TestSuite(testClass);
        }
        if(!Modifier.isStatic(suiteMethod.getModifiers()))
        {
            runFailed("Suite() method must be static");
            return null;
        }
        Test test = null;
        try
        {
            test = (Test)suiteMethod.invoke(null, new Object[0]);
            if(test == null)
                return test;
        }
        catch(InvocationTargetException e)
        {
            runFailed((new StringBuilder()).append("Failed to invoke suite():").append(e.getTargetException().toString()).toString());
            return null;
        }
        catch(IllegalAccessException e)
        {
            runFailed((new StringBuilder()).append("Failed to invoke suite():").append(e.toString()).toString());
            return null;
        }
        clearStatus();
        return test;
    }

    public String elapsedTimeAsString(long runTime)
    {
        return NumberFormat.getInstance().format((double)runTime / 1000D);
    }

    protected String processArguments(String args[])
    {
        String suiteName = null;
        for(int i = 0; i < args.length; i++)
        {
            if(args[i].equals("-noloading"))
            {
                setLoading(false);
                continue;
            }
            if(args[i].equals("-nofilterstack"))
            {
                fgFilterStack = false;
                continue;
            }
            if(args[i].equals("-c"))
            {
                if(args.length > i + 1)
                    suiteName = extractClassName(args[i + 1]);
                else
                    System.out.println("Missing Test class name");
                i++;
            } else
            {
                suiteName = args[i];
            }
        }

        return suiteName;
    }

    public void setLoading(boolean enable)
    {
        fLoading = enable;
    }

    public String extractClassName(String className)
    {
        if(className.startsWith("Default package for"))
            return className.substring(className.lastIndexOf(".") + 1);
        else
            return className;
    }

    public static String truncate(String s)
    {
        if(fgMaxMessageLength != -1 && s.length() > fgMaxMessageLength)
            s = (new StringBuilder()).append(s.substring(0, fgMaxMessageLength)).append("...").toString();
        return s;
    }

    protected abstract void runFailed(String s);

    protected Class loadSuiteClass(String suiteClassName)
        throws ClassNotFoundException
    {
        return Class.forName(suiteClassName);
    }

    protected void clearStatus()
    {
    }

    protected boolean useReloadingTestSuiteLoader()
    {
        return getPreference("loading").equals("true") && fLoading;
    }

    private static File getPreferencesFile()
    {
        String home = System.getProperty("user.home");
        return new File(home, "junit.properties");
    }

    private static void readPreferences()
    {
        InputStream is = null;
        try
        {
            is = new FileInputStream(getPreferencesFile());
            setPreferences(new Properties(getPreferences()));
            getPreferences().load(is);
        }
        catch(IOException ignored)
        {
            try
            {
                if(is != null)
                    is.close();
            }
            catch(IOException e1) { }
            break MISSING_BLOCK_LABEL_79;
        }
        try
        {
            if(is != null)
                is.close();
        }
        catch(IOException e1) { }
        break MISSING_BLOCK_LABEL_79;
        Exception exception;
        exception;
        try
        {
            if(is != null)
                is.close();
        }
        catch(IOException e1) { }
        throw exception;
    }

    public static String getPreference(String key)
    {
        return getPreferences().getProperty(key);
    }

    public static int getPreference(String key, int dflt)
    {
        String value = getPreference(key);
        int intValue = dflt;
        if(value == null)
            return intValue;
        try
        {
            intValue = Integer.parseInt(value);
        }
        catch(NumberFormatException ne) { }
        return intValue;
    }

    public static String getFilteredTrace(Throwable e)
    {
        StringWriter stringWriter = new StringWriter();
        PrintWriter writer = new PrintWriter(stringWriter);
        e.printStackTrace(writer);
        String trace = stringWriter.toString();
        return getFilteredTrace(trace);
    }

    public static String getFilteredTrace(String stack)
    {
        if(showStackRaw())
            return stack;
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        StringReader sr = new StringReader(stack);
        BufferedReader br = new BufferedReader(sr);
        do
            try
            {
                String line;
                if((line = br.readLine()) == null)
                    break;
                if(!filterLine(line))
                    pw.println(line);
            }
            catch(Exception IOException)
            {
                return stack;
            }
        while(true);
        return sw.toString();
    }

    protected static boolean showStackRaw()
    {
        return !getPreference("filterstack").equals("true") || !fgFilterStack;
    }

    static boolean filterLine(String line)
    {
        String patterns[] = {
            "junit.framework.TestCase", "junit.framework.TestResult", "junit.framework.TestSuite", "junit.framework.Assert.", "junit.swingui.TestRunner", "junit.awtui.TestRunner", "junit.textui.TestRunner", "java.lang.reflect.Method.invoke("
        };
        for(int i = 0; i < patterns.length; i++)
            if(line.indexOf(patterns[i]) > 0)
                return true;

        return false;
    }

    public static final String SUITE_METHODNAME = "suite";
    private static Properties fPreferences;
    static int fgMaxMessageLength;
    static boolean fgFilterStack = true;
    boolean fLoading;

    static 
    {
        fgMaxMessageLength = 500;
        fgMaxMessageLength = getPreference("maxmessage", fgMaxMessageLength);
    }
}
