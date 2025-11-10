// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EntryPoints.java

package soot;

import java.util.*;
import soot.dotnet.members.DotnetMethod;
import soot.options.Options;
import soot.util.Chain;
import soot.util.NumberedString;
import soot.util.StringNumberer;

// Referenced classes of package soot:
//            JavaMethods, SootMethod, SootClass, Scene, 
//            G, Singletons

public class EntryPoints
{

    public EntryPoints(Singletons.Global g)
    {
        StringNumberer subSigNumberer = Scene.v().getSubSigNumberer();
        if(Options.v().src_prec() == 7)
        {
            sigMain = subSigNumberer.findOrAdd("void Main(System.String[])");
            sigFinalize = subSigNumberer.findOrAdd("void Finalize()");
        } else
        {
            sigMain = subSigNumberer.findOrAdd("void main(java.lang.String[])");
            sigFinalize = subSigNumberer.findOrAdd("void finalize()");
        }
        sigExit = subSigNumberer.findOrAdd("void exit()");
        sigClinit = subSigNumberer.findOrAdd("void <clinit>()");
        sigInit = subSigNumberer.findOrAdd("void <init>()");
        sigStart = subSigNumberer.findOrAdd("void start()");
        sigRun = subSigNumberer.findOrAdd("void run()");
        sigObjRun = subSigNumberer.findOrAdd("java.lang.Object run()");
        sigForName = subSigNumberer.findOrAdd("java.lang.Class forName(java.lang.String)");
    }

    public static EntryPoints v()
    {
        return G.v().soot_EntryPoints();
    }

    protected void addMethod(List set, SootClass cls, NumberedString methodSubSig)
    {
        SootMethod sm = cls.getMethodUnsafe(methodSubSig);
        if(sm != null)
            set.add(sm);
    }

    protected void addMethod(List set, String methodSig)
    {
        Scene sc = Scene.v();
        if(sc.containsMethod(methodSig))
            set.add(sc.getMethod(methodSig));
    }

    public List application()
    {
        List ret = new ArrayList();
        Scene sc = Scene.v();
        if(sc.hasMainClass())
        {
            SootClass mainClass = sc.getMainClass();
            addMethod(ret, mainClass, sigMain);
            SootMethod clinit;
            for(Iterator iterator = clinitsOf(mainClass).iterator(); iterator.hasNext(); ret.add(clinit))
                clinit = (SootMethod)iterator.next();

        }
        return ret;
    }

    public List implicit()
    {
        List ret = new ArrayList();
        if(Options.v().src_prec() == 7)
        {
            return ret;
        } else
        {
            addMethod(ret, "<java.lang.System: void initializeSystemClass()>");
            addMethod(ret, "<java.lang.ThreadGroup: void <init>()>");
            addMethod(ret, "<java.lang.Thread: void exit()>");
            addMethod(ret, "<java.lang.ThreadGroup: void uncaughtException(java.lang.Thread,java.lang.Throwable)>");
            addMethod(ret, "<java.lang.ClassLoader: void <init>()>");
            addMethod(ret, "<java.lang.ClassLoader: java.lang.Class loadClassInternal(java.lang.String)>");
            addMethod(ret, "<java.lang.ClassLoader: void checkPackageAccess(java.lang.Class,java.security.ProtectionDomain)>");
            addMethod(ret, "<java.lang.ClassLoader: void addClass(java.lang.Class)>");
            addMethod(ret, "<java.lang.ClassLoader: long findNative(java.lang.ClassLoader,java.lang.String)>");
            addMethod(ret, "<java.security.PrivilegedActionException: void <init>(java.lang.Exception)>");
            addMethod(ret, "<java.lang.ref.Finalizer: void runFinalizer()>");
            addMethod(ret, "<java.lang.Thread: void <init>(java.lang.ThreadGroup,java.lang.Runnable)>");
            addMethod(ret, "<java.lang.Thread: void <init>(java.lang.ThreadGroup,java.lang.String)>");
            return ret;
        }
    }

