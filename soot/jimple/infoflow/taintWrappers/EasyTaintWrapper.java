// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EasyTaintWrapper.java

package soot.jimple.infoflow.taintWrappers;

import com.google.common.cache.*;
import heros.TwoElementSet;
import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.util.*;
import soot.util.Chain;
import soot.util.NumberedString;

// Referenced classes of package soot.jimple.infoflow.taintWrappers:
//            AbstractTaintWrapper

public class EasyTaintWrapper extends AbstractTaintWrapper
    implements Cloneable
{
    private static final class MethodWrapType extends Enum
    {

        public static MethodWrapType[] values()
        {
            return (MethodWrapType[])$VALUES.clone();
        }

        public static MethodWrapType valueOf(String name)
        {
            return (MethodWrapType)Enum.valueOf(soot/jimple/infoflow/taintWrappers/EasyTaintWrapper$MethodWrapType, name);
        }

        public static final MethodWrapType CreateTaint;
        public static final MethodWrapType KillTaint;
        public static final MethodWrapType Exclude;
        public static final MethodWrapType NotRegistered;
        private static final MethodWrapType $VALUES[];

        static 
        {
            CreateTaint = new MethodWrapType("CreateTaint", 0);
            KillTaint = new MethodWrapType("KillTaint", 1);
            Exclude = new MethodWrapType("Exclude", 2);
            NotRegistered = new MethodWrapType("NotRegistered", 3);
            $VALUES = (new MethodWrapType[] {
                CreateTaint, KillTaint, Exclude, NotRegistered
            });
        }

        private MethodWrapType(String s, int i)
        {
            super(s, i);
        }
    }


    public EasyTaintWrapper(Map classList)
    {
        this(classList, ((Map) (new HashMap())), ((Map) (new HashMap())), ((Set) (new HashSet())));
    }

    public EasyTaintWrapper(Map classList, Map excludeList)
    {
        this(classList, excludeList, ((Map) (new HashMap())), ((Set) (new HashSet())));
    }

    public EasyTaintWrapper(Map classList, Map excludeList, Map killList)
    {
        this(classList, excludeList, killList, ((Set) (new HashSet())));
    }

    public EasyTaintWrapper(Map classList, Map excludeList, Map killList, Set includeList)
    {
        logger = LoggerFactory.getLogger(getClass());
        methodWrapCache = CacheBuilder.newBuilder().build(new CacheLoader() {

            public MethodWrapType load(SootMethod arg0)
                throws Exception
            {
                return getMethodWrapType(arg0.getSubSignature(), arg0.getDeclaringClass());
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final EasyTaintWrapper this$0;

            
            {
                this.this$0 = EasyTaintWrapper.this;
                super();
            }
        }
);
        aggressiveMode = false;
        alwaysModelEqualsHashCode = true;
        this.classList = classList;
        this.excludeList = excludeList;
        this.killList = killList;
        this.includeList = includeList;
    }

    public static EasyTaintWrapper getDefault()
        throws IOException
    {
        InputStream is;
        Throwable throwable;
        is = ResourceUtils.getResourceStream("/EasyTaintWrapperSource.txt");
        throwable = null;
        EasyTaintWrapper easytaintwrapper;
        try
        {
            easytaintwrapper = new EasyTaintWrapper(is);
        }
        catch(Throwable throwable1)
        {
            throwable = throwable1;
            throw throwable1;
        }
        if(is != null)
            if(throwable != null)
                try
                {
                    is.close();
                }
                catch(Throwable throwable2)
                {
                    throwable.addSuppressed(throwable2);
                }
            else
                is.close();
        return easytaintwrapper;
        Exception exception;
        exception;
        if(is != null)
            if(throwable != null)
                try
                {
                    is.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                is.close();
        throw exception;
    }

    public EasyTaintWrapper(String f)
        throws IOException
    {
        this(((Reader) (new FileReader((new File(f)).getAbsoluteFile()))));
    }

    public EasyTaintWrapper(InputStream stream)
        throws IOException
    {
        this(((Reader) (new InputStreamReader(stream))));
    }

    public EasyTaintWrapper(Reader reader)
        throws IOException
    {
        BufferedReader bufReader;
        logger = LoggerFactory.getLogger(getClass());
        methodWrapCache = CacheBuilder.newBuilder().build(new _cls1());
        aggressiveMode = false;
        alwaysModelEqualsHashCode = true;
        bufReader = new BufferedReader(reader);
        String line = bufReader.readLine();
        List methodList = new LinkedList();
        List excludeList = new LinkedList();
        List killList = new LinkedList();
        includeList = new HashSet();
        for(; line != null; line = bufReader.readLine())
        {
            if(line.isEmpty() || line.startsWith("#"))
                continue;
            if(line.startsWith("~"))
            {
                excludeList.add(line.substring(1));
                continue;
            }
            if(line.startsWith("-"))
            {
                killList.add(line.substring(1));
                continue;
            }
            if(line.startsWith("^"))
                includeList.add(line.substring(1));
            else
                methodList.add(line);
        }

        classList = SootMethodRepresentationParser.v().parseClassNames(methodList, true);
        this.excludeList = SootMethodRepresentationParser.v().parseClassNames(excludeList, true);
        this.killList = SootMethodRepresentationParser.v().parseClassNames(killList, true);
        logger.info("Loaded wrapper entries for {} classes and {} exclusions.", Integer.valueOf(classList.size()), Integer.valueOf(excludeList.size()));
        bufReader.close();
        break MISSING_BLOCK_LABEL_297;
        Exception exception;
        exception;
        bufReader.close();
        throw exception;
    }

    public EasyTaintWrapper(File f)
        throws IOException
    {
        this(((Reader) (new FileReader(f))));
    }

    public EasyTaintWrapper(EasyTaintWrapper taintWrapper)
    {
        this(taintWrapper.classList, taintWrapper.excludeList, taintWrapper.killList, taintWrapper.includeList);
    }

    public Set getTaintsForMethodInternal(Stmt stmt, AccessPath taintedPath)
    {
        Set taints;
        SootMethod method;
        boolean taintEqualsHashCode;
        boolean isSupported;
label0:
        {
            if(!stmt.containsInvokeExpr())
                return Collections.singleton(taintedPath);
            taints = new HashSet();
            method = stmt.getInvokeExpr().getMethod();
            taints.add(taintedPath);
            if(taintedPath.isStaticFieldRef())
                return Collections.singleton(taintedPath);
            String subSig = stmt.getInvokeExpr().getMethodRef().getSubSignature().getString();
            taintEqualsHashCode = alwaysModelEqualsHashCode && (subSig.equals("boolean equals(java.lang.Object)") || subSig.equals("int hashCode()"));
            if(!taintedPath.isEmpty() && method.getDeclaringClass().getName().equals("java.lang.String") && subSig.equals("void getChars(int,int,char[],int)"))
                return handleStringGetChars(stmt.getInvokeExpr(), taintedPath);
            isSupported = includeList == null || includeList.isEmpty();
            if(isSupported)
                break label0;
            Iterator iterator = includeList.iterator();
            String supportedClass;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                supportedClass = (String)iterator.next();
            } while(!method.getDeclaringClass().getName().startsWith(supportedClass));
            isSupported = true;
        }
label1:
        {
            boolean doTaint;
label2:
            {
                if(!isSupported && !aggressiveMode && !taintEqualsHashCode)
                    return taints;
                MethodWrapType wrapType = (MethodWrapType)methodWrapCache.getUnchecked(method);
                if(stmt.getInvokeExpr() instanceof InstanceInvokeExpr)
                {
                    InstanceInvokeExpr iiExpr = (InstanceInvokeExpr)stmt.getInvokeExpr();
                    if(taintedPath.isEmpty() || iiExpr.getBase().equals(taintedPath.getPlainValue()))
                    {
                        if(wrapType == MethodWrapType.KillTaint)
                            return Collections.emptySet();
                        if(stmt instanceof DefinitionStmt)
                        {
                            DefinitionStmt def = (DefinitionStmt)stmt;
                            if(wrapType != MethodWrapType.Exclude && SystemClassHandler.v().isTaintVisible(taintedPath, method))
                                taints.add(manager.getAccessPathFactory().createAccessPath(def.getLeftOp(), true));
                        }
                    }
                }
                if(!isSupported || wrapType != MethodWrapType.CreateTaint)
                    break label1;
                doTaint = taintedPath.isEmpty();
                if(doTaint)
                    break label2;
                Iterator iterator1 = stmt.getInvokeExpr().getArgs().iterator();
                Value param;
                do
                {
                    if(!iterator1.hasNext())
                        break label2;
                    param = (Value)iterator1.next();
                } while(!param.equals(taintedPath.getPlainValue()) || taintEqualsHashCode);
                doTaint = true;
            }
            if(doTaint)
            {
                if(stmt instanceof DefinitionStmt)
                    taints.add(manager.getAccessPathFactory().createAccessPath(((DefinitionStmt)stmt).getLeftOp(), true));
                if(stmt.getInvokeExprBox().getValue() instanceof InstanceInvokeExpr)
                    taints.add(manager.getAccessPathFactory().createAccessPath(((InstanceInvokeExpr)stmt.getInvokeExprBox().getValue()).getBase(), true));
            }
        }
        return taints;
    }

    private Set handleStringGetChars(InvokeExpr invokeExpr, AccessPath taintedPath)
    {
        if(((InstanceInvokeExpr)invokeExpr).getBase() == taintedPath.getPlainValue())
            return new TwoElementSet(taintedPath, manager.getAccessPathFactory().createAccessPath(invokeExpr.getArg(2), true));
        else
            return Collections.singleton(taintedPath);
    }

    private boolean hasWrappedMethodsForClass(SootClass parentClass, boolean newTaints, boolean killTaints, boolean excludeTaints)
    {
        if(newTaints && classList.containsKey(parentClass.getName()))
            return true;
        if(excludeTaints && excludeList.containsKey(parentClass.getName()))
            return true;
        return killTaints && killList.containsKey(parentClass.getName());
    }

    private MethodWrapType getMethodWrapType(String subSig, SootClass parentClass)
    {
        boolean isSupported = false;
        List superclasses = includeList.iterator();
        do
        {
            if(!superclasses.hasNext())
                break;
            String supportedClass = (String)superclasses.next();
            if(!parentClass.getName().startsWith(supportedClass))
                continue;
            isSupported = true;
            break;
        } while(true);
        if(alwaysModelEqualsHashCode && (subSig.equals("boolean equals(java.lang.Object)") || subSig.equals("int hashCode()")))
            return MethodWrapType.CreateTaint;
        if(!isSupported)
            return MethodWrapType.NotRegistered;
        if(parentClass.isInterface())
            return getInterfaceWrapType(subSig, parentClass);
        superclasses = Scene.v().getActiveHierarchy().getSuperclassesOfIncluding(parentClass);
        Iterator iterator = superclasses.iterator();
        MethodWrapType wtIface;
label0:
        do
            if(iterator.hasNext())
            {
                SootClass sclass = (SootClass)iterator.next();
                MethodWrapType wtClass = getMethodWrapTypeDirect(sclass.getName(), subSig);
                if(wtClass != MethodWrapType.NotRegistered)
                    return wtClass;
                Iterator iterator1 = sclass.getInterfaces().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    SootClass ifc = (SootClass)iterator1.next();
                    wtIface = getInterfaceWrapType(subSig, ifc);
                } while(wtIface == MethodWrapType.NotRegistered);
                break;
            } else
            {
                return MethodWrapType.NotRegistered;
            }
        while(true);
        return wtIface;
    }

    private MethodWrapType getMethodWrapTypeDirect(String className, String subSignature)
    {
        if(alwaysModelEqualsHashCode && (subSignature.equals("boolean equals(java.lang.Object)") || subSignature.equals("int hashCode()")))
            return MethodWrapType.CreateTaint;
        Set cEntries = (Set)classList.get(className);
        Set eEntries = (Set)excludeList.get(className);
        Set kEntries = (Set)killList.get(className);
        if(cEntries != null && cEntries.contains(subSignature))
            return MethodWrapType.CreateTaint;
        if(eEntries != null && eEntries.contains(subSignature))
            return MethodWrapType.Exclude;
        if(kEntries != null && kEntries.contains(subSignature))
            return MethodWrapType.KillTaint;
        else
            return MethodWrapType.NotRegistered;
    }

    private MethodWrapType getInterfaceWrapType(String subSig, SootClass ifc)
    {
        if(ifc.isPhantom())
            return getMethodWrapTypeDirect(ifc.getName(), subSig);
        if(!$assertionsDisabled && !ifc.isInterface())
            throw new AssertionError((new StringBuilder()).append("Class ").append(ifc.getName()).append(" is not an interface, though returned by getInterfaces().").toString());
        for(Iterator iterator = Scene.v().getActiveHierarchy().getSuperinterfacesOfIncluding(ifc).iterator(); iterator.hasNext();)
        {
            SootClass pifc = (SootClass)iterator.next();
            MethodWrapType wt = getMethodWrapTypeDirect(pifc.getName(), subSig);
            if(wt != MethodWrapType.NotRegistered)
                return wt;
        }

        return MethodWrapType.NotRegistered;
    }

    public boolean isExclusiveInternal(Stmt stmt, AccessPath taintedPath)
    {
        SootMethod method = stmt.getInvokeExpr().getMethod();
        if(hasWrappedMethodsForClass(method.getDeclaringClass(), true, true, false))
            return true;
        if(aggressiveMode && (stmt.getInvokeExpr() instanceof InstanceInvokeExpr))
        {
            InstanceInvokeExpr iiExpr = (InstanceInvokeExpr)stmt.getInvokeExpr();
            if(iiExpr.getBase().equals(taintedPath.getPlainValue()))
                return true;
        }
        MethodWrapType wrapType = (MethodWrapType)methodWrapCache.getUnchecked(method);
        return wrapType != MethodWrapType.NotRegistered;
    }

    public void setAggressiveMode(boolean aggressiveMode)
    {
        this.aggressiveMode = aggressiveMode;
    }

    public boolean getAggressiveMode()
    {
        return aggressiveMode;
    }

    public void setAlwaysModelEqualsHashCode(boolean alwaysModelEqualsHashCode)
    {
        this.alwaysModelEqualsHashCode = alwaysModelEqualsHashCode;
    }

    public boolean getAlwaysModelEqualsHashCode()
    {
        return alwaysModelEqualsHashCode;
    }

    public void addIncludePrefix(String prefix)
    {
        includeList.add(prefix);
    }

    public void addMethodForWrapping(String className, String subSignature)
    {
        Set methods = (Set)classList.get(className);
        if(methods == null)
        {
            methods = new HashSet();
            classList.put(className, methods);
        }
        methods.add(subSignature);
    }

    public EasyTaintWrapper clone()
    {
        return new EasyTaintWrapper(this);
    }

    public boolean supportsCallee(SootMethod method)
    {
        if(aggressiveMode)
            return true;
        String subSig = method.getSubSignature();
        if(alwaysModelEqualsHashCode && (subSig.equals("boolean equals(java.lang.Object)") || subSig.equals("int hashCode()")))
            return true;
        for(Iterator iterator = includeList.iterator(); iterator.hasNext();)
        {
            String supportedClass = (String)iterator.next();
            if(method.getDeclaringClass().getName().startsWith(supportedClass))
                return true;
        }

        return false;
    }

    public boolean supportsCallee(Stmt callSite)
    {
        if(!callSite.containsInvokeExpr())
            return false;
        SootMethod method = callSite.getInvokeExpr().getMethod();
        if(!supportsCallee(method))
            return false;
        if(!aggressiveMode)
        {
            MethodWrapType wrapType = (MethodWrapType)methodWrapCache.getUnchecked(method);
            if(wrapType != MethodWrapType.CreateTaint)
                return false;
        }
        if(callSite.getInvokeExpr() instanceof InstanceInvokeExpr)
            return true;
        for(Iterator iterator = callSite.getInvokeExpr().getArgs().iterator(); iterator.hasNext();)
        {
            Value val = (Value)iterator.next();
            if(!(val instanceof Constant))
                return true;
        }

        return false;
    }

    public Set getAliasesForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        return null;
    }

    public static File locateDefaultDefinitionFile()
    {
        File twSourceFile = new File("../soot-infoflow/EasyTaintWrapperSource.txt");
        if(twSourceFile.exists())
            return twSourceFile;
        twSourceFile = new File("EasyTaintWrapperSource.txt");
        if(twSourceFile.exists())
            return twSourceFile;
        else
            return null;
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private final Logger logger;
    private final Map classList;
    private final Map excludeList;
    private final Map killList;
    private final Set includeList;
    private LoadingCache methodWrapCache;
    private boolean aggressiveMode;
    private boolean alwaysModelEqualsHashCode;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/taintWrappers/EasyTaintWrapper.desiredAssertionStatus();


}
