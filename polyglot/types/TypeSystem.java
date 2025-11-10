// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeSystem.java

package polyglot.types;

import java.util.*;
import polyglot.frontend.ExtensionInfo;
import polyglot.frontend.Source;
import polyglot.util.Position;

// Referenced classes of package polyglot.types:
//            SemanticException, LoadedClassResolver, TopLevelResolver, TableResolver, 
//            Package, ImportTable, Named, Type, 
//            ClassType, Flags, InitializerInstance, ConstructorInstance, 
//            ReferenceType, MethodInstance, FieldInstance, LocalInstance, 
//            UnknownType, UnknownPackage, UnknownQualifier, TypeObject, 
//            MemberInstance, Context, PrimitiveType, ProcedureInstance, 
//            NullType, ArrayType, Resolver, LazyClassInitializer, 
//            ParsedClassType

public interface TypeSystem
{

    public abstract void initialize(LoadedClassResolver loadedclassresolver, ExtensionInfo extensioninfo)
        throws SemanticException;

    public abstract TopLevelResolver systemResolver();

    public abstract TableResolver parsedResolver();

    public abstract LoadedClassResolver loadedResolver();

    public abstract ImportTable importTable(String s, Package package1);

    public abstract ImportTable importTable(Package package1);

    public abstract List defaultPackageImports();

    public abstract boolean packageExists(String s);

    public abstract Named forName(String s)
        throws SemanticException;

    public abstract Type typeForName(String s)
        throws SemanticException;

    public abstract InitializerInstance initializerInstance(Position position, ClassType classtype, Flags flags);

    public abstract ConstructorInstance constructorInstance(Position position, ClassType classtype, Flags flags, List list, List list1);

    public abstract MethodInstance methodInstance(Position position, ReferenceType referencetype, Flags flags, Type type, String s, List list, List list1);

    public abstract FieldInstance fieldInstance(Position position, ReferenceType referencetype, Flags flags, Type type, String s);

    public abstract LocalInstance localInstance(Position position, Flags flags, Type type, String s);

    public abstract ConstructorInstance defaultConstructor(Position position, ClassType classtype);

    public abstract UnknownType unknownType(Position position);

    public abstract UnknownPackage unknownPackage(Position position);

    public abstract UnknownQualifier unknownQualifier(Position position);

    public abstract boolean isSubtype(Type type, Type type1);

    public abstract boolean descendsFrom(Type type, Type type1);

    public abstract boolean isCastValid(Type type, Type type1);

    public abstract boolean isImplicitCastValid(Type type, Type type1);

    public abstract boolean equals(TypeObject typeobject, TypeObject typeobject1);

    public abstract boolean numericConversionValid(Type type, long l);

    public abstract boolean numericConversionValid(Type type, Object obj);

    public abstract Type leastCommonAncestor(Type type, Type type1)
        throws SemanticException;

    public abstract boolean isCanonical(Type type);

    public abstract boolean isAccessible(MemberInstance memberinstance, Context context);

    public abstract boolean classAccessible(ClassType classtype, Context context);

    public abstract boolean classAccessibleFromPackage(ClassType classtype, Package package1);

    public abstract boolean isEnclosed(ClassType classtype, ClassType classtype1);

    public abstract boolean hasEnclosingInstance(ClassType classtype, ClassType classtype1);

    public abstract boolean canCoerceToString(Type type, Context context);

    public abstract boolean isThrowable(Type type);

    public abstract boolean isUncheckedException(Type type);

    public abstract Collection uncheckedExceptions();

    public abstract PrimitiveType promote(Type type)
        throws SemanticException;

    public abstract PrimitiveType promote(Type type, Type type1)
        throws SemanticException;

    /**
     * @deprecated Method findField is deprecated
     */

    public abstract FieldInstance findField(ReferenceType referencetype, String s, Context context)
        throws SemanticException;

    public abstract FieldInstance findField(ReferenceType referencetype, String s, ClassType classtype)
        throws SemanticException;

    public abstract FieldInstance findField(ReferenceType referencetype, String s)
        throws SemanticException;

    public abstract MethodInstance findMethod(ReferenceType referencetype, String s, List list, ClassType classtype)
        throws SemanticException;

    /**
     * @deprecated Method findMethod is deprecated
     */

    public abstract MethodInstance findMethod(ReferenceType referencetype, String s, List list, Context context)
        throws SemanticException;

    public abstract ConstructorInstance findConstructor(ClassType classtype, List list, ClassType classtype1)
        throws SemanticException;

    /**
     * @deprecated Method findConstructor is deprecated
     */

    public abstract ConstructorInstance findConstructor(ClassType classtype, List list, Context context)
        throws SemanticException;

    public abstract ClassType findMemberClass(ClassType classtype, String s, ClassType classtype1)
        throws SemanticException;

    /**
     * @deprecated Method findMemberClass is deprecated
     */

    public abstract ClassType findMemberClass(ClassType classtype, String s, Context context)
        throws SemanticException;

    public abstract ClassType findMemberClass(ClassType classtype, String s)
        throws SemanticException;

    public abstract Type superType(ReferenceType referencetype);

    public abstract List interfaces(ReferenceType referencetype);

