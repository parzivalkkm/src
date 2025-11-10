// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnit4TestAdapter.java

package junit.framework;

import java.util.*;
import org.junit.Ignore;
import org.junit.runner.*;
import org.junit.runner.manipulation.*;

// Referenced classes of package junit.framework:
//            Test, JUnit4TestAdapterCache, TestResult

public class JUnit4TestAdapter
    implements Test, Filterable, Sortable, Describable
{

    public JUnit4TestAdapter(Class newTestClass)
    {
        this(newTestClass, JUnit4TestAdapterCache.getDefault());
    }

    public JUnit4TestAdapter(Class newTestClass, JUnit4TestAdapterCache cache)
    {
        fCache = cache;
        fNewTestClass = newTestClass;
        fRunner = Request.classWithoutSuiteMethod(newTestClass).getRunner();
    }

    public int countTestCases()
    {
        return fRunner.testCount();
    }

    public void run(TestResult result)
    {
        fRunner.run(fCache.getNotifier(result, this));
    }

    public List getTests()
    {
        return fCache.asTestList(getDescription());
    }

    public Class getTestClass()
    {
        return fNewTestClass;
    }

    public Description getDescription()
    {
        Description description = fRunner.getDescription();
        return removeIgnored(description);
    }

    private Description removeIgnored(Description description)
    {
        if(isIgnored(description))
            return Description.EMPTY;
        Description result = description.childlessCopy();
        Iterator i$ = description.getChildren().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Description each = (Description)i$.next();
            Description child = removeIgnored(each);
            if(!child.isEmpty())
                result.addChild(child);
        } while(true);
        return result;
    }

    private boolean isIgnored(Description description)
    {
        return description.getAnnotation(org/junit/Ignore) != null;
    }

    public String toString()
    {
        return fNewTestClass.getName();
    }

    public void filter(Filter filter)
        throws NoTestsRemainException
    {
        filter.apply(fRunner);
    }

    public void sort(Sorter sorter)
    {
        sorter.apply(fRunner);
    }

    private final Class fNewTestClass;
    private final Runner fRunner;
    private final JUnit4TestAdapterCache fCache;
}
