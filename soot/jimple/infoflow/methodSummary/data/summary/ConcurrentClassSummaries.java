// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentClassSummaries.java

package soot.jimple.infoflow.methodSummary.data.summary;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.summary:
//            ClassSummaries

public class ConcurrentClassSummaries extends ClassSummaries
{

    public ConcurrentClassSummaries()
    {
    }

    protected Map createSummariesMap()
    {
        return new ConcurrentHashMap();
    }
}
