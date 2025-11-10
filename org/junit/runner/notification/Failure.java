// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Failure.java

package org.junit.runner.notification;

import java.io.*;
import org.junit.runner.Description;

public class Failure
    implements Serializable
{

    public Failure(Description description, Throwable thrownException)
    {
        fThrownException = thrownException;
        fDescription = description;
    }

    public String getTestHeader()
    {
        return fDescription.getDisplayName();
    }

    public Description getDescription()
    {
        return fDescription;
    }

    public Throwable getException()
    {
        return fThrownException;
    }

    public String toString()
    {
        return (new StringBuilder()).append(getTestHeader()).append(": ").append(fThrownException.getMessage()).toString();
    }

    public String getTrace()
    {
        StringWriter stringWriter = new StringWriter();
        PrintWriter writer = new PrintWriter(stringWriter);
        getException().printStackTrace(writer);
        return stringWriter.toString();
    }

    public String getMessage()
    {
        return getException().getMessage();
    }

    private static final long serialVersionUID = 1L;
    private final Description fDescription;
    private final Throwable fThrownException;
}
