// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResultSinkInfo.java

package soot.jimple.infoflow.results;

import soot.jimple.Stmt;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;
import soot.tagkit.LineNumberTag;

// Referenced classes of package soot.jimple.infoflow.results:
//            AbstractResultSourceSinkInfo

public class ResultSinkInfo extends AbstractResultSourceSinkInfo
{

    public ResultSinkInfo()
    {
    }

    public ResultSinkInfo(ISourceSinkDefinition definition, AccessPath sink, Stmt context)
    {
        super(definition, sink, context);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder(stmt != null ? stmt.toString() : accessPath.toString());
        if(stmt != null && stmt.hasTag("LineNumberTag"))
            sb.append(" on line ").append(((LineNumberTag)stmt.getTag("LineNumberTag")).getLineNumber());
        return sb.toString();
    }
}