    public List all()
    {
        List ret = new ArrayList();
        ret.addAll(application());
        ret.addAll(implicit());
        return ret;
    }

    public List clinits()
    {
        List ret = new ArrayList();
        SootClass cl;
        for(Iterator iterator = Scene.v().getClasses().iterator(); iterator.hasNext(); addMethod(ret, cl, sigClinit))
            cl = (SootClass)iterator.next();

        return ret;
    }

    public List inits()
    {
        List ret = new ArrayList();
        SootClass cl;
        for(Iterator iterator = Scene.v().getClasses().iterator(); iterator.hasNext(); addMethod(ret, cl, sigInit))
            cl = (SootClass)iterator.next();

        return ret;
    }

    public List allInits()
    {
        List ret = new ArrayList();
        for(Iterator iterator = Scene.v().getClasses().iterator(); iterator.hasNext();)
        {
            SootClass cl = (SootClass)iterator.next();
            Iterator iterator1 = cl.getMethods().iterator();
            while(iterator1.hasNext()) 
            {
                SootMethod m = (SootMethod)iterator1.next();
                if("<init>".equals(m.getName()))
                    ret.add(m);
            }
        }

        return ret;
    }

    public List methodsOfApplicationClasses()
    {
        List ret = new ArrayList();
        for(Iterator iterator = Scene.v().getApplicationClasses().iterator(); iterator.hasNext();)
        {
            SootClass cl = (SootClass)iterator.next();
            Iterator iterator1 = cl.getMethods().iterator();
            while(iterator1.hasNext()) 
            {
                SootMethod m = (SootMethod)iterator1.next();
                if(m.isConcrete())
                    ret.add(m);
            }
        }

        return ret;
    }

    public List mainsOfApplicationClasses()
    {
        List ret = new ArrayList();
        Iterator iterator = Scene.v().getApplicationClasses().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass cl = (SootClass)iterator.next();
            SootMethod m = Options.v().src_prec() != 7 ? cl.getMethodUnsafe("void main(java.lang.String[])") : cl.getMethodUnsafe("void Main(System.String[])");
            if(m != null && m.isConcrete())
                ret.add(m);
        } while(true);
        return ret;
    }

    public Iterable clinitsOf(SootClass cl)
    {
        SootMethod init = cl.getMethodUnsafe(sigClinit);
        for(SootClass superClass = cl.getSuperclassUnsafe(); init == null && superClass != null; superClass = superClass.getSuperclassUnsafe())
            init = superClass.getMethodUnsafe(sigClinit);

        if(init == null)
        {
            return Collections.emptyList();
        } else
        {
            final SootMethod initStart = init;
            return new Iterable() {

                public Iterator iterator()
                {
                    return new Iterator() {

                        public SootMethod next()
                        {
                            if(!hasNext())
                                throw new NoSuchElementException();
                            SootMethod n = current;
                            current = null;
                            SootClass currentClass = n.getDeclaringClass();
                            do
                            {
                                SootClass superClass = currentClass.getSuperclassUnsafe();
                                if(superClass == null)
                                    break;
                                SootMethod m = superClass.getMethodUnsafe(sigClinit);
                                if(m != null)
                                {
                                    current = m;
                                    break;
                                }
                                currentClass = superClass;
                            } while(true);
                            return n;
                        }

                        public boolean hasNext()
                        {
                            return current != null;
                        }

                        public volatile Object next()
                        {
                            return next();
                        }

                        SootMethod current;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                        current = initStart;
                    }
                    }
;
                }

                final SootMethod val$initStart;
                final EntryPoints this$0;

            
            {
                this.this$0 = EntryPoints.this;
                initStart = sootmethod;
                super();
            }
            }
;
        }
    }

    final NumberedString sigMain;
    final NumberedString sigFinalize;
    final NumberedString sigExit;
    final NumberedString sigClinit;
    final NumberedString sigInit;
    final NumberedString sigStart;
    final NumberedString sigRun;
    final NumberedString sigObjRun;
    final NumberedString sigForName;
}
