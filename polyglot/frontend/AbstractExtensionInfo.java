// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractExtensionInfo.java

package polyglot.frontend;

import java.io.*;
import java.util.*;
import polyglot.ast.Node;
import polyglot.ast.NodeFactory;
import polyglot.main.Options;
import polyglot.main.Report;
import polyglot.types.Context;
import polyglot.types.TypeSystem;
import polyglot.types.reflect.ClassFile;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.frontend:
//            Stats, SourceJob, Pass, CyclicDependencyException, 
//            Source, GlobalBarrierPass, SourceLoader, TargetFactory, 
//            InnerJob, BarrierPass, ExtensionInfo, Compiler, 
//            Job, FileSource, JobExt, Parser

public abstract class AbstractExtensionInfo
    implements ExtensionInfo
{

    public AbstractExtensionInfo()
    {
        ts = null;
        nf = null;
        source_loader = null;
        target_factory = null;
    }

    public Options getOptions()
    {
        if(options == null)
            options = createOptions();
        return options;
    }

    protected Options createOptions()
    {
        return new Options(this);
    }

    public Stats getStats()
    {
        if(stats == null)
            stats = new Stats(this);
        return stats;
    }

    public Compiler compiler()
    {
        return compiler;
    }

    public void initCompiler(Compiler compiler)
    {
        this.compiler = compiler;
        jobs = new HashMap();
        worklist = new LinkedList();
        compiler.addExtension(this);
        currentJob = null;
        typeSystem();
        nodeFactory();
        initTypeSystem();
    }

    protected abstract void initTypeSystem();

    public boolean runToCompletion()
    {
        boolean okay = true;
        do
        {
            if(!okay || worklist.isEmpty())
                break;
            SourceJob job = selectJobFromWorklist();
            if(Report.should_report("frontend", 1))
                Report.report(1, "Running job " + job);
            okay &= runAllPasses(job);
            if(job.completed())
            {
                jobs.put(job.source(), COMPLETED_JOB);
                if(Report.should_report("frontend", 1))
                    Report.report(1, "Completed job " + job);
            } else
            {
                if(Report.should_report("frontend", 1))
                    Report.report(1, "Failed to complete job " + job);
                worklist.add(job);
            }
        } while(true);
        if(Report.should_report("frontend", 1))
            Report.report(1, "Finished all passes -- " + (okay ? "okay" : "failed"));
        return okay;
    }

    protected SourceJob selectJobFromWorklist()
    {
        return (SourceJob)worklist.remove(0);
    }

    public boolean readSource(FileSource source)
    {
        SourceJob job = addJob(source);
        if(job == null)
            return true;
        Pass.ID barrier;
        if(currentJob != null)
        {
            if(currentJob.sourceJob().lastBarrier() == null)
                throw new InternalCompilerError("A Source Job which has not reached a barrier cannot read another source file.");
            barrier = currentJob.sourceJob().lastBarrier().id();
        } else
        {
            barrier = Pass.FIRST_BARRIER;
        }
        return runToPass(job, barrier) && runToPass(job, Pass.FIRST_BARRIER);
    }

    public boolean runAllPasses(Job job)
    {
        List pending = job.pendingPasses();
        if(!pending.isEmpty())
        {
            Pass lastPass = (Pass)pending.get(pending.size() - 1);
            return runToPass(job, lastPass);
        } else
        {
            return true;
        }
    }

    public boolean runToPass(Job job, Pass.ID goal)
    {
        if(Report.should_report("frontend", 1))
            Report.report(1, "Running " + job + " to pass named " + goal);
        if(job.completed(goal))
        {
            return true;
        } else
        {
            Pass pass = job.passByID(goal);
            return runToPass(job, pass);
        }
    }

    public boolean runToPass(Job job, Pass goal)
    {
        if(Report.should_report("frontend", 1))
            Report.report(1, "Running " + job + " to pass " + goal);
        Pass pass;
        do
        {
            if(job.pendingPasses().isEmpty())
                break;
            pass = (Pass)job.pendingPasses().get(0);
            try
            {
                runPass(job, pass);
            }
            catch(CyclicDependencyException e)
            {
                job.finishPass(pass, false);
            }
        } while(pass != goal);
        if(job.completed() && Report.should_report("frontend", 1))
            Report.report(1, "Job " + job + " completed");
        return job.status();
    }

    protected void runPass(Job job, Pass pass)
        throws CyclicDependencyException
    {
        try
        {
            enforceInvariants(job, pass);
        }
        catch(CyclicDependencyException e)
        {
            return;
        }
        if(getOptions().disable_passes.contains(pass.name()))
        {
            if(Report.should_report("frontend", 1))
                Report.report(1, "Skipping pass " + pass);
            job.finishPass(pass, true);
            return;
        }
        if(Report.should_report("frontend", 1))
            Report.report(1, "Trying to run pass " + pass + " in " + job);
        if(job.isRunning())
            throw new CyclicDependencyException(job + " cannot reach pass " + pass);
        pass.resetTimers();
        boolean result = false;
        if(job.status())
        {
            Job oldCurrentJob = currentJob;
            currentJob = job;
            Report.should_report.push(pass.name());
            Pass oldPass = oldCurrentJob == null ? null : oldCurrentJob.runningPass();
            if(oldPass != null)
                oldPass.toggleTimers(true);
            job.setRunningPass(pass);
            pass.toggleTimers(false);
            result = pass.run();
            pass.toggleTimers(false);
            job.setRunningPass(null);
            Report.should_report.pop();
            currentJob = oldCurrentJob;
            if(oldPass != null)
                oldPass.toggleTimers(true);
            if(getOptions().print_ast.contains(pass.name()))
            {
                System.err.println("----------------------------------------------------------------");
                System.err.println("Pretty-printing AST for " + job + " after " + pass.name());
                PrettyPrinter pp = new PrettyPrinter();
                pp.printAst(job.ast(), new CodeWriter(System.err, 78));
            }
            if(getOptions().dump_ast.contains(pass.name()))
            {
                System.err.println("----------------------------------------------------------------");
                System.err.println("Dumping AST for " + job + " after " + pass.name());
                NodeVisitor dumper = new DumpAst(new CodeWriter(System.err, 78));
                dumper = dumper.begin();
                job.ast().visit(dumper);
                dumper.finish();
            }
        }
        Stats stats = getStats();
        stats.accumPassTimes(pass.id(), pass.inclusiveTime(), pass.exclusiveTime());
        if(Report.should_report("time", 2))
            Report.report(2, "Finished " + pass + " status=" + str(result) + " inclusive_time=" + pass.inclusiveTime() + " exclusive_time=" + pass.exclusiveTime());
        else
        if(Report.should_report("frontend", 1))
            Report.report(1, "Finished " + pass + " status=" + str(result));
        job.finishPass(pass, result);
    }

    protected void enforceInvariants(Job job, Pass pass)
        throws CyclicDependencyException
    {
        SourceJob srcJob = job.sourceJob();
        if(srcJob == null)
            return;
        BarrierPass lastBarrier = srcJob.lastBarrier();
        if(lastBarrier != null)
        {
            List allDependentSrcs = new ArrayList(srcJob.dependencies());
            Iterator i = allDependentSrcs.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                Source s = (Source)i.next();
                Object o = jobs.get(s);
                if(o != COMPLETED_JOB)
                {
                    if(o == null)
                        throw new InternalCompilerError("Unknown source " + s);
                    SourceJob sj = (SourceJob)o;
                    if(sj.pending(lastBarrier.id()))
                    {
                        if(Report.should_report("frontend", 3))
                            Report.report(3, "Running " + sj + " to " + lastBarrier.id() + " for " + srcJob);
                        runToPass(sj, lastBarrier.id());
                    }
                }
            } while(true);
        }
        if(pass instanceof GlobalBarrierPass)
        {
            for(LinkedList barrierWorklist = new LinkedList(jobs.values()); !barrierWorklist.isEmpty();)
            {
                Object o = barrierWorklist.removeFirst();
                if(o == COMPLETED_JOB)
                    break;
                SourceJob sj = (SourceJob)o;
                if(sj.completed(pass.id()) || sj.nextPass() == sj.passByID(pass.id()))
                    break;
                Pass beforeGlobal = sj.getPreviousTo(pass.id());
                if(Report.should_report("frontend", 3))
                    Report.report(3, "Running " + sj + " to " + beforeGlobal.id() + " for " + srcJob);
                Pass p;
                do
                {
                    if(sj.pendingPasses().isEmpty())
                        break;
                    p = (Pass)sj.pendingPasses().get(0);
                    runPass(sj, p);
                } while(p != beforeGlobal);
            }

        }
    }

    private static String str(boolean okay)
    {
        if(okay)
            return "done";
        else
            return "failed";
    }

    public String[] fileExtensions()
    {
        String sx[] = getOptions() != null ? getOptions().source_ext : null;
        if(sx == null)
            sx = defaultFileExtensions();
        if(sx.length == 0)
            return defaultFileExtensions();
        else
            return sx;
    }

    public String[] defaultFileExtensions()
    {
        String ext = defaultFileExtension();
        return (new String[] {
            ext
        });
    }

    public SourceLoader sourceLoader()
    {
        if(source_loader == null)
            source_loader = new SourceLoader(this, getOptions().source_path);
        return source_loader;
    }

    public TargetFactory targetFactory()
    {
        if(target_factory == null)
            target_factory = new TargetFactory(getOptions().output_directory, getOptions().output_ext, getOptions().output_stdout);
        return target_factory;
    }

    protected abstract TypeSystem createTypeSystem();

    public TypeSystem typeSystem()
    {
        if(ts == null)
            ts = createTypeSystem();
        return ts;
    }

    protected abstract NodeFactory createNodeFactory();

    public NodeFactory nodeFactory()
    {
        if(nf == null)
            nf = createNodeFactory();
        return nf;
    }

    public JobExt jobExt()
    {
        return null;
    }

    public void addDependencyToCurrentJob(Source s)
    {
        if(s == null)
            return;
        if(currentJob != null)
        {
            Object o = jobs.get(s);
            if(o != COMPLETED_JOB)
            {
                if(Report.should_report("frontend", 2))
                    Report.report(2, "Adding dependency from " + currentJob.source() + " to " + s);
                currentJob.sourceJob().addDependency(s);
            }
        } else
        {
            throw new InternalCompilerError("No current job!");
        }
    }

    public SourceJob addJob(Source source)
    {
        return addJob(source, null);
    }

    public SourceJob addJob(Source source, Node ast)
    {
        Object o = jobs.get(source);
        SourceJob job = null;
        if(o == COMPLETED_JOB)
            return null;
        if(o == null)
        {
            job = createSourceJob(source, ast);
            jobs.put(source, job);
            worklist.addLast(job);
            if(Report.should_report("frontend", 3))
                Report.report(3, "Adding job for " + source + " at the " + "request of job " + currentJob);
        } else
        {
            job = (SourceJob)o;
        }
        if(currentJob instanceof SourceJob)
            ((SourceJob)currentJob).addDependency(source);
        return job;
    }

    protected SourceJob createSourceJob(Source source, Node ast)
    {
        return new SourceJob(this, jobExt(), source, ast);
    }

    protected Job createJob(Node ast, Context context, Job outer, Pass.ID begin, Pass.ID end)
    {
        return new InnerJob(this, jobExt(), ast, context, outer, begin, end);
    }

    public Job spawnJob(Context c, Node ast, Job outerJob, Pass.ID begin, Pass.ID end)
    {
        Job j = createJob(ast, c, outerJob, begin, end);
        if(Report.should_report("frontend", 1))
            Report.report(1, this + " spawning " + j);
        runAllPasses(j);
        return j;
    }

    public abstract Parser parser(Reader reader, FileSource filesource, ErrorQueue errorqueue);

    public void replacePass(List passes, Pass.ID id, List newPasses)
    {
        for(ListIterator i = passes.listIterator(); i.hasNext();)
        {
            Pass p = (Pass)i.next();
            if(p.id() == id)
            {
                if(p instanceof BarrierPass)
                    throw new InternalCompilerError("Cannot replace a barrier pass.");
                i.remove();
                for(Iterator j = newPasses.iterator(); j.hasNext(); i.add(j.next()));
                return;
            }
        }

        throw new InternalCompilerError("Pass " + id + " not found.");
    }

    public void removePass(List passes, Pass.ID id)
    {
        for(ListIterator i = passes.listIterator(); i.hasNext();)
        {
            Pass p = (Pass)i.next();
            if(p.id() == id)
                if(p instanceof BarrierPass)
                {
                    throw new InternalCompilerError("Cannot remove a barrier pass.");
                } else
                {
                    i.remove();
                    return;
                }
        }

        throw new InternalCompilerError("Pass " + id + " not found.");
    }

    public void beforePass(List passes, Pass.ID id, List newPasses)
    {
        for(ListIterator i = passes.listIterator(); i.hasNext();)
        {
            Pass p = (Pass)i.next();
            if(p.id() == id)
            {
                i.previous();
                for(Iterator j = newPasses.iterator(); j.hasNext(); i.add(j.next()));
                return;
            }
        }

        throw new InternalCompilerError("Pass " + id + " not found.");
    }

    public void afterPass(List passes, Pass.ID id, List newPasses)
    {
        for(ListIterator i = passes.listIterator(); i.hasNext();)
        {
            Pass p = (Pass)i.next();
            if(p.id() == id)
            {
                for(Iterator j = newPasses.iterator(); j.hasNext(); i.add(j.next()));
                return;
            }
        }

        throw new InternalCompilerError("Pass " + id + " not found.");
    }

    public void replacePass(List passes, Pass.ID id, Pass pass)
    {
        replacePass(passes, id, Collections.singletonList(pass));
    }

    public void beforePass(List passes, Pass.ID id, Pass pass)
    {
        beforePass(passes, id, Collections.singletonList(pass));
    }

    public void afterPass(List passes, Pass.ID id, Pass pass)
    {
        afterPass(passes, id, Collections.singletonList(pass));
    }

    public abstract List passes(Job job);

    public List passes(Job job, Pass.ID begin, Pass.ID end)
    {
        List l = passes(job);
        Pass p = null;
        Iterator i = l.iterator();
        do
        {
            if(!i.hasNext())
                break;
            p = (Pass)i.next();
            if(begin == p.id())
                break;
            if(!(p instanceof BarrierPass))
                i.remove();
        } while(true);
        for(; p.id() != end && i.hasNext(); p = (Pass)i.next());
        for(; i.hasNext(); i.remove())
            p = (Pass)i.next();

        return l;
    }

    public String toString()
    {
        return getClass().getName() + " worklist=" + worklist;
    }

    public ClassFile createClassFile(File classFileSource, byte code[])
    {
        return new ClassFile(classFileSource, code, this);
    }

    protected Compiler compiler;
    private Options options;
    protected TypeSystem ts;
    protected NodeFactory nf;
    protected SourceLoader source_loader;
    protected TargetFactory target_factory;
    protected Stats stats;
    protected LinkedList worklist;
    protected Map jobs;
    protected static final Object COMPLETED_JOB = "COMPLETED JOB";
    protected Job currentJob;

}
