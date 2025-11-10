// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowResults.java

package soot.jimple.infoflow.results;

import heros.solver.Pair;
import java.io.IOException;
import java.io.Writer;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootMethod;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;
import soot.util.ConcurrentHashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.results:
//            ResultSinkInfo, ResultSourceInfo, DataFlowResult, InfoflowPerformanceData

public class InfoflowResults
{

    public InfoflowResults()
    {
        results = null;
        performanceData = null;
        exceptions = null;
        terminationState = 0;
    }

    public List getExceptions()
    {
        return exceptions;
    }

    public void addException(String ex)
    {
        if(exceptions == null)
            synchronized(this)
            {
                if(exceptions == null)
                    exceptions = new ArrayList();
            }
        exceptions.add(ex);
    }

    public int size()
    {
        return results != null ? results.size() : 0;
    }

    public int numConnections()
    {
        int num = 0;
        if(results != null)
        {
            for(Iterator iterator = results.keySet().iterator(); iterator.hasNext();)
            {
                ResultSinkInfo sink = (ResultSinkInfo)iterator.next();
                num += results.get(sink).size();
            }

        }
        return num;
    }

    public boolean isEmpty()
    {
        return results == null || results.isEmpty();
    }

    public boolean containsSink(Stmt sink)
    {
        for(Iterator iterator = results.keySet().iterator(); iterator.hasNext();)
        {
            ResultSinkInfo si = (ResultSinkInfo)iterator.next();
            if(si.getStmt().equals(sink))
                return true;
        }

        return false;
    }

    public boolean containsSinkMethod(String sinkSignature)
    {
        return !findSinkByMethodSignature(sinkSignature).isEmpty();
    }

    public void addResult(ISourceSinkDefinition sinkDefinition, AccessPath sink, Stmt sinkStmt, ISourceSinkDefinition sourceDefinition, AccessPath source, Stmt sourceStmt)
    {
        addResult(new ResultSinkInfo(sinkDefinition, sink, sinkStmt), new ResultSourceInfo(sourceDefinition, source, sourceStmt));
    }

