// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestListener.java

package junit.framework;


// Referenced classes of package junit.framework:
//            Test, AssertionFailedError

public interface TestListener
{

    public abstract void addError(Test test, Throwable throwable);

    public abstract void addFailure(Test test, AssertionFailedError assertionfailederror);

    public abstract void endTest(Test test);

    public abstract void startTest(Test test);
}
