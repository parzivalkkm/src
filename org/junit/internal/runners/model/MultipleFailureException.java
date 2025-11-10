// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultipleFailureException.java

package org.junit.internal.runners.model;

import java.util.List;

/**
 * @deprecated Class MultipleFailureException is deprecated
 */

public class MultipleFailureException extends org.junit.runners.model.MultipleFailureException
{

    public MultipleFailureException(List errors)
    {
        super(errors);
    }

    private static final long serialVersionUID = 1L;
}
