// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParametersRunnerFactory.java

package org.junit.runners.parameterized;

import org.junit.runner.Runner;
import org.junit.runners.model.InitializationError;

// Referenced classes of package org.junit.runners.parameterized:
//            TestWithParameters

public interface ParametersRunnerFactory
{

    public abstract Runner createRunnerForTestWithParameters(TestWithParameters testwithparameters)
        throws InitializationError;
}
