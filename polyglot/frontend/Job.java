// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Job.java

package polyglot.frontend;

import java.util.*;
import polyglot.ast.Node;
import polyglot.types.Context;
import polyglot.util.*;

// Referenced classes of package polyglot.frontend:
//            Pass, BarrierPass, Compiler, SourceJob, 
//            Source, ExtensionInfo, JobExt

public abstract class Job
{

    public Job(ExtensionInfo lang, JobExt ext, Node ast)
    {
        this.lang = lang;
        this.ext = ext;
        this.ast = ast;
        passes = null;
        passMap = null;
        nextPass = 0;
        runningPass = null;
        status = true;
        initialErrorCount = 0;
        reportedErrors = false;
    }

    public JobExt ext()
    {
        return ext;
    }

    public BarrierPass lastBarrier()
    {
        for(int i = nextPass - 1; i >= 0; i--)
        {
            Pass pass = (Pass)passes.get(i);
            if(pass instanceof BarrierPass)
                return (BarrierPass)pass;
        }

        return null;
    }

    public void setRunningPass(Pass pass)
    {
        if(pass != null)
        {
            initialErrorCount = compiler().errorQueue().errorCount();
        } else
        {
            int errorCount = compiler().errorQueue().errorCount();
            if(errorCount > initialErrorCount)
                reportedErrors = true;
        }
        runningPass = pass;
    }

    public boolean isRunning()
    {
        return runningPass != null;
    }

    public Pass runningPass()
    {
        return runningPass;
    }

    public Node ast()
    {
        return ast;
    }

    public void ast(Node ast)
    {
        this.ast = ast;
    }

    public boolean reportedErrors()
    {
        return reportedErrors;
    }

    public void dump(CodeWriter cw)
    {
        if(ast != null)
            ast.dump(cw);
    }

    public Context context()
    {
        return null;
    }

    public abstract SourceJob sourceJob();

    public Source source()
    {
        return sourceJob().source();
    }

    public boolean userSpecified()
    {
        return source().userSpecified();
    }

    protected abstract List getPasses();

    public final List passes()
    {
        if(passes == null)
            init();
        return passes;
    }

    private Map passMap()
    {
        if(passMap == null)
            init();
        return passMap;
    }

    protected void init()
    {
        passes = new ArrayList(getPasses());
        passMap = new HashMap();
        for(int i = 0; i < passes.size(); i++)
        {
            Pass pass = (Pass)passes.get(i);
            passMap.put(pass.id(), new Integer(i));
        }

    }

    public boolean completed()
    {
        return pendingPasses().isEmpty();
    }

    public List completedPasses()
    {
        return passes().subList(0, nextPass);
    }

    public List pendingPasses()
    {
        return passes().subList(nextPass, passes.size());
    }

    public boolean completed(Pass.ID id)
    {
        Integer i = (Integer)passMap().get(id);
        return i != null && i.intValue() < nextPass;
    }

    public boolean pending(Pass.ID id)
    {
        Integer i = (Integer)passMap().get(id);
        return i != null && i.intValue() >= nextPass;
    }

    public Pass passByID(Pass.ID id)
    {
        Integer i = (Integer)passMap().get(id);
        if(i != null)
            return (Pass)passes().get(i.intValue());
        else
            throw new InternalCompilerError("No pass named \"" + id + "\".");
    }

    public Pass getPreviousTo(Pass.ID id)
    {
        Integer i = (Integer)passMap().get(id);
        if(i != null)
        {
            if(i.intValue() == 0)
                return null;
            else
                return (Pass)passes().get(i.intValue() - 1);
        } else
        {
            throw new InternalCompilerError("No pass named \"" + id + "\".");
        }
    }

    public Pass nextPass()
    {
        if(nextPass < passes().size())
        {
            Pass pass = (Pass)passes().get(nextPass);
            return pass;
        } else
        {
            return null;
        }
    }

    public boolean status()
    {
        return status;
    }

    public void finishPass(Pass p, boolean okay)
    {
        List passes = passes();
        status &= okay;
        for(int i = nextPass; i < passes.size(); i++)
        {
            Pass pass = (Pass)passes.get(i);
            if(pass == p)
            {
                nextPass = i + 1;
                return;
            }
        }

        throw new InternalCompilerError("Pass " + p + " was not a pending " + "pass.");
    }

    public ExtensionInfo extensionInfo()
    {
        return lang;
    }

    public Compiler compiler()
    {
        return lang.compiler();
    }

    public Job spawn(Context c, Node ast, Pass.ID begin, Pass.ID end)
    {
        return lang.spawnJob(c, ast, this, begin, end);
    }

    protected JobExt ext;
    protected ExtensionInfo lang;
    protected Node ast;
    protected ArrayList passes;
    protected int nextPass;
    protected Pass runningPass;
    protected boolean status;
    protected Map passMap;
    protected int initialErrorCount;
    protected boolean reportedErrors;
}