    public Pair addResult(ISourceSinkDefinition sinkDefinition, AccessPath sink, Stmt sinkStmt, ISourceSinkDefinition sourceDefinition, AccessPath source, Stmt sourceStmt, Object userData, 
            List propagationPath)
    {
        List stmtPath = null;
        List apPath = null;
        if(propagationPath != null)
        {
            stmtPath = new ArrayList(propagationPath.size());
            apPath = new ArrayList(propagationPath.size());
            Iterator iterator = propagationPath.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Abstraction pathAbs = (Abstraction)iterator.next();
                if(pathAbs.getCurrentStmt() != null)
                {
                    stmtPath.add(pathAbs.getCurrentStmt());
                    apPath.add(pathAbs.getAccessPath());
                }
            } while(true);
        }
        return addResult(sinkDefinition, sink, sinkStmt, sourceDefinition, source, sourceStmt, userData, stmtPath, apPath);
    }

    public Pair addResult(ISourceSinkDefinition sinkDefinition, AccessPath sink, Stmt sinkStmt, ISourceSinkDefinition sourceDefinition, AccessPath source, Stmt sourceStmt, Object userData, 
            List propagationPath, List propagationAccessPath)
    {
        ResultSourceInfo sourceObj = new ResultSourceInfo(sourceDefinition, source, sourceStmt, userData, propagationPath, propagationAccessPath);
        ResultSinkInfo sinkObj = new ResultSinkInfo(sinkDefinition, sink, sinkStmt);
        addResult(sinkObj, sourceObj);
        return new Pair(sourceObj, sinkObj);
    }

    public void addResult(DataFlowResult res)
    {
        if(res != null)
            addResult(res.getSink(), res.getSource());
    }

    public void addResult(ResultSinkInfo sink, ResultSourceInfo source)
    {
        if(results == null)
            synchronized(this)
            {
                if(results == null)
                    results = new ConcurrentHashMultiMap();
            }
        results.put(sink, source);
    }

    public void addAll(InfoflowResults results)
    {
        if(results == null)
            return;
        if(results.getExceptions() != null)
        {
            String e;
            for(Iterator iterator = results.getExceptions().iterator(); iterator.hasNext(); addException(e))
                e = (String)iterator.next();

        }
        if(!results.isEmpty() && !results.getResults().isEmpty())
        {
            for(Iterator iterator1 = results.getResults().keySet().iterator(); iterator1.hasNext();)
            {
                ResultSinkInfo sink = (ResultSinkInfo)iterator1.next();
                Iterator iterator2 = results.getResults().get(sink).iterator();
                while(iterator2.hasNext()) 
                {
                    ResultSourceInfo source = (ResultSourceInfo)iterator2.next();
                    addResult(sink, source);
                }
            }

        }
        if(results.performanceData != null)
            if(performanceData == null)
                performanceData = results.performanceData;
            else
                performanceData.add(results.performanceData);
        terminationState |= results.terminationState;
    }

    public void addAll(Set results)
    {
        if(results == null || results.isEmpty())
            return;
        DataFlowResult res;
        for(Iterator iterator = results.iterator(); iterator.hasNext(); addResult(res))
            res = (DataFlowResult)iterator.next();

    }

    public MultiMap getResults()
    {
        return results;
    }

    public Set getResultSet()
    {
        if(results == null || results.isEmpty())
            return null;
        Set set = new HashSet(results.size() * 10);
        for(Iterator iterator = results.keySet().iterator(); iterator.hasNext();)
        {
            ResultSinkInfo sink = (ResultSinkInfo)iterator.next();
            Iterator iterator1 = results.get(sink).iterator();
            while(iterator1.hasNext()) 
            {
                ResultSourceInfo source = (ResultSourceInfo)iterator1.next();
                set.add(new DataFlowResult(source, sink));
            }
        }

        return set;
    }

    public boolean isPathBetween(Stmt sink, Stmt source)
    {
        if(results == null)
            return false;
        Set sources = null;
        Iterator iterator = results.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ResultSinkInfo sI = (ResultSinkInfo)iterator.next();
            if(!sI.getStmt().equals(sink))
                continue;
            sources = results.get(sI);
            break;
        } while(true);
        if(sources == null)
            return false;
        for(Iterator iterator1 = sources.iterator(); iterator1.hasNext();)
        {
            ResultSourceInfo src = (ResultSourceInfo)iterator1.next();
            if(src.getAccessPath().equals(source))
                return true;
        }

        return false;
    }

    public boolean isPathBetween(String sink, String source)
    {
        if(results == null)
            return false;
        Iterator iterator = results.keySet().iterator();
label0:
        do
            if(iterator.hasNext())
            {
                ResultSinkInfo si = (ResultSinkInfo)iterator.next();
                if(!si.getAccessPath().getPlainValue().toString().equals(sink))
                    continue;
                Set sources = results.get(si);
                Iterator iterator1 = sources.iterator();
                ResultSourceInfo src;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    src = (ResultSourceInfo)iterator1.next();
                } while(!src.getStmt().toString().contains(source));
                break;
            } else
            {
                return false;
            }
        while(true);
        return true;
    }

    public boolean isPathBetweenMethods(String sinkSignature, String sourceSignature)
    {
        Iterator iterator;
        List sinkVals = findSinkByMethodSignature(sinkSignature);
        iterator = sinkVals.iterator();
_L2:
        Iterator iterator1;
        if(!iterator.hasNext())
            break MISSING_BLOCK_LABEL_137;
        ResultSinkInfo si = (ResultSinkInfo)iterator.next();
        Set sources = results.get(si);
        if(sources == null)
            return false;
        iterator1 = sources.iterator();
_L4:
        if(!iterator1.hasNext()) goto _L2; else goto _L1
_L1:
        ResultSourceInfo src = (ResultSourceInfo)iterator1.next();
        if(!src.getStmt().containsInvokeExpr()) goto _L4; else goto _L3
_L3:
        InvokeExpr expr = src.getStmt().getInvokeExpr();
        if(!expr.getMethod().getSignature().equals(sourceSignature)) goto _L4; else goto _L5
_L5:
        return true;
        return false;
    }

    private List findSinkByMethodSignature(String sinkSignature)
    {
        if(results == null)
            return Collections.emptyList();
        List sinkVals = new ArrayList();
        Iterator iterator = results.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ResultSinkInfo si = (ResultSinkInfo)iterator.next();
            if(si.getStmt().containsInvokeExpr())
            {
                InvokeExpr expr = si.getStmt().getInvokeExpr();
                if(expr.getMethod().getSignature().equals(sinkSignature))
                    sinkVals.add(si);
            }
        } while(true);
        return sinkVals;
    }

    public void printResults()
    {
        if(results == null)
            return;
        for(Iterator iterator = results.keySet().iterator(); iterator.hasNext();)
        {
            ResultSinkInfo sink = (ResultSinkInfo)iterator.next();
            logger.info("Found a flow to sink {}, from the following sources:", sink);
            Iterator iterator1 = results.get(sink).iterator();
            while(iterator1.hasNext()) 
            {
                ResultSourceInfo source = (ResultSourceInfo)iterator1.next();
                logger.info("\t- {}", source.getStmt());
                if(source.getPath() != null)
                    logger.info("\t\ton Path {}", Arrays.toString(source.getPath()));
            }
        }

    }

    public void printResults(Writer wr)
        throws IOException
    {
        if(results == null)
            return;
        for(Iterator iterator = results.keySet().iterator(); iterator.hasNext();)
        {
            ResultSinkInfo sink = (ResultSinkInfo)iterator.next();
            wr.write((new StringBuilder()).append("Found a flow to sink ").append(sink).append(", from the following sources:\n").toString());
            Iterator iterator1 = results.get(sink).iterator();
            while(iterator1.hasNext()) 
            {
                ResultSourceInfo source = (ResultSourceInfo)iterator1.next();
                wr.write((new StringBuilder()).append("\t- ").append(source.getStmt()).append("\n").toString());
                if(source.getPath() != null)
                    wr.write((new StringBuilder()).append("\t\ton Path ").append(Arrays.toString(source.getPath())).append("\n").toString());
            }
        }

    }

    public void clear()
    {
        results = null;
    }

    public int getTerminationState()
    {
        return terminationState;
    }

    public void setTerminationState(int terminationState)
    {
        this.terminationState = terminationState;
    }

    public boolean wasAbortedTimeout()
    {
        return (terminationState & 1) == 1 || (terminationState & 4) == 4;
    }

    public boolean wasTerminatedOutOfMemory()
    {
        return (terminationState & 2) == 2 || (terminationState & 8) == 8;
    }

    public InfoflowPerformanceData getPerformanceData()
    {
        return performanceData;
    }

    public void setPerformanceData(InfoflowPerformanceData performanceData)
    {
        this.performanceData = performanceData;
    }

    public void addPerformanceData(InfoflowPerformanceData performanceData)
    {
        if(performanceData == this.performanceData)
            return;
        if(this.performanceData == null)
            this.performanceData = performanceData;
        else
            this.performanceData.add(performanceData);
    }

    public void remove(DataFlowResult result)
    {
        results.remove(result.getSink(), result.getSource());
    }

    public String toString()
    {
        if(results == null)
            return "<no results>";
        boolean isFirst = true;
        StringBuilder sb = new StringBuilder();
        for(Iterator iterator = results.keySet().iterator(); iterator.hasNext();)
        {
            ResultSinkInfo sink = (ResultSinkInfo)iterator.next();
            Iterator iterator1 = results.get(sink).iterator();
            while(iterator1.hasNext()) 
            {
                ResultSourceInfo source = (ResultSourceInfo)iterator1.next();
                if(!isFirst)
                    sb.append(", ");
                isFirst = false;
                sb.append(source);
                sb.append(" -> ");
                sb.append(sink);
            }
        }

        return sb.toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (exceptions != null ? exceptions.hashCode() : 0);
        result = 31 * result + (performanceData != null ? performanceData.hashCode() : 0);
        result = 31 * result + (results != null ? results.hashCode() : 0);
        result = 31 * result + terminationState;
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
        InfoflowResults other = (InfoflowResults)obj;
        if(exceptions == null)
        {
            if(other.exceptions != null)
                return false;
        } else
        if(!exceptions.equals(other.exceptions))
            return false;
        if(performanceData == null)
        {
            if(other.performanceData != null)
                return false;
        } else
        if(!performanceData.equals(other.performanceData))
            return false;
        if(results == null)
        {
            if(other.results != null)
                return false;
        } else
        if(!results.equals(other.results))
            return false;
        return terminationState == other.terminationState;
    }

    public static final int TERMINATION_SUCCESS = 0;
    public static final int TERMINATION_DATA_FLOW_TIMEOUT = 1;
    public static final int TERMINATION_DATA_FLOW_OOM = 2;
    public static final int TERMINATION_PATH_RECONSTRUCTION_TIMEOUT = 4;
    public static final int TERMINATION_PATH_RECONSTRUCTION_OOM = 8;
    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/results/InfoflowResults);
    protected volatile MultiMap results;
    protected volatile InfoflowPerformanceData performanceData;
    protected volatile List exceptions;
    protected int terminationState;

}
