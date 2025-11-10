// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeSystem_c.java

package polyglot.ext.jl.types;

import java.util.*;
import polyglot.frontend.ExtensionInfo;
import polyglot.frontend.Source;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.ext.jl.types:
//            UnknownType_c, UnknownPackage_c, UnknownQualifier_c, Context_c, 
//            FieldInstance_c, LocalInstance_c, ConstructorInstance_c, InitializerInstance_c, 
//            MethodInstance_c, TypeObject_c, NullType_c, PrimitiveType_c, 
//            PlaceHolder_c, Package_c, ArrayType_c, LazyClassInitializer_c, 
//            ParsedClassType_c

public class TypeSystem_c
    implements TypeSystem
{
    protected class MostSpecificComparator
        implements Comparator
    {

        public int compare(Object o1, Object o2)
        {
            ProcedureInstance p1 = (ProcedureInstance)o1;
            ProcedureInstance p2 = (ProcedureInstance)o2;
            if(moreSpecific(p1, p2))
                return -1;
            if(moreSpecific(p2, p1))
                return 1;
            if(p1.flags().isAbstract() == p2.flags().isAbstract())
                return 0;
            return !p1.flags().isAbstract() ? -1 : 1;
        }

        protected MostSpecificComparator()
        {
        }
    }


    public TypeSystem_c()
    {
        VOID_ = createPrimitive(PrimitiveType.VOID);
        BOOLEAN_ = createPrimitive(PrimitiveType.BOOLEAN);
        CHAR_ = createPrimitive(PrimitiveType.CHAR);
        BYTE_ = createPrimitive(PrimitiveType.BYTE);
        SHORT_ = createPrimitive(PrimitiveType.SHORT);
        INT_ = createPrimitive(PrimitiveType.INT);
        LONG_ = createPrimitive(PrimitiveType.LONG);
        FLOAT_ = createPrimitive(PrimitiveType.FLOAT);
        DOUBLE_ = createPrimitive(PrimitiveType.DOUBLE);
        unknownType = new UnknownType_c(this);
        unknownPackage = new UnknownPackage_c(this);
        unknownQualifier = new UnknownQualifier_c(this);
        FIELD_FLAGS = ACCESS_FLAGS.Static().Final().Transient().Volatile();
        CONSTRUCTOR_FLAGS = ACCESS_FLAGS.Synchronized().Native();
        METHOD_FLAGS = ACCESS_FLAGS.Abstract().Static().Final().Native().Synchronized().StrictFP();
        TOP_LEVEL_CLASS_FLAGS = ACCESS_FLAGS.clear(Private()).Abstract().Final().StrictFP().Interface();
        MEMBER_CLASS_FLAGS = ACCESS_FLAGS.Static().Abstract().Final().StrictFP().Interface();
        LOCAL_CLASS_FLAGS = TOP_LEVEL_CLASS_FLAGS.clear(ACCESS_FLAGS);
    }

    public void initialize(LoadedClassResolver loadedResolver, ExtensionInfo extInfo)
        throws SemanticException
    {
        if(Report.should_report("types", 1))
            Report.report(1, "Initializing " + getClass().getName());
        parsedResolver = new TableResolver();
        this.loadedResolver = loadedResolver;
        CompoundResolver compoundResolver = new CompoundResolver(parsedResolver, loadedResolver);
        systemResolver = new CachingResolver(compoundResolver, extInfo);
        initFlags();
        initTypes();
    }

    protected void initTypes()
        throws SemanticException
    {
    }

    public TopLevelResolver systemResolver()
    {
        return systemResolver;
    }

    public TableResolver parsedResolver()
    {
        return parsedResolver;
    }

    public LoadedClassResolver loadedResolver()
    {
        return loadedResolver;
    }

    public ImportTable importTable(String sourceName, Package pkg)
    {
        assert_(pkg);
        return new ImportTable(this, systemResolver, pkg, sourceName);
    }

    public ImportTable importTable(Package pkg)
    {
        assert_(pkg);
        return new ImportTable(this, systemResolver, pkg);
    }

    public boolean packageExists(String name)
    {
        return systemResolver.packageExists(name);
    }

    protected void assert_(Collection l)
    {
        TypeObject o;
        for(Iterator i = l.iterator(); i.hasNext(); assert_(o))
            o = (TypeObject)i.next();

    }

    protected void assert_(TypeObject o)
    {
        if(o != null && o.typeSystem() != this)
            throw new InternalCompilerError("we are " + this + " but " + o + " is from " + o.typeSystem());
        else
            return;
    }

    public String wrapperTypeString(PrimitiveType t)
    {
        assert_(t);
        if(t.kind() == PrimitiveType.BOOLEAN)
            return "java.lang.Boolean";
        if(t.kind() == PrimitiveType.CHAR)
            return "java.lang.Character";
        if(t.kind() == PrimitiveType.BYTE)
            return "java.lang.Byte";
        if(t.kind() == PrimitiveType.SHORT)
            return "java.lang.Short";
        if(t.kind() == PrimitiveType.INT)
            return "java.lang.Integer";
        if(t.kind() == PrimitiveType.LONG)
            return "java.lang.Long";
        if(t.kind() == PrimitiveType.FLOAT)
            return "java.lang.Float";
        if(t.kind() == PrimitiveType.DOUBLE)
            return "java.lang.Double";
        if(t.kind() == PrimitiveType.VOID)
            return "java.lang.Void";
        else
            throw new InternalCompilerError("Unrecognized primitive type.");
    }

    public Context createContext()
    {
        return new Context_c(this);
    }

    public Resolver packageContextResolver(Resolver cr, Package p)
    {
        assert_(p);
        return new PackageContextResolver(this, p, cr);
    }

    public Resolver classContextResolver(ClassType type)
    {
        assert_(type);
        return new ClassContextResolver(this, type);
    }

    public FieldInstance fieldInstance(Position pos, ReferenceType container, Flags flags, Type type, String name)
    {
        assert_(container);
        assert_(type);
        return new FieldInstance_c(this, pos, container, flags, type, name);
    }

    public LocalInstance localInstance(Position pos, Flags flags, Type type, String name)
    {
        assert_(type);
        return new LocalInstance_c(this, pos, flags, type, name);
    }

    public ConstructorInstance defaultConstructor(Position pos, ClassType container)
    {
        assert_(container);
        Flags access = Flags.NONE;
        if(container.flags().isPrivate())
            access = access.Private();
        if(container.flags().isProtected())
            access = access.Protected();
        if(container.flags().isPublic())
            access = access.Public();
        return constructorInstance(pos, container, access, Collections.EMPTY_LIST, Collections.EMPTY_LIST);
    }

    public ConstructorInstance constructorInstance(Position pos, ClassType container, Flags flags, List argTypes, List excTypes)
    {
        assert_(container);
        assert_(argTypes);
        assert_(excTypes);
        return new ConstructorInstance_c(this, pos, container, flags, argTypes, excTypes);
    }

    public InitializerInstance initializerInstance(Position pos, ClassType container, Flags flags)
    {
        assert_(container);
        return new InitializerInstance_c(this, pos, container, flags);
    }

    public MethodInstance methodInstance(Position pos, ReferenceType container, Flags flags, Type returnType, String name, List argTypes, List excTypes)
    {
        assert_(container);
        assert_(returnType);
        assert_(argTypes);
        assert_(excTypes);
        return new MethodInstance_c(this, pos, container, flags, returnType, name, argTypes, excTypes);
    }

    public boolean descendsFrom(Type child, Type ancestor)
    {
        assert_(child);
        assert_(ancestor);
        return child.descendsFromImpl(ancestor);
    }

    public boolean isCastValid(Type fromType, Type toType)
    {
        assert_(fromType);
        assert_(toType);
        return fromType.isCastValidImpl(toType);
    }

    public boolean isImplicitCastValid(Type fromType, Type toType)
    {
        assert_(fromType);
        assert_(toType);
        return fromType.isImplicitCastValidImpl(toType);
    }

    public boolean equals(TypeObject type1, TypeObject type2)
    {
        assert_(type1);
        assert_(type2);
        if(type1 instanceof TypeObject_c)
            return ((TypeObject_c)type1).equalsImpl(type2);
        else
            throw new InternalCompilerError("Unknown implementation of TypeObject", type1.position());
    }

    public boolean numericConversionValid(Type t, Object value)
    {
        assert_(t);
        return t.numericConversionValidImpl(value);
    }

    public boolean numericConversionValid(Type t, long value)
    {
        assert_(t);
        return t.numericConversionValidImpl(value);
    }

    public boolean isCanonical(Type type)
    {
        assert_(type);
        return type.isCanonical();
    }

    public boolean isAccessible(MemberInstance mi, Context context)
    {
        return isAccessible(mi, context.currentClass());
    }

    protected boolean isAccessible(MemberInstance mi, ClassType contextClass)
    {
        Flags flags;
        ClassType targetClass;
label0:
        {
            assert_(mi);
            ReferenceType target = mi.container();
            flags = mi.flags();
            if(!target.isClass())
                return flags.isPublic();
            targetClass = target.toClass();
            if(!classAccessible(targetClass, contextClass))
                return false;
            if(equals(targetClass, contextClass))
                return true;
            if(isEnclosed(contextClass, targetClass) || isEnclosed(targetClass, contextClass))
                return true;
            ClassType ct;
            for(ct = contextClass; !ct.isTopLevel();)
            {
                ct = ct.outer();
                if(isEnclosed(targetClass, ct))
                    return true;
            }

            if(!flags.isProtected())
                break label0;
            if(descendsFrom(contextClass, targetClass))
                return true;
            ct = contextClass;
            do
            {
                if(ct.isTopLevel())
                    break label0;
                ct = ct.outer();
            } while(!descendsFrom(ct, targetClass));
            return true;
        }
        return accessibleFromPackage(flags, targetClass.package_(), contextClass.package_());
    }

    public boolean classAccessible(ClassType targetClass, Context context)
    {
        if(context.currentClass() == null)
            return classAccessibleFromPackage(targetClass, context.importTable().package_());
        else
            return classAccessible(targetClass, context.currentClass());
    }

    protected boolean classAccessible(ClassType targetClass, ClassType contextClass)
    {
        assert_(targetClass);
        if(targetClass.isMember())
            return isAccessible(targetClass, contextClass);
        if(!targetClass.isTopLevel())
            return true;
        if(equals(targetClass, contextClass))
            return true;
        if(isEnclosed(contextClass, targetClass))
            return true;
        else
            return accessibleFromPackage(targetClass.flags(), targetClass.package_(), contextClass.package_());
    }

    public boolean classAccessibleFromPackage(ClassType targetClass, Package pkg)
    {
        assert_(targetClass);
        if(!targetClass.isTopLevel() && !targetClass.isMember())
            return false;
        Flags flags = targetClass.flags();
        if(targetClass.isMember())
        {
            if(!targetClass.container().isClass())
                return flags.isPublic();
            if(!classAccessibleFromPackage(targetClass.container().toClass(), pkg))
                return false;
        }
        return accessibleFromPackage(flags, targetClass.package_(), pkg);
    }

    protected boolean accessibleFromPackage(Flags flags, Package pkg1, Package pkg2)
    {
        if(flags.isPublic())
            return true;
        if(flags.isPackage() || flags.isProtected())
        {
            if(pkg1 == null && pkg2 == null)
                return true;
            if(pkg1 != null && pkg1.equals(pkg2))
                return true;
        }
        return false;
    }

    public boolean isEnclosed(ClassType inner, ClassType outer)
    {
        return inner.isEnclosedImpl(outer);
    }

    public boolean hasEnclosingInstance(ClassType inner, ClassType encl)
    {
        return inner.hasEnclosingInstanceImpl(encl);
    }

    public void checkCycles(ReferenceType goal)
        throws SemanticException
    {
        checkCycles(goal, goal);
    }

    protected void checkCycles(ReferenceType curr, ReferenceType goal)
        throws SemanticException
    {
        assert_(curr);
        assert_(goal);
        if(curr == null)
            return;
        ReferenceType superType = null;
        if(curr.superType() != null)
            superType = curr.superType().toReference();
        if(goal == superType)
            throw new SemanticException("Circular inheritance involving " + goal, curr.position());
        checkCycles(superType, goal);
        Type si;
        for(Iterator i = curr.interfaces().iterator(); i.hasNext(); checkCycles(si.toReference(), goal))
        {
            si = (Type)i.next();
            if(si == goal)
                throw new SemanticException("Circular inheritance involving " + goal, curr.position());
        }

        if(curr.isClass())
            checkCycles(((ReferenceType) (curr.toClass().outer())), goal);
    }

    public boolean canCoerceToString(Type t, Context c)
    {
        return !t.isVoid();
    }

    public boolean isThrowable(Type type)
    {
        assert_(type);
        return type.isThrowable();
    }

    public boolean isUncheckedException(Type type)
    {
        assert_(type);
        return type.isUncheckedException();
    }

    public Collection uncheckedExceptions()
    {
        List l = new ArrayList(2);
        l.add(Error());
        l.add(RuntimeException());
        return l;
    }

    public boolean isSubtype(Type t1, Type t2)
    {
        assert_(t1);
        assert_(t2);
        return t1.isSubtypeImpl(t2);
    }

    /**
     * @deprecated Method findField is deprecated
     */

    public FieldInstance findField(ReferenceType container, String name, Context c)
        throws SemanticException
    {
        ClassType ct = null;
        if(c != null)
            ct = c.currentClass();
        return findField(container, name, ct);
    }

    public FieldInstance findField(ReferenceType container, String name, ClassType currClass)
        throws SemanticException
    {
        Collection fields = findFields(container, name);
        if(fields.size() == 0)
            throw new NoMemberException(3, "Field \"" + name + "\" not found in type \"" + container + "\".");
        Iterator i = fields.iterator();
        FieldInstance fi = (FieldInstance)i.next();
        if(i.hasNext())
        {
            FieldInstance fi2 = (FieldInstance)i.next();
            throw new SemanticException("Field \"" + name + "\" is ambiguous; it is defined in both " + fi.container() + " and " + fi2.container() + ".");
        }
        if(currClass != null && !isAccessible(fi, currClass))
            throw new SemanticException("Cannot access " + fi + ".");
        else
            return fi;
    }

    public FieldInstance findField(ReferenceType container, String name)
        throws SemanticException
    {
        return findField(container, name, (ClassType)null);
    }

    protected Set findFields(ReferenceType container, String name)
    {
        assert_(container);
        if(container == null)
            throw new InternalCompilerError("Cannot access field \"" + name + "\" within a null container type.");
        FieldInstance fi = container.fieldNamed(name);
        if(fi != null)
            return Collections.singleton(fi);
        Set fields = new HashSet();
        if(container.superType() != null && container.superType().isReference())
        {
            Set superFields = findFields(container.superType().toReference(), name);
            fields.addAll(superFields);
        }
        if(container.isClass())
        {
            ClassType ct = container.toClass();
            Set superFields;
            for(Iterator i = ct.interfaces().iterator(); i.hasNext(); fields.addAll(superFields))
            {
                Type it = (Type)i.next();
                superFields = findFields(it.toReference(), name);
            }

        }
        return fields;
    }

    /**
     * @deprecated Method findMemberClass is deprecated
     */

    public ClassType findMemberClass(ClassType container, String name, Context c)
        throws SemanticException
    {
        return findMemberClass(container, name, c.currentClass());
    }

    public ClassType findMemberClass(ClassType container, String name, ClassType currClass)
        throws SemanticException
    {
        assert_(container);
        Set s = findMemberClasses(container, name);
        if(s.size() == 0)
            throw new NoClassException(name, container);
        Iterator i = s.iterator();
        ClassType t = (ClassType)i.next();
        if(i.hasNext())
        {
            ClassType t2 = (ClassType)i.next();
            throw new SemanticException("Member type \"" + name + "\" is ambiguous; it is defined in both " + t.container() + " and " + t2.container() + ".");
        }
        if(currClass != null && !isAccessible(t, currClass))
            throw new SemanticException("Cannot access member type \"" + t + "\".");
        else
            return t;
    }

    public Set findMemberClasses(ClassType container, String name)
        throws SemanticException
    {
        assert_(container);
        ClassType mt = container.memberClassNamed(name);
        if(mt != null)
        {
            if(!mt.isMember())
                throw new InternalCompilerError("Class " + mt + " is not a member class, " + " but is in " + container + "'s list of members.");
            if(mt.outer() != container)
                throw new InternalCompilerError("Class " + mt + " has outer class " + mt.outer() + " but is a member of " + container);
            else
                return Collections.singleton(mt);
        }
        Set memberClasses = new HashSet();
        if(container.superType() != null)
        {
            Set s = findMemberClasses(container.superType().toClass(), name);
            memberClasses.addAll(s);
        }
        Set s;
        for(Iterator i = container.interfaces().iterator(); i.hasNext(); memberClasses.addAll(s))
        {
            Type it = (Type)i.next();
            s = findMemberClasses(it.toClass(), name);
        }

        return memberClasses;
    }

    public ClassType findMemberClass(ClassType container, String name)
        throws SemanticException
    {
        return findMemberClass(container, name, (ClassType)null);
    }

    protected static String listToString(List l)
    {
        StringBuffer sb = new StringBuffer();
        Iterator i = l.iterator();
        do
        {
            if(!i.hasNext())
                break;
            Object o = i.next();
            sb.append(o.toString());
            if(i.hasNext())
                sb.append(", ");
        } while(true);
        return sb.toString();
    }

    /**
     * @deprecated Method findMethod is deprecated
     */

    public MethodInstance findMethod(ReferenceType container, String name, List argTypes, Context c)
        throws SemanticException
    {
        return findMethod(container, name, argTypes, c.currentClass());
    }

    public boolean hasMethodNamed(ReferenceType container, String name)
    {
label0:
        {
            assert_(container);
            if(container == null)
                throw new InternalCompilerError("Cannot access method \"" + name + "\" within a null container type.");
            if(!container.methodsNamed(name).isEmpty())
                return true;
            if(container.superType() != null && container.superType().isReference() && hasMethodNamed(container.superType().toReference(), name))
                return true;
            if(!container.isClass())
                break label0;
            ClassType ct = container.toClass();
            Iterator i = ct.interfaces().iterator();
            Type it;
            do
            {
                if(!i.hasNext())
                    break label0;
                it = (Type)i.next();
            } while(!hasMethodNamed(it.toReference(), name));
            return true;
        }
        return false;
    }

    public MethodInstance findMethod(ReferenceType container, String name, List argTypes, ClassType currClass)
        throws SemanticException
    {
        assert_(container);
        assert_(argTypes);
        List acceptable = findAcceptableMethods(container, name, argTypes, currClass);
        if(acceptable.size() == 0)
            throw new NoMemberException(1, "No valid method call found for " + name + "(" + listToString(argTypes) + ")" + " in " + container + ".");
        MethodInstance mi = (MethodInstance)findProcedure(acceptable, container, argTypes, currClass);
        if(mi == null)
            throw new SemanticException("Reference to " + name + " is ambiguous, multiple methods match: " + acceptable);
        else
            return mi;
    }

    /**
     * @deprecated Method findConstructor is deprecated
     */

    public ConstructorInstance findConstructor(ClassType container, List argTypes, Context c)
        throws SemanticException
    {
        return findConstructor(container, argTypes, c.currentClass());
    }

    public ConstructorInstance findConstructor(ClassType container, List argTypes, ClassType currClass)
        throws SemanticException
    {
        assert_(container);
        assert_(argTypes);
        List acceptable = findAcceptableConstructors(container, argTypes, currClass);
        if(acceptable.size() == 0)
            throw new NoMemberException(2, "No valid constructor found for " + container + "(" + listToString(argTypes) + ").");
        ConstructorInstance ci = (ConstructorInstance)findProcedure(acceptable, container, argTypes, currClass);
        if(ci == null)
            throw new NoMemberException(2, "Reference to " + container + " is ambiguous, multiple " + "constructors match: " + acceptable);
        else
            return ci;
    }

    protected ProcedureInstance findProcedure(List acceptable, ReferenceType container, List argTypes, ClassType currClass)
        throws SemanticException
    {
        Collection maximal = findMostSpecificProcedures(acceptable, container, argTypes, currClass);
        if(maximal.size() == 1)
            return (ProcedureInstance)maximal.iterator().next();
        else
            return null;
    }

    protected Collection findMostSpecificProcedures(List acceptable, ReferenceType container, List argTypes, ClassType currClass)
        throws SemanticException
    {
        assert_(container);
        assert_(argTypes);
        MostSpecificComparator msc = new MostSpecificComparator();
        Collections.sort(acceptable, msc);
        List maximal = new ArrayList(acceptable.size());
        Iterator i = acceptable.iterator();
        ProcedureInstance first = (ProcedureInstance)i.next();
        maximal.add(first);
        do
        {
            if(!i.hasNext())
                break;
            ProcedureInstance p = (ProcedureInstance)i.next();
            if(msc.compare(first, p) >= 0)
                maximal.add(p);
        } while(true);
        if(maximal.size() > 1)
        {
            List notAbstract = new ArrayList(maximal.size());
            Iterator j = maximal.iterator();
            do
            {
                if(!j.hasNext())
                    break;
                ProcedureInstance p = (ProcedureInstance)j.next();
                if(!p.flags().isAbstract())
                    notAbstract.add(p);
            } while(true);
            if(notAbstract.size() == 1)
                maximal = notAbstract;
            else
            if(notAbstract.size() == 0)
            {
                j = maximal.iterator();
                first = (ProcedureInstance)j.next();
                while(j.hasNext()) 
                {
                    ProcedureInstance p = (ProcedureInstance)j.next();
                    if(!first.hasFormals(p.formalTypes()))
                        return maximal;
                }
                maximal = Collections.singletonList(first);
            }
        }
        return maximal;
    }

    protected List findAcceptableMethods(ReferenceType container, String name, List argTypes, ClassType currClass)
        throws SemanticException
    {
        assert_(container);
        assert_(argTypes);
        List acceptable = new ArrayList();
        List unacceptable = new ArrayList();
        Set visitedTypes = new HashSet();
        LinkedList typeQueue = new LinkedList();
        typeQueue.addLast(container);
        do
        {
            if(typeQueue.isEmpty())
                break;
            Type type = (Type)typeQueue.removeFirst();
            if(!visitedTypes.contains(type))
            {
                visitedTypes.add(type);
                if(Report.should_report("types", 2))
                    Report.report(2, "Searching type " + type + " for method " + name + "(" + listToString(argTypes) + ")");
                if(!type.isReference())
                    throw new SemanticException("Cannot call method in  non-reference type " + type + ".");
                Iterator i = type.toReference().methods().iterator();
                do
                {
                    if(!i.hasNext())
                        break;
                    MethodInstance mi = (MethodInstance)i.next();
                    if(Report.should_report("types", 3))
                        Report.report(3, "Trying " + mi);
                    if(methodCallValid(mi, name, argTypes))
                        if(isAccessible(mi, currClass))
                        {
                            if(Report.should_report("types", 3))
                                Report.report(3, "->acceptable: " + mi + " in " + mi.container());
                            acceptable.add(mi);
                        } else
                        {
                            unacceptable.add(mi);
                        }
                } while(true);
                if(type.toReference().superType() != null)
                    typeQueue.addLast(type.toReference().superType());
                typeQueue.addAll(type.toReference().interfaces());
            }
        } while(true);
        MethodInstance mi;
        for(Iterator i = unacceptable.iterator(); i.hasNext(); acceptable.removeAll(mi.overrides()))
            mi = (MethodInstance)i.next();

        return acceptable;
    }

    protected List findAcceptableConstructors(ClassType container, List argTypes, ClassType currClass)
        throws SemanticException
    {
        assert_(container);
        assert_(argTypes);
        List acceptable = new ArrayList();
        if(Report.should_report("types", 2))
            Report.report(2, "Searching type " + container + " for constructor " + container + "(" + listToString(argTypes) + ")");
        Iterator i = container.constructors().iterator();
        do
        {
            if(!i.hasNext())
                break;
            ConstructorInstance ci = (ConstructorInstance)i.next();
            if(Report.should_report("types", 3))
                Report.report(3, "Trying " + ci);
            if(callValid(ci, argTypes) && isAccessible(ci, currClass))
            {
                if(Report.should_report("types", 3))
                    Report.report(3, "->acceptable: " + ci);
                acceptable.add(ci);
            }
        } while(true);
        return acceptable;
    }

    public boolean moreSpecific(ProcedureInstance p1, ProcedureInstance p2)
    {
        return p1.moreSpecificImpl(p2);
    }

    public Type superType(ReferenceType type)
    {
        assert_(type);
        return type.superType();
    }

    public List interfaces(ReferenceType type)
    {
        assert_(type);
        return type.interfaces();
    }

    public Type leastCommonAncestor(Type type1, Type type2)
        throws SemanticException
    {
        assert_(type1);
        assert_(type2);
        if(equals(type1, type2))
            return type1;
        if(type1.isNumeric() && type2.isNumeric())
        {
            if(isImplicitCastValid(type1, type2))
                return type2;
            if(isImplicitCastValid(type2, type1))
                return type1;
            if(type1.isChar() && type2.isByte() || type1.isByte() && type2.isChar())
                return Int();
            if(type1.isChar() && type2.isShort() || type1.isShort() && type2.isChar())
                return Int();
        }
        if(type1.isArray() && type2.isArray())
            return arrayOf(leastCommonAncestor(type1.toArray().base(), type2.toArray().base()));
        if(type1.isReference() && type2.isNull())
            return type1;
        if(type2.isReference() && type1.isNull())
            return type2;
        if(type1.isReference() && type2.isReference())
        {
            if(type1.isClass() && type1.toClass().flags().isInterface())
                return Object();
            if(type2.isClass() && type2.toClass().flags().isInterface())
                return Object();
            if(equals(type1, Object()))
                return type1;
            if(equals(type2, Object()))
                return type2;
            if(isSubtype(type1, type2))
                return type2;
            if(isSubtype(type2, type1))
                return type1;
            Type t1 = leastCommonAncestor(type1.toReference().superType(), type2);
            Type t2 = leastCommonAncestor(type2.toReference().superType(), type1);
            if(equals(t1, t2))
                return t1;
            else
                return Object();
        } else
        {
            throw new SemanticException("No least common ancestor found for types \"" + type1 + "\" and \"" + type2 + "\".");
        }
    }

    public boolean throwsSubset(ProcedureInstance p1, ProcedureInstance p2)
    {
        assert_(p1);
        assert_(p2);
        return p1.throwsSubsetImpl(p2);
    }

    public boolean hasFormals(ProcedureInstance pi, List formalTypes)
    {
        assert_(pi);
        assert_(formalTypes);
        return pi.hasFormalsImpl(formalTypes);
    }

    public boolean hasMethod(ReferenceType t, MethodInstance mi)
    {
        assert_(t);
        assert_(mi);
        return t.hasMethodImpl(mi);
    }

    public List overrides(MethodInstance mi)
    {
        return mi.overridesImpl();
    }

    public List implemented(MethodInstance mi)
    {
        return mi.implementedImpl(mi.container());
    }

    public boolean canOverride(MethodInstance mi, MethodInstance mj)
    {
        return mi.canOverrideImpl(mj, true);
        SemanticException e;
        e;
        throw new InternalCompilerError(e);
    }

    public void checkOverride(MethodInstance mi, MethodInstance mj)
        throws SemanticException
    {
        mi.canOverrideImpl(mj, false);
    }

    public boolean isSameMethod(MethodInstance m1, MethodInstance m2)
    {
        assert_(m1);
        assert_(m2);
        return m1.isSameMethodImpl(m2);
    }

    public boolean methodCallValid(MethodInstance prototype, String name, List argTypes)
    {
        assert_(prototype);
        assert_(argTypes);
        return prototype.methodCallValidImpl(name, argTypes);
    }

    public boolean callValid(ProcedureInstance prototype, List argTypes)
    {
        assert_(prototype);
        assert_(argTypes);
        return prototype.callValidImpl(argTypes);
    }

    public NullType Null()
    {
        return NULL_;
    }

    public PrimitiveType Void()
    {
        return VOID_;
    }

    public PrimitiveType Boolean()
    {
        return BOOLEAN_;
    }

    public PrimitiveType Char()
    {
        return CHAR_;
    }

    public PrimitiveType Byte()
    {
        return BYTE_;
    }

    public PrimitiveType Short()
    {
        return SHORT_;
    }

    public PrimitiveType Int()
    {
        return INT_;
    }

    public PrimitiveType Long()
    {
        return LONG_;
    }

    public PrimitiveType Float()
    {
        return FLOAT_;
    }

    public PrimitiveType Double()
    {
        return DOUBLE_;
    }

    protected ClassType load(String name)
    {
        return (ClassType)typeForName(name);
        SemanticException e;
        e;
        throw new InternalCompilerError("Cannot find class \"" + name + "\"; " + e.getMessage(), e);
    }

    public Named forName(String name)
        throws SemanticException
    {
        return systemResolver.find(name);
        SemanticException e;
        e;
        String containerName;
        String shortName;
        if(StringUtil.isNameShort(name))
            break MISSING_BLOCK_LABEL_67;
        containerName = StringUtil.getPackageComponent(name);
        shortName = StringUtil.getShortNameComponent(name);
        Named container = forName(containerName);
        if(container instanceof ClassType)
            return classContextResolver((ClassType)container).find(shortName);
        break MISSING_BLOCK_LABEL_67;
        SemanticException e2;
        e2;
        throw e;
    }

    public Type typeForName(String name)
        throws SemanticException
    {
        return (Type)forName(name);
    }

    public ClassType Object()
    {
        if(OBJECT_ != null)
            return OBJECT_;
        else
            return OBJECT_ = load("java.lang.Object");
    }

    public ClassType Class()
    {
        if(CLASS_ != null)
            return CLASS_;
        else
            return CLASS_ = load("java.lang.Class");
    }

    public ClassType String()
    {
        if(STRING_ != null)
            return STRING_;
        else
            return STRING_ = load("java.lang.String");
    }

    public ClassType Throwable()
    {
        if(THROWABLE_ != null)
            return THROWABLE_;
        else
            return THROWABLE_ = load("java.lang.Throwable");
    }

    public ClassType Error()
    {
        return load("java.lang.Error");
    }

    public ClassType Exception()
    {
        return load("java.lang.Exception");
    }

    public ClassType RuntimeException()
    {
        return load("java.lang.RuntimeException");
    }

    public ClassType Cloneable()
    {
        return load("java.lang.Cloneable");
    }

    public ClassType Serializable()
    {
        return load("java.io.Serializable");
    }

    public ClassType NullPointerException()
    {
        return load("java.lang.NullPointerException");
    }

    public ClassType ClassCastException()
    {
        return load("java.lang.ClassCastException");
    }

    public ClassType OutOfBoundsException()
    {
        return load("java.lang.ArrayIndexOutOfBoundsException");
    }

    public ClassType ArrayStoreException()
    {
        return load("java.lang.ArrayStoreException");
    }

    public ClassType ArithmeticException()
    {
        return load("java.lang.ArithmeticException");
    }

    protected NullType createNull()
    {
        return new NullType_c(this);
    }

    protected PrimitiveType createPrimitive(polyglot.types.PrimitiveType.Kind kind)
    {
        return new PrimitiveType_c(this, kind);
    }

    public Object placeHolder(TypeObject o)
    {
        assert_(o);
        return placeHolder(o, ((Set) (new HashSet())));
    }

    public Object placeHolder(TypeObject o, Set roots)
    {
        assert_(o);
        if(o instanceof ClassType)
        {
            ClassType ct = (ClassType)o;
            if(ct.isLocal() || ct.isAnonymous())
                throw new InternalCompilerError("Cannot serialize " + o + ".");
            else
                return new PlaceHolder_c(ct);
        } else
        {
            return o;
        }
    }

    public UnknownType unknownType(Position pos)
    {
        return unknownType;
    }

    public UnknownPackage unknownPackage(Position pos)
    {
        return unknownPackage;
    }

    public UnknownQualifier unknownQualifier(Position pos)
    {
        return unknownQualifier;
    }

    public Package packageForName(Package prefix, String name)
        throws SemanticException
    {
        return createPackage(prefix, name);
    }

    public Package packageForName(String name)
        throws SemanticException
    {
        if(name == null || name.equals(""))
        {
            return null;
        } else
        {
            String s = StringUtil.getShortNameComponent(name);
            String p = StringUtil.getPackageComponent(name);
            return packageForName(packageForName(p), s);
        }
    }

    public Package createPackage(Package prefix, String name)
    {
        assert_(prefix);
        return new Package_c(this, prefix, name);
    }

    public Package createPackage(String name)
    {
        if(name == null || name.equals(""))
        {
            return null;
        } else
        {
            String s = StringUtil.getShortNameComponent(name);
            String p = StringUtil.getPackageComponent(name);
            return createPackage(createPackage(p), s);
        }
    }

    public ArrayType arrayOf(Type type)
    {
        assert_(type);
        return arrayOf(type.position(), type);
    }

    public ArrayType arrayOf(Position pos, Type type)
    {
        assert_(type);
        return arrayType(pos, type);
    }

    protected ArrayType arrayType(Position pos, Type type)
    {
        return new ArrayType_c(this, pos, type);
    }

    public ArrayType arrayOf(Type type, int dims)
    {
        return arrayOf(null, type, dims);
    }

    public ArrayType arrayOf(Position pos, Type type, int dims)
    {
        if(dims > 1)
            return arrayOf(pos, ((Type) (arrayOf(pos, type, dims - 1))));
        if(dims == 1)
            return arrayOf(pos, type);
        else
            throw new InternalCompilerError("Must call arrayOf(type, dims) with dims > 0");
    }

    public Type typeForClass(Class clazz)
        throws SemanticException
    {
        if(clazz == Void.TYPE)
            return VOID_;
        if(clazz == Boolean.TYPE)
            return BOOLEAN_;
        if(clazz == Byte.TYPE)
            return BYTE_;
        if(clazz == Character.TYPE)
            return CHAR_;
        if(clazz == Short.TYPE)
            return SHORT_;
        if(clazz == Integer.TYPE)
            return INT_;
        if(clazz == Long.TYPE)
            return LONG_;
        if(clazz == Float.TYPE)
            return FLOAT_;
        if(clazz == Double.TYPE)
            return DOUBLE_;
        if(clazz.isArray())
            return arrayOf(typeForClass(clazz.getComponentType()));
        else
            return (Type)systemResolver.find(clazz.getName());
    }

    public Set getTypeEncoderRootSet(Type t)
    {
        return Collections.singleton(t);
    }

    public String getTransformedClassName(ClassType ct)
    {
        StringBuffer sb = new StringBuffer(ct.fullName().length());
        if(!ct.isMember() && !ct.isTopLevel())
            return null;
        while(ct.isMember()) 
        {
            sb.insert(0, ct.name());
            sb.insert(0, '$');
            ct = ct.outer();
            if(!ct.isMember() && !ct.isTopLevel())
                return null;
        }
        sb.insert(0, ct.fullName());
        return sb.toString();
    }

    public String translatePackage(Resolver c, Package p)
    {
        return p.translate(c);
    }

    public String translateArray(Resolver c, ArrayType t)
    {
        return t.translate(c);
    }

    public String translateClass(Resolver c, ClassType t)
    {
        return t.translate(c);
    }

    public String translatePrimitive(Resolver c, PrimitiveType t)
    {
        return t.translate(c);
    }

    public PrimitiveType primitiveForName(String name)
        throws SemanticException
    {
        if(name.equals("void"))
            return Void();
        if(name.equals("boolean"))
            return Boolean();
        if(name.equals("char"))
            return Char();
        if(name.equals("byte"))
            return Byte();
        if(name.equals("short"))
            return Short();
        if(name.equals("int"))
            return Int();
        if(name.equals("long"))
            return Long();
        if(name.equals("float"))
            return Float();
        if(name.equals("double"))
            return Double();
        else
            throw new SemanticException("Unrecognized primitive type \"" + name + "\".");
    }

    public LazyClassInitializer defaultClassInitializer()
    {
        if(defaultClassInit == null)
            defaultClassInit = new LazyClassInitializer_c(this);
        return defaultClassInit;
    }

    public final ParsedClassType createClassType()
    {
        return createClassType(defaultClassInitializer(), null);
    }

    public final ParsedClassType createClassType(Source fromSource)
    {
        return createClassType(defaultClassInitializer(), fromSource);
    }

    public final ParsedClassType createClassType(LazyClassInitializer init)
    {
        return createClassType(init, null);
    }

    public ParsedClassType createClassType(LazyClassInitializer init, Source fromSource)
    {
        return new ParsedClassType_c(this, init, fromSource);
    }

    public List defaultPackageImports()
    {
        List l = new ArrayList(1);
        l.add("java.lang");
        return l;
    }

    public PrimitiveType promote(Type t1, Type t2)
        throws SemanticException
    {
        if(!t1.isNumeric())
            throw new SemanticException("Cannot promote non-numeric type " + t1);
        if(!t2.isNumeric())
            throw new SemanticException("Cannot promote non-numeric type " + t2);
        else
            return promoteNumeric(t1.toPrimitive(), t2.toPrimitive());
    }

    protected PrimitiveType promoteNumeric(PrimitiveType t1, PrimitiveType t2)
    {
        if(t1.isDouble() || t2.isDouble())
            return Double();
        if(t1.isFloat() || t2.isFloat())
            return Float();
        if(t1.isLong() || t2.isLong())
            return Long();
        else
            return Int();
    }

    public PrimitiveType promote(Type t)
        throws SemanticException
    {
        if(!t.isNumeric())
            throw new SemanticException("Cannot promote non-numeric type " + t);
        else
            return promoteNumeric(t.toPrimitive());
    }

    protected PrimitiveType promoteNumeric(PrimitiveType t)
    {
        if(t.isByte() || t.isShort() || t.isChar())
            return Int();
        else
            return t.toPrimitive();
    }

    public void checkMethodFlags(Flags f)
        throws SemanticException
    {
        if(!f.clear(METHOD_FLAGS).equals(Flags.NONE))
            throw new SemanticException("Cannot declare method with flags " + f.clear(METHOD_FLAGS) + ".");
        if(f.isAbstract() && f.isPrivate())
            throw new SemanticException("Cannot declare method that is both abstract and private.");
        if(f.isAbstract() && f.isStatic())
            throw new SemanticException("Cannot declare method that is both abstract and static.");
        if(f.isAbstract() && f.isFinal())
            throw new SemanticException("Cannot declare method that is both abstract and final.");
        if(f.isAbstract() && f.isNative())
            throw new SemanticException("Cannot declare method that is both abstract and native.");
        if(f.isAbstract() && f.isSynchronized())
            throw new SemanticException("Cannot declare method that is both abstract and synchronized.");
        if(f.isAbstract() && f.isStrictFP())
        {
            throw new SemanticException("Cannot declare method that is both abstract and strictfp.");
        } else
        {
            checkAccessFlags(f);
            return;
        }
    }

    public void checkLocalFlags(Flags f)
        throws SemanticException
    {
        if(!f.clear(LOCAL_FLAGS).equals(Flags.NONE))
            throw new SemanticException("Cannot declare local variable with flags " + f.clear(LOCAL_FLAGS) + ".");
        else
            return;
    }

    public void checkFieldFlags(Flags f)
        throws SemanticException
    {
        if(!f.clear(FIELD_FLAGS).equals(Flags.NONE))
        {
            throw new SemanticException("Cannot declare field with flags " + f.clear(FIELD_FLAGS) + ".");
        } else
        {
            checkAccessFlags(f);
            return;
        }
    }

    public void checkConstructorFlags(Flags f)
        throws SemanticException
    {
        if(!f.clear(CONSTRUCTOR_FLAGS).equals(Flags.NONE))
        {
            throw new SemanticException("Cannot declare constructor with flags " + f.clear(CONSTRUCTOR_FLAGS) + ".");
        } else
        {
            checkAccessFlags(f);
            return;
        }
    }

    public void checkInitializerFlags(Flags f)
        throws SemanticException
    {
        if(!f.clear(INITIALIZER_FLAGS).equals(Flags.NONE))
            throw new SemanticException("Cannot declare initializer with flags " + f.clear(INITIALIZER_FLAGS) + ".");
        else
            return;
    }

    public void checkTopLevelClassFlags(Flags f)
        throws SemanticException
    {
        if(!f.clear(TOP_LEVEL_CLASS_FLAGS).equals(Flags.NONE))
            throw new SemanticException("Cannot declare a top-level class with flag(s) " + f.clear(TOP_LEVEL_CLASS_FLAGS) + ".");
        if(f.isFinal() && f.isInterface())
        {
            throw new SemanticException("Cannot declare a final interface.");
        } else
        {
            checkAccessFlags(f);
            return;
        }
    }

    public void checkMemberClassFlags(Flags f)
        throws SemanticException
    {
        if(!f.clear(MEMBER_CLASS_FLAGS).equals(Flags.NONE))
            throw new SemanticException("Cannot declare a member class with flag(s) " + f.clear(MEMBER_CLASS_FLAGS) + ".");
        if(f.isStrictFP() && f.isInterface())
            throw new SemanticException("Cannot declare a strictfp interface.");
        if(f.isFinal() && f.isInterface())
        {
            throw new SemanticException("Cannot declare a final interface.");
        } else
        {
            checkAccessFlags(f);
            return;
        }
    }

    public void checkLocalClassFlags(Flags f)
        throws SemanticException
    {
        if(f.isInterface())
            throw new SemanticException("Cannot declare a local interface.");
        if(!f.clear(LOCAL_CLASS_FLAGS).equals(Flags.NONE))
        {
            throw new SemanticException("Cannot declare a local class with flag(s) " + f.clear(LOCAL_CLASS_FLAGS) + ".");
        } else
        {
            checkAccessFlags(f);
            return;
        }
    }

    public void checkAccessFlags(Flags f)
        throws SemanticException
    {
        int count = 0;
        if(f.isPublic())
            count++;
        if(f.isProtected())
            count++;
        if(f.isPrivate())
            count++;
        if(count > 1)
            throw new SemanticException("Invalid access flags: " + f.retain(ACCESS_FLAGS) + ".");
        else
            return;
    }

    protected List abstractSuperInterfaces(ReferenceType rt)
    {
        List superInterfaces = new LinkedList();
        superInterfaces.add(rt);
        ClassType interf;
        for(Iterator iter = rt.interfaces().iterator(); iter.hasNext(); superInterfaces.addAll(abstractSuperInterfaces(((ReferenceType) (interf)))))
            interf = (ClassType)iter.next();

        if(rt.superType() != null)
        {
            ClassType c = rt.superType().toClass();
            if(c.flags().isAbstract())
                superInterfaces.addAll(abstractSuperInterfaces(((ReferenceType) (c))));
        }
        return superInterfaces;
    }

    public void checkClassConformance(ClassType ct)
        throws SemanticException
    {
        Iterator i;
        if(ct.flags().isInterface())
            return;
        List superInterfaces = abstractSuperInterfaces(ct);
        i = superInterfaces.iterator();
_L2:
        ReferenceType rt;
        Iterator j;
        if(!i.hasNext())
            break MISSING_BLOCK_LABEL_438;
        rt = (ReferenceType)i.next();
        j = rt.methods().iterator();
_L3:
        if(!j.hasNext()) goto _L2; else goto _L1
_L1:
        MethodInstance mi = (MethodInstance)j.next();
        if(mi.flags().isAbstract()) goto _L4; else goto _L3
_L4:
        boolean implFound;
        implFound = false;
        ReferenceType curr = ct;
        do
        {
            if(curr == null || implFound)
                break;
            List possible = curr.methods(mi.name(), mi.formalTypes());
            Iterator k = possible.iterator();
            do
            {
                if(!k.hasNext())
                    break;
                MethodInstance mj = (MethodInstance)k.next();
                if(mj.flags().isAbstract() || (!isAccessible(mi, ct) || !isAccessible(mj, ct)) && !isAccessible(mi, mj.container().toClass()))
                    continue;
                if(!equals(ct, mj.container()) && !equals(ct, mi.container()))
                    try
                    {
                        checkOverride(mj, mi);
                    }
                    catch(SemanticException e)
                    {
                        throw new SemanticException(e.getMessage(), ct.position());
                    }
                implFound = true;
                break;
            } while(true);
            if(curr == mi.container())
                break;
            curr = curr.superType() != null ? curr.superType().toReference() : null;
        } while(true);
        if(implFound || ct.flags().isAbstract()) goto _L3; else goto _L5
_L5:
        throw new SemanticException(ct.fullName() + " should be " + "declared abstract; it does not define " + mi.signature() + ", which is declared in " + rt.toClass().fullName(), ct.position());
    }

    public Type staticTarget(Type t)
    {
        return t;
    }

    protected void initFlags()
    {
        flagsForName = new HashMap();
        flagsForName.put("public", Flags.PUBLIC);
        flagsForName.put("private", Flags.PRIVATE);
        flagsForName.put("protected", Flags.PROTECTED);
        flagsForName.put("static", Flags.STATIC);
        flagsForName.put("final", Flags.FINAL);
        flagsForName.put("synchronized", Flags.SYNCHRONIZED);
        flagsForName.put("transient", Flags.TRANSIENT);
        flagsForName.put("native", Flags.NATIVE);
        flagsForName.put("interface", Flags.INTERFACE);
        flagsForName.put("abstract", Flags.ABSTRACT);
        flagsForName.put("volatile", Flags.VOLATILE);
        flagsForName.put("strictfp", Flags.STRICTFP);
    }

    public Flags createNewFlag(String name, Flags after)
    {
        Flags f = Flags.createFlag(name, name, name, after);
        flagsForName.put(name, f);
        return f;
    }

    public Flags NoFlags()
    {
        return Flags.NONE;
    }

    public Flags Public()
    {
        return Flags.PUBLIC;
    }

    public Flags Private()
    {
        return Flags.PRIVATE;
    }

    public Flags Protected()
    {
        return Flags.PROTECTED;
    }

    public Flags Static()
    {
        return Flags.STATIC;
    }

    public Flags Final()
    {
        return Flags.FINAL;
    }

    public Flags Synchronized()
    {
        return Flags.SYNCHRONIZED;
    }

    public Flags Transient()
    {
        return Flags.TRANSIENT;
    }

    public Flags Native()
    {
        return Flags.NATIVE;
    }

    public Flags Interface()
    {
        return Flags.INTERFACE;
    }

    public Flags Abstract()
    {
        return Flags.ABSTRACT;
    }

    public Flags Volatile()
    {
        return Flags.VOLATILE;
    }

    public Flags StrictFP()
    {
        return Flags.STRICTFP;
    }

    public Flags flagsForBits(int bits)
    {
        Flags f = Flags.NONE;
        if((bits & 1) != 0)
            f = f.Public();
        if((bits & 2) != 0)
            f = f.Private();
        if((bits & 4) != 0)
            f = f.Protected();
        if((bits & 8) != 0)
            f = f.Static();
        if((bits & 0x10) != 0)
            f = f.Final();
        if((bits & 0x20) != 0)
            f = f.Synchronized();
        if((bits & 0x80) != 0)
            f = f.Transient();
        if((bits & 0x100) != 0)
            f = f.Native();
        if((bits & 0x200) != 0)
            f = f.Interface();
        if((bits & 0x400) != 0)
            f = f.Abstract();
        if((bits & 0x40) != 0)
            f = f.Volatile();
        if((bits & 0x800) != 0)
            f = f.StrictFP();
        return f;
    }

    public Flags flagsForName(String name)
    {
        Flags f = (Flags)flagsForName.get(name);
        if(f == null)
            throw new InternalCompilerError("No flag named \"" + name + "\".");
        else
            return f;
    }

    public String toString()
    {
        return StringUtil.getShortNameComponent(getClass().getName());
    }

    protected TopLevelResolver systemResolver;
    protected TableResolver parsedResolver;
    protected LoadedClassResolver loadedResolver;
    protected Map flagsForName;
    protected ClassType OBJECT_;
    protected ClassType CLASS_;
    protected ClassType STRING_;
    protected ClassType THROWABLE_;
    protected final NullType NULL_ = createNull();
    protected final PrimitiveType VOID_;
    protected final PrimitiveType BOOLEAN_;
    protected final PrimitiveType CHAR_;
    protected final PrimitiveType BYTE_;
    protected final PrimitiveType SHORT_;
    protected final PrimitiveType INT_;
    protected final PrimitiveType LONG_;
    protected final PrimitiveType FLOAT_;
    protected final PrimitiveType DOUBLE_;
    protected UnknownType unknownType;
    protected UnknownPackage unknownPackage;
    protected UnknownQualifier unknownQualifier;
    protected LazyClassInitializer defaultClassInit;
    protected final Flags ACCESS_FLAGS = Public().Protected().Private();
    protected final Flags LOCAL_FLAGS = Final();
    protected final Flags FIELD_FLAGS;
    protected final Flags CONSTRUCTOR_FLAGS;
    protected final Flags INITIALIZER_FLAGS = Static();
    protected final Flags METHOD_FLAGS;
    protected final Flags TOP_LEVEL_CLASS_FLAGS;
    protected final Flags MEMBER_CLASS_FLAGS;
    protected final Flags LOCAL_CLASS_FLAGS;
}
