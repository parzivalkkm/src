// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryResponse.java

package soot.jimple.infoflow.methodSummary.taintWrappers.resolvers;

import soot.jimple.infoflow.methodSummary.data.summary.ClassSummaries;

public class SummaryResponse
{

    public SummaryResponse(ClassSummaries classSummaries, boolean isClassSupported)
    {
        this.classSummaries = classSummaries;
        this.isClassSupported = isClassSupported;
    }

    public ClassSummaries getClassSummaries()
    {
        return classSummaries;
    }

    public boolean isClassSupported()
    {
        return isClassSupported;
    }

    public String toString()
    {
        if(isClassSupported)
        {
            if(classSummaries == null)
                return "<Empty summary>";
            else
                return classSummaries.toString();
        } else
        {
            return "<Class not supported>";
        }
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (classSummaries != null ? classSummaries.hashCode() : 0);
        result = 31 * result + (isClassSupported ? 1231 : '\u04D5');
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        SummaryResponse other = (SummaryResponse)obj;
        if(classSummaries == null)
        {
            if(other.classSummaries != null)
                return false;
        } else
        if(!classSummaries.equals(other.classSummaries))
            return false;
        return isClassSupported == other.isClassSupported;
    }

    public static final SummaryResponse NOT_SUPPORTED = new SummaryResponse(null, false);
    public static final SummaryResponse EMPTY_BUT_SUPPORTED = new SummaryResponse(null, true);
    private final ClassSummaries classSummaries;
    private final boolean isClassSupported;

}
