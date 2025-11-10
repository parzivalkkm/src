// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResultSourceInfo.java

package soot.jimple.infoflow.results;

import java.util.Arrays;
import java.util.List;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;
import soot.tagkit.LineNumberTag;

// Referenced classes of package soot.jimple.infoflow.results:
//            AbstractResultSourceSinkInfo

public class ResultSourceInfo extends AbstractResultSourceSinkInfo
{

    public ResultSourceInfo()
    {
        path = null;
        pathAPs = null;
    }

    public ResultSourceInfo(ISourceSinkDefinition definition, AccessPath source, Stmt context)
    {
        super(definition, source, context);
        path = null;
        pathAPs = null;
    }

    public ResultSourceInfo(ISourceSinkDefinition definition, AccessPath source, Stmt context, Object userData, List path, List pathAPs)
    {
        super(definition, source, context, userData);
        this.path = path != null && !path.isEmpty() ? (Stmt[])path.toArray(new Stmt[path.size()]) : null;
        this.pathAPs = pathAPs != null && !pathAPs.isEmpty() ? (AccessPath[])pathAPs.toArray(new AccessPath[pathAPs.size()]) : null;
    }

    public Stmt[] getPath()
    {
        return path;
    }

    public AccessPath[] getPathAccessPaths()
    {
        return pathAPs;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder(stmt.toString());
        if(stmt.hasTag("LineNumberTag"))
            sb.append(" on line ").append(((LineNumberTag)stmt.getTag("LineNumberTag")).getLineNumber());
        return sb.toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        if(!InfoflowConfiguration.getPathAgnosticResults())
        {
            if(path != null)
                result += 31 * Arrays.hashCode(path);
            if(pathAPs != null)
                result += 31 * Arrays.hashCode(pathAPs);
        }
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        ResultSourceInfo other = (ResultSourceInfo)obj;
        if(!InfoflowConfiguration.getPathAgnosticResults())
        {
            if(!Arrays.equals(path, other.path))
                return false;
            if(!Arrays.equals(pathAPs, other.pathAPs))
                return false;
        }
        return true;
    }

    private final Stmt path[];
    private final AccessPath pathAPs[];
}
