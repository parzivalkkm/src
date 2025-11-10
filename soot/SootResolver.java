// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootResolver.java

package soot;

import beaver.Parser;
import com.google.common.base.Optional;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.JastAddJ.BytecodeParser;
import soot.JastAddJ.CompilationUnit;
import soot.JastAddJ.JastAddJavaParser;
import soot.JastAddJ.JavaParser;
import soot.JastAddJ.Program;
import soot.javaToJimple.IInitialResolver;
import soot.options.Options;
import soot.util.Chain;
import soot.util.ConcurrentHashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot:
//            SootClass, SootModuleInfo, SootMethod, SootField, 
//            RefType, ArrayType, Type, Scene, 
//            ClassSource, ModuleUtil, G, ModulePathSourceLocator, 
//            SourceLocator, Singletons

public class SootResolver
{
    public class SootClassNotFoundException extends RuntimeException
    {

        private static final long serialVersionUID = 0x15b287e6f0086743L;
        final SootResolver this$0;

        public SootClassNotFoundException(String s)
        {
            this.this$0 = SootResolver.this;
            super(s);
        }
    }


    public SootResolver(Singletons.Global g)
    {
        classToTypesSignature = new ConcurrentHashMultiMap();
        classToTypesHierarchy = new ConcurrentHashMultiMap();
        program = null;
        worklist[1] = new ArrayDeque();
        worklist[2] = new ArrayDeque();
        worklist[3] = new ArrayDeque();
    }

    protected void initializeProgram()
    {
        if(Options.v().src_prec() != 6)
        {
            program = new Program();
            program.state().reset();
            program.initBytecodeReader(new BytecodeParser());
            program.initJavaParser(new JavaParser() {

                public CompilationUnit parse(InputStream is, String fileName)
                    throws IOException, beaver.Parser.Exception
                {
                    return (new JastAddJavaParser()).parse(is, fileName);
                }

                final SootResolver this$0;

            
            {
                this.this$0 = SootResolver.this;
                super();
            }
            }
);
            soot.JastAddJ.Options options = program.options();
            options.initOptions();
            options.addKeyValueOption("-classpath");
            options.setValueForOption(Scene.v().getSootClassPath(), "-classpath");
            switch(Options.v().src_prec())
            {
            case 4: // '\004'
                program.setSrcPrec(1);
                break;

            case 1: // '\001'
                program.setSrcPrec(2);
                break;

            case 2: // '\002'
                program.setSrcPrec(2);
                break;
            }
            program.initPaths();
        }
    }

    public static SootResolver v()
    {
        if(ModuleUtil.module_mode())
            return G.v().soot_SootModuleResolver();
        else
            return G.v().soot_SootResolver();
    }

    protected boolean resolveEverything()
    {
        Options opts = Options.v();
        if(opts.on_the_fly())
            return false;
        else
            return opts.whole_program() || opts.whole_shimple() || opts.full_resolver() || opts.output_format() == 15;
    }

    public SootClass makeClassRef(String className)
    {
        if(className.length() == 0)
            throw new RuntimeException("Classname must not be empty!");
        Scene scene = Scene.v();
        if(scene.containsClass(className))
            return scene.getSootClass(className);
        SootClass newClass;
        if(className.endsWith("module-info"))
            newClass = new SootModuleInfo(className, null);
        else
            newClass = new SootClass(className);
        newClass.setResolvingLevel(0);
        scene.addClass(newClass);
        return newClass;
    }

    public SootClass resolveClass(String className, int desiredLevel)
    {
        SootClass resolvedClass = null;
        try
        {
            resolvedClass = makeClassRef(className);
            addToResolveWorklist(resolvedClass, desiredLevel);
            processResolveWorklist();
            return resolvedClass;
        }
        catch(SootClassNotFoundException e)
        {
            if(resolvedClass != null)
            {
                if(!$assertionsDisabled && resolvedClass.resolvingLevel() != 0)
                    throw new AssertionError();
                Scene.v().removeClass(resolvedClass);
            }
            throw e;
        }
    }

