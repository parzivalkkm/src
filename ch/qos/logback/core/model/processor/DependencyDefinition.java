// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DependencyDefinition.java

package ch.qos.logback.core.model.processor;

import ch.qos.logback.core.model.Model;

public class DependencyDefinition
{

    public DependencyDefinition(Model depender, String dependee)
    {
        this.depender = depender;
        this.dependee = dependee;
    }

    public String getDependee()
    {
        return dependee;
    }

    public Model getDepender()
    {
        return depender;
    }

    Model depender;
    String dependee;
}
