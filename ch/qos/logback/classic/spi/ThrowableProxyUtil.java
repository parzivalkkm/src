// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowableProxyUtil.java

package ch.qos.logback.classic.spi;

import ch.qos.logback.core.CoreConstants;

// Referenced classes of package ch.qos.logback.classic.spi:
//            ThrowableProxy, StackTraceElementProxy, IThrowableProxy, ClassPackagingData

public class ThrowableProxyUtil
{

    public ThrowableProxyUtil()
    {
    }

    public static void build(ThrowableProxy nestedTP, Throwable nestedThrowable, ThrowableProxy parentTP)
    {
        StackTraceElement nestedSTE[] = nestedThrowable.getStackTrace();
        int commonFramesCount = -1;
        if(parentTP != null)
            commonFramesCount = findNumberOfCommonFrames(nestedSTE, parentTP.getStackTraceElementProxyArray());
        nestedTP.commonFrames = commonFramesCount;
        nestedTP.stackTraceElementProxyArray = steArrayToStepArray(nestedSTE);
    }

    static StackTraceElementProxy[] steArrayToStepArray(StackTraceElement stea[])
    {
        if(stea == null)
            return new StackTraceElementProxy[0];
        StackTraceElementProxy stepa[] = new StackTraceElementProxy[stea.length];
        for(int i = 0; i < stepa.length; i++)
            stepa[i] = new StackTraceElementProxy(stea[i]);

        return stepa;
    }

    static int findNumberOfCommonFrames(StackTraceElement steArray[], StackTraceElementProxy parentSTEPArray[])
    {
        if(parentSTEPArray == null || steArray == null)
            return 0;
        int steIndex = steArray.length - 1;
        int parentIndex = parentSTEPArray.length - 1;
        int count = 0;
        do
        {
            if(steIndex < 0 || parentIndex < 0)
                break;
            StackTraceElement ste = steArray[steIndex];
            StackTraceElement otherSte = parentSTEPArray[parentIndex].ste;
            if(!ste.equals(otherSte))
                break;
            count++;
            steIndex--;
            parentIndex--;
        } while(true);
        return count;
    }

    public static String asString(IThrowableProxy tp)
    {
        StringBuilder sb = new StringBuilder(2048);
        recursiveAppend(sb, null, 1, tp);
        return sb.toString();
    }

    private static void recursiveAppend(StringBuilder sb, String prefix, int indent, IThrowableProxy tp)
    {
        if(tp == null)
            return;
        subjoinFirstLine(sb, prefix, indent, tp);
        sb.append(CoreConstants.LINE_SEPARATOR);
        subjoinSTEPArray(sb, indent, tp);
        IThrowableProxy suppressed[] = tp.getSuppressed();
        if(suppressed != null)
        {
            IThrowableProxy aithrowableproxy[] = suppressed;
            int i = aithrowableproxy.length;
            for(int j = 0; j < i; j++)
            {
                IThrowableProxy current = aithrowableproxy[j];
                recursiveAppend(sb, "Suppressed: ", indent + 1, current);
            }

        }
        recursiveAppend(sb, "Caused by: ", indent, tp.getCause());
    }

    public static void indent(StringBuilder buf, int indent)
    {
        for(int j = 0; j < indent; j++)
            buf.append('\t');

    }

    private static void subjoinFirstLine(StringBuilder buf, String prefix, int indent, IThrowableProxy tp)
    {
        indent(buf, indent - 1);
        if(prefix != null)
            buf.append(prefix);
        subjoinExceptionMessage(buf, tp);
    }

    public static void subjoinPackagingData(StringBuilder builder, StackTraceElementProxy step)
    {
        if(step != null)
        {
            ClassPackagingData cpd = step.getClassPackagingData();
            if(cpd != null)
            {
                if(!cpd.isExact())
                    builder.append(" ~[");
                else
                    builder.append(" [");
                builder.append(cpd.getCodeLocation()).append(':').append(cpd.getVersion()).append(']');
            }
        }
    }

    public static void subjoinSTEP(StringBuilder sb, StackTraceElementProxy step)
    {
        sb.append(step.toString());
        subjoinPackagingData(sb, step);
    }

    /**
     * @deprecated Method subjoinSTEPArray is deprecated
     */

    public static void subjoinSTEPArray(StringBuilder sb, IThrowableProxy tp)
    {
        subjoinSTEPArray(sb, 1, tp);
    }

    public static void subjoinSTEPArray(StringBuilder sb, int indentLevel, IThrowableProxy tp)
    {
        StackTraceElementProxy stepArray[] = tp.getStackTraceElementProxyArray();
        int commonFrames = tp.getCommonFrames();
        for(int i = 0; i < stepArray.length - commonFrames; i++)
        {
            StackTraceElementProxy step = stepArray[i];
            indent(sb, indentLevel);
            subjoinSTEP(sb, step);
            sb.append(CoreConstants.LINE_SEPARATOR);
        }

        if(commonFrames > 0)
        {
            indent(sb, indentLevel);
            sb.append("... ").append(commonFrames).append(" common frames omitted").append(CoreConstants.LINE_SEPARATOR);
        }
    }

    public static void subjoinFirstLine(StringBuilder buf, IThrowableProxy tp)
    {
        int commonFrames = tp.getCommonFrames();
        if(commonFrames > 0)
            buf.append("Caused by: ");
        subjoinExceptionMessage(buf, tp);
    }

    public static void subjoinFirstLineRootCauseFirst(StringBuilder buf, IThrowableProxy tp)
    {
        if(tp.getCause() != null)
            buf.append("Wrapped by: ");
        subjoinExceptionMessage(buf, tp);
    }

    private static void subjoinExceptionMessage(StringBuilder buf, IThrowableProxy tp)
    {
        if(tp.isCyclic())
            buf.append("[CIRCULAR REFERENCE: ").append(tp.getClassName()).append(": ").append(tp.getMessage()).append(']');
        else
            buf.append(tp.getClassName()).append(": ").append(tp.getMessage());
    }

    public static final int REGULAR_EXCEPTION_INDENT = 1;
    public static final int SUPPRESSED_EXCEPTION_INDENT = 1;
    private static final int BUILDER_CAPACITY = 2048;
}
