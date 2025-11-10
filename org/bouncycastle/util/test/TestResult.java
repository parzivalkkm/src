// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.test;


public interface TestResult
{

    public abstract boolean isSuccessful();

    public abstract Throwable getException();

    public abstract String toString();
}
