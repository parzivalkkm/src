// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Hierarchy.java

package soot;

import java.util.*;
import soot.jimple.SpecialInvokeExpr;
import soot.util.ArraySet;
import soot.util.Chain;

// Referenced classes of package soot:
//            SootClass, Type, RefType, ArrayType, 
//            SootMethod, Scene, ClassMember, Modifier

public class Hierarchy
{

    public Hierarchy()
    {
        state = sc.getState();
        Chain allClasses = sc.getClasses();
        int mapSize = allClasses.size() * 2 + 1;
        classToSubclasses = new HashMap(mapSize, 0.7F);
        interfaceToSubinterfaces = new HashMap(mapSize, 0.7F);
        interfaceToSuperinterfaces = new HashMap(mapSize, 0.7F);
        classToDirSubclasses = new HashMap(mapSize, 0.7F);
        interfaceToDirSubinterfaces = new HashMap(mapSize, 0.7F);
        interfaceToDirSuperinterfaces = new HashMap(mapSize, 0.7F);
        interfaceToDirImplementers = new HashMap(mapSize, 0.7F);
        initializeHierarchy(allClasses);
    }

    protected void initializeHierarchy(Chain allClasses)
    {
        Iterator iterator = allClasses.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass c = (SootClass)iterator.next();
            if(c.resolvingLevel() >= 1)
                if(c.isInterface())
                {
                    interfaceToDirSubinterfaces.put(c, new ArrayList());
                    interfaceToDirSuperinterfaces.put(c, new ArrayList());
                    interfaceToDirImplementers.put(c, new ArrayList());
                } else
                {
                    classToDirSubclasses.put(c, new ArrayList());
                }
        } while(true);
        for(iterator = allClasses.iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            if(c.resolvingLevel() >= 1 && c.hasSuperclass())
                if(c.isInterface())
                {
                    List l2 = (List)interfaceToDirSuperinterfaces.get(c);
                    Iterator iterator1 = c.getInterfaces().iterator();
                    while(iterator1.hasNext()) 
                    {
                        SootClass i = (SootClass)iterator1.next();
                        if(c.resolvingLevel() >= 1)
                        {
                            List l = (List)interfaceToDirSubinterfaces.get(i);
                            if(l != null)
                                l.add(c);
                            if(l2 != null)
                                l2.add(i);
                        }
                    }
                } else
                {
                    List l = (List)classToDirSubclasses.get(c.getSuperclass());
                    if(l != null)
                        l.add(c);
                    Iterator iterator2 = c.getInterfaces().iterator();
                    while(iterator2.hasNext()) 
                    {
                        SootClass i = (SootClass)iterator2.next();
                        if(c.resolvingLevel() >= 1)
                        {
                            List l2 = (List)interfaceToDirImplementers.get(i);
                            if(l2 != null)
                                l2.add(c);
                        }
                    }
                }
        }

