// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterFactory.java

package org.junit.runner;

import org.junit.runner.manipulation.Filter;

// Referenced classes of package org.junit.runner:
//            FilterFactoryParams

public interface FilterFactory
{
    public static class FilterNotCreatedException extends Exception
    {

        public FilterNotCreatedException(Exception exception)
        {
            super(exception.getMessage(), exception);
        }
    }


    public abstract Filter createFilter(FilterFactoryParams filterfactoryparams)
        throws FilterNotCreatedException;
}
