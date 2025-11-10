// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IOSupplier.java

package org.apache.commons.io.function;

import java.io.IOException;

public interface IOSupplier
{

    public abstract Object get()
        throws IOException;
}
