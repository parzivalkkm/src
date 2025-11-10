// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComparisonFailure.java

package junit.framework;


// Referenced classes of package junit.framework:
//            AssertionFailedError, ComparisonCompactor

public class ComparisonFailure extends AssertionFailedError
{

    public ComparisonFailure(String message, String expected, String actual)
    {
        super(message);
        fExpected = expected;
        fActual = actual;
    }

    public String getMessage()
    {
        return (new ComparisonCompactor(20, fExpected, fActual)).compact(super.getMessage());
    }

    public String getActual()
    {
        return fActual;
    }

    public String getExpected()
    {
        return fExpected;
    }

    private static final int MAX_CONTEXT_LENGTH = 20;
    private static final long serialVersionUID = 1L;
    private String fExpected;
    private String fActual;
}
