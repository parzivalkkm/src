// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensionInfo.java

package polyglot.frontend;

import java.io.File;
import java.io.Reader;
import java.util.List;
import polyglot.ast.Node;
import polyglot.ast.NodeFactory;
import polyglot.main.Options;
import polyglot.main.Version;
import polyglot.types.Context;
import polyglot.types.TypeSystem;
import polyglot.types.reflect.ClassFile;
import polyglot.util.ErrorQueue;

// Referenced classes of package polyglot.frontend:
//            CyclicDependencyException, Pass, Stats, Compiler, 
//            SourceLoader, Source, SourceJob, Job, 
//            FileSource, TargetFactory, Parser

public interface ExtensionInfo
{

    public abstract String compilerName();

    public abstract Version version();

    public abstract Options getOptions();

    public abstract Stats getStats();

    public abstract void initCompiler(Compiler compiler1);

    public abstract Compiler compiler();

    public abstract String[] fileExtensions();

    public abstract String[] defaultFileExtensions();

    public abstract String defaultFileExtension();

    public abstract TypeSystem typeSystem();

    public abstract NodeFactory nodeFactory();

    public abstract SourceLoader sourceLoader();

    public abstract void addDependencyToCurrentJob(Source source);

    public abstract SourceJob addJob(Source source);

    public abstract SourceJob addJob(Source source, Node node);

    public abstract Job spawnJob(Context context, Node node, Job job, Pass.ID id, Pass.ID id1);

    public abstract boolean runToCompletion();

    public abstract boolean runToPass(Job job, Pass.ID id)
        throws CyclicDependencyException;

    public abstract boolean runAllPasses(Job job);

    public abstract boolean readSource(FileSource filesource);

    public abstract TargetFactory targetFactory();

    public abstract Parser parser(Reader reader, FileSource filesource, ErrorQueue errorqueue);

    public abstract List passes(Job job);

    public abstract List passes(Job job, Pass.ID id, Pass.ID id1);

    public abstract void beforePass(List list, Pass.ID id, Pass pass);

    public abstract void beforePass(List list, Pass.ID id, List list1);

    public abstract void afterPass(List list, Pass.ID id, Pass pass);

    public abstract void afterPass(List list, Pass.ID id, List list1);

    public abstract void replacePass(List list, Pass.ID id, Pass pass);

    public abstract void replacePass(List list, Pass.ID id, List list1);

    public abstract void removePass(List list, Pass.ID id);

    public abstract ClassFile createClassFile(File file, byte abyte0[]);
}
