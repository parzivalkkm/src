// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComparisonFailure.java

package org.junit;


// Referenced classes of package org.junit:
//            Assert

public class ComparisonFailure extends AssertionError
{
    private static class ComparisonCompactor
    {
        private class DiffExtractor
        {

            public String expectedDiff()
            {
                return extractDiff(expected);
            }

            public String actualDiff()
            {
                return extractDiff(actual);
            }

            public String compactPrefix()
            {
                if(sharedPrefix.length() <= contextLength)
                    return sharedPrefix;
                else
                    return (new StringBuilder()).append("...").append(sharedPrefix.substring(sharedPrefix.length() - contextLength)).toString();
            }

            public String compactSuffix()
            {
                if(sharedSuffix.length() <= contextLength)
                    return sharedSuffix;
                else
                    return (new StringBuilder()).append(sharedSuffix.substring(0, contextLength)).append("...").toString();
            }

            private String extractDiff(String source)
            {
                return (new StringBuilder()).append("[").append(source.substring(sharedPrefix.length(), source.length() - sharedSuffix.length())).append("]").toString();
            }

            private final String sharedPrefix;
            private final String sharedSuffix;
            final ComparisonCompactor this$0;

            private DiffExtractor()
            {
                this$0 = ComparisonCompactor.this;
                super();
                sharedPrefix = ComparisonCompactor.this.sharedPrefix();
                sharedSuffix = ComparisonCompactor.this.sharedSuffix(sharedPrefix);
            }

        }


        public String compact(String message)
        {
            if(expected == null || actual == null || expected.equals(actual))
            {
                return Assert.format(message, expected, actual);
            } else
            {
                DiffExtractor extractor = new DiffExtractor();
                String compactedPrefix = extractor.compactPrefix();
                String compactedSuffix = extractor.compactSuffix();
                return Assert.format(message, (new StringBuilder()).append(compactedPrefix).append(extractor.expectedDiff()).append(compactedSuffix).toString(), (new StringBuilder()).append(compactedPrefix).append(extractor.actualDiff()).append(compactedSuffix).toString());
            }
        }

        private String sharedPrefix()
        {
            int end = Math.min(expected.length(), actual.length());
            for(int i = 0; i < end; i++)
                if(expected.charAt(i) != actual.charAt(i))
                    return expected.substring(0, i);

            return expected.substring(0, end);
        }

        private String sharedSuffix(String prefix)
        {
            int suffixLength = 0;
            for(int maxSuffixLength = Math.min(expected.length() - prefix.length(), actual.length() - prefix.length()) - 1; suffixLength <= maxSuffixLength && expected.charAt(expected.length() - 1 - suffixLength) == actual.charAt(actual.length() - 1 - suffixLength); suffixLength++);
            return expected.substring(expected.length() - suffixLength);
        }

        private static final String ELLIPSIS = "...";
        private static final String DIFF_END = "]";
        private static final String DIFF_START = "[";
        private final int contextLength;
        private final String expected;
        private final String actual;






        public ComparisonCompactor(int contextLength, String expected, String actual)
        {
            this.contextLength = contextLength;
            this.expected = expected;
            this.actual = actual;
        }
    }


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