    protected void processResolveWorklist()
    {
        Scene scene;
        boolean resolveEverything;
        boolean no_bodies_for_excluded;
        int i;
        scene = Scene.v();
        resolveEverything = resolveEverything();
        no_bodies_for_excluded = Options.v().no_bodies_for_excluded();
        i = 3;
_L2:
        if(i < 1)
            break; /* Loop/switch isn't completed */
        Deque currWorklist = worklist[i];
        do
        {
label0:
            {
                SootClass sc;
                do
                {
                    if(currWorklist.isEmpty())
                        break label0;
                    sc = (SootClass)currWorklist.pop();
                    if(!resolveEverything)
                        break;
                    boolean onlySignatures = sc.isPhantom() || no_bodies_for_excluded && scene.isExcluded(sc) && !scene.isBasicClass(sc.getName());
                    if(onlySignatures)
                    {
                        bringToSignatures(sc);
                        sc.setPhantomClass();
                        SootMethod m;
                        for(Iterator iterator = sc.getMethods().iterator(); iterator.hasNext(); m.setPhantom(true))
                            m = (SootMethod)iterator.next();

                        Iterator iterator1 = sc.getFields().iterator();
                        while(iterator1.hasNext()) 
                        {
                            SootField f = (SootField)iterator1.next();
                            f.setPhantom(true);
                        }
                    } else
                    {
                        bringToBodies(sc);
                    }
                } while(true);
                switch(i)
                {
                case 3: // '\003'
                    bringToBodies(sc);
                    break;

                case 2: // '\002'
                    bringToSignatures(sc);
                    break;

                case 1: // '\001'
                    bringToHierarchy(sc);
                    break;
                }
            }
        } while(true);
        worklist[i] = new ArrayDeque(0);
        i--;
        if(true) goto _L2; else goto _L1
_L1:
    }

    protected void addToResolveWorklist(Type type, int level)
    {
        if(type instanceof RefType)
            addToResolveWorklist(((RefType)type).getSootClass(), level);
        else
        if(type instanceof ArrayType)
            addToResolveWorklist(((ArrayType)type).baseType, level);
    }

    protected void addToResolveWorklist(SootClass sc, int desiredLevel)
    {
        if(sc.resolvingLevel() >= desiredLevel)
        {
            return;
        } else
        {
            worklist[desiredLevel].add(sc);
            return;
        }
    }

    protected void bringToHierarchy(SootClass sc)
    {
        if(sc.resolvingLevel() >= 1)
            return;
        if(Options.v().debug_resolver())
            logger.debug((new StringBuilder()).append("bringing to HIERARCHY: ").append(sc).toString());
        sc.setResolvingLevel(1);
        bringToHierarchyUnchecked(sc);
    }

    protected void bringToHierarchyUnchecked(SootClass sc)
    {
        String className;
        ClassSource is;
        className = sc.getName();
        if(ModuleUtil.module_mode())
            is = ModulePathSourceLocator.v().getClassSource(className, Optional.fromNullable(sc.moduleName));
        else
            is = SourceLocator.v().getClassSource(className);
        boolean modelAsPhantomRef = is == null;
        if(modelAsPhantomRef)
        {
            if(!Scene.v().allowsPhantomRefs())
            {
                String suffix = "";
                if("java.lang.Object".equals(className))
                    suffix = " Try adding rt.jar to Soot's classpath, e.g.:\njava -cp sootclasses.jar soot.Main -cp .:/path/to/jdk/jre/lib/rt.jar <other options>";
                else
                if("javax.crypto.Cipher".equals(className))
                    suffix = " Try adding jce.jar to Soot's classpath, e.g.:\njava -cp sootclasses.jar soot.Main -cp .:/path/to/jdk/jre/lib/rt.jar:/path/to/jdk/jre/lib/jce.jar <other options>";
                throw new SootClassNotFoundException((new StringBuilder()).append("couldn't find class: ").append(className).append(" (is your soot-class-path set properly?)").append(suffix).toString());
            }
            sc.setPhantomClass();
        } else
        {
            soot.javaToJimple.IInitialResolver.Dependencies dependencies = is.resolve(sc);
            if(!dependencies.typesToSignature.isEmpty())
                classToTypesSignature.putAll(sc, dependencies.typesToSignature);
            if(!dependencies.typesToHierarchy.isEmpty())
                classToTypesHierarchy.putAll(sc, dependencies.typesToHierarchy);
        }
        if(is != null)
            is.close();
        break MISSING_BLOCK_LABEL_229;
        Exception exception;
        exception;
        if(is != null)
            is.close();
        throw exception;
        reResolveHierarchy(sc, 1);
        return;
    }

