// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Compiler.java

package polyglot.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;
import polyglot.main.Options;
import polyglot.types.reflect.ClassFileLoader;
import polyglot.util.*;

// Referenced classes of package polyglot.frontend:
//            ExtensionInfo, SourceLoader, FileSource, Stats

public class Compiler
{

    public Compiler(ExtensionInfo extensionInfo)
    {
        this(extensionInfo, ((ErrorQueue) (new StdErrorQueue(System.err, extensionInfo.getOptions().error_count, extensionInfo.compilerName()))));
    }

    public Compiler(ExtensionInfo extensionInfo, ErrorQueue eq)
    {
        outputFiles = new HashSet();
        this.extensionInfo = extensionInfo;
        this.eq = eq;
        allExtensions = new ArrayList(2);
        loader = new ClassFileLoader(extensionInfo);
        extensionInfo.initCompiler(this);
    }

    public Collection outputFiles()
    {
        return outputFiles;
    }

    public boolean compile(Collection sources)
    {
        boolean okay = false;
        try
        {
            try
            {
                SourceLoader source_loader = sourceExtension().sourceLoader();
                FileSource source;
                for(Iterator i = sources.iterator(); i.hasNext(); sourceExtension().addJob(source))
                {
                    String sourceName = (String)i.next();
                    source = source_loader.fileSource(sourceName);
                    source.setUserSpecified(true);
                }

                okay = sourceExtension().runToCompletion();
            }
            catch(FileNotFoundException e)
            {
                eq.enqueue(2, "Cannot find source file \"" + e.getMessage() + "\".");
            }
            catch(IOException e)
            {
                eq.enqueue(2, e.getMessage());
            }
            catch(InternalCompilerError e)
            {
                try
                {
                    eq.enqueue(1, e.message(), e.position());
                }
                catch(ErrorLimitError e2) { }
                eq.flush();
                throw e;
            }
            catch(RuntimeException e)
            {
                eq.flush();
                throw e;
            }
        }
        catch(ErrorLimitError e) { }
        eq.flush();
        ExtensionInfo ext;
        for(Iterator i = allExtensions.iterator(); i.hasNext(); ext.getStats().report())
            ext = (ExtensionInfo)i.next();

        return okay;
    }

    public ClassFileLoader loader()
    {
        return loader;
    }

    public boolean useFullyQualifiedNames()
    {
        return extensionInfo.getOptions().fully_qualified_names;
    }

    public void addExtension(ExtensionInfo ext)
    {
        allExtensions.add(ext);
    }

    public List allExtensions()
    {
        return allExtensions;
    }

    public ExtensionInfo sourceExtension()
    {
        return extensionInfo;
    }

    public int outputWidth()
    {
        return extensionInfo.getOptions().output_width;
    }

    public boolean serializeClassInfo()
    {
        return extensionInfo.getOptions().serialize_type_info;
    }

    public ErrorQueue errorQueue()
    {
        return eq;
    }

    static Class _mthclass$(String x0)
    {
        return Class.forName(x0);
        ClassNotFoundException x1;
        x1;
        throw new NoClassDefFoundError(x1.getMessage());
    }

    private ExtensionInfo extensionInfo;
    private List allExtensions;
    private ErrorQueue eq;
    private ClassFileLoader loader;
    private Collection outputFiles;

    static 
    {
        try
        {
            ClassLoader loader = (polyglot.frontend.Compiler.class).getClassLoader();
            loader.loadClass("polyglot.util.StdErrorQueue");
        }
        catch(ClassNotFoundException e)
        {
            throw new InternalCompilerError(e.getMessage());
        }
    }
}
