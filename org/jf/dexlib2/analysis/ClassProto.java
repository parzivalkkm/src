// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassProto.java

package org.jf.dexlib2.analysis;

import com.google.common.base.*;
import com.google.common.collect.*;
import com.google.common.primitives.Ints;
import java.util.*;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.analysis.util.TypeProtoUtils;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.util.AlignmentUtils;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.util.ExceptionWithContext;
import org.jf.util.SparseArray;

// Referenced classes of package org.jf.dexlib2.analysis:
//            UnresolvedClassException, TypeProto, ClassPath, AnalyzedMethodUtil

public class ClassProto
    implements TypeProto
{
    static class ReparentedMethod extends BaseMethodReference
        implements Method
    {

        public String getDefiningClass()
        {
            return definingClass;
        }

        public String getName()
        {
            return method.getName();
        }

        public List getParameterTypes()
        {
            return method.getParameterTypes();
        }

        public String getReturnType()
        {
            return method.getReturnType();
        }

        public List getParameters()
        {
            return method.getParameters();
        }

        public int getAccessFlags()
        {
            return method.getAccessFlags();
        }

        public Set getAnnotations()
        {
            return method.getAnnotations();
        }

        public Set getHiddenApiRestrictions()
        {
            return method.getHiddenApiRestrictions();
        }

        public MethodImplementation getImplementation()
        {
            return method.getImplementation();
        }

        private final Method method;
        private final String definingClass;

        public ReparentedMethod(Method method, String definingClass)
        {
            this.method = method;
            this.definingClass = definingClass;
        }
    }

    private static abstract class FieldGap
        implements Comparable
    {

        public static FieldGap newFieldGap(int offset, int size, int oatVersion)
        {
            if(oatVersion >= 67)
                return new FieldGap(offset, size) {

                    public int compareTo(FieldGap o)
                    {
                        int result = Ints.compare(o.size, size);
                        if(result != 0)
                            return result;
                        else
                            return Ints.compare(offset, o.offset);
                    }

                    public volatile int compareTo(Object obj)
                    {
                        return compareTo((FieldGap)obj);
                    }

                }
;
            else
                return new FieldGap(offset, size) {

                    public int compareTo(FieldGap o)
                    {
                        int result = Ints.compare(size, o.size);
                        if(result != 0)
                            return result;
                        else
                            return Ints.compare(o.offset, offset);
                    }

                    public volatile int compareTo(Object obj)
                    {
                        return compareTo((FieldGap)obj);
                    }

                }
;
        }

        public final int offset;
        public final int size;

        private FieldGap(int offset, int size)
        {
            this.offset = offset;
            this.size = size;
        }

    }


    public ClassProto(ClassPath classPath, String type)
    {
        vtableFullyResolved = true;
        interfacesFullyResolved = true;
        unresolvedInterfaces = null;
        if(type.charAt(0) != 'L')
        {
            throw new ExceptionWithContext("Cannot construct ClassProto for non reference type: %s", new Object[] {
                type
            });
        } else
        {
            this.classPath = classPath;
            this.type = type;
            return;
        }
    }

    public String toString()
    {
        return type;
    }

    public ClassPath getClassPath()
    {
        return classPath;
    }

    public String getType()
    {
        return type;
    }

    public ClassDef getClassDef()
    {
        return (ClassDef)classDefSupplier.get();
    }

    public boolean isInterface()
    {
        ClassDef classDef = getClassDef();
        return (classDef.getAccessFlags() & AccessFlags.INTERFACE.getValue()) != 0;
    }

    protected LinkedHashMap getInterfaces()
    {
        if(!classPath.isArt() || classPath.oatVersion < 72)
            return (LinkedHashMap)preDefaultMethodInterfaceSupplier.get();
        else
            return (LinkedHashMap)postDefaultMethodInterfaceSupplier.get();
    }

    protected Set getUnresolvedInterfaces()
    {
        if(unresolvedInterfaces == null)
            return ImmutableSet.of();
        else
            return unresolvedInterfaces;
    }

    protected Iterable getDirectInterfaces()
    {
        Iterable directInterfaces = FluentIterable.from(getInterfaces().values()).filter(Predicates.notNull());
        if(!interfacesFullyResolved)
            throw new UnresolvedClassException("Interfaces for class %s not fully resolved: %s", new Object[] {
                getType(), Joiner.on(',').join(getUnresolvedInterfaces())
            });
        else
            return directInterfaces;
    }

    public boolean implementsInterface(String iface)
    {
        if(getInterfaces().containsKey(iface))
            return true;
        if(!interfacesFullyResolved)
            throw new UnresolvedClassException("Interfaces for class %s not fully resolved", new Object[] {
                getType()
            });
        else
            return false;
    }

    public String getSuperclass()
    {
        return getClassDef().getSuperclass();
    }

    private boolean checkInterface(ClassProto other)
    {
        boolean isResolved = true;
        boolean isInterface = true;
        try
        {
            isInterface = isInterface();
        }
        catch(UnresolvedClassException ex)
        {
            isResolved = false;
        }
        if(isInterface)
            try
            {
                if(other.implementsInterface(getType()))
                    return true;
            }
            catch(UnresolvedClassException ex)
            {
                if(isResolved)
                    throw ex;
            }
        return false;
    }

    public TypeProto getCommonSuperclass(TypeProto other)
    {
        if(!(other instanceof ClassProto))
            return other.getCommonSuperclass(this);
        if(this == other || getType().equals(other.getType()))
            return this;
        if(getType().equals("Ljava/lang/Object;"))
            return this;
        if(other.getType().equals("Ljava/lang/Object;"))
            return other;
        boolean gotException = false;
        try
        {
            if(checkInterface((ClassProto)other))
                return this;
        }
        catch(UnresolvedClassException ex)
        {
            gotException = true;
        }
        try
        {
            if(((ClassProto)other).checkInterface(this))
                return other;
        }
        catch(UnresolvedClassException ex)
        {
            gotException = true;
        }
        if(gotException)
            return classPath.getUnknownClass();
        List thisChain = Lists.newArrayList(new TypeProto[] {
            this
        });
        Iterables.addAll(thisChain, TypeProtoUtils.getSuperclassChain(this));
        List otherChain = Lists.newArrayList(new TypeProto[] {
            other
        });
        Iterables.addAll(otherChain, TypeProtoUtils.getSuperclassChain(other));
        thisChain = Lists.reverse(thisChain);
        otherChain = Lists.reverse(otherChain);
        for(int i = Math.min(thisChain.size(), otherChain.size()) - 1; i >= 0; i--)
        {
            TypeProto typeProto = (TypeProto)thisChain.get(i);
            if(typeProto.getType().equals(((TypeProto)otherChain.get(i)).getType()))
                return typeProto;
        }

        return classPath.getUnknownClass();
    }

    public FieldReference getFieldByOffset(int fieldOffset)
    {
        if(getInstanceFields().size() == 0)
            return null;
        else
            return (FieldReference)getInstanceFields().get(fieldOffset);
    }

    public Method getMethodByVtableIndex(int vtableIndex)
    {
        List vtable = getVtable();
        if(vtableIndex < 0 || vtableIndex >= vtable.size())
            return null;
        else
            return (Method)vtable.get(vtableIndex);
    }

    public int findMethodIndexInVtable(MethodReference method)
    {
        return findMethodIndexInVtable(getVtable(), method);
    }

    private int findMethodIndexInVtable(List vtable, MethodReference method)
    {
        for(int i = 0; i < vtable.size(); i++)
        {
            Method candidate = (Method)vtable.get(i);
            if(MethodUtil.methodSignaturesMatch(candidate, method) && (!classPath.shouldCheckPackagePrivateAccess() || AnalyzedMethodUtil.canAccess(this, candidate, true, false, false)))
                return i;
        }

        return -1;
    }

    private int findMethodIndexInVtableReverse(List vtable, MethodReference method)
    {
        for(int i = vtable.size() - 1; i >= 0; i--)
        {
            Method candidate = (Method)vtable.get(i);
            if(MethodUtil.methodSignaturesMatch(candidate, method) && (!classPath.shouldCheckPackagePrivateAccess() || AnalyzedMethodUtil.canAccess(this, candidate, true, false, false)))
                return i;
        }

        return -1;
    }

    public SparseArray getInstanceFields()
    {
        if(classPath.isArt())
            return (SparseArray)artInstanceFieldsSupplier.get();
        else
            return (SparseArray)dalvikInstanceFieldsSupplier.get();
    }

    private int getNextFieldOffset()
    {
        SparseArray instanceFields = getInstanceFields();
        if(instanceFields.size() == 0)
            return classPath.isArt() ? 0 : 8;
        int lastItemIndex = instanceFields.size() - 1;
        int fieldOffset = instanceFields.keyAt(lastItemIndex);
        FieldReference lastField = (FieldReference)instanceFields.valueAt(lastItemIndex);
        if(classPath.isArt())
            return fieldOffset + getTypeSize(lastField.getType().charAt(0));
        switch(lastField.getType().charAt(0))
        {
        case 68: // 'D'
        case 74: // 'J'
            return fieldOffset + 8;
        }
        return fieldOffset + 4;
    }

    private static int getTypeSize(char type)
    {
        switch(type)
        {
        case 68: // 'D'
        case 74: // 'J'
            return 8;

        case 70: // 'F'
        case 73: // 'I'
        case 76: // 'L'
        case 91: // '['
            return 4;

        case 67: // 'C'
        case 83: // 'S'
            return 2;

        case 66: // 'B'
        case 90: // 'Z'
            return 1;

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            throw new ExceptionWithContext("Invalid type: %s", new Object[] {
                Character.valueOf(type)
            });
        }
    }

    public List getVtable()
    {
        if(!classPath.isArt() || classPath.oatVersion < 72)
            return (List)preDefaultMethodVtableSupplier.get();
        if(classPath.oatVersion < 87)
            return (List)buggyPostDefaultMethodVtableSupplier.get();
        else
            return (List)postDefaultMethodVtableSupplier.get();
    }

    private void addToVtable(Iterable localMethods, List vtable, boolean replaceExisting, boolean sort)
    {
        if(sort)
        {
            ArrayList methods = Lists.newArrayList(localMethods);
            Collections.sort(methods);
            localMethods = methods;
        }
        Iterator iterator = localMethods.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Method virtualMethod = (Method)iterator.next();
            int vtableIndex = findMethodIndexInVtable(vtable, virtualMethod);
            if(vtableIndex >= 0)
            {
                if(replaceExisting)
                    vtable.set(vtableIndex, virtualMethod);
            } else
            {
                vtable.add(virtualMethod);
            }
        } while(true);
    }

    private static byte getFieldType(FieldReference field)
    {
        switch(field.getType().charAt(0))
        {
        case 76: // 'L'
        case 91: // '['
            return 0;

        case 68: // 'D'
        case 74: // 'J'
            return 1;
        }
        return 2;
    }

    private boolean isOverridableByDefaultMethod(Method method)
    {
        ClassProto classProto = (ClassProto)classPath.getClass(method.getDefiningClass());
        return classProto.isInterface();
    }

    private boolean interfaceMethodOverrides(Method method, Method method2)
    {
        ClassProto classProto = (ClassProto)classPath.getClass(method2.getDefiningClass());
        if(classProto.isInterface())
        {
            ClassProto targetClassProto = (ClassProto)classPath.getClass(method.getDefiningClass());
            return targetClassProto.implementsInterface(method2.getDefiningClass());
        } else
        {
            return false;
        }
    }

    private static final byte REFERENCE = 0;
    private static final byte WIDE = 1;
    private static final byte OTHER = 2;
    protected final ClassPath classPath;
    protected final String type;
    protected boolean vtableFullyResolved;
    protected boolean interfacesFullyResolved;
    protected Set unresolvedInterfaces;
    private final Supplier classDefSupplier = Suppliers.memoize(new Supplier() {

        public ClassDef get()
        {
            return classPath.getClassDef(type);
        }

        public volatile Object get()
        {
            return get();
        }

        final ClassProto this$0;

            
            {
                this.this$0 = ClassProto.this;
                super();
            }
    }
);
    private final Supplier preDefaultMethodInterfaceSupplier = Suppliers.memoize(new Supplier() {

        public LinkedHashMap get()
        {
            Set unresolvedInterfaces = new HashSet(0);
            LinkedHashMap interfaces = Maps.newLinkedHashMap();
            try
            {
                Iterator iterator = getClassDef().getInterfaces().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    String interfaceType = (String)iterator.next();
                    if(!interfaces.containsKey(interfaceType))
                    {
                        try
                        {
                            ClassDef interfaceDef = classPath.getClassDef(interfaceType);
                            interfaces.put(interfaceType, interfaceDef);
                        }
                        catch(UnresolvedClassException ex)
                        {
                            interfaces.put(interfaceType, null);
                            unresolvedInterfaces.add(interfaceType);
                            interfacesFullyResolved = false;
                        }
                        ClassProto interfaceProto = (ClassProto)classPath.getClass(interfaceType);
                        Iterator iterator2 = interfaceProto.getInterfaces().keySet().iterator();
                        do
                        {
                            if(!iterator2.hasNext())
                                break;
                            String superInterface = (String)iterator2.next();
                            if(!interfaces.containsKey(superInterface))
                                interfaces.put(superInterface, (ClassDef)interfaceProto.getInterfaces().get(superInterface));
                        } while(true);
                        if(!interfaceProto.interfacesFullyResolved)
                        {
                            unresolvedInterfaces.addAll(interfaceProto.getUnresolvedInterfaces());
                            interfacesFullyResolved = false;
                        }
                    }
                } while(true);
            }
            catch(UnresolvedClassException ex)
            {
                interfaces.put(type, null);
                unresolvedInterfaces.add(type);
                interfacesFullyResolved = false;
            }
            if(isInterface() && !interfaces.containsKey(getType()))
                interfaces.put(getType(), null);
            String superclass = getSuperclass();
            try
            {
                if(superclass != null)
                {
                    ClassProto superclassProto = (ClassProto)classPath.getClass(superclass);
                    Iterator iterator1 = superclassProto.getInterfaces().keySet().iterator();
                    do
                    {
                        if(!iterator1.hasNext())
                            break;
                        String superclassInterface = (String)iterator1.next();
                        if(!interfaces.containsKey(superclassInterface))
                            interfaces.put(superclassInterface, null);
                    } while(true);
                    if(!superclassProto.interfacesFullyResolved)
                    {
                        unresolvedInterfaces.addAll(superclassProto.getUnresolvedInterfaces());
                        interfacesFullyResolved = false;
                    }
                }
            }
            catch(UnresolvedClassException ex)
            {
                unresolvedInterfaces.add(superclass);
                interfacesFullyResolved = false;
            }
            if(unresolvedInterfaces.size() > 0)
                ClassProto.this.unresolvedInterfaces = unresolvedInterfaces;
            return interfaces;
        }

        public volatile Object get()
        {
            return get();
        }

        final ClassProto this$0;

            
            {
                this.this$0 = ClassProto.this;
                super();
            }
    }
);
    private final Supplier postDefaultMethodInterfaceSupplier = Suppliers.memoize(new Supplier() {

        public LinkedHashMap get()
        {
            Set unresolvedInterfaces = new HashSet(0);
            LinkedHashMap interfaces = Maps.newLinkedHashMap();
            String superclass = getSuperclass();
            if(superclass != null)
            {
                ClassProto superclassProto = (ClassProto)classPath.getClass(superclass);
                String superclassInterface;
                for(Iterator iterator1 = superclassProto.getInterfaces().keySet().iterator(); iterator1.hasNext(); interfaces.put(superclassInterface, null))
                    superclassInterface = (String)iterator1.next();

                if(!superclassProto.interfacesFullyResolved)
                {
                    unresolvedInterfaces.addAll(superclassProto.getUnresolvedInterfaces());
                    interfacesFullyResolved = false;
                }
            }
            try
            {
                Iterator iterator = getClassDef().getInterfaces().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    String interfaceType = (String)iterator.next();
                    if(!interfaces.containsKey(interfaceType))
                    {
                        ClassProto interfaceProto = (ClassProto)classPath.getClass(interfaceType);
                        try
                        {
                            Iterator iterator2 = interfaceProto.getInterfaces().entrySet().iterator();
                            do
                            {
                                if(!iterator2.hasNext())
                                    break;
                                java.util.Map.Entry entry = (java.util.Map.Entry)iterator2.next();
                                if(!interfaces.containsKey(entry.getKey()))
                                    interfaces.put((String)entry.getKey(), (ClassDef)entry.getValue());
                            } while(true);
                        }
                        catch(UnresolvedClassException ex)
                        {
                            interfaces.put(interfaceType, null);
                            unresolvedInterfaces.add(interfaceType);
                            interfacesFullyResolved = false;
                        }
                        if(!interfaceProto.interfacesFullyResolved)
                        {
                            unresolvedInterfaces.addAll(interfaceProto.getUnresolvedInterfaces());
                            interfacesFullyResolved = false;
                        }
                        try
                        {
                            ClassDef interfaceDef = classPath.getClassDef(interfaceType);
                            interfaces.put(interfaceType, interfaceDef);
                        }
                        catch(UnresolvedClassException ex)
                        {
                            interfaces.put(interfaceType, null);
                            unresolvedInterfaces.add(interfaceType);
                            interfacesFullyResolved = false;
                        }
                    }
                } while(true);
            }
            catch(UnresolvedClassException ex)
            {
                interfaces.put(type, null);
                unresolvedInterfaces.add(type);
                interfacesFullyResolved = false;
            }
            if(unresolvedInterfaces.size() > 0)
                ClassProto.this.unresolvedInterfaces = unresolvedInterfaces;
            return interfaces;
        }

        public volatile Object get()
        {
            return get();
        }

        final ClassProto this$0;

            
            {
                this.this$0 = ClassProto.this;
                super();
            }
    }
);
    private final Supplier dalvikInstanceFieldsSupplier = Suppliers.memoize(new Supplier() {

        public SparseArray get()
        {
            ArrayList fields = getSortedInstanceFields(getClassDef());
            int fieldCount = fields.size();
            byte fieldTypes[] = new byte[fields.size()];
            for(int i = 0; i < fieldCount; i++)
                fieldTypes[i] = ClassProto.getFieldType((FieldReference)fields.get(i));

            int back = fields.size() - 1;
            int front = 0;
            do
            {
                if(front >= fieldCount)
                    break;
                if(fieldTypes[front] != 0)
                    do
                    {
                        if(back <= front)
                            break;
                        if(fieldTypes[back] == 0)
                        {
                            swap(fieldTypes, fields, front, back--);
                            break;
                        }
                        back--;
                    } while(true);
                if(fieldTypes[front] != 0)
                    break;
                front++;
            } while(true);
            int startFieldOffset = 8;
            String superclassType = getSuperclass();
            ClassProto superclass = null;
            if(superclassType != null)
            {
                superclass = (ClassProto)classPath.getClass(superclassType);
                startFieldOffset = superclass.getNextFieldOffset();
            }
            int fieldIndexMod;
            if(startFieldOffset % 8 == 0)
                fieldIndexMod = 0;
            else
                fieldIndexMod = 1;
            if(front < fieldCount && front % 2 != fieldIndexMod)
                if(fieldTypes[front] == 1)
                {
                    back = fieldCount - 1;
                    do
                    {
                        if(back <= front)
                            break;
                        if(fieldTypes[back] == 2)
                        {
                            swap(fieldTypes, fields, front++, back);
                            break;
                        }
                        back--;
                    } while(true);
                } else
                {
                    front++;
                }
            back = fieldCount - 1;
            do
            {
                if(front >= fieldCount)
                    break;
                if(fieldTypes[front] != 1)
                    do
                    {
                        if(back <= front)
                            break;
                        if(fieldTypes[back] == 1)
                        {
                            swap(fieldTypes, fields, front, back--);
                            break;
                        }
                        back--;
                    } while(true);
                if(fieldTypes[front] != 1)
                    break;
                front++;
            } while(true);
            SparseArray superFields;
            if(superclass != null)
                superFields = superclass.getInstanceFields();
            else
                superFields = new SparseArray();
            int superFieldCount = superFields.size();
            int totalFieldCount = superFieldCount + fieldCount;
            SparseArray instanceFields = new SparseArray(totalFieldCount);
            int fieldOffset;
            if(superclass != null && superFieldCount > 0)
            {
                for(int i = 0; i < superFieldCount; i++)
                    instanceFields.append(superFields.keyAt(i), (FieldReference)superFields.valueAt(i));

                fieldOffset = instanceFields.keyAt(superFieldCount - 1);
                FieldReference lastSuperField = (FieldReference)superFields.valueAt(superFieldCount - 1);
                char fieldType = lastSuperField.getType().charAt(0);
                if(fieldType == 'J' || fieldType == 'D')
                    fieldOffset += 8;
                else
                    fieldOffset += 4;
            } else
            {
                fieldOffset = 8;
            }
            boolean gotDouble = false;
            for(int i = 0; i < fieldCount; i++)
            {
                FieldReference field = (FieldReference)fields.get(i);
                if(fieldTypes[i] == 1 && !gotDouble)
                {
                    if(fieldOffset % 8 != 0)
                    {
                        if(!$assertionsDisabled && fieldOffset % 8 != 4)
                            throw new AssertionError();
                        fieldOffset += 4;
                    }
                    gotDouble = true;
                }
                instanceFields.append(fieldOffset, field);
                if(fieldTypes[i] == 1)
                    fieldOffset += 8;
                else
                    fieldOffset += 4;
            }

            return instanceFields;
        }

        private ArrayList getSortedInstanceFields(ClassDef classDef)
        {
            ArrayList fields = Lists.newArrayList(classDef.getInstanceFields());
            Collections.sort(fields);
            return fields;
        }

        private void swap(byte fieldTypes[], List fields, int position1, int position2)
        {
            byte tempType = fieldTypes[position1];
            fieldTypes[position1] = fieldTypes[position2];
            fieldTypes[position2] = tempType;
            Field tempField = (Field)fields.set(position1, (Field)fields.get(position2));
            fields.set(position2, tempField);
        }

        public volatile Object get()
        {
            return get();
        }

        static final boolean $assertionsDisabled = !org/jf/dexlib2/analysis/ClassProto.desiredAssertionStatus();
        final ClassProto this$0;


            
            {
                this.this$0 = ClassProto.this;
                super();
            }
    }
);
    private final Supplier artInstanceFieldsSupplier = Suppliers.memoize(new Supplier() {

        public SparseArray get()
        {
            PriorityQueue gaps = new PriorityQueue();
            SparseArray linkedFields = new SparseArray();
            ArrayList fields = getSortedInstanceFields(getClassDef());
            int fieldOffset = 0;
            String superclassType = getSuperclass();
            if(superclassType != null)
            {
                ClassProto superclass = (ClassProto)classPath.getClass(superclassType);
                SparseArray superFields = superclass.getInstanceFields();
                FieldReference field = null;
                int lastOffset = 0;
                for(int i = 0; i < superFields.size(); i++)
                {
                    int offset = superFields.keyAt(i);
                    field = (FieldReference)superFields.valueAt(i);
                    linkedFields.put(offset, field);
                    lastOffset = offset;
                }

                if(field != null)
                    fieldOffset = lastOffset + getFieldSize(field);
            }
            Iterator iterator = fields.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Field field = (Field)iterator.next();
                int fieldSize = getFieldSize(field);
                if(!AlignmentUtils.isAligned(fieldOffset, fieldSize))
                {
                    int oldOffset = fieldOffset;
                    fieldOffset = AlignmentUtils.alignOffset(fieldOffset, fieldSize);
                    addFieldGap(oldOffset, fieldOffset, gaps);
                }
                FieldGap gap = (FieldGap)gaps.peek();
                if(gap != null && gap.size >= fieldSize)
                {
                    gaps.poll();
                    linkedFields.put(gap.offset, field);
                    if(gap.size > fieldSize)
                        addFieldGap(gap.offset + fieldSize, gap.offset + gap.size, gaps);
                } else
                {
                    linkedFields.append(fieldOffset, field);
                    fieldOffset += fieldSize;
                }
            } while(true);
            return linkedFields;
        }

        private void addFieldGap(int gapStart, int gapEnd, PriorityQueue gaps)
        {
            for(int offset = gapStart; offset < gapEnd;)
            {
                int remaining = gapEnd - offset;
                if(remaining >= 4 && offset % 4 == 0)
                {
                    gaps.add(FieldGap.newFieldGap(offset, 4, classPath.oatVersion));
                    offset += 4;
                } else
                if(remaining >= 2 && offset % 2 == 0)
                {
                    gaps.add(FieldGap.newFieldGap(offset, 2, classPath.oatVersion));
                    offset += 2;
                } else
                {
                    gaps.add(FieldGap.newFieldGap(offset, 1, classPath.oatVersion));
                    offset++;
                }
            }

        }

        private ArrayList getSortedInstanceFields(ClassDef classDef)
        {
            ArrayList fields = Lists.newArrayList(classDef.getInstanceFields());
            Collections.sort(fields, new Comparator() {

                public int compare(Field field1, Field field2)
                {
                    int result = Ints.compare(getFieldSortOrder(field1), getFieldSortOrder(field2));
                    if(result != 0)
                        return result;
                    result = field1.getName().compareTo(field2.getName());
                    if(result != 0)
                        return result;
                    else
                        return field1.getType().compareTo(field2.getType());
                }

                public volatile int compare(Object obj, Object obj1)
                {
                    return compare((Field)obj, (Field)obj1);
                }

                final _cls5 this$1;

                    
                    {
                        this.this$1 = _cls5.this;
                        super();
                    }
            }
);
            return fields;
        }

        private int getFieldSortOrder(FieldReference field)
        {
            switch(field.getType().charAt(0))
            {
            case 76: // 'L'
            case 91: // '['
                return 0;

            case 74: // 'J'
                return 1;

            case 68: // 'D'
                return 2;

            case 73: // 'I'
                return 3;

            case 70: // 'F'
                return 4;

            case 67: // 'C'
                return 5;

            case 83: // 'S'
                return 6;

            case 90: // 'Z'
                return 7;

            case 66: // 'B'
                return 8;

            case 69: // 'E'
            case 71: // 'G'
            case 72: // 'H'
            case 75: // 'K'
            case 77: // 'M'
            case 78: // 'N'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            default:
                throw new ExceptionWithContext("Invalid field type: %s", new Object[] {
                    field.getType()
                });
            }
        }

        private int getFieldSize(FieldReference field)
        {
            return ClassProto.getTypeSize(field.getType().charAt(0));
        }

        public volatile Object get()
        {
            return get();
        }

        final ClassProto this$0;


            
            {
                this.this$0 = ClassProto.this;
                super();
            }
    }
);
    private final Supplier preDefaultMethodVtableSupplier = Suppliers.memoize(new Supplier() {

        public List get()
        {
            List vtable = Lists.newArrayList();
            String superclassType;
            try
            {
                superclassType = getSuperclass();
            }
            catch(UnresolvedClassException ex)
            {
                vtable.addAll(((ClassProto)classPath.getClass("Ljava/lang/Object;")).getVtable());
                vtableFullyResolved = false;
                return vtable;
            }
            if(superclassType != null)
            {
                ClassProto superclass = (ClassProto)classPath.getClass(superclassType);
                vtable.addAll(superclass.getVtable());
                if(!superclass.vtableFullyResolved)
                {
                    vtableFullyResolved = false;
                    return vtable;
                }
            }
            if(!isInterface())
            {
                addToVtable(getClassDef().getVirtualMethods(), vtable, true, true);
                Iterable interfaces = getDirectInterfaces();
                List interfaceMethods;
                for(Iterator iterator = interfaces.iterator(); iterator.hasNext(); addToVtable(interfaceMethods, vtable, false, true))
                {
                    ClassDef interfaceDef = (ClassDef)iterator.next();
                    interfaceMethods = Lists.newArrayList();
                    Method interfaceMethod;
                    for(Iterator iterator1 = interfaceDef.getVirtualMethods().iterator(); iterator1.hasNext(); interfaceMethods.add(new ReparentedMethod(interfaceMethod, type)))
                        interfaceMethod = (Method)iterator1.next();

                }

            }
            return vtable;
        }

        public volatile Object get()
        {
            return get();
        }

        final ClassProto this$0;

            
            {
                this.this$0 = ClassProto.this;
                super();
            }
    }
);
    private final Supplier buggyPostDefaultMethodVtableSupplier = Suppliers.memoize(new Supplier() {

        public List get()
        {
            List vtable = Lists.newArrayList();
            String superclassType;
            try
            {
                superclassType = getSuperclass();
            }
            catch(UnresolvedClassException ex)
            {
                vtable.addAll(((ClassProto)classPath.getClass("Ljava/lang/Object;")).getVtable());
                vtableFullyResolved = false;
                return vtable;
            }
            if(superclassType != null)
            {
                ClassProto superclass = (ClassProto)classPath.getClass(superclassType);
                vtable.addAll(superclass.getVtable());
                if(!superclass.vtableFullyResolved)
                {
                    vtableFullyResolved = false;
                    return vtable;
                }
            }
            if(!isInterface())
            {
                addToVtable(getClassDef().getVirtualMethods(), vtable, true, true);
                List interfaces = Lists.newArrayList(getInterfaces().keySet());
                List defaultMethods = Lists.newArrayList();
                List defaultConflictMethods = Lists.newArrayList();
                List mirandaMethods = Lists.newArrayList();
                final HashMap methodOrder = Maps.newHashMap();
label0:
                for(int i = interfaces.size() - 1; i >= 0; i--)
                {
                    String interfaceType = (String)interfaces.get(i);
                    ClassDef interfaceDef = classPath.getClassDef(interfaceType);
                    Iterator iterator = interfaceDef.getVirtualMethods().iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            continue label0;
                        Method interfaceMethod = (Method)iterator.next();
                        int vtableIndex = findMethodIndexInVtableReverse(vtable, interfaceMethod);
                        Method oldVtableMethod = null;
                        if(vtableIndex >= 0)
                            oldVtableMethod = (Method)vtable.get(vtableIndex);
                        for(int j = 0; j < vtable.size(); j++)
                        {
                            Method candidate = (Method)vtable.get(j);
                            if(MethodUtil.methodSignaturesMatch(candidate, interfaceMethod) && (!classPath.shouldCheckPackagePrivateAccess() || AnalyzedMethodUtil.canAccess(ClassProto.this, candidate, true, false, false)) && interfaceMethodOverrides(interfaceMethod, candidate))
                                vtable.set(j, interfaceMethod);
                        }

                        if(vtableIndex < 0 || isOverridableByDefaultMethod((Method)vtable.get(vtableIndex)))
                        {
                            int defaultMethodIndex = findMethodIndexInVtable(defaultMethods, interfaceMethod);
                            if(defaultMethodIndex >= 0)
                            {
                                if(!AccessFlags.ABSTRACT.isSet(interfaceMethod.getAccessFlags()))
                                {
                                    ClassProto existingInterface = (ClassProto)classPath.getClass(((Method)defaultMethods.get(defaultMethodIndex)).getDefiningClass());
                                    if(!existingInterface.implementsInterface(interfaceMethod.getDefiningClass()))
                                    {
                                        Method removedMethod = (Method)defaultMethods.remove(defaultMethodIndex);
                                        defaultConflictMethods.add(removedMethod);
                                    }
                                }
                            } else
                            {
                                int defaultConflictMethodIndex = findMethodIndexInVtable(defaultConflictMethods, interfaceMethod);
                                if(defaultConflictMethodIndex < 0)
                                {
                                    int mirandaMethodIndex = findMethodIndexInVtable(mirandaMethods, interfaceMethod);
                                    if(mirandaMethodIndex >= 0)
                                    {
                                        if(!AccessFlags.ABSTRACT.isSet(interfaceMethod.getAccessFlags()))
                                        {
                                            ClassProto existingInterface = (ClassProto)classPath.getClass(((Method)mirandaMethods.get(mirandaMethodIndex)).getDefiningClass());
                                            if(!existingInterface.implementsInterface(interfaceMethod.getDefiningClass()))
                                            {
                                                Method oldMethod = (Method)mirandaMethods.remove(mirandaMethodIndex);
                                                int methodOrderValue = ((Integer)methodOrder.get(oldMethod)).intValue();
                                                methodOrder.put(interfaceMethod, Integer.valueOf(methodOrderValue));
                                                defaultMethods.add(interfaceMethod);
                                            }
                                        }
                                    } else
                                    if(!AccessFlags.ABSTRACT.isSet(interfaceMethod.getAccessFlags()))
                                    {
                                        if(oldVtableMethod == null || interfaceMethodOverrides(interfaceMethod, oldVtableMethod))
                                        {
                                            defaultMethods.add(interfaceMethod);
                                            methodOrder.put(interfaceMethod, Integer.valueOf(methodOrder.size()));
                                        }
                                    } else
                                    if(oldVtableMethod == null)
                                    {
                                        mirandaMethods.add(interfaceMethod);
                                        methodOrder.put(interfaceMethod, Integer.valueOf(methodOrder.size()));
                                    }
                                }
                            }
                        }
                    } while(true);
                }

                Comparator comparator = new Comparator() {

                    public int compare(MethodReference o1, MethodReference o2)
                    {
                        return Ints.compare(((Integer)methodOrder.get(o1)).intValue(), ((Integer)methodOrder.get(o2)).intValue());
                    }

                    public volatile int compare(Object obj, Object obj1)
                    {
                        return compare((MethodReference)obj, (MethodReference)obj1);
                    }

                    final HashMap val$methodOrder;
                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        methodOrder = hashmap;
                        super();
                    }
                }
;
                Collections.sort(mirandaMethods, comparator);
                Collections.sort(defaultMethods, comparator);
                Collections.sort(defaultConflictMethods, comparator);
                vtable.addAll(mirandaMethods);
                vtable.addAll(defaultMethods);
                vtable.addAll(defaultConflictMethods);
            }
            return vtable;
        }

        public volatile Object get()
        {
            return get();
        }

        final ClassProto this$0;

            
            {
                this.this$0 = ClassProto.this;
                super();
            }
    }
);
    private final Supplier postDefaultMethodVtableSupplier = Suppliers.memoize(new Supplier() {

        public List get()
        {
            List vtable = Lists.newArrayList();
            String superclassType;
            try
            {
                superclassType = getSuperclass();
            }
            catch(UnresolvedClassException ex)
            {
                vtable.addAll(((ClassProto)classPath.getClass("Ljava/lang/Object;")).getVtable());
                vtableFullyResolved = false;
                return vtable;
            }
            if(superclassType != null)
            {
                ClassProto superclass = (ClassProto)classPath.getClass(superclassType);
                vtable.addAll(superclass.getVtable());
                if(!superclass.vtableFullyResolved)
                {
                    vtableFullyResolved = false;
                    return vtable;
                }
            }
            if(!isInterface())
            {
                addToVtable(getClassDef().getVirtualMethods(), vtable, true, true);
                Iterable interfaces = Lists.reverse(Lists.newArrayList(getDirectInterfaces()));
                List defaultMethods = Lists.newArrayList();
                List defaultConflictMethods = Lists.newArrayList();
                List mirandaMethods = Lists.newArrayList();
                final HashMap methodOrder = Maps.newHashMap();
                for(Iterator iterator = interfaces.iterator(); iterator.hasNext();)
                {
                    ClassDef interfaceDef = (ClassDef)iterator.next();
                    Iterator iterator1 = interfaceDef.getVirtualMethods().iterator();
                    while(iterator1.hasNext()) 
                    {
                        Method interfaceMethod = (Method)iterator1.next();
                        int vtableIndex = findMethodIndexInVtable(vtable, interfaceMethod);
                        if(vtableIndex >= 0)
                        {
                            if(interfaceMethodOverrides(interfaceMethod, (Method)vtable.get(vtableIndex)))
                                vtable.set(vtableIndex, interfaceMethod);
                        } else
                        {
                            int defaultMethodIndex = findMethodIndexInVtable(defaultMethods, interfaceMethod);
                            if(defaultMethodIndex >= 0)
                            {
                                if(!AccessFlags.ABSTRACT.isSet(interfaceMethod.getAccessFlags()))
                                {
                                    ClassProto existingInterface = (ClassProto)classPath.getClass(((Method)defaultMethods.get(defaultMethodIndex)).getDefiningClass());
                                    if(!existingInterface.implementsInterface(interfaceMethod.getDefiningClass()))
                                    {
                                        Method removedMethod = (Method)defaultMethods.remove(defaultMethodIndex);
                                        defaultConflictMethods.add(removedMethod);
                                    }
                                }
                            } else
                            {
                                int defaultConflictMethodIndex = findMethodIndexInVtable(defaultConflictMethods, interfaceMethod);
                                if(defaultConflictMethodIndex < 0)
                                {
                                    int mirandaMethodIndex = findMethodIndexInVtable(mirandaMethods, interfaceMethod);
                                    if(mirandaMethodIndex >= 0)
                                    {
                                        if(!AccessFlags.ABSTRACT.isSet(interfaceMethod.getAccessFlags()))
                                        {
                                            ClassProto existingInterface = (ClassProto)classPath.getClass(((Method)mirandaMethods.get(mirandaMethodIndex)).getDefiningClass());
                                            if(!existingInterface.implementsInterface(interfaceMethod.getDefiningClass()))
                                            {
                                                Method oldMethod = (Method)mirandaMethods.remove(mirandaMethodIndex);
                                                int methodOrderValue = ((Integer)methodOrder.get(oldMethod)).intValue();
                                                methodOrder.put(interfaceMethod, Integer.valueOf(methodOrderValue));
                                                defaultMethods.add(interfaceMethod);
                                            }
                                        }
                                    } else
                                    if(!AccessFlags.ABSTRACT.isSet(interfaceMethod.getAccessFlags()))
                                    {
                                        defaultMethods.add(interfaceMethod);
                                        methodOrder.put(interfaceMethod, Integer.valueOf(methodOrder.size()));
                                    } else
                                    {
                                        mirandaMethods.add(interfaceMethod);
                                        methodOrder.put(interfaceMethod, Integer.valueOf(methodOrder.size()));
                                    }
                                }
                            }
                        }
                    }
                }

                Comparator comparator = new Comparator() {

                    public int compare(MethodReference o1, MethodReference o2)
                    {
                        return Ints.compare(((Integer)methodOrder.get(o1)).intValue(), ((Integer)methodOrder.get(o2)).intValue());
                    }

                    public volatile int compare(Object obj, Object obj1)
                    {
                        return compare((MethodReference)obj, (MethodReference)obj1);
                    }

                    final HashMap val$methodOrder;
                    final _cls8 this$1;

                    
                    {
                        this.this$1 = _cls8.this;
                        methodOrder = hashmap;
                        super();
                    }
                }
;
                Collections.sort(defaultMethods, comparator);
                Collections.sort(defaultConflictMethods, comparator);
                Collections.sort(mirandaMethods, comparator);
                addToVtable(defaultMethods, vtable, false, false);
                addToVtable(defaultConflictMethods, vtable, false, false);
                addToVtable(mirandaMethods, vtable, false, false);
            }
            return vtable;
        }

        public volatile Object get()
        {
            return get();
        }

        final ClassProto this$0;

            
            {
                this.this$0 = ClassProto.this;
                super();
            }
    }
);








}