        iterator = allClasses.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass c = (SootClass)iterator.next();
            if(c.resolvingLevel() >= 1)
                if(c.isInterface())
                {
                    Set s = new ArraySet();
                    Iterator iterator3 = ((List)interfaceToDirImplementers.get(c)).iterator();
                    do
                    {
                        if(!iterator3.hasNext())
                            break;
                        SootClass c0 = (SootClass)iterator3.next();
                        if(c.resolvingLevel() >= 1)
                            s.addAll(getSubclassesOfIncluding(c0));
                    } while(true);
                    interfaceToDirImplementers.put(c, new ArrayList(s));
                } else
                if(c.hasSuperclass())
                {
                    List l = (List)classToDirSubclasses.get(c);
                    if(l != null)
                        classToDirSubclasses.put(c, new ArrayList(l));
                }
        } while(true);
    }

    protected void checkState()
    {
        if(state != sc.getState())
            throw new ConcurrentModificationException("Scene changed for Hierarchy!");
        else
            return;
    }

    public List getSubclassesOfIncluding(SootClass c)
    {
        c.checkLevel(1);
        if(c.isInterface())
        {
            throw new RuntimeException("class needed!");
        } else
        {
            List subclasses = getSubclassesOf(c);
            List result = new ArrayList(subclasses.size() + 1);
            result.addAll(subclasses);
            result.add(c);
            return Collections.unmodifiableList(result);
        }
    }

    public List getSubclassesOf(SootClass c)
    {
        c.checkLevel(1);
        if(c.isInterface())
            throw new RuntimeException("class needed!");
        checkState();
        List retVal = (List)classToSubclasses.get(c);
        if(retVal != null)
            return retVal;
        ArrayList l = new ArrayList();
        Iterator iterator = ((List)classToDirSubclasses.get(c)).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootClass cls = (SootClass)iterator.next();
            if(cls.resolvingLevel() >= 1)
                l.addAll(getSubclassesOfIncluding(cls));
        } while(true);
        l.trimToSize();
        retVal = Collections.unmodifiableList(l);
        classToSubclasses.put(c, retVal);
        return retVal;
    }

    public List getSuperclassesOfIncluding(SootClass sootClass)
    {
        List superclasses = getSuperclassesOf(sootClass);
        List result = new ArrayList(superclasses.size() + 1);
        result.add(sootClass);
        result.addAll(superclasses);
        return Collections.unmodifiableList(result);
    }

    public List getSuperclassesOf(SootClass sootClass)
    {
        sootClass.checkLevel(1);
        if(sootClass.isInterface())
            throw new IllegalArgumentException((new StringBuilder()).append(sootClass.getName()).append(" is an interface, but class is expected").toString());
        checkState();
        List superclasses = new ArrayList();
        SootClass superclass;
        for(SootClass current = sootClass; current.hasSuperclass(); current = superclass)
        {
            superclass = current.getSuperclass();
            superclasses.add(superclass);
        }

        return Collections.unmodifiableList(superclasses);
    }

    public List getSubinterfacesOfIncluding(SootClass sootClass)
    {
        List subinterfaces = getSubinterfacesOf(sootClass);
        List result = new ArrayList(subinterfaces.size() + 1);
        result.addAll(subinterfaces);
        result.add(sootClass);
        return Collections.unmodifiableList(result);
    }

    public List getSubinterfacesOf(SootClass sootClass)
    {
        sootClass.checkLevel(1);
        if(!sootClass.isInterface())
            throw new IllegalArgumentException((new StringBuilder()).append(sootClass.getName()).append(" is a class, but interface is expected").toString());
        checkState();
        List retVal = (List)interfaceToSubinterfaces.get(sootClass);
        if(retVal != null)
            return retVal;
        List directSubInterfaces = (List)interfaceToDirSubinterfaces.get(sootClass);
        if(directSubInterfaces == null || directSubInterfaces.isEmpty())
            return Collections.emptyList();
        ArrayList l = new ArrayList();
        SootClass si;
        for(Iterator iterator = directSubInterfaces.iterator(); iterator.hasNext(); l.addAll(getSubinterfacesOfIncluding(si)))
            si = (SootClass)iterator.next();

        l.trimToSize();
        retVal = Collections.unmodifiableList(l);
        interfaceToSubinterfaces.put(sootClass, retVal);
        return retVal;
    }

    public List getSuperinterfacesOfIncluding(SootClass c)
    {
        c.checkLevel(1);
        if(!c.isInterface())
        {
            throw new RuntimeException("interface needed!");
        } else
        {
            List superinterfaces = getSuperinterfacesOf(c);
            List result = new ArrayList(superinterfaces.size() + 1);
            result.addAll(superinterfaces);
            result.add(c);
            return Collections.unmodifiableList(result);
        }
    }

    public List getSuperinterfacesOf(SootClass c)
    {
        c.checkLevel(1);
        if(!c.isInterface())
            throw new RuntimeException("interface needed!");
        checkState();
        List retVal = (List)interfaceToSuperinterfaces.get(c);
        if(retVal != null)
            return retVal;
        ArrayList l = new ArrayList();
        SootClass si;
        for(Iterator iterator = ((List)interfaceToDirSuperinterfaces.get(c)).iterator(); iterator.hasNext(); l.addAll(getSuperinterfacesOfIncluding(si)))
            si = (SootClass)iterator.next();

        l.trimToSize();
        retVal = Collections.unmodifiableList(l);
        interfaceToSuperinterfaces.put(c, retVal);
        return retVal;
    }

    public List getDirectSuperclassesOf(SootClass c)
    {
        throw new RuntimeException("Not implemented yet!");
    }

    public List getDirectSubclassesOf(SootClass c)
    {
        c.checkLevel(1);
        if(c.isInterface())
        {
            throw new RuntimeException("class needed!");
        } else
        {
            checkState();
            return Collections.unmodifiableList((List)classToDirSubclasses.get(c));
        }
    }

    public List getDirectSubclassesOfIncluding(SootClass c)
    {
        c.checkLevel(1);
        if(c.isInterface())
        {
            throw new RuntimeException("class needed!");
        } else
        {
            checkState();
            List subclasses = (List)classToDirSubclasses.get(c);
            List l = new ArrayList(subclasses.size() + 1);
            l.addAll(subclasses);
            l.add(c);
            return Collections.unmodifiableList(l);
        }
    }

    public List getDirectSuperinterfacesOf(SootClass c)
    {
        throw new RuntimeException("Not implemented yet!");
    }

    public List getDirectSubinterfacesOf(SootClass c)
    {
        c.checkLevel(1);
        if(!c.isInterface())
        {
            throw new RuntimeException("interface needed!");
        } else
        {
            checkState();
            return Collections.unmodifiableList((List)interfaceToDirSubinterfaces.get(c));
        }
    }

    public List getDirectSubinterfacesOfIncluding(SootClass c)
    {
        c.checkLevel(1);
        if(!c.isInterface())
        {
            throw new RuntimeException("interface needed!");
        } else
        {
            checkState();
            List subinterfaces = (List)interfaceToDirSubinterfaces.get(c);
            List l = new ArrayList(subinterfaces.size() + 1);
            l.addAll(subinterfaces);
            l.add(c);
            return Collections.unmodifiableList(l);
        }
    }

    public List getDirectImplementersOf(SootClass i)
    {
        i.checkLevel(1);
        if(!i.isInterface())
        {
            throw new RuntimeException((new StringBuilder()).append("interface needed; got ").append(i).toString());
        } else
        {
            checkState();
            return Collections.unmodifiableList((List)interfaceToDirImplementers.get(i));
        }
    }

    public List getImplementersOf(SootClass i)
    {
        i.checkLevel(1);
        if(!i.isInterface())
            throw new RuntimeException((new StringBuilder()).append("interface needed; got ").append(i).toString());
        checkState();
        ArraySet set = new ArraySet();
        SootClass c;
        for(Iterator iterator = getSubinterfacesOfIncluding(i).iterator(); iterator.hasNext(); set.addAll(getDirectImplementersOf(c)))
            c = (SootClass)iterator.next();

        return Collections.unmodifiableList(new ArrayList(set));
    }

    public boolean isClassSubclassOf(SootClass child, SootClass possibleParent)
    {
        child.checkLevel(1);
        possibleParent.checkLevel(1);
        List parentClasses = getSuperclassesOf(child);
        if(parentClasses.contains(possibleParent))
            return true;
        for(Iterator iterator = parentClasses.iterator(); iterator.hasNext();)
        {
            SootClass sc = (SootClass)iterator.next();
            if(sc.isPhantom())
                return true;
        }

        return false;
    }

    public boolean isClassSubclassOfIncluding(SootClass child, SootClass possibleParent)
    {
        child.checkLevel(1);
        possibleParent.checkLevel(1);
        List parentClasses = getSuperclassesOfIncluding(child);
        if(parentClasses.contains(possibleParent))
            return true;
        for(Iterator iterator = parentClasses.iterator(); iterator.hasNext();)
        {
            SootClass sc = (SootClass)iterator.next();
            if(sc.isPhantom())
                return true;
        }

        return false;
    }

    public boolean isClassDirectSubclassOf(SootClass c, SootClass c2)
    {
        throw new RuntimeException("Not implemented yet!");
    }

    public boolean isClassSuperclassOf(SootClass parent, SootClass possibleChild)
    {
        parent.checkLevel(1);
        possibleChild.checkLevel(1);
        return getSubclassesOf(parent).contains(possibleChild);
    }

    public boolean isClassSuperclassOfIncluding(SootClass parent, SootClass possibleChild)
    {
        parent.checkLevel(1);
        possibleChild.checkLevel(1);
        return getSubclassesOfIncluding(parent).contains(possibleChild);
    }

    public boolean isInterfaceSubinterfaceOf(SootClass child, SootClass possibleParent)
    {
        child.checkLevel(1);
        possibleParent.checkLevel(1);
        return getSubinterfacesOf(possibleParent).contains(child);
    }

    public boolean isInterfaceDirectSubinterfaceOf(SootClass child, SootClass possibleParent)
    {
        child.checkLevel(1);
        possibleParent.checkLevel(1);
        return getDirectSubinterfacesOf(possibleParent).contains(child);
    }

    public boolean isInterfaceSuperinterfaceOf(SootClass parent, SootClass possibleChild)
    {
        parent.checkLevel(1);
        possibleChild.checkLevel(1);
        return getSuperinterfacesOf(possibleChild).contains(parent);
    }

    public boolean isInterfaceDirectSuperinterfaceOf(SootClass parent, SootClass possibleChild)
    {
        parent.checkLevel(1);
        possibleChild.checkLevel(1);
        return getDirectSuperinterfacesOf(possibleChild).contains(parent);
    }

    public SootClass getLeastCommonSuperclassOf(SootClass c1, SootClass c2)
    {
        c1.checkLevel(1);
        c2.checkLevel(1);
        throw new RuntimeException("Not implemented yet!");
    }

    public boolean isVisible(SootClass from, SootClass check)
    {
        if(check.isPublic())
            return true;
        if(check.isProtected() || check.isPrivate())
            return false;
        else
            return from.getJavaPackageName().equals(check.getJavaPackageName());
    }

    public boolean isVisible(SootClass from, ClassMember m)
    {
        from.checkLevel(1);
        SootClass declaringClass = m.getDeclaringClass();
        declaringClass.checkLevel(1);
        if(!isVisible(from, declaringClass))
            return false;
        if(m.isPublic())
            return true;
        if(m.isPrivate())
            return from.equals(declaringClass);
        if(m.isProtected())
            return isClassSubclassOfIncluding(from, declaringClass) || from.getJavaPackageName().equals(declaringClass.getJavaPackageName());
        else
            return from.getJavaPackageName().equals(declaringClass.getJavaPackageName());
    }

    public SootMethod resolveConcreteDispatch(SootClass concreteType, SootMethod m)
    {
        concreteType.checkLevel(1);
        m.getDeclaringClass().checkLevel(1);
        checkState();
        if(concreteType.isInterface())
            throw new RuntimeException("class needed!");
        String methodSig = m.getSubSignature();
        for(Iterator iterator = getSuperclassesOfIncluding(concreteType).iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            SootMethod sm = c.getMethodUnsafe(methodSig);
            if(sm != null && isVisible(c, m))
                return sm;
        }

        throw new RuntimeException((new StringBuilder()).append("could not resolve concrete dispatch!\nType: ").append(concreteType).append("\nMethod: ").append(m).toString());
    }

    public List resolveConcreteDispatch(List classes, SootMethod m)
    {
        m.getDeclaringClass().checkLevel(1);
        checkState();
        Set s = new ArraySet();
        for(Iterator iterator = classes.iterator(); iterator.hasNext();)
        {
            Type cls = (Type)iterator.next();
            if(cls instanceof RefType)
                s.add(resolveConcreteDispatch(((RefType)cls).getSootClass(), m));
            else
            if(cls instanceof ArrayType)
                s.add(resolveConcreteDispatch(Scene.v().getObjectType().getSootClass(), m));
            else
                throw new RuntimeException((new StringBuilder()).append("Unable to resolve concrete dispatch of type ").append(cls).toString());
        }

        return Collections.unmodifiableList(new ArrayList(s));
    }

    public List resolveAbstractDispatch(SootClass c, SootMethod m)
    {
        c.checkLevel(1);
        m.getDeclaringClass().checkLevel(1);
        checkState();
        Collection classes;
        if(c.isInterface())
        {
            classes = new HashSet();
            SootClass sootClass;
            for(Iterator iterator = getImplementersOf(c).iterator(); iterator.hasNext(); classes.addAll(getSubclassesOfIncluding(sootClass)))
                sootClass = (SootClass)iterator.next();

        } else
        {
            classes = getSubclassesOfIncluding(c);
        }
        Set s = new ArraySet();
        Iterator iterator1 = classes.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            SootClass cl = (SootClass)iterator1.next();
            if(!Modifier.isAbstract(cl.getModifiers()))
                s.add(resolveConcreteDispatch(cl, m));
        } while(true);
        return Collections.unmodifiableList(new ArrayList(s));
    }

    public List resolveAbstractDispatch(List classes, SootMethod m)
    {
        m.getDeclaringClass().checkLevel(1);
        Set s = new ArraySet();
        SootClass sootClass;
        for(Iterator iterator = classes.iterator(); iterator.hasNext(); s.addAll(resolveAbstractDispatch(sootClass, m)))
            sootClass = (SootClass)iterator.next();

        return Collections.unmodifiableList(new ArrayList(s));
    }

    public SootMethod resolveSpecialDispatch(SpecialInvokeExpr ie, SootMethod container)
    {
        SootClass containerClass = container.getDeclaringClass();
        containerClass.checkLevel(1);
        SootMethod target = ie.getMethod();
        SootClass targetClass = target.getDeclaringClass();
        targetClass.checkLevel(1);
        if("<init>".equals(target.getName()) || target.isPrivate())
            return target;
        if(isClassSubclassOf(targetClass, containerClass))
            return resolveConcreteDispatch(containerClass, target);
        else
            return target;
    }

    protected Map classToSubclasses;
    protected Map interfaceToSubinterfaces;
    protected Map interfaceToSuperinterfaces;
    protected Map classToDirSubclasses;
    protected Map interfaceToDirSubinterfaces;
    protected Map interfaceToDirSuperinterfaces;
    protected Map interfaceToDirImplementers;
    final Scene sc = Scene.v();
    final int state;
}
