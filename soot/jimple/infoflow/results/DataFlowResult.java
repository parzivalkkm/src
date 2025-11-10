// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DataFlowResult.java

package soot.jimple.infoflow.results;

import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkCategory;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;

// Referenced classes of package soot.jimple.infoflow.results:
//            ResultSourceInfo, ResultSinkInfo

public class DataFlowResult
{

    public DataFlowResult(ResultSourceInfo source, ResultSinkInfo sink)
    {
        this.source = source;
        this.sink = sink;
    }

    public ResultSourceInfo getSource()
    {
        return source;
    }

    public ResultSinkInfo getSink()
    {
        return sink;
    }

    public String getSourceCategoryID()
    {
        ISourceSinkDefinition sourceDef = source.getDefinition();
        if(sourceDef != null)
        {
            ISourceSinkCategory sourceCat = sourceDef.getCategory();
            if(sourceCat != null)
                return sourceCat.getID();
        }
        return null;
    }

    public String getSinkCategoryID()
    {
        ISourceSinkDefinition sinkDef = sink.getDefinition();
        if(sinkDef != null)
        {
            ISourceSinkCategory sinkCat = sinkDef.getCategory();
            if(sinkCat != null)
                return sinkCat.getID();
        }
        return null;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append(source.toString());
        sb.append(" -> ");
        sb.append(sink.toString());
        return sb.toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (sink != null ? sink.hashCode() : 0);
        result = 31 * result + (source != null ? source.hashCode() : 0);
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
        DataFlowResult other = (DataFlowResult)obj;
        if(sink == null)
        {
            if(other.sink != null)
                return false;
        } else
        if(!sink.equals(other.sink))
            return false;
        if(source == null)
        {
            if(other.source != null)
                return false;
        } else
        if(!source.equals(other.source))
            return false;
        return true;
    }

    private final ResultSourceInfo source;
    private final ResultSinkInfo sink;
}