    public abstract boolean throwsSubset(ProcedureInstance procedureinstance, ProcedureInstance procedureinstance1);

    public abstract boolean hasMethod(ReferenceType referencetype, MethodInstance methodinstance);

    public abstract boolean hasMethodNamed(ReferenceType referencetype, String s);

    public abstract boolean isSameMethod(MethodInstance methodinstance, MethodInstance methodinstance1);

    public abstract boolean moreSpecific(ProcedureInstance procedureinstance, ProcedureInstance procedureinstance1);

    public abstract boolean hasFormals(ProcedureInstance procedureinstance, List list);

    public abstract NullType Null();

    public abstract PrimitiveType Void();

    public abstract PrimitiveType Boolean();

    public abstract PrimitiveType Char();

    public abstract PrimitiveType Byte();

    public abstract PrimitiveType Short();

    public abstract PrimitiveType Int();

    public abstract PrimitiveType Long();

    public abstract PrimitiveType Float();

    public abstract PrimitiveType Double();

    public abstract ClassType Object();

    public abstract ClassType String();

    public abstract ClassType Class();

    public abstract ClassType Throwable();

    public abstract ClassType Error();

    public abstract ClassType Exception();

    public abstract ClassType RuntimeException();

    public abstract ClassType Cloneable();

    public abstract ClassType Serializable();

    public abstract ClassType NullPointerException();

    public abstract ClassType ClassCastException();

    public abstract ClassType OutOfBoundsException();

    public abstract ClassType ArrayStoreException();

    public abstract ClassType ArithmeticException();

    public abstract ArrayType arrayOf(Type type);

    public abstract ArrayType arrayOf(Position position, Type type);

    public abstract ArrayType arrayOf(Type type, int i);

    public abstract ArrayType arrayOf(Position position, Type type, int i);

    public abstract Package packageForName(String s)
        throws SemanticException;

    public abstract Package packageForName(Package package1, String s)
        throws SemanticException;

    public abstract Package createPackage(String s);

    public abstract Package createPackage(Package package1, String s);

    public abstract Context createContext();

    public abstract Resolver packageContextResolver(Resolver resolver, Package package1);

    public abstract Resolver classContextResolver(ClassType classtype);

    public abstract LazyClassInitializer defaultClassInitializer();

    public abstract ParsedClassType createClassType(LazyClassInitializer lazyclassinitializer);

    public abstract ParsedClassType createClassType();

    public abstract ParsedClassType createClassType(LazyClassInitializer lazyclassinitializer, Source source);

    public abstract ParsedClassType createClassType(Source source);

    public abstract Set getTypeEncoderRootSet(Type type);

    public abstract String getTransformedClassName(ClassType classtype);

    public abstract Object placeHolder(TypeObject typeobject, Set set);

    public abstract Object placeHolder(TypeObject typeobject);

    public abstract String translatePackage(Resolver resolver, Package package1);

    public abstract String translatePrimitive(Resolver resolver, PrimitiveType primitivetype);

    public abstract String translateArray(Resolver resolver, ArrayType arraytype);

    public abstract String translateClass(Resolver resolver, ClassType classtype);

    public abstract String wrapperTypeString(PrimitiveType primitivetype);

    public abstract boolean methodCallValid(MethodInstance methodinstance, String s, List list);

    public abstract boolean callValid(ProcedureInstance procedureinstance, List list);

    public abstract List overrides(MethodInstance methodinstance);

    public abstract boolean canOverride(MethodInstance methodinstance, MethodInstance methodinstance1);

    public abstract void checkOverride(MethodInstance methodinstance, MethodInstance methodinstance1)
        throws SemanticException;

    public abstract List implemented(MethodInstance methodinstance);

    public abstract PrimitiveType primitiveForName(String s)
        throws SemanticException;

    public abstract void checkMethodFlags(Flags flags)
        throws SemanticException;

    public abstract void checkLocalFlags(Flags flags)
        throws SemanticException;

    public abstract void checkFieldFlags(Flags flags)
        throws SemanticException;

    public abstract void checkConstructorFlags(Flags flags)
        throws SemanticException;

    public abstract void checkInitializerFlags(Flags flags)
        throws SemanticException;

    public abstract void checkTopLevelClassFlags(Flags flags)
        throws SemanticException;

    public abstract void checkMemberClassFlags(Flags flags)
        throws SemanticException;

    public abstract void checkLocalClassFlags(Flags flags)
        throws SemanticException;

    public abstract void checkAccessFlags(Flags flags)
        throws SemanticException;

    public abstract void checkCycles(ReferenceType referencetype)
        throws SemanticException;

    public abstract void checkClassConformance(ClassType classtype)
        throws SemanticException;

    public abstract Type staticTarget(Type type);

    public abstract Flags flagsForBits(int i);

    public abstract Flags createNewFlag(String s, Flags flags);

    public abstract Flags NoFlags();

    public abstract Flags Public();

    public abstract Flags Protected();

    public abstract Flags Private();

    public abstract Flags Static();

    public abstract Flags Final();

    public abstract Flags Synchronized();

    public abstract Flags Transient();

    public abstract Flags Native();

    public abstract Flags Interface();

    public abstract Flags Abstract();

    public abstract Flags Volatile();

    public abstract Flags StrictFP();
}
