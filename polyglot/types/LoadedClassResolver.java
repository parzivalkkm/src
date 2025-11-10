// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoadedClassResolver.java

package polyglot.types;

import java.io.InvalidClassException;
import java.util.*;
import polyglot.main.Report;
import polyglot.main.Version;
import polyglot.types.reflect.ClassFile;
import polyglot.types.reflect.ClassFileLoader;
import polyglot.types.reflect.ClassPathLoader;
import polyglot.util.CollectionUtil;
import polyglot.util.TypeEncoder;

// Referenced classes of package polyglot.types:
//            ClassResolver, NoClassException, SemanticException, ClassType, 
//            BadSerializationException, CachingResolver, TopLevelResolver, TypeSystem, 
//            Named

public class LoadedClassResolver extends ClassResolver
    implements TopLevelResolver
{

    public LoadedClassResolver(TypeSystem ts, String classpath, ClassFileLoader loader, Version version, boolean allowRawClasses)
    {
        this.ts = ts;
        te = new TypeEncoder(ts);
        this.loader = new ClassPathLoader(classpath, loader);
        this.version = version;
        nocache = new HashSet();
        this.allowRawClasses = allowRawClasses;
    }

    public boolean packageExists(String name)
    {
        return loader.packageExists(name);
    }

    protected ClassFile loadFile(String name)
    {
        if(nocache.contains(name))
            return null;
        ClassFile clazz;
        clazz = loader.loadClass(name);
        if(clazz == null)
        {
            if(Report.should_report(report_topics, 4))
                Report.report(4, "Class " + name + " not found in classpath " + loader.classpath());
            break MISSING_BLOCK_LABEL_171;
        }
        if(Report.should_report(report_topics, 4))
            Report.report(4, "Class " + name + " found in classpath " + loader.classpath());
        return clazz;
        ClassFormatError e;
        e;
        if(Report.should_report(report_topics, 4))
            Report.report(4, "Class " + name + " format error");
        nocache.add(name);
        return null;
    }

    public Named find(String name)
        throws SemanticException
    {
        if(Report.should_report(report_topics, 3))
            Report.report(3, "LoadedCR.find(" + name + ")");
        ClassFile clazz = loadFile(name);
        if(clazz == null)
            throw new NoClassException(name);
        if(clazz.encodedClassType(version.name()) != null)
        {
            if(Report.should_report(report_topics, 4))
                Report.report(4, "Using encoded class type for " + name);
            return getEncodedType(clazz, name);
        }
        if(allowRawClasses)
        {
            if(Report.should_report(report_topics, 4))
                Report.report(4, "Using raw class file for " + name);
            return clazz.type(ts);
        } else
        {
            throw new SemanticException("Unable to find a suitable definition of \"" + name + "\". A class file was found," + " but it did not contain appropriate information for this" + " language extension. If the source for this file is written" + " in the language extension, try recompiling the source code.");
        }
    }

    protected ClassType getEncodedType(ClassFile clazz, String name)
        throws SemanticException
    {
        int comp = checkCompilerVersion(clazz.compilerVersion(version.name()));
        if(comp == -1)
            throw new SemanticException("Unable to find a suitable definition of " + clazz.name() + ". Try recompiling or obtaining " + " a newer version of the class file.");
        ClassType dt;
        try
        {
            dt = (ClassType)te.decode(clazz.encodedClassType(version.name()));
        }
        catch(InvalidClassException e)
        {
            throw new BadSerializationException(clazz.name());
        }
        ((CachingResolver)ts.systemResolver()).addNamed(name, dt);
        if(Report.should_report(report_topics, 2))
            Report.report(2, "Returning serialized ClassType for " + clazz.name() + ".");
        return dt;
    }

    protected int checkCompilerVersion(String clazzVersion)
    {
        StringTokenizer st;
        if(clazzVersion == null)
            return -1;
        st = new StringTokenizer(clazzVersion, ".");
        int v;
        Version version;
        v = Integer.parseInt(st.nextToken());
        version = this.version;
        if(v != version.major())
            return -1;
        v = Integer.parseInt(st.nextToken());
        NumberFormatException e;
        return v == version.minor() ? 0 : 1;
        e;
        return -1;
    }

    protected static final int NOT_COMPATIBLE = -1;
    protected static final int MINOR_NOT_COMPATIBLE = 1;
    protected static final int COMPATIBLE = 0;
    TypeSystem ts;
    TypeEncoder te;
    ClassPathLoader loader;
    Version version;
    Set nocache;
    boolean allowRawClasses;
    static final Collection report_topics = CollectionUtil.list("types", "resolver", "loader");

}
