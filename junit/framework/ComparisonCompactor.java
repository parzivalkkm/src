// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComparisonCompactor.java

package junit.framework;


// Referenced classes of package junit.framework:
//            Assert

public class ComparisonCompactor
{

    public ComparisonCompactor(int contextLength, String expected, String actual)
    {
        fContextLength = contextLength;
        fExpected = expected;
        fActual = actual;
    }

    public String compact(String message)
    {
        if(fExpected == null || fActual == null || areStringsEqual())
        {
            return Assert.format(message, fExpected, fActual);
        } else
        {
            findCommonPrefix();
            findCommonSuffix();
            String expected = compactString(fExpected);
            String actual = compactString(fActual);
            return Assert.format(message, expected, actual);
        }
    }

    private String compactString(String source)
    {
        String result = (new StringBuilder()).append("[").append(source.substring(fPrefix, (source.length() - fSuffix) + 1)).append("]").toString();
        if(fPrefix > 0)
            result = (new StringBuilder()).append(computeCommonPrefix()).append(result).toString();
        if(fSuffix > 0)
            result = (new StringBuilder()).append(result).append(computeCommonSuffix()).toString();
        return result;
    }

    private void findCommonPrefix()
    {
        fPrefix = 0;
        for(int end = Math.min(fExpected.length(), fActual.length()); fPrefix < end && fExpected.charAt(fPrefix) == fActual.charAt(fPrefix); fPrefix++);
    }

    private void findCommonSuffix()
    {
        int expectedSuffix = fExpected.length() - 1;
        for(int actualSuffix = fActual.length() - 1; actualSuffix >= fPrefix && expectedSuffix >= fPrefix && fExpected.charAt(expectedSuffix) == fActual.charAt(actualSuffix); expectedSuffix--)
            actualSuffix--;

        fSuffix = fExpected.length() - expectedSuffix;
    }

    private String computeCommonPrefix()
    {
        return (new StringBuilder()).append(fPrefix <= fContextLength ? "" : "...").append(fExpected.substring(Math.max(0, fPrefix - fContextLength), fPrefix)).toString();
    }

    private String computeCommonSuffix()
    {
        int end = Math.min((fExpected.length() - fSuffix) + 1 + fContextLength, fExpected.length());
        return (new StringBuilder()).append(fExpected.substring((fExpected.length() - fSuffix) + 1, end)).append((fExpected.length() - fSuffix) + 1 >= fExpected.length() - fContextLength ? "" : "...").toString();
    }

    private boolean areStringsEqual()
    {
        return fExpected.equals(fActual);
    }

    private static final String ELLIPSIS = "...";
    private static final String DELTA_END = "]";
    private static final String DELTA_START = "[";
    private int fContextLength;
    private String fExpected;
    private String fActual;
    private int fPrefix;
    private int fSuffix;
}
