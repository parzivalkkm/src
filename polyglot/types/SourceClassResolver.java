// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceClassResolver.java

package polyglot.types;

import java.util.Date;
import polyglot.frontend.*;
import polyglot.main.Report;
import polyglot.main.Version;
import polyglot.types.reflect.ClassFile;
import polyglot.types.reflect.ClassFileLoader;

// Referenced classes of package polyglot.types:
//            LoadedClassResolver, BadSerializationException, SemanticException, NoClassException, 
//            TypeSystem, TableResolver, Named

public class SourceClassResolver extends LoadedClassResolver
{

    public SourceClassResolver(Compiler compiler, ExtensionInfo ext, String classpath, ClassFileLoader loader, boolean allowRawClasses)
    {
        super(ext.typeSystem(), classpath, loader, ext.version(), allowRawClasses);
        this.compiler = compiler;
        this.ext = ext;
    }

    public boolean packageExists(String name)
    {
        return super.packageExists(name);
    }

    public Named find(String name)
        throws SemanticException
    {
        ClassFile clazz;
        ClassFile encodedClazz;
        FileSource source;
        if(Report.should_report(report_topics, 3))
            Report.report(3, "SourceCR.find(" + name + ")");
        clazz = null;
        encodedClazz = null;
        source = null;
        clazz = loadFile(name);
        if(clazz != null && clazz.encodedClassType(version.name()) != null)
        {
            if(Report.should_report(report_topics, 4))
                Report.report(4, "Class " + name + " has encoded type info");
            encodedClazz = clazz;
        }
        if(clazz != null && !allowRawClasses)
            clazz = null;
        source = ext.sourceLoader().classSource(name);
        if(Report.should_report(report_topics, 4))
            if(source == null)
                Report.report(4, "Class " + name + " not found in source file");
            else
                Report.report(4, "Class " + name + " found in source " + source);
        if(encodedClazz != null)
        {
            if(Report.should_report(report_topics, 4))
                Report.report(4, "Not using raw class file for " + name);
            clazz = null;
        }
        if(clazz != null && source != null)
        {
            long classModTime = clazz.rawSourceLastModified();
            long sourceModTime = source.lastModified().getTime();
            if(classModTime < sourceModTime)
            {
                if(Report.should_report(report_topics, 3))
                    Report.report(3, "Source file version is newer than compiled for " + name + ".");
                clazz = null;
            } else
            {
                source = null;
            }
        }
        if(encodedClazz != null && source != null)
        {
            long classModTime = encodedClazz.sourceLastModified(version.name());
            long sourceModTime = source.lastModified().getTime();
            int comp = checkCompilerVersion(encodedClazz.compilerVersion(version.name()));
            if(classModTime < sourceModTime)
            {
                if(Report.should_report(report_topics, 3))
                    Report.report(3, "Source file version is newer than compiled for " + name + ".");
                encodedClazz = null;
            } else
            if(comp != 0)
            {
                if(Report.should_report(report_topics, 3))
                    Report.report(3, "Incompatible source file version for " + name + ".");
                encodedClazz = null;
            }
        }
        if(encodedClazz == null)
            break MISSING_BLOCK_LABEL_565;
        if(Report.should_report(report_topics, 4))
            Report.report(4, "Using encoded class type for " + name);
        return getEncodedType(encodedClazz, name);
        BadSerializationException e;
        e;
        throw e;
        e;
        if(Report.should_report(report_topics, 4))
            Report.report(4, "Could not load encoded class " + name);
        encodedClazz = null;
        if(clazz != null)
        {
            if(Report.should_report(report_topics, 4))
                Report.report(4, "Using raw class file for " + name);
            return clazz.type(ts);
        }
        if(source != null)
        {
            if(Report.should_report(report_topics, 4))
                Report.report(4, "Using source file for " + name);
            return getTypeFromSource(source, name);
        }
        if(clazz != null && !allowRawClasses)
            throw new SemanticException("Class \"" + name + "\" not found." + " A class file was found, but it did not contain appropriate" + " information for the Polyglot-based compiler " + ext.compilerName() + ". Try using " + ext.compilerName() + " to recompile the source code.");
        else
            throw new NoClassException(name);
    }

    protected Named getTypeFromSource(FileSource source, String name)
        throws SemanticException
    {
        ext.readSource(source);
        return ts.parsedResolver().find(name);
    }

    Compiler compiler;
    ExtensionInfo ext;
}
