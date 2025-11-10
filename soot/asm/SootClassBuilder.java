// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootClassBuilder.java

package soot.asm;

import com.google.common.base.Optional;
import java.io.PrintStream;
import java.util.*;
import org.objectweb.asm.*;
import soot.*;
import soot.options.Options;
import soot.tagkit.*;

// Referenced classes of package soot.asm:
//            TagBuilder, FieldBuilder, MethodBuilder, SootModuleInfoBuilder, 
//            AsmUtil

public class SootClassBuilder extends ClassVisitor
{

    protected SootClassBuilder(SootClass klass)
    {
        super(0x90000);
        this.klass = klass;
    }

    private TagBuilder getTagBuilder()
    {
        TagBuilder t = tb;
        if(t == null)
            t = tb = new TagBuilder(klass, this);
        return t;
    }

    protected SootClass getKlass()
    {
        return klass;
    }

    protected void addDep(String s)
    {
        addDep(((Type) (makeRefType(AsmUtil.baseTypeName(s)))));
    }

    protected void addDep(Type s)
    {
        deps.add(s);
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        setJavaVersion(version);
        if(access != 32768 && ModuleUtil.module_mode())
        {
            SootModuleInfo moduleInfo = (SootModuleInfo)SootModuleResolver.v().makeClassRef("module-info", Optional.fromNullable(klass.moduleName));
            klass.setModuleInformation(moduleInfo);
        }
        name = AsmUtil.toQualifiedName(name);
        if(!name.equals(klass.getName()) && Options.v().verbose())
            System.err.println((new StringBuilder()).append("Class names not equal! ").append(name).append(" != ").append(klass.getName()).toString());
        klass.setModifiers(filterASMFlags(access) & 0xffffffdf);
        if(superName != null)
        {
            superName = AsmUtil.toQualifiedName(superName);
            addDep(makeRefType(superName));
            SootClass superClass = makeClassRef(superName);
            klass.setSuperclass(superClass);
        }
        String as[] = interfaces;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String intrf = as[j];
            intrf = AsmUtil.toQualifiedName(intrf);
            addDep(makeRefType(intrf));
            SootClass interfaceClass = makeClassRef(intrf);
            interfaceClass.setModifiers(interfaceClass.getModifiers() | 0x200);
            klass.addInterface(interfaceClass);
        }

        if(signature != null)
            klass.addTag(new SignatureTag(signature));
    }

    private void setJavaVersion(int version)
    {
        Options opts = Options.v();
        if(opts.derive_java_version())
            opts.set_java_version(Math.max(opts.java_version(), AsmUtil.byteCodeToJavaVersion(version)));
    }

    public FieldVisitor visitField(int access, String name, String desc, String signature, Object value)
    {
        Type type = AsmUtil.toJimpleType(desc, Optional.fromNullable(klass.moduleName));
        addDep(type);
        SootField field = Scene.v().makeSootField(name, type, filterASMFlags(access));
        Tag tag;
        if(value instanceof Integer)
            tag = new IntegerConstantValueTag(((Integer)value).intValue());
        else
        if(value instanceof Float)
            tag = new FloatConstantValueTag(((Float)value).floatValue());
        else
        if(value instanceof Long)
            tag = new LongConstantValueTag(((Long)value).longValue());
        else
        if(value instanceof Double)
            tag = new DoubleConstantValueTag(((Double)value).doubleValue());
        else
        if(value instanceof String)
            tag = new StringConstantValueTag(value.toString());
        else
            tag = null;
        if(tag != null)
            field.addTag(tag);
        if(signature != null)
            field.addTag(new SignatureTag(signature));
        return new FieldBuilder(klass.getOrAddField(field), this);
    }

    public static int filterASMFlags(int access)
    {
        return access & 0xfffdffff & 0xfffeffff;
    }

    public MethodVisitor visitMethod(int access, String name, String desc, String signature, String exceptions[])
    {
        List thrownExceptions;
        if(exceptions == null || exceptions.length == 0)
        {
            thrownExceptions = Collections.emptyList();
        } else
        {
            int len = exceptions.length;
            thrownExceptions = new ArrayList(len);
            for(int i = 0; i != len; i++)
            {
                String ex = AsmUtil.toQualifiedName(exceptions[i]);
                addDep(makeRefType(ex));
                thrownExceptions.add(makeClassRef(ex));
            }

        }
        List sigTypes = AsmUtil.toJimpleDesc(desc, Optional.fromNullable(klass.moduleName));
        Type type;
        for(Iterator iterator = sigTypes.iterator(); iterator.hasNext(); addDep(type))
            type = (Type)iterator.next();

        SootMethod method = Scene.v().makeSootMethod(name, sigTypes, (Type)sigTypes.remove(sigTypes.size() - 1), filterASMFlags(access), thrownExceptions);
        if(signature != null)
            method.addTag(new SignatureTag(signature));
        return createMethodBuilder(klass.getOrAddMethod(method), desc, exceptions);
    }

    protected MethodVisitor createMethodBuilder(SootMethod sootMethod, String desc, String exceptions[])
    {
        return new MethodBuilder(sootMethod, this, desc, exceptions);
    }

    public void visitSource(String source, String debug)
    {
        if(source != null)
            klass.addTag(new SourceFileTag(source));
    }

    public void visitInnerClass(String name, String outerName, String innerName, int access)
    {
        klass.addTag(new InnerClassTag(name, outerName, innerName, access));
        if(!(klass instanceof SootModuleInfo))
            deps.add(makeRefType(AsmUtil.toQualifiedName(name)));
    }

    public void visitOuterClass(String owner, String name, String desc)
    {
        if(name != null)
            klass.addTag(new EnclosingMethodTag(owner, name, desc));
        owner = AsmUtil.toQualifiedName(owner);
        deps.add(makeRefType(owner));
        klass.setOuterClass(makeClassRef(owner));
    }

    public AnnotationVisitor visitAnnotation(String desc, boolean visible)
    {
        return getTagBuilder().visitAnnotation(desc, visible);
    }

    public void visitAttribute(Attribute attr)
    {
        getTagBuilder().visitAttribute(attr);
    }

    public ModuleVisitor visitModule(String name, int access, String version)
    {
        return new SootModuleInfoBuilder(name, (SootModuleInfo)klass, this);
    }

    private SootClass makeClassRef(String className)
    {
        if(ModuleUtil.module_mode())
            return SootModuleResolver.v().makeClassRef(className, Optional.fromNullable(klass.moduleName));
        else
            return SootResolver.v().makeClassRef(className);
    }

    private RefType makeRefType(String className)
    {
        if(ModuleUtil.module_mode())
            return ModuleRefType.v(className, Optional.fromNullable(klass.moduleName));
        else
            return RefType.v(className);
    }

    protected final SootClass klass;
    protected final Set deps = new HashSet();
    protected TagBuilder tb;
}
