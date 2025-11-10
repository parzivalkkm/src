// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootMethod.java

package soot;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dava.DavaBody;
import soot.dava.toolkits.base.renamer.RemoveFullyQualifiedName;
import soot.dotnet.members.DotnetMethod;
import soot.jbco.Main;
import soot.options.Options;
import soot.tagkit.AbstractHost;
import soot.util.IterableNumberer;
import soot.util.IterableSet;
import soot.util.Numberable;
import soot.util.NumberedString;
import soot.util.StringNumberer;

// Referenced classes of package soot:
//            Type, SootClass, Unit, ClassMember, 
//            MethodOrMethodContext, SootMethodInterface, Body, Scene, 
//            MethodSource, Modifier, AbstractJasminClass, BooleanType, 
//            ByteType, ShortType, CharType, IntType, 
//            LongType, DoubleType, FloatType, StmtAddressType, 
//            ErroneousType, NullType, SootMethodRef, UnitPatchingChain, 
//            Context

public class SootMethod extends AbstractHost
    implements ClassMember, Numberable, MethodOrMethodContext, SootMethodInterface
{

    public SootMethod(String name, List parameterTypes, Type returnType)
    {
        this(name, parameterTypes, returnType, 0, Collections.emptyList());
    }

    public SootMethod(String name, List parameterTypes, Type returnType, int modifiers)
    {
        this(name, parameterTypes, returnType, modifiers, Collections.emptyList());
    }

    public SootMethod(String name, List parameterTypes, Type returnType, int modifiers, List thrownExceptions)
    {
        isPhantom = false;
        number = 0;
        this.name = name;
        if(parameterTypes != null && !parameterTypes.isEmpty())
            this.parameterTypes = (Type[])parameterTypes.toArray(new Type[parameterTypes.size()]);
        this.returnType = returnType;
        this.modifiers = modifiers;
        if(thrownExceptions != null && !thrownExceptions.isEmpty())
            exceptions = new ArrayList(thrownExceptions);
        subsignature = Scene.v().getSubSigNumberer().findOrAdd(getSubSignature());
    }

    public int equivHashCode()
    {
        return returnType.hashCode() * 101 + modifiers * 17 + name.hashCode();
    }

    public String getName()
    {
        return name;
    }

    public synchronized void setName(String name)
    {
        boolean wasDeclared = isDeclared;
        SootClass oldDeclaringClass = declaringClass;
        if(wasDeclared)
            oldDeclaringClass.removeMethod(this);
        this.name = name;
        sig = null;
        subSig = null;
        subsignature = Scene.v().getSubSigNumberer().findOrAdd(getSubSignature());
        if(wasDeclared)
            oldDeclaringClass.addMethod(this);
    }

    public synchronized void setDeclaringClass(SootClass declClass)
    {
        if(declClass != null)
            Scene.v().getMethodNumberer().add(this);
        declaringClass = declClass;
        sig = null;
    }

    public SootClass getDeclaringClass()
    {
        if(!isDeclared)
            throw new RuntimeException((new StringBuilder()).append("not declared: ").append(getName()).toString());
        else
            return declaringClass;
    }

    public void setDeclared(boolean isDeclared)
    {
        this.isDeclared = isDeclared;
    }

    public boolean isDeclared()
    {
        return isDeclared;
    }

    public boolean isPhantom()
    {
        return isPhantom;
    }

    public boolean isConcrete()
    {
        return !isPhantom() && !isAbstract() && !isNative();
    }

    public void setPhantom(boolean value)
    {
        if(value)
        {
            if(!Scene.v().allowsPhantomRefs())
                throw new RuntimeException("Phantom refs not allowed");
            if(!Options.v().allow_phantom_elms() && declaringClass != null && !declaringClass.isPhantom())
                throw new RuntimeException("Declaring class would have to be phantom");
        }
        isPhantom = value;
    }

    public int getModifiers()
    {
        return modifiers;
    }

    public void setModifiers(int modifiers)
    {
        this.modifiers = modifiers;
    }

    public Type getReturnType()
    {
        return returnType;
    }

    public synchronized void setReturnType(Type t)
    {
        boolean wasDeclared = isDeclared;
        SootClass oldDeclaringClass = declaringClass;
        if(wasDeclared)
            oldDeclaringClass.removeMethod(this);
        returnType = t;
        sig = null;
        subSig = null;
        subsignature = Scene.v().getSubSigNumberer().findOrAdd(getSubSignature());
        if(wasDeclared)
            oldDeclaringClass.addMethod(this);
    }

    public int getParameterCount()
    {
        return parameterTypes != null ? parameterTypes.length : 0;
    }

    public Type getParameterType(int n)
    {
        return parameterTypes[n];
    }

    public List getParameterTypes()
    {
        return parameterTypes != null ? Arrays.asList(parameterTypes) : Collections.emptyList();
    }

    public synchronized void setParameterTypes(List l)
    {
        boolean wasDeclared = isDeclared;
        SootClass oldDeclaringClass = declaringClass;
        if(wasDeclared)
            oldDeclaringClass.removeMethod(this);
        parameterTypes = (Type[])l.toArray(new Type[l.size()]);
        sig = null;
        subSig = null;
        subsignature = Scene.v().getSubSigNumberer().findOrAdd(getSubSignature());
        if(wasDeclared)
            oldDeclaringClass.addMethod(this);
    }

    public MethodSource getSource()
    {
        return ms;
    }

    public synchronized void setSource(MethodSource ms)
    {
        this.ms = ms;
    }

    public Body getActiveBody()
    {
        Body activeBody = this.activeBody;
        if(activeBody != null)
            return activeBody;
        SootMethod sootmethod = this;
        JVM INSTR monitorenter ;
        Body activeBody = this.activeBody;
        if(activeBody != null)
            return activeBody;
        if(declaringClass != null)
            declaringClass.checkLevel(3);
        if(declaringClass != null && declaringClass.isPhantomClass() || isPhantom())
            throw new RuntimeException((new StringBuilder()).append("cannot get active body for phantom method: ").append(getSignature()).toString());
        if(!Main.metrics)
            throw new RuntimeException((new StringBuilder()).append("no active body present for method ").append(getSignature()).toString());
        null;
        sootmethod;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    public synchronized void setActiveBody(Body body)
    {
        if(declaringClass != null && declaringClass.isPhantomClass())
            throw new RuntimeException((new StringBuilder()).append("cannot set active body for phantom class! ").append(this).toString());
        setPhantom(false);
        if(!isConcrete())
            throw new RuntimeException((new StringBuilder()).append("cannot set body for non-concrete method! ").append(this).toString());
        if(body != null)
            body.setMethod(this);
        activeBody = body;
    }

    public Body retrieveActiveBody()
    {
        Body activeBody;
        activeBody = this.activeBody;
        if(activeBody != null)
            return activeBody;
        SootMethod sootmethod = this;
        JVM INSTR monitorenter ;
        activeBody = this.activeBody;
        if(activeBody != null)
            return activeBody;
        if(declaringClass != null)
            declaringClass.checkLevel(3);
        if(declaringClass != null && declaringClass.isPhantomClass() || isPhantom())
            throw new RuntimeException((new StringBuilder()).append("cannot get resident body for phantom method : ").append(this).toString());
        if(ms == null)
            throw new RuntimeException((new StringBuilder()).append("No method source set for method ").append(this).toString());
        activeBody = ms.getBody(this, "jb");
        setActiveBody(activeBody);
        if(Options.v().drop_bodies_after_load())
            ms = null;
        activeBody;
        sootmethod;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
    }

    public boolean hasActiveBody()
    {
        return activeBody != null;
    }

    public synchronized void releaseActiveBody()
    {
        activeBody = null;
    }

    public void addExceptionIfAbsent(SootClass e)
    {
        if(!throwsException(e))
            addException(e);
    }

    public void addException(SootClass e)
    {
        logger.trace("Adding exception {}", e);
        if(exceptions == null)
            exceptions = new ArrayList();
        else
        if(exceptions.contains(e))
            throw new RuntimeException((new StringBuilder()).append("already throws exception ").append(e.getName()).toString());
        exceptions.add(e);
    }

    public void removeException(SootClass e)
    {
        logger.trace("Removing exception {}", e);
        if(exceptions == null || !exceptions.contains(e))
        {
            throw new RuntimeException((new StringBuilder()).append("does not throw exception ").append(e.getName()).toString());
        } else
        {
            exceptions.remove(e);
            return;
        }
    }

    public boolean throwsException(SootClass e)
    {
        return exceptions != null && exceptions.contains(e);
    }

    public void setExceptions(List exceptions)
    {
        this.exceptions = exceptions != null && !exceptions.isEmpty() ? ((List) (new ArrayList(exceptions))) : null;
    }

    public List getExceptions()
    {
        if(exceptions == null)
            exceptions = new ArrayList();
        return exceptions;
    }

    public List getExceptionsUnsafe()
    {
        return exceptions;
    }

    public boolean isStatic()
    {
        return Modifier.isStatic(getModifiers());
    }

    public boolean isPrivate()
    {
        return Modifier.isPrivate(getModifiers());
    }

    public boolean isPublic()
    {
        return Modifier.isPublic(getModifiers());
    }

    public boolean isProtected()
    {
        return Modifier.isProtected(getModifiers());
    }

    public boolean isAbstract()
    {
        return Modifier.isAbstract(getModifiers());
    }

    public boolean isFinal()
    {
        return Modifier.isFinal(getModifiers());
    }

    public boolean isNative()
    {
        return Modifier.isNative(getModifiers());
    }

    public boolean isSynchronized()
    {
        return Modifier.isSynchronized(getModifiers());
    }

    public boolean isMain()
    {
        return isPublic() && isStatic() && Scene.v().getSubSigNumberer().findOrAdd(Options.v().src_prec() == 7 ? "void Main(System.String[])" : "void main(java.lang.String[])").equals(subsignature);
    }

    public boolean isConstructor()
    {
        return "<init>".equals(name);
    }

    public boolean isStaticInitializer()
    {
        return "<clinit>".equals(name);
    }

    public boolean isEntryMethod()
    {
        if(isStatic() && "<clinit>".equals(subsignature.getString()))
            return true;
        else
            return isMain();
    }

    public boolean isJavaLibraryMethod()
    {
        return getDeclaringClass().isJavaLibraryClass();
    }

    public String getBytecodeParms()
    {
        StringBuilder buffer = new StringBuilder();
        Type type;
        for(Iterator iterator = getParameterTypes().iterator(); iterator.hasNext(); buffer.append(AbstractJasminClass.jasminDescriptorOf(type)))
            type = (Type)iterator.next();

        return buffer.toString().intern();
    }

    public String getBytecodeSignature()
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append('<');
        buffer.append(Scene.v().quotedNameOf(getDeclaringClass().getName()));
        buffer.append(": ");
        buffer.append(getName());
        buffer.append(AbstractJasminClass.jasminDescriptorOf(makeRef()));
        buffer.append('>');
        return buffer.toString().intern();
    }

    public String getSignature()
    {
        String sig = this.sig;
        if(sig == null)
            synchronized(this)
            {
                sig = this.sig;
                if(sig == null)
                    this.sig = sig = getSignature(getDeclaringClass(), getSubSignature());
            }
        return sig;
    }

    public static String getSignature(SootClass cl, String name, List params, Type returnType)
    {
        return getSignature(cl, getSubSignatureImpl(name, params, returnType));
    }

    public static String getSignature(SootClass cl, String subSignature)
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append('<');
        buffer.append(Scene.v().quotedNameOf(cl.getName()));
        buffer.append(": ");
        buffer.append(subSignature);
        buffer.append('>');
        return buffer.toString();
    }

    public String getSubSignature()
    {
        String subSig = this.subSig;
        if(subSig == null)
            synchronized(this)
            {
                subSig = this.subSig;
                if(subSig == null)
                    this.subSig = subSig = getSubSignatureImpl(getName(), getParameterTypes(), getReturnType());
            }
        return subSig;
    }

    public static String getSubSignature(String name, List params, Type returnType)
    {
        return getSubSignatureImpl(name, params, returnType);
    }

    private static String getSubSignatureImpl(String name, List params, Type returnType)
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append(returnType.toQuotedString());
        buffer.append(' ');
        buffer.append(Scene.v().quotedNameOf(name));
        buffer.append('(');
        if(params != null)
        {
            int i = 0;
            for(int e = params.size(); i < e; i++)
            {
                if(i > 0)
                    buffer.append(',');
                buffer.append(((Type)params.get(i)).toQuotedString());
            }

        }
        buffer.append(')');
        return buffer.toString();
    }

    public NumberedString getNumberedSubSignature()
    {
        return subsignature;
    }

    public String toString()
    {
        return getSignature();
    }

    public String getDavaDeclaration()
    {
        if("<clinit>".equals(getName()))
            return "static";
        StringBuilder buffer = new StringBuilder();
        StringTokenizer st = new StringTokenizer(Modifier.toString(getModifiers()));
        if(st.hasMoreTokens())
        {
            buffer.append(st.nextToken());
            for(; st.hasMoreTokens(); buffer.append(' ').append(st.nextToken()));
        }
        if(buffer.length() != 0)
            buffer.append(' ');
        if("<init>".equals(getName()))
        {
            buffer.append(getDeclaringClass().getShortJavaStyleName());
        } else
        {
            Type t = getReturnType();
            String tempString = t.toString();
            if(hasActiveBody())
            {
                DavaBody body = (DavaBody)getActiveBody();
                IterableSet importSet = body.getImportList();
                if(!importSet.contains(tempString))
                    body.addToImportList(tempString);
                tempString = RemoveFullyQualifiedName.getReducedName(importSet, tempString, t);
            }
            buffer.append(tempString).append(' ');
            buffer.append(Scene.v().quotedNameOf(getName()));
        }
        int count = 0;
        buffer.append('(');
        Iterator typeIt = getParameterTypes().iterator();
        do
        {
            if(!typeIt.hasNext())
                break;
            Type t = (Type)typeIt.next();
            String tempString = t.toString();
            if(hasActiveBody())
            {
                DavaBody body = (DavaBody)getActiveBody();
                IterableSet importSet = body.getImportList();
                if(!importSet.contains(tempString))
                    body.addToImportList(tempString);
                tempString = RemoveFullyQualifiedName.getReducedName(importSet, tempString, t);
            }
            buffer.append(tempString).append(' ');
            buffer.append(' ');
            if(hasActiveBody())
                buffer.append(((DavaBody)getActiveBody()).get_ParamMap().get(Integer.valueOf(count++)));
            else
            if(t == BooleanType.v())
                buffer.append('z').append(count++);
            else
            if(t == ByteType.v())
                buffer.append('b').append(count++);
            else
            if(t == ShortType.v())
                buffer.append('s').append(count++);
            else
            if(t == CharType.v())
                buffer.append('c').append(count++);
            else
            if(t == IntType.v())
                buffer.append('i').append(count++);
            else
            if(t == LongType.v())
                buffer.append('l').append(count++);
            else
            if(t == DoubleType.v())
                buffer.append('d').append(count++);
            else
            if(t == FloatType.v())
                buffer.append('f').append(count++);
            else
            if(t == StmtAddressType.v())
                buffer.append('a').append(count++);
            else
            if(t == ErroneousType.v())
                buffer.append('e').append(count++);
            else
            if(t == NullType.v())
                buffer.append('n').append(count++);
            else
                buffer.append('r').append(count++);
            if(typeIt.hasNext())
                buffer.append(", ");
        } while(true);
        buffer.append(')');
        if(exceptions != null)
        {
            Iterator exceptionIt = getExceptions().iterator();
            if(exceptionIt.hasNext())
            {
                buffer.append(" throws ").append(((SootClass)exceptionIt.next()).getName());
                for(; exceptionIt.hasNext(); buffer.append(", ").append(((SootClass)exceptionIt.next()).getName()));
            }
        }
        return buffer.toString().intern();
    }

    public String getDeclaration()
    {
        StringBuilder buffer = new StringBuilder();
        StringTokenizer st = new StringTokenizer(Modifier.toString(getModifiers()));
        if(st.hasMoreTokens())
        {
            buffer.append(st.nextToken());
            for(; st.hasMoreTokens(); buffer.append(' ').append(st.nextToken()));
        }
        if(buffer.length() != 0)
            buffer.append(' ');
        buffer.append(getReturnType().toQuotedString()).append(' ');
        buffer.append(Scene.v().quotedNameOf(getName()));
        buffer.append('(');
        Iterator typeIt = getParameterTypes().iterator();
        do
        {
            if(!typeIt.hasNext())
                break;
            Type t = (Type)typeIt.next();
            buffer.append(t.toQuotedString());
            if(typeIt.hasNext())
                buffer.append(", ");
        } while(true);
        buffer.append(')');
        if(exceptions != null)
        {
            Iterator exceptionIt = getExceptions().iterator();
            if(exceptionIt.hasNext())
            {
                buffer.append(" throws ").append(Scene.v().quotedNameOf(((SootClass)exceptionIt.next()).getName()));
                for(; exceptionIt.hasNext(); buffer.append(", ").append(Scene.v().quotedNameOf(((SootClass)exceptionIt.next()).getName())));
            }
        }
        return buffer.toString().intern();
    }

    public final int getNumber()
    {
        return number;
    }

    public final void setNumber(int number)
    {
        this.number = number;
    }

    public SootMethod method()
    {
        return this;
    }

    public Context context()
    {
        return null;
    }

    public SootMethodRef makeRef()
    {
        return Scene.v().makeMethodRef(declaringClass, name, parameterTypes != null ? Arrays.asList(parameterTypes) : null, returnType, isStatic());
    }

    public boolean isValidResolve(SootMethodRef ref)
    {
        return isStatic() == ref.isStatic() && Objects.equals(getDeclaringClass(), ref.getDeclaringClass()) && Objects.equals(getName(), ref.getName()) && Objects.equals(getReturnType(), ref.getReturnType()) && Objects.equals(getParameterTypes(), ref.getParameterTypes());
    }

    public int getJavaSourceStartLineNumber()
    {
label0:
        {
            super.getJavaSourceStartLineNumber();
            if(line != -1 || !hasActiveBody())
                break label0;
            Iterator iterator = getActiveBody().getUnits().iterator();
            int l;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                Unit u = (Unit)iterator.next();
                l = u.getJavaSourceStartLineNumber();
            } while(l <= -1);
            line = l - 1;
        }
        return line;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/SootMethod);
    public static final String constructorName = "<init>";
    public static final String staticInitializerName = "<clinit>";
    protected String name;
    protected Type parameterTypes[];
    protected Type returnType;
    protected boolean isDeclared;
    protected SootClass declaringClass;
    protected int modifiers;
    protected boolean isPhantom;
    protected List exceptions;
    protected volatile Body activeBody;
    protected volatile MethodSource ms;
    protected volatile String sig;
    protected volatile String subSig;
    protected NumberedString subsignature;
    protected int number;

}
