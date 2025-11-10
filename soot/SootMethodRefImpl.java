// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootMethodRefImpl.java

package soot;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.AssignStmt;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.jimple.StringConstant;
import soot.options.Options;
import soot.util.NumberedString;
import soot.util.StringNumberer;

// Referenced classes of package soot:
//            Type, ResolutionFailedException, Modifier, SootClass, 
//            SootMethodRef, SootMethod, Scene, LocalGenerator, 
//            RefType, Local, FastHierarchy, UnitPatchingChain

public class SootMethodRefImpl
    implements SootMethodRef
{
    public class ClassResolutionFailedException extends ResolutionFailedException
    {

        public String toString()
        {
            StringBuilder ret = new StringBuilder(super.toString());
            resolve(ret);
            return ret.toString();
        }

        private static final long serialVersionUID = 0x4b5bf1c4d45b8a72L;
        final SootMethodRefImpl this$0;

        public ClassResolutionFailedException()
        {
            this.this$0 = SootMethodRefImpl.this;
            super((new StringBuilder()).append("Class ").append(declaringClass).append(" doesn't have method ").append(name).append("(").append(parameterTypes != null ? ((Object) (parameterTypes)) : "").append(") : ").append(returnType).append("; failed to resolve in superclasses and interfaces").toString());
        }
    }


    public SootMethodRefImpl(SootClass declaringClass, String name, List parameterTypes, Type returnType, boolean isStatic)
    {
        resolveCache = null;
        if(declaringClass == null)
            throw new IllegalArgumentException("Attempt to create SootMethodRef with null class");
        if(name == null)
            throw new IllegalArgumentException("Attempt to create SootMethodRef with null name");
        if(returnType == null)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Attempt to create SootMethodRef with null returnType (Method: ").append(name).append(" at declaring class: ").append(declaringClass.getName()).append(")").toString());
        } else
        {
            this.declaringClass = declaringClass;
            this.name = name;
            this.parameterTypes = createParameterTypeList(parameterTypes);
            this.returnType = returnType;
            this.isStatic = isStatic;
            return;
        }
    }

    protected List createParameterTypeList(List parameterTypes)
    {
        if(parameterTypes == null)
            return Collections.emptyList();
        else
            return Collections.unmodifiableList(new ArrayList(parameterTypes));
    }

    public SootClass declaringClass()
    {
        return getDeclaringClass();
    }

    public SootClass getDeclaringClass()
    {
        return declaringClass;
    }

    public String name()
    {
        return getName();
    }

    public String getName()
    {
        return name;
    }

    public List parameterTypes()
    {
        return getParameterTypes();
    }

    public List getParameterTypes()
    {
        return parameterTypes;
    }

    public Type returnType()
    {
        return getReturnType();
    }

    public Type getReturnType()
    {
        return returnType;
    }

    public boolean isStatic()
    {
        return isStatic;
    }

    public NumberedString getSubSignature()
    {
        if(subsig != null)
            return subsig;
        if(resolveCache != null)
        {
            subsig = resolveCache.getNumberedSubSignature();
            return subsig;
        } else
        {
            subsig = Scene.v().getSubSigNumberer().findOrAdd(SootMethod.getSubSignature(name, parameterTypes, returnType));
            return subsig;
        }
    }

    public String getSignature()
    {
        return SootMethod.getSignature(declaringClass, name, parameterTypes, returnType);
    }

    public Type parameterType(int i)
    {
        return getParameterType(i);
    }

    public Type getParameterType(int i)
    {
        return (Type)parameterTypes.get(i);
    }

    public SootMethod resolve()
    {
        SootMethod cached = resolveCache;
        if(cached == null || !cached.isValidResolve(this))
        {
            cached = resolve(null);
            resolveCache = cached;
        }
        return cached;
    }

    public SootMethod tryResolve()
    {
        return tryResolve(null);
    }

    private void checkStatic(SootMethod method)
    {
        int opt = Options.v().wrong_staticness();
        if((opt == 1 || opt == 4) && method.isStatic() != isStatic() && !method.isPhantom())
            throw new ResolutionFailedException((new StringBuilder()).append("Resolved ").append(this).append(" to ").append(method).append(" which has wrong static-ness").toString());
        else
            return;
    }

    protected SootMethod tryResolve(StringBuilder trace)
    {
        SootMethod resolved = Scene.v().getOrMakeFastHierarchy().resolveMethod(declaringClass, declaringClass, name, parameterTypes, returnType, true, getSubSignature());
        if(resolved != null)
        {
            checkStatic(resolved);
            return resolved;
        }
        if(Scene.v().allowsPhantomRefs())
        {
            for(SootClass selectedClass = declaringClass; selectedClass != null; selectedClass = selectedClass.getSuperclassUnsafe())
                if(selectedClass.isPhantom())
                {
                    SootMethod phantomMethod = Scene.v().makeSootMethod(name, parameterTypes, returnType, isStatic() ? 8 : 0);
                    phantomMethod.setPhantom(true);
                    phantomMethod = selectedClass.getOrAddMethod(phantomMethod);
                    checkStatic(phantomMethod);
                    return phantomMethod;
                }

        }
        if(Scene.v().allowsPhantomRefs() && Options.v().ignore_resolution_errors())
        {
            SootClass classToAddTo;
            for(classToAddTo = declaringClass; classToAddTo != null && !classToAddTo.isPhantom(); classToAddTo = classToAddTo.getSuperclassUnsafe());
            if(classToAddTo == null)
                classToAddTo = declaringClass;
            SootMethod method = Scene.v().makeSootMethod(name, parameterTypes, returnType, isStatic() ? 8 : 0);
            method.setPhantom(true);
            method = classToAddTo.getOrAddMethod(method);
            checkStatic(method);
            return method;
        } else
        {
            return null;
        }
    }

    private SootMethod resolve(StringBuilder trace)
    {
        SootMethod resolved = tryResolve(trace);
        if(resolved != null)
            return resolved;
        if(Options.v().allow_phantom_refs() || "soot.dummy.InvokeDynamic".equals(declaringClass.getName()))
            return createUnresolvedErrorMethod(declaringClass);
        if(trace == null)
        {
            ClassResolutionFailedException e = new ClassResolutionFailedException();
            if(Options.v().ignore_resolution_errors())
                logger.debug(e.getMessage());
            else
                throw e;
        }
        return null;
    }

    private SootMethod createUnresolvedErrorMethod(SootClass declaringClass)
    {
        Jimple jimp = Jimple.v();
        SootMethod m = Scene.v().makeSootMethod(name, parameterTypes, returnType, isStatic() ? 8 : 0);
        int modifiers = 1;
        if(isStatic())
            modifiers |= 8;
        m.setModifiers(modifiers);
        JimpleBody body = jimp.newBody(m);
        m.setActiveBody(body);
        LocalGenerator lg = Scene.v().createLocalGenerator(body);
        body.insertIdentityStmts(declaringClass);
        RefType runtimeExceptionType = RefType.v("java.lang.Error");
        if(Options.v().src_prec() == 7)
            runtimeExceptionType = RefType.v("System.Exception");
        Local exceptionLocal = lg.generateLocal(runtimeExceptionType);
        AssignStmt assignStmt = jimp.newAssignStmt(exceptionLocal, jimp.newNewExpr(runtimeExceptionType));
        body.getUnits().add(assignStmt);
        SootMethodRef cref = Scene.v().makeConstructorRef(runtimeExceptionType.getSootClass(), Collections.singletonList(RefType.v("java.lang.String")));
        if(Options.v().src_prec() == 7)
            cref = Scene.v().makeConstructorRef(runtimeExceptionType.getSootClass(), Collections.singletonList(RefType.v("System.String")));
        soot.jimple.SpecialInvokeExpr constructorInvokeExpr = jimp.newSpecialInvokeExpr(exceptionLocal, cref, StringConstant.v((new StringBuilder()).append("Unresolved compilation error: Method ").append(getSignature()).append(" does not exist!").toString()));
        soot.jimple.InvokeStmt initStmt = jimp.newInvokeStmt(constructorInvokeExpr);
        body.getUnits().insertAfter(initStmt, assignStmt);
        body.getUnits().insertAfter(jimp.newThrowStmt(exceptionLocal), initStmt);
        return declaringClass.getOrAddMethod(m);
    }

    public String toString()
    {
        return getSignature();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (declaringClass != null ? declaringClass.hashCode() : 0);
        result = 31 * result + (isStatic ? 1231 : '\u04D5');
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + (parameterTypes != null ? parameterTypes.hashCode() : 0);
        result = 31 * result + (returnType != null ? returnType.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        SootMethodRefImpl other = (SootMethodRefImpl)obj;
        if(isStatic != other.isStatic)
            return false;
        if(declaringClass == null)
        {
            if(other.declaringClass != null)
                return false;
        } else
        if(!declaringClass.equals(other.declaringClass))
            return false;
        if(name == null)
        {
            if(other.name != null)
                return false;
        } else
        if(!name.equals(other.name))
            return false;
        if(parameterTypes == null)
        {
            if(other.parameterTypes != null)
                return false;
        } else
        if(!parameterTypes.equals(other.parameterTypes))
            return false;
        if(returnType == null)
        {
            if(other.returnType != null)
                return false;
        } else
        if(!returnType.equals(other.returnType))
            return false;
        return true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/SootMethodRefImpl);
    private final SootClass declaringClass;
    private final String name;
    private final List parameterTypes;
    private final Type returnType;
    private final boolean isStatic;
    private SootMethod resolveCache;
    private NumberedString subsig;






}
