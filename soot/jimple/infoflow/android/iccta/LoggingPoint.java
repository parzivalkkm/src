// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   App.java

package soot.jimple.infoflow.android.iccta;

import java.util.*;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            Intent, EmptyIntent, App

class LoggingPoint
{

    public LoggingPoint(App app)
    {
        intents = new HashSet();
        this.app = app;
    }

    public void seal()
    {
        sealed = true;
        Intent i;
        for(Iterator iterator = getIntents().iterator(); iterator.hasNext(); i.seal())
            i = (Intent)iterator.next();

    }

    public String getCallerMethodSignature()
    {
        return callerMethodSignature;
    }

    public void setCallerMethodSignature(String callerMethodSignature)
    {
        this.callerMethodSignature = callerMethodSignature;
    }

    public String getCalleeMethodSignature()
    {
        return calleeMethodSignature;
    }

    public void setCalleeMethodSignature(String calleeMethodSignature)
    {
        this.calleeMethodSignature = calleeMethodSignature;
    }

    public int getStmtSequence()
    {
        return stmtSequence;
    }

    public void setStmtSequence(int stmtSequence)
    {
        this.stmtSequence = stmtSequence;
    }

    public Set getIntents()
    {
        if(sealed)
            return Collections.unmodifiableSet(intents);
        else
            return intents;
    }

    public void setIntents(Set intents)
    {
        if(sealed)
        {
            throw new IllegalStateException();
        } else
        {
            this.intents = intents;
            return;
        }
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public int hashCode()
    {
        int result = 1;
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
        LoggingPoint other = (LoggingPoint)obj;
        if(calleeMethodSignature == null)
        {
            if(other.calleeMethodSignature != null)
                return false;
        } else
        if(!calleeMethodSignature.equals(other.calleeMethodSignature))
            return false;
        if(callerMethodSignature == null)
        {
            if(other.callerMethodSignature != null)
                return false;
        } else
        if(!callerMethodSignature.equals(other.callerMethodSignature))
            return false;
        if(stmtSequence != other.stmtSequence)
            return false;
        if(app == other.app)
            return id == other.id;
        else
            return true;
    }

    public String toString()
    {
        return String.valueOf(id);
    }

    public boolean equalsSimilar(LoggingPoint pointDest)
    {
        String shortenedA = getCalleeMethodSignature().substring(getCalleeMethodSignature().indexOf(":"));
        String shortenedB = pointDest.getCalleeMethodSignature().substring(pointDest.getCalleeMethodSignature().indexOf(":"));
        boolean b = getCallerMethodSignature().equals(pointDest.getCallerMethodSignature()) && shortenedA.equals(shortenedB);
        return b;
    }

    public boolean hasResults()
    {
        boolean noResult = getIntents().isEmpty() || getIntents().size() == 1 && (getIntents().iterator().next() instanceof EmptyIntent);
        return !noResult;
    }

    private String callerMethodSignature;
    private String calleeMethodSignature;
    private int stmtSequence;
    private Set intents;
    int id;
    private App app;
    private boolean sealed;
    public String extraInformation;
}
