// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RestrictedApi.java

package com.google.errorprone.annotations;

import java.lang.annotation.Annotation;

public interface RestrictedApi
    extends Annotation
{

    public abstract String explanation();

    public abstract String link();

    public abstract String allowedOnPath();

    public abstract Class[] whitelistAnnotations();

    public abstract Class[] whitelistWithWarningAnnotations();
}
