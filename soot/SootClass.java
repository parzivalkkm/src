// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootClass.java

package soot;

import com.google.common.base.Optional;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.baf.BafBody;
import soot.dava.toolkits.base.misc.PackageNamer;
import soot.options.Options;
import soot.tagkit.AbstractHost;
import soot.util.Chain;
import soot.util.EmptyChain;
import soot.util.HashChain;
import soot.util.IterableNumberer;
import soot.util.Numberable;
import soot.util.NumberedString;
import soot.util.SmallNumberedMap;
import soot.util.StringNumberer;
import soot.validation.ClassFlagsValidator;
import soot.validation.ClassValidator;
import soot.validation.MethodDeclarationValidator;
import soot.validation.OuterClassValidator;
import soot.validation.ValidationException;

// Referenced classes of package soot:
//            SootField, AmbiguousFieldException, SootMethod, AmbiguousMethodException, 
//            SootModuleInfo, ModuleUtil, ModuleRefType, RefType, 
//            Scene, Modifier, ModuleScene, Type

public class SootClass extends AbstractHost
    implements Numberable
{
    private static class LazyValidatorsSingleton
    {

        static final ClassValidator V[] = {
            OuterClassValidator.v(), MethodDeclarationValidator.v(), ClassFlagsValidator.v()
        };


        private LazyValidatorsSingleton()
        {
        }
    }


    public SootClass(String name, int modifiers)
    {
        this(name, modifiers, null);
    }

    public SootClass(String name, String moduleName)
    {
        this(name, 0, moduleName);
    }

    public SootClass(String name)
    {
        this(name, 0, null);
    }

    public SootClass(String name, int modifiers, String moduleName)
    {
        resolvingLevel = 0;
        number = 0;
        if(name.length() == 0)
            throw new RuntimeException("Class must not be empty!");
        if(name.length() > 0 && name.charAt(0) == '[')
            throw new RuntimeException("Attempt to make a class whose name starts with [");
        this.moduleName = moduleName;
        setName(name);
        this.modifiers = modifiers;
        initializeRefType(name, moduleName);
        if(Options.v().debug_resolver())
            logger.debug((new StringBuilder()).append("created ").append(name).append(" with modifiers ").append(modifiers).toString());
        setResolvingLevel(3);
    }

    protected void initializeRefType(String name, String moduleName)
    {
        if(ModuleUtil.module_mode())
            refType = ModuleRefType.v(name, Optional.fromNullable(this.moduleName));
        else
            refType = RefType.v(name);
        refType.setSootClass(this);
    }

    protected static String levelToString(int level)
    {
        switch(level)
        {
        case 0: // '\0'
            return "DANGLING";

        case 1: // '\001'
            return "HIERARCHY";

        case 2: // '\002'
            return "SIGNATURES";

        case 3: // '\003'
            return "BODIES";
        }
        throw new RuntimeException("unknown resolving level");
    }

    public void checkLevel(int level)
    {
        if(resolvingLevel() >= level || !Scene.v().doneResolving() || Options.v().ignore_resolving_levels())
        {
            return;
        } else
        {
            checkLevelIgnoreResolving(level);
            return;
        }
    }

    public void checkLevelIgnoreResolving(int level)
    {
        int currentLevel = resolvingLevel();
        if(currentLevel < level)
        {
            String hint = (new StringBuilder()).append("\nIf you are extending Soot, try to add the following call before calling soot.Main.main(..):\nScene.v().addBasicClass(").append(getName()).append(",").append(levelToString(level)).append(");\nOtherwise, try whole-program mode (-w).").toString();
            throw new RuntimeException((new StringBuilder()).append("This operation requires resolving level ").append(levelToString(level)).append(" but ").append(name).append(" is at resolving level ").append(levelToString(currentLevel)).append(hint).toString());
        } else
        {
            return;
        }
    }

    public int resolvingLevel()
    {
        return resolvingLevel;
    }

    public void setResolvingLevel(int newLevel)
    {
        resolvingLevel = newLevel;
    }

    public boolean isInScene()
    {
        return isInScene;
    }

    public void setInScene(boolean isInScene)
    {
        this.isInScene = isInScene;
        Scene.v().getClassNumberer().add(this);
    }

    public int getFieldCount()
    {
        checkLevel(2);
        return fields != null ? fields.size() : 0;
    }

    public Chain getFields()
    {
        checkLevel(2);
        return ((Chain) (fields != null ? fields : EmptyChain.v()));
    }

    public void addField(SootField f)
    {
        checkLevel(2);
        if(f.isDeclared())
            throw new RuntimeException((new StringBuilder()).append("already declared: ").append(f.getName()).toString());
        if(declaresField(f.getName(), f.getType()))
            throw new RuntimeException((new StringBuilder()).append("Field already exists : ").append(f.getName()).append(" of type ").append(f.getType()).toString());
        if(fields == null)
            fields = new HashChain();
        f.setDeclared(true);
        f.setDeclaringClass(this);
        fields.add(f);
    }

    public void removeField(SootField f)
    {
        checkLevel(2);
        if(!f.isDeclared() || f.getDeclaringClass() != this)
            throw new RuntimeException((new StringBuilder()).append("did not declare: ").append(f.getName()).toString());
        if(fields != null)
            fields.remove(f);
        f.setDeclared(false);
        f.setDeclaringClass(null);
    }

    public SootField getField(String name, Type type)
    {
        SootField sf = getFieldUnsafe(name, type);
        if(sf == null)
            throw new RuntimeException((new StringBuilder()).append("No field ").append(name).append(" in class ").append(getName()).toString());
        else
            return sf;
    }

    public SootField getFieldUnsafe(String name, Type type)
    {
label0:
        {
            checkLevel(2);
            if(fields == null)
                break label0;
            Iterator iterator = fields.getElementsUnsorted().iterator();
            SootField field;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                field = (SootField)iterator.next();
            } while(!name.equals(field.getName()) || !type.equals(field.getType()));
            return field;
        }
        return null;
    }

    public SootField getFieldByName(String name)
    {
        SootField foundField = getFieldByNameUnsafe(name);
        if(foundField == null)
            throw new RuntimeException((new StringBuilder()).append("No field ").append(name).append(" in class ").append(getName()).toString());
        else
            return foundField;
    }

    public SootField getFieldByNameUnsafe(String name)
    {
        if(!$assertionsDisabled && name == null)
            throw new AssertionError();
        checkLevel(2);
        SootField foundField = null;
        if(fields != null)
        {
            Iterator iterator = fields.getElementsUnsorted().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootField field = (SootField)iterator.next();
                if(name.equals(field.getName()))
                    if(foundField == null)
                        foundField = field;
                    else
                        throw new AmbiguousFieldException(name, this.name);
            } while(true);
        }
        return foundField;
    }

    public SootField getField(String subsignature)
    {
        SootField sf = getFieldUnsafe(subsignature);
        if(sf == null)
            throw new RuntimeException((new StringBuilder()).append("No field ").append(subsignature).append(" in class ").append(getName()).toString());
        else
            return sf;
    }

    public SootField getFieldUnsafe(String subsignature)
    {
label0:
        {
            checkLevel(2);
            if(fields == null)
                break label0;
            Iterator iterator = fields.getElementsUnsorted().iterator();
            SootField field;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                field = (SootField)iterator.next();
            } while(!subsignature.equals(field.getSubSignature()));
            return field;
        }
        return null;
    }

    public boolean declaresField(String subsignature)
    {
        return getFieldUnsafe(subsignature) != null;
    }

    public SootMethod getMethod(NumberedString subsignature)
    {
        SootMethod ret = getMethodUnsafe(subsignature);
        if(ret == null)
            throw new RuntimeException((new StringBuilder()).append("No method ").append(subsignature).append(" in class ").append(getName()).toString());
        else
            return ret;
    }

    public SootMethod getMethodUnsafe(NumberedString subsignature)
    {
        checkLevel(2);
        return subSigToMethods == null ? null : (SootMethod)subSigToMethods.get(subsignature);
    }

    public boolean declaresMethod(NumberedString subsignature)
    {
        return getMethodUnsafe(subsignature) != null;
    }

    public SootMethod getMethod(String subsignature)
    {
        NumberedString numberedString = Scene.v().getSubSigNumberer().find(subsignature);
        if(numberedString == null)
            throw new RuntimeException((new StringBuilder()).append("No method ").append(subsignature).append(" in class ").append(getName()).toString());
        else
            return getMethod(numberedString);
    }

    public SootMethod getMethodUnsafe(String subsignature)
    {
        NumberedString numberedString = Scene.v().getSubSigNumberer().find(subsignature);
        return numberedString != null ? getMethodUnsafe(numberedString) : null;
    }

    public boolean declaresMethod(String subsignature)
    {
        NumberedString numberedString = Scene.v().getSubSigNumberer().find(subsignature);
        return numberedString != null ? declaresMethod(numberedString) : false;
    }

    public boolean declaresFieldByName(String name)
    {
label0:
        {
            checkLevel(2);
            if(fields == null)
                break label0;
            Iterator iterator = fields.iterator();
            SootField field;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                field = (SootField)iterator.next();
            } while(!name.equals(field.getName()));
            return true;
        }
        return false;
    }

    public boolean declaresField(String name, Type type)
    {
label0:
        {
            checkLevel(2);
            if(fields == null)
                break label0;
            Iterator iterator = fields.iterator();
            SootField field;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                field = (SootField)iterator.next();
            } while(!name.equals(field.getName()) || !type.equals(field.getType()));
            return true;
        }
        return false;
    }

    public int getMethodCount()
    {
        checkLevel(2);
        return subSigToMethods != null ? subSigToMethods.nonNullSize() : 0;
    }

    public Iterator methodIterator()
    {
        checkLevel(2);
        if(methodList == null)
            return Collections.emptyIterator();
        else
            return new Iterator() {

                public boolean hasNext()
                {
                    return internalIterator.hasNext();
                }

                public SootMethod next()
                {
                    currentMethod = (SootMethod)internalIterator.next();
                    return currentMethod;
                }

                public void remove()
                {
                    internalIterator.remove();
                    subSigToMethods.put(currentMethod.getNumberedSubSignature(), null);
                    currentMethod.setDeclared(false);
                }

                public volatile Object next()
                {
                    return next();
                }

                final Iterator internalIterator;
                private SootMethod currentMethod;
                final SootClass this$0;

            
            {
                this.this$0 = SootClass.this;
                super();
                internalIterator = methodList.iterator();
            }
            }
;
    }

    public List getMethods()
    {
        checkLevel(2);
        return methodList == null ? Collections.emptyList() : methodList;
    }

    public SootMethod getMethod(String name, List parameterTypes, Type returnType)
    {
        SootMethod sm = getMethodUnsafe(name, parameterTypes, returnType);
        if(sm != null)
            return sm;
        else
            throw new RuntimeException((new StringBuilder()).append("Class ").append(getName()).append(" doesn't have method \"").append(SootMethod.getSubSignature(name, parameterTypes, returnType)).append("\"").toString());
    }

    public SootMethod getMethodUnsafe(String name, List parameterTypes, Type returnType)
    {
label0:
        {
            checkLevel(2);
            if(methodList == null)
                break label0;
            Iterator iterator = (new ArrayList(methodList)).iterator();
            SootMethod method;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                method = (SootMethod)iterator.next();
            } while(!name.equals(method.getName()) || !returnType.equals(method.getReturnType()) || !parameterTypes.equals(method.getParameterTypes()));
            return method;
        }
        return null;
    }

    public SootMethod getMethod(String name, List parameterTypes)
    {
        checkLevel(2);
        if(methodList != null)
        {
            SootMethod foundMethod = null;
            Iterator iterator = methodList.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod method = (SootMethod)iterator.next();
                if(name.equals(method.getName()) && parameterTypes.equals(method.getParameterTypes()))
                    if(foundMethod == null)
                        foundMethod = method;
                    else
                        throw new AmbiguousMethodException(name, this.name);
            } while(true);
            if(foundMethod != null)
                return foundMethod;
        }
        throw new RuntimeException((new StringBuilder()).append("couldn't find method ").append(name).append("(").append(parameterTypes).append(") in ").append(this).toString());
    }

    public SootMethod getMethodByNameUnsafe(String name)
    {
        checkLevel(2);
        SootMethod foundMethod = null;
        if(methodList != null)
        {
            Iterator iterator = methodList.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod method = (SootMethod)iterator.next();
                if(name.equals(method.getName()))
                    if(foundMethod == null)
                        foundMethod = method;
                    else
                        throw new AmbiguousMethodException(name, this.name);
            } while(true);
        }
        return foundMethod;
    }

    public SootMethod getMethodByName(String name)
    {
        SootMethod foundMethod = getMethodByNameUnsafe(name);
        if(foundMethod == null)
            throw new RuntimeException((new StringBuilder()).append("couldn't find method ").append(name).append("(*) in ").append(this).toString());
        else
            return foundMethod;
    }

    public boolean declaresMethod(String name, List parameterTypes)
    {
label0:
        {
            checkLevel(2);
            if(methodList == null)
                break label0;
            Iterator iterator = methodList.iterator();
            SootMethod method;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                method = (SootMethod)iterator.next();
            } while(!name.equals(method.getName()) || !parameterTypes.equals(method.getParameterTypes()));
            return true;
        }
        return false;
    }

    public boolean declaresMethod(String name, List parameterTypes, Type returnType)
    {
label0:
        {
            checkLevel(2);
            if(methodList == null)
                break label0;
            Iterator iterator = methodList.iterator();
            SootMethod method;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                method = (SootMethod)iterator.next();
            } while(!name.equals(method.getName()) || !returnType.equals(method.getReturnType()) || !parameterTypes.equals(method.getParameterTypes()));
            return true;
        }
        return false;
    }

    public boolean declaresMethodByName(String name)
    {
label0:
        {
            checkLevel(2);
            if(methodList == null)
                break label0;
            Iterator iterator = methodList.iterator();
            SootMethod method;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                method = (SootMethod)iterator.next();
            } while(!name.equals(method.getName()));
            return true;
        }
        return false;
    }

    public void addMethod(SootMethod m)
    {
        checkLevel(2);
        if(m.isDeclared())
            throw new RuntimeException((new StringBuilder()).append("already declared: ").append(m.getName()).toString());
        if(methodList == null)
        {
            methodList = Collections.synchronizedList(new ArrayList());
            subSigToMethods = new SmallNumberedMap();
        }
        if(subSigToMethods.get(m.getNumberedSubSignature()) != null)
        {
            throw new RuntimeException((new StringBuilder()).append("Attempting to add method ").append(m.getSubSignature()).append(" to class ").append(this).append(", but the class already has a method with that signature.").toString());
        } else
        {
            subSigToMethods.put(m.getNumberedSubSignature(), m);
            methodList.add(m);
            m.setDeclared(true);
            m.setDeclaringClass(this);
            return;
        }
    }

    public synchronized SootMethod getOrAddMethod(SootMethod m)
    {
        checkLevel(2);
        if(m.isDeclared())
            throw new RuntimeException((new StringBuilder()).append("already declared: ").append(m.getName()).toString());
        if(methodList == null)
        {
            methodList = Collections.synchronizedList(new ArrayList());
            subSigToMethods = new SmallNumberedMap();
        }
        SootMethod old = (SootMethod)subSigToMethods.get(m.getNumberedSubSignature());
        if(old != null)
        {
            return old;
        } else
        {
            subSigToMethods.put(m.getNumberedSubSignature(), m);
            methodList.add(m);
            m.setDeclared(true);
            m.setDeclaringClass(this);
            return m;
        }
    }

    public synchronized SootField getOrAddField(SootField f)
    {
        checkLevel(2);
        if(f.isDeclared())
            throw new RuntimeException((new StringBuilder()).append("already declared: ").append(f.getName()).toString());
        SootField old = getFieldUnsafe(f.getName(), f.getType());
        if(old != null)
            return old;
        if(fields == null)
            fields = new HashChain();
        f.setDeclared(true);
        f.setDeclaringClass(this);
        fields.add(f);
        return f;
    }

    public void removeMethod(SootMethod m)
    {
        checkLevel(2);
        if(!m.isDeclared() || m.getDeclaringClass() != this)
            throw new RuntimeException((new StringBuilder()).append("incorrect declarer for remove: ").append(m.getName()).toString());
        if(subSigToMethods.get(m.getNumberedSubSignature()) == null)
        {
            throw new RuntimeException((new StringBuilder()).append("Attempt to remove method ").append(m.getSubSignature()).append(" which is not in class ").append(this).toString());
        } else
        {
            subSigToMethods.put(m.getNumberedSubSignature(), null);
            methodList.remove(m);
            m.setDeclared(false);
            m.setDeclaringClass(null);
            Scene scene = Scene.v();
            scene.getMethodNumberer().remove(m);
            scene.modifyHierarchy();
            return;
        }
    }

    public int getModifiers()
    {
        return modifiers;
    }

    public void setModifiers(int modifiers)
    {
        this.modifiers = modifiers;
    }

    public int getInterfaceCount()
    {
        checkLevel(1);
        return interfaces != null ? interfaces.size() : 0;
    }

    public Chain getInterfaces()
    {
        checkLevel(1);
        return ((Chain) (interfaces != null ? interfaces : EmptyChain.v()));
    }

    public boolean implementsInterface(String name)
    {
label0:
        {
            checkLevel(1);
            if(interfaces == null)
                break label0;
            Iterator iterator = interfaces.iterator();
            SootClass sc;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                sc = (SootClass)iterator.next();
            } while(!name.equals(sc.getName()));
            return true;
        }
        return false;
    }

    public void addInterface(SootClass interfaceClass)
    {
        if(implementsInterface(interfaceClass.getName()))
            throw new RuntimeException((new StringBuilder()).append("duplicate interface on class ").append(getName()).append(": ").append(interfaceClass.getName()).toString());
        if(interfaces == null)
            interfaces = new HashChain(4);
        interfaces.add(interfaceClass);
    }

    public void removeInterface(SootClass interfaceClass)
    {
        if(!implementsInterface(interfaceClass.getName()))
            throw new RuntimeException((new StringBuilder()).append("no such interface on class ").append(getName()).append(": ").append(interfaceClass.getName()).toString());
        interfaces.remove(interfaceClass);
        if(interfaces.isEmpty())
            interfaces = null;
    }

    public boolean hasSuperclass()
    {
        checkLevel(1);
        return superClass != null;
    }

    public SootClass getSuperclass()
    {
        checkLevel(1);
        if(superClass == null && !isPhantom() && !Options.v().ignore_resolution_errors())
            throw new RuntimeException((new StringBuilder()).append("no superclass for ").append(getName()).toString());
        else
            return superClass;
    }

    public SootClass getSuperclassUnsafe()
    {
        checkLevel(1);
        return superClass;
    }

    public void setSuperclass(SootClass c)
    {
        checkLevel(1);
        superClass = c;
    }

    public boolean hasOuterClass()
    {
        checkLevel(1);
        return outerClass != null;
    }

    public SootClass getOuterClass()
    {
        checkLevel(1);
        if(outerClass == null)
            throw new RuntimeException("no outer class");
        else
            return outerClass;
    }

    public SootClass getOuterClassUnsafe()
    {
        checkLevel(1);
        return outerClass;
    }

    public void setOuterClass(SootClass c)
    {
        checkLevel(1);
        outerClass = c;
    }

    public boolean isInnerClass()
    {
        return hasOuterClass();
    }

    public String getName()
    {
        return name;
    }

    public String getJavaStyleName()
    {
        if(PackageNamer.v().has_FixedNames())
        {
            if(fixedShortName == null)
                fixedShortName = PackageNamer.v().get_FixedClassName(name);
            if(!PackageNamer.v().use_ShortName(getJavaPackageName(), fixedShortName))
                return (new StringBuilder()).append(getJavaPackageName()).append('.').append(fixedShortName).toString();
            else
                return fixedShortName;
        } else
        {
            return shortName;
        }
    }

    public String getShortJavaStyleName()
    {
        if(PackageNamer.v().has_FixedNames())
        {
            if(fixedShortName == null)
                fixedShortName = PackageNamer.v().get_FixedClassName(name);
            return fixedShortName;
        } else
        {
            return shortName;
        }
    }

    public String getShortName()
    {
        return shortName;
    }

    public String getPackageName()
    {
        return packageName;
    }

    public String getJavaPackageName()
    {
        if(PackageNamer.v().has_FixedNames())
        {
            if(fixedPackageName == null)
                fixedPackageName = PackageNamer.v().get_FixedPackageName(packageName);
            return fixedPackageName;
        } else
        {
            return packageName;
        }
    }

    public void setName(String name)
    {
        this.name = name.intern();
        int index = name.lastIndexOf('.');
        if(index > 0)
        {
            shortName = name.substring(index + 1);
            packageName = name.substring(0, index);
        } else
        {
            shortName = name;
            packageName = "";
        }
        fixedShortName = null;
        fixedPackageName = null;
    }

    public boolean isInterface()
    {
        checkLevel(1);
        return Modifier.isInterface(getModifiers());
    }

    public boolean isEnum()
    {
        checkLevel(1);
        return Modifier.isEnum(getModifiers());
    }

    public boolean isSynchronized()
    {
        checkLevel(1);
        return Modifier.isSynchronized(getModifiers());
    }

    public boolean isConcrete()
    {
        return !isInterface() && !isAbstract();
    }

    public boolean isPublic()
    {
        return Modifier.isPublic(getModifiers());
    }

    public boolean containsBafBody()
    {
        for(Iterator methodIt = methodIterator(); methodIt.hasNext();)
        {
            SootMethod m = (SootMethod)methodIt.next();
            if(m.hasActiveBody() && (m.getActiveBody() instanceof BafBody))
                return true;
        }

        return false;
    }

    public void setRefType(RefType refType)
    {
        this.refType = refType;
    }

    public boolean hasRefType()
    {
        return refType != null;
    }

    public RefType getType()
    {
        return refType;
    }

    public String toString()
    {
        return getName();
    }

    public void renameFieldsAndMethods(boolean privateOnly)
    {
        checkLevel(2);
        int fieldCount = 0;
        Iterator methodIt = getFields().iterator();
        do
        {
            if(!methodIt.hasNext())
                break;
            SootField f = (SootField)methodIt.next();
            if(!privateOnly || Modifier.isPrivate(f.getModifiers()))
                f.setName((new StringBuilder()).append("__field").append(fieldCount++).toString());
        } while(true);
        int methodCount = 0;
        methodIt = methodIterator();
        do
        {
            if(!methodIt.hasNext())
                break;
            SootMethod m = (SootMethod)methodIt.next();
            if(!privateOnly || Modifier.isPrivate(m.getModifiers()))
                m.setName((new StringBuilder()).append("__method").append(methodCount++).toString());
        } while(true);
    }

    public boolean isApplicationClass()
    {
        return Scene.v().getApplicationClasses().contains(this);
    }

    public void setApplicationClass()
    {
        if(isApplicationClass())
            return;
        Chain c = Scene.v().getContainingChain(this);
        if(c != null)
            c.remove(this);
        Scene.v().getApplicationClasses().add(this);
        isPhantom = false;
    }

    public boolean isLibraryClass()
    {
        return Scene.v().getLibraryClasses().contains(this);
    }

    public void setLibraryClass()
    {
        if(isLibraryClass())
            return;
        Chain c = Scene.v().getContainingChain(this);
        if(c != null)
            c.remove(this);
        Scene.v().getLibraryClasses().add(this);
        isPhantom = false;
    }

    public boolean isJavaLibraryClass()
    {
        return name.startsWith("java.") || name.startsWith("sun.") || name.startsWith("javax.") || name.startsWith("com.sun.") || name.startsWith("org.omg.") || name.startsWith("org.xml.") || name.startsWith("org.w3c.dom");
    }

    public boolean isPhantomClass()
    {
        return Scene.v().getPhantomClasses().contains(this);
    }

    public void setPhantomClass()
    {
        Chain c = Scene.v().getContainingChain(this);
        if(c != null)
            c.remove(this);
        Scene.v().getPhantomClasses().add(this);
        isPhantom = true;
    }

    public boolean isPhantom()
    {
        return isPhantom;
    }

    public boolean isPrivate()
    {
        return Modifier.isPrivate(getModifiers());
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

    public boolean isStatic()
    {
        return Modifier.isStatic(getModifiers());
    }

    public final int getNumber()
    {
        return number;
    }

    public void setNumber(int number)
    {
        this.number = number;
    }

    public void rename(String newName)
    {
        name = newName;
        if(refType != null)
            refType.setClassName(name);
        else
        if(ModuleUtil.module_mode())
            refType = ModuleScene.v().getOrAddRefType(name, Optional.fromNullable(moduleName));
        else
            refType = Scene.v().getOrAddRefType(name);
    }

    public void validate()
    {
        List exceptionList = new ArrayList();
        validate(exceptionList);
        if(!exceptionList.isEmpty())
            throw (ValidationException)exceptionList.get(0);
        else
            return;
    }

    public void validate(List exceptionList)
    {
        boolean runAllValidators = Options.v().debug() || Options.v().validate();
        ClassValidator aclassvalidator[] = LazyValidatorsSingleton.V;
        int i = aclassvalidator.length;
        for(int j = 0; j < i; j++)
        {
            ClassValidator validator = aclassvalidator[j];
            if(runAllValidators || validator.isBasicValidator())
                validator.validate(this, exceptionList);
        }

    }

    public String getFilePath()
    {
        if(ModuleUtil.module_mode())
            return (new StringBuilder()).append(moduleName).append(':').append(getName()).toString();
        else
            return getName();
    }

    public SootModuleInfo getModuleInformation()
    {
        return moduleInformation;
    }

    public void setModuleInformation(SootModuleInfo moduleInformation)
    {
        this.moduleInformation = moduleInformation;
    }

    public boolean isExportedByModule()
    {
        if(getModuleInformation() == null && ModuleUtil.module_mode())
            Scene.v().forceResolve(getName(), 3);
        SootModuleInfo moduleInfo = getModuleInformation();
        return moduleInfo != null ? moduleInfo.exportsPackagePublic(getJavaPackageName()) : true;
    }

    public boolean isExportedByModule(String toModule)
    {
        if(getModuleInformation() == null && ModuleUtil.module_mode())
            ModuleScene.v().forceResolve(getName(), 3, Optional.of(moduleName));
        return getModuleInformation().exportsPackage(getJavaPackageName(), toModule);
    }

    public boolean isOpenedByModule()
    {
        if(getModuleInformation() == null && ModuleUtil.module_mode())
            Scene.v().forceResolve(getName(), 3);
        SootModuleInfo moduleInfo = getModuleInformation();
        return moduleInfo != null ? moduleInfo.openPackagePublic(getJavaPackageName()) : true;
    }

    public Collection getMethodsByNameAndParamCount(String name, int paramCount)
    {
        List result = null;
        Iterator iterator = getMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod m = (SootMethod)iterator.next();
            if(m.getParameterCount() == paramCount && m.getName().equals(name))
            {
                if(result == null)
                    result = new ArrayList();
                result.add(m);
            }
        } while(true);
        if(result == null)
            return Collections.emptyList();
        else
            return result;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/SootClass);
    public static final String INVOKEDYNAMIC_DUMMY_CLASS_NAME = "soot.dummy.InvokeDynamic";
    public static final int DANGLING = 0;
    public static final int HIERARCHY = 1;
    public static final int SIGNATURES = 2;
    public static final int BODIES = 3;
    protected String name;
    protected String shortName;
    protected String fixedShortName;
    protected String packageName;
    protected String fixedPackageName;
    protected int modifiers;
    protected Chain fields;
    protected SmallNumberedMap subSigToMethods;
    protected List methodList;
    protected Chain interfaces;
    protected boolean isInScene;
    protected SootClass superClass;
    protected SootClass outerClass;
    protected boolean isPhantom;
    public final String moduleName;
    protected SootModuleInfo moduleInformation;
    private RefType refType;
    private volatile int resolvingLevel;
    protected volatile int number;
    static final boolean $assertionsDisabled = !soot/SootClass.desiredAssertionStatus();

}
