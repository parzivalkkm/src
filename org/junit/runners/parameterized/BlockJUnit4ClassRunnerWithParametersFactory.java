// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockJUnit4ClassRunnerWithParametersFactory.java

package org.junit.runners.parameterized;

import org.junit.runner.Runner;
import org.junit.runners.model.InitializationError;

// Referenced classes of package org.junit.runners.parameterized:
//            BlockJUnit4ClassRunnerWithParameters, ParametersRunnerFactory, TestWithParameters

public class BlockJUnit4ClassRunnerWithParametersFactory
    implements ParametersRunnerFactory
{

    public BlockJUnit4ClassRunnerWithParametersFactory()
    {
    }

    public Runner createRunnerForTestWithParameters(TestWithParameters test)
        throws InitializationError
    {
        return new BlockJUnit4ClassRunnerWithParameters(test);
    }
}
