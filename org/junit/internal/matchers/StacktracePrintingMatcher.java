// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StacktracePrintingMatcher.java

package org.junit.internal.matchers;

import java.io.PrintWriter;
import java.io.StringWriter;
import org.hamcrest.*;

public class StacktracePrintingMatcher extends TypeSafeMatcher
{

    public StacktracePrintingMatcher(Matcher throwableMatcher)
    {
        this.throwableMatcher = throwableMatcher;
    }

    public void describeTo(Description description)
    {
        throwableMatcher.describeTo(description);
    }

    protected boolean matchesSafely(Throwable item)
    {
        return throwableMatcher.matches(item);
    }

    protected void describeMismatchSafely(Throwable item, Description description)
    {
        throwableMatcher.describeMismatch(item, description);
        description.appendText("\nStacktrace was: ");
        description.appendText(readStacktrace(item));
    }

    private String readStacktrace(Throwable throwable)
    {
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static Matcher isThrowable(Matcher throwableMatcher)
    {
        return new StacktracePrintingMatcher(throwableMatcher);
    }

    public static Matcher isException(Matcher exceptionMatcher)
    {
        return new StacktracePrintingMatcher(exceptionMatcher);
    }

    protected volatile void describeMismatchSafely(Object x0, Description x1)
    {
        describeMismatchSafely((Throwable)x0, x1);
    }

    protected volatile boolean matchesSafely(Object x0)
    {
        return matchesSafely((Throwable)x0);
    }

    private final Matcher throwableMatcher;
}
