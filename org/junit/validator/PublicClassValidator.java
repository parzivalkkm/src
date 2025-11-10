// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PublicClassValidator.java

package org.junit.validator;

import java.util.Collections;
import java.util.List;
import org.junit.runners.model.TestClass;

// Referenced classes of package org.junit.validator:
//            TestClassValidator

public class PublicClassValidator
    implements TestClassValidator
{

    public PublicClassValidator()
    {
    }

    public List validateTestClass(TestClass testClass)
    {
        if(testClass.isPublic())
            return NO_VALIDATION_ERRORS;
        else
            return Collections.singletonList(new Exception((new StringBuilder()).append("The class ").append(testClass.getName()).append(" is not public.").toString()));
    }

    private static final List NO_VALIDATION_ERRORS = Collections.emptyList();

}