    public void reResolveHierarchy(SootClass sc, int level)
    {
        SootClass superClass = sc.getSuperclassUnsafe();
        if(superClass != null)
            addToResolveWorklist(superClass, level);
        SootClass outerClass = sc.getOuterClassUnsafe();
        if(outerClass != null)
            addToResolveWorklist(outerClass, level);
        SootClass iface;
        for(Iterator iterator = sc.getInterfaces().iterator(); iterator.hasNext(); addToResolveWorklist(iface, level))
            iface = (SootClass)iterator.next();

    }

    protected void bringToSignatures(SootClass sc)
    {
        if(sc.resolvingLevel() >= 2)
            return;
        bringToHierarchy(sc);
        if(Options.v().debug_resolver())
            logger.debug((new StringBuilder()).append("bringing to SIGNATURES: ").append(sc).toString());
        sc.setResolvingLevel(2);
        bringToSignaturesUnchecked(sc);
    }

    protected void bringToSignaturesUnchecked(SootClass sc)
    {
        SootField f;
        for(Iterator iterator = sc.getFields().iterator(); iterator.hasNext(); addToResolveWorklist(f.getType(), 1))
            f = (SootField)iterator.next();

        Iterator iterator1 = sc.getMethods().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            SootMethod m = (SootMethod)iterator1.next();
            addToResolveWorklist(m.getReturnType(), 1);
            Type ptype;
            for(Iterator iterator2 = m.getParameterTypes().iterator(); iterator2.hasNext(); addToResolveWorklist(ptype, 1))
                ptype = (Type)iterator2.next();

            List exceptions = m.getExceptionsUnsafe();
            if(exceptions != null)
            {
                Iterator iterator3 = exceptions.iterator();
                while(iterator3.hasNext()) 
                {
                    SootClass exception = (SootClass)iterator3.next();
                    addToResolveWorklist(exception, 1);
                }
            }
        } while(true);
        reResolveHierarchy(sc, 2);
    }

    protected void bringToBodies(SootClass sc)
    {
        if(sc.resolvingLevel() >= 3)
            return;
        bringToSignatures(sc);
        if(Options.v().debug_resolver())
            logger.debug((new StringBuilder()).append("bringing to BODIES: ").append(sc).toString());
        sc.setResolvingLevel(3);
        bringToBodiesUnchecked(sc);
    }

    protected void bringToBodiesUnchecked(SootClass sc)
    {
        Collection references = classToTypesHierarchy.get(sc);
        if(references != null)
        {
            Type t;
            for(Iterator iterator = references.iterator(); iterator.hasNext(); addToResolveWorklist(t, 1))
                t = (Type)iterator.next();

        }
        references = classToTypesSignature.get(sc);
        if(references != null)
        {
            Type t;
            for(Iterator iterator1 = references.iterator(); iterator1.hasNext(); addToResolveWorklist(t, 2))
                t = (Type)iterator1.next();

        }
    }

    public void reResolve(SootClass cl, int newResolvingLevel)
    {
        int resolvingLevel = cl.resolvingLevel();
        if(resolvingLevel >= newResolvingLevel)
        {
            return;
        } else
        {
            reResolveHierarchy(cl, 1);
            cl.setResolvingLevel(newResolvingLevel);
            addToResolveWorklist(cl, resolvingLevel);
            processResolveWorklist();
            return;
        }
    }

    public void reResolve(SootClass cl)
    {
        reResolve(cl, 1);
    }

    public Program getProgram()
    {
        if(program == null)
            initializeProgram();
        return program;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/SootResolver);
    protected MultiMap classToTypesSignature;
    protected MultiMap classToTypesHierarchy;
    private final Deque worklist[] = new Deque[4];
    private Program program;
    static final boolean $assertionsDisabled = !soot/SootResolver.desiredAssertionStatus();

}
