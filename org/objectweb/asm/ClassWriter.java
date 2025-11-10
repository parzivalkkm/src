// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassWriter.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            ClassVisitor, Attribute, SymbolTable, Symbol, 
//            ByteVector, ModuleWriter, AnnotationWriter, RecordComponentWriter, 
//            FieldWriter, MethodWriter, ClassTooLargeException, ClassReader, 
//            ModuleVisitor, AnnotationVisitor, TypePath, RecordComponentVisitor, 
//            FieldVisitor, MethodVisitor, Handle

public class ClassWriter extends ClassVisitor
{

    public ClassWriter(int flags)
    {
        this(null, flags);
    }

    public ClassWriter(ClassReader classReader, int flags)
    {
        super(0x90000);
        this.flags = flags;
        symbolTable = classReader != null ? new SymbolTable(this, classReader) : new SymbolTable(this);
        if((flags & 2) != 0)
            compute = 4;
        else
        if((flags & 1) != 0)
            compute = 1;
        else
            compute = 0;
    }

    public boolean hasFlags(int flags)
    {
        return (this.flags & flags) == flags;
    }

    public final void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        this.version = version;
        accessFlags = access;
        thisClass = symbolTable.setMajorVersionAndClassName(version & 0xffff, name);
        if(signature != null)
            signatureIndex = symbolTable.addConstantUtf8(signature);
        superClass = superName != null ? symbolTable.addConstantClass(superName).index : 0;
        if(interfaces != null && interfaces.length > 0)
        {
            interfaceCount = interfaces.length;
            this.interfaces = new int[interfaceCount];
            for(int i = 0; i < interfaceCount; i++)
                this.interfaces[i] = symbolTable.addConstantClass(interfaces[i]).index;

        }
        if(compute == 1 && (version & 0xffff) >= 51)
            compute = 2;
    }

    public final void visitSource(String file, String debug)
    {
        if(file != null)
            sourceFileIndex = symbolTable.addConstantUtf8(file);
        if(debug != null)
            debugExtension = (new ByteVector()).encodeUtf8(debug, 0, 0x7fffffff);
    }

    public final ModuleVisitor visitModule(String name, int access, String version)
    {
        return moduleWriter = new ModuleWriter(symbolTable, symbolTable.addConstantModule(name).index, access, version != null ? symbolTable.addConstantUtf8(version) : 0);
    }

    public final void visitNestHost(String nestHost)
    {
        nestHostClassIndex = symbolTable.addConstantClass(nestHost).index;
    }

    public final void visitOuterClass(String owner, String name, String descriptor)
    {
        enclosingClassIndex = symbolTable.addConstantClass(owner).index;
        if(name != null && descriptor != null)
            enclosingMethodIndex = symbolTable.addConstantNameAndType(name, descriptor);
    }

    public final AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        if(visible)
            return lastRuntimeVisibleAnnotation = AnnotationWriter.create(symbolTable, descriptor, lastRuntimeVisibleAnnotation);
        else
            return lastRuntimeInvisibleAnnotation = AnnotationWriter.create(symbolTable, descriptor, lastRuntimeInvisibleAnnotation);
    }

    public final AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        if(visible)
            return lastRuntimeVisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef, typePath, descriptor, lastRuntimeVisibleTypeAnnotation);
        else
            return lastRuntimeInvisibleTypeAnnotation = AnnotationWriter.create(symbolTable, typeRef, typePath, descriptor, lastRuntimeInvisibleTypeAnnotation);
    }

    public final void visitAttribute(Attribute attribute)
    {
        attribute.nextAttribute = firstAttribute;
        firstAttribute = attribute;
    }

    public final void visitNestMember(String nestMember)
    {
        if(nestMemberClasses == null)
            nestMemberClasses = new ByteVector();
        numberOfNestMemberClasses++;
        nestMemberClasses.putShort(symbolTable.addConstantClass(nestMember).index);
    }

    public final void visitPermittedSubclass(String permittedSubclass)
    {
        if(permittedSubclasses == null)
            permittedSubclasses = new ByteVector();
        numberOfPermittedSubclasses++;
        permittedSubclasses.putShort(symbolTable.addConstantClass(permittedSubclass).index);
    }

    public final void visitInnerClass(String name, String outerName, String innerName, int access)
    {
        if(innerClasses == null)
            innerClasses = new ByteVector();
        Symbol nameSymbol = symbolTable.addConstantClass(name);
        if(nameSymbol.info == 0)
        {
            numberOfInnerClasses++;
            innerClasses.putShort(nameSymbol.index);
            innerClasses.putShort(outerName != null ? symbolTable.addConstantClass(outerName).index : 0);
            innerClasses.putShort(innerName != null ? symbolTable.addConstantUtf8(innerName) : 0);
            innerClasses.putShort(access);
            nameSymbol.info = numberOfInnerClasses;
        }
    }

    public final RecordComponentVisitor visitRecordComponent(String name, String descriptor, String signature)
    {
        RecordComponentWriter recordComponentWriter = new RecordComponentWriter(symbolTable, name, descriptor, signature);
        if(firstRecordComponent == null)
            firstRecordComponent = recordComponentWriter;
        else
            lastRecordComponent._flddelegate = recordComponentWriter;
        return lastRecordComponent = recordComponentWriter;
    }

    public final FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value)
    {
        FieldWriter fieldWriter = new FieldWriter(symbolTable, access, name, descriptor, signature, value);
        if(firstField == null)
            firstField = fieldWriter;
        else
            lastField.fv = fieldWriter;
        return lastField = fieldWriter;
    }

    public final MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        MethodWriter methodWriter = new MethodWriter(symbolTable, access, name, descriptor, signature, exceptions, compute);
        if(firstMethod == null)
            firstMethod = methodWriter;
        else
            lastMethod.mv = methodWriter;
        return lastMethod = methodWriter;
    }

    public final void visitEnd()
    {
    }

    public byte[] toByteArray()
    {
        int size = 24 + 2 * interfaceCount;
        int fieldsCount = 0;
        for(FieldWriter fieldWriter = firstField; fieldWriter != null; fieldWriter = (FieldWriter)fieldWriter.fv)
        {
            fieldsCount++;
            size += fieldWriter.computeFieldInfoSize();
        }

        int methodsCount = 0;
        for(MethodWriter methodWriter = firstMethod; methodWriter != null; methodWriter = (MethodWriter)methodWriter.mv)
        {
            methodsCount++;
            size += methodWriter.computeMethodInfoSize();
        }

        int attributesCount = 0;
        if(innerClasses != null)
        {
            attributesCount++;
            size += 8 + innerClasses.length;
            symbolTable.addConstantUtf8("InnerClasses");
        }
        if(enclosingClassIndex != 0)
        {
            attributesCount++;
            size += 10;
            symbolTable.addConstantUtf8("EnclosingMethod");
        }
        if((accessFlags & 0x1000) != 0 && (version & 0xffff) < 49)
        {
            attributesCount++;
            size += 6;
            symbolTable.addConstantUtf8("Synthetic");
        }
        if(signatureIndex != 0)
        {
            attributesCount++;
            size += 8;
            symbolTable.addConstantUtf8("Signature");
        }
        if(sourceFileIndex != 0)
        {
            attributesCount++;
            size += 8;
            symbolTable.addConstantUtf8("SourceFile");
        }
        if(debugExtension != null)
        {
            attributesCount++;
            size += 6 + debugExtension.length;
            symbolTable.addConstantUtf8("SourceDebugExtension");
        }
        if((accessFlags & 0x20000) != 0)
        {
            attributesCount++;
            size += 6;
            symbolTable.addConstantUtf8("Deprecated");
        }
        if(lastRuntimeVisibleAnnotation != null)
        {
            attributesCount++;
            size += lastRuntimeVisibleAnnotation.computeAnnotationsSize("RuntimeVisibleAnnotations");
        }
        if(lastRuntimeInvisibleAnnotation != null)
        {
            attributesCount++;
            size += lastRuntimeInvisibleAnnotation.computeAnnotationsSize("RuntimeInvisibleAnnotations");
        }
        if(lastRuntimeVisibleTypeAnnotation != null)
        {
            attributesCount++;
            size += lastRuntimeVisibleTypeAnnotation.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
        }
        if(lastRuntimeInvisibleTypeAnnotation != null)
        {
            attributesCount++;
            size += lastRuntimeInvisibleTypeAnnotation.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations");
        }
        if(symbolTable.computeBootstrapMethodsSize() > 0)
        {
            attributesCount++;
            size += symbolTable.computeBootstrapMethodsSize();
        }
        if(moduleWriter != null)
        {
            attributesCount += moduleWriter.getAttributeCount();
            size += moduleWriter.computeAttributesSize();
        }
        if(nestHostClassIndex != 0)
        {
            attributesCount++;
            size += 8;
            symbolTable.addConstantUtf8("NestHost");
        }
        if(nestMemberClasses != null)
        {
            attributesCount++;
            size += 8 + nestMemberClasses.length;
            symbolTable.addConstantUtf8("NestMembers");
        }
        if(permittedSubclasses != null)
        {
            attributesCount++;
            size += 8 + permittedSubclasses.length;
            symbolTable.addConstantUtf8("PermittedSubclasses");
        }
        int recordComponentCount = 0;
        int recordSize = 0;
        if((accessFlags & 0x10000) != 0 || firstRecordComponent != null)
        {
            for(RecordComponentWriter recordComponentWriter = firstRecordComponent; recordComponentWriter != null; recordComponentWriter = (RecordComponentWriter)recordComponentWriter._flddelegate)
            {
                recordComponentCount++;
                recordSize += recordComponentWriter.computeRecordComponentInfoSize();
            }

            attributesCount++;
            size += 8 + recordSize;
            symbolTable.addConstantUtf8("Record");
        }
        if(firstAttribute != null)
        {
            attributesCount += firstAttribute.getAttributeCount();
            size += firstAttribute.computeAttributesSize(symbolTable);
        }
        size += symbolTable.getConstantPoolLength();
        int constantPoolCount = symbolTable.getConstantPoolCount();
        if(constantPoolCount > 65535)
            throw new ClassTooLargeException(symbolTable.getClassName(), constantPoolCount);
        ByteVector result = new ByteVector(size);
        result.putInt(0xcafebabe).putInt(version);
        symbolTable.putConstantPool(result);
        int mask = (version & 0xffff) >= 49 ? 0 : 4096;
        result.putShort(accessFlags & ~mask).putShort(thisClass).putShort(superClass);
        result.putShort(interfaceCount);
        for(int i = 0; i < interfaceCount; i++)
            result.putShort(interfaces[i]);

        result.putShort(fieldsCount);
        for(FieldWriter fieldWriter = firstField; fieldWriter != null; fieldWriter = (FieldWriter)fieldWriter.fv)
            fieldWriter.putFieldInfo(result);

        result.putShort(methodsCount);
        boolean hasFrames = false;
        boolean hasAsmInstructions = false;
        for(MethodWriter methodWriter = firstMethod; methodWriter != null; methodWriter = (MethodWriter)methodWriter.mv)
        {
            hasFrames |= methodWriter.hasFrames();
            hasAsmInstructions |= methodWriter.hasAsmInstructions();
            methodWriter.putMethodInfo(result);
        }

        result.putShort(attributesCount);
        if(innerClasses != null)
            result.putShort(symbolTable.addConstantUtf8("InnerClasses")).putInt(innerClasses.length + 2).putShort(numberOfInnerClasses).putByteArray(innerClasses.data, 0, innerClasses.length);
        if(enclosingClassIndex != 0)
            result.putShort(symbolTable.addConstantUtf8("EnclosingMethod")).putInt(4).putShort(enclosingClassIndex).putShort(enclosingMethodIndex);
        if((accessFlags & 0x1000) != 0 && (version & 0xffff) < 49)
            result.putShort(symbolTable.addConstantUtf8("Synthetic")).putInt(0);
        if(signatureIndex != 0)
            result.putShort(symbolTable.addConstantUtf8("Signature")).putInt(2).putShort(signatureIndex);
        if(sourceFileIndex != 0)
            result.putShort(symbolTable.addConstantUtf8("SourceFile")).putInt(2).putShort(sourceFileIndex);
        if(debugExtension != null)
        {
            int length = debugExtension.length;
            result.putShort(symbolTable.addConstantUtf8("SourceDebugExtension")).putInt(length).putByteArray(debugExtension.data, 0, length);
        }
        if((accessFlags & 0x20000) != 0)
            result.putShort(symbolTable.addConstantUtf8("Deprecated")).putInt(0);
        AnnotationWriter.putAnnotations(symbolTable, lastRuntimeVisibleAnnotation, lastRuntimeInvisibleAnnotation, lastRuntimeVisibleTypeAnnotation, lastRuntimeInvisibleTypeAnnotation, result);
        symbolTable.putBootstrapMethods(result);
        if(moduleWriter != null)
            moduleWriter.putAttributes(result);
        if(nestHostClassIndex != 0)
            result.putShort(symbolTable.addConstantUtf8("NestHost")).putInt(2).putShort(nestHostClassIndex);
        if(nestMemberClasses != null)
            result.putShort(symbolTable.addConstantUtf8("NestMembers")).putInt(nestMemberClasses.length + 2).putShort(numberOfNestMemberClasses).putByteArray(nestMemberClasses.data, 0, nestMemberClasses.length);
        if(permittedSubclasses != null)
            result.putShort(symbolTable.addConstantUtf8("PermittedSubclasses")).putInt(permittedSubclasses.length + 2).putShort(numberOfPermittedSubclasses).putByteArray(permittedSubclasses.data, 0, permittedSubclasses.length);
        if((accessFlags & 0x10000) != 0 || firstRecordComponent != null)
        {
            result.putShort(symbolTable.addConstantUtf8("Record")).putInt(recordSize + 2).putShort(recordComponentCount);
            for(RecordComponentWriter recordComponentWriter = firstRecordComponent; recordComponentWriter != null; recordComponentWriter = (RecordComponentWriter)recordComponentWriter._flddelegate)
                recordComponentWriter.putRecordComponentInfo(result);

        }
        if(firstAttribute != null)
            firstAttribute.putAttributes(symbolTable, result);
        if(hasAsmInstructions)
            return replaceAsmInstructions(result.data, hasFrames);
        else
            return result.data;
    }

    private byte[] replaceAsmInstructions(byte classFile[], boolean hasFrames)
    {
        Attribute attributes[] = getAttributePrototypes();
        firstField = null;
        lastField = null;
        firstMethod = null;
        lastMethod = null;
        lastRuntimeVisibleAnnotation = null;
        lastRuntimeInvisibleAnnotation = null;
        lastRuntimeVisibleTypeAnnotation = null;
        lastRuntimeInvisibleTypeAnnotation = null;
        moduleWriter = null;
        nestHostClassIndex = 0;
        numberOfNestMemberClasses = 0;
        nestMemberClasses = null;
        numberOfPermittedSubclasses = 0;
        permittedSubclasses = null;
        firstRecordComponent = null;
        lastRecordComponent = null;
        firstAttribute = null;
        compute = hasFrames ? 3 : 0;
        (new ClassReader(classFile, 0, false)).accept(this, attributes, (hasFrames ? 8 : 0) | 0x100);
        return toByteArray();
    }

    private Attribute[] getAttributePrototypes()
    {
        Attribute.Set attributePrototypes = new Attribute.Set();
        attributePrototypes.addAttributes(firstAttribute);
        for(FieldWriter fieldWriter = firstField; fieldWriter != null; fieldWriter = (FieldWriter)fieldWriter.fv)
            fieldWriter.collectAttributePrototypes(attributePrototypes);

        for(MethodWriter methodWriter = firstMethod; methodWriter != null; methodWriter = (MethodWriter)methodWriter.mv)
            methodWriter.collectAttributePrototypes(attributePrototypes);

        for(RecordComponentWriter recordComponentWriter = firstRecordComponent; recordComponentWriter != null; recordComponentWriter = (RecordComponentWriter)recordComponentWriter._flddelegate)
            recordComponentWriter.collectAttributePrototypes(attributePrototypes);

        return attributePrototypes.toArray();
    }

    public int newConst(Object value)
    {
        return symbolTable.addConstant(value).index;
    }

    public int newUTF8(String value)
    {
        return symbolTable.addConstantUtf8(value);
    }

    public int newClass(String value)
    {
        return symbolTable.addConstantClass(value).index;
    }

    public int newMethodType(String methodDescriptor)
    {
        return symbolTable.addConstantMethodType(methodDescriptor).index;
    }

    public int newModule(String moduleName)
    {
        return symbolTable.addConstantModule(moduleName).index;
    }

    public int newPackage(String packageName)
    {
        return symbolTable.addConstantPackage(packageName).index;
    }

    /**
     * @deprecated Method newHandle is deprecated
     */

    public int newHandle(int tag, String owner, String name, String descriptor)
    {
        return newHandle(tag, owner, name, descriptor, tag == 9);
    }

    public int newHandle(int tag, String owner, String name, String descriptor, boolean isInterface)
    {
        return symbolTable.addConstantMethodHandle(tag, owner, name, descriptor, isInterface).index;
    }

    public transient int newConstantDynamic(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        return symbolTable.addConstantDynamic(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments).index;
    }

    public transient int newInvokeDynamic(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        return symbolTable.addConstantInvokeDynamic(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments).index;
    }

    public int newField(String owner, String name, String descriptor)
    {
        return symbolTable.addConstantFieldref(owner, name, descriptor).index;
    }

    public int newMethod(String owner, String name, String descriptor, boolean isInterface)
    {
        return symbolTable.addConstantMethodref(owner, name, descriptor, isInterface).index;
    }

    public int newNameType(String name, String descriptor)
    {
        return symbolTable.addConstantNameAndType(name, descriptor);
    }

    protected String getCommonSuperClass(String type1, String type2)
    {
        ClassLoader classLoader = getClassLoader();
        Class class1;
        try
        {
            class1 = Class.forName(type1.replace('/', '.'), false, classLoader);
        }
        catch(ClassNotFoundException e)
        {
            throw new TypeNotPresentException(type1, e);
        }
        Class class2;
        try
        {
            class2 = Class.forName(type2.replace('/', '.'), false, classLoader);
        }
        catch(ClassNotFoundException e)
        {
            throw new TypeNotPresentException(type2, e);
        }
        if(class1.isAssignableFrom(class2))
            return type1;
        if(class2.isAssignableFrom(class1))
            return type2;
        if(class1.isInterface() || class2.isInterface())
            return "java/lang/Object";
        do
            class1 = class1.getSuperclass();
        while(!class1.isAssignableFrom(class2));
        return class1.getName().replace('.', '/');
    }

    protected ClassLoader getClassLoader()
    {
        return getClass().getClassLoader();
    }

    public static final int COMPUTE_MAXS = 1;
    public static final int COMPUTE_FRAMES = 2;
    private final int flags;
    private int version;
    private final SymbolTable symbolTable;
    private int accessFlags;
    private int thisClass;
    private int superClass;
    private int interfaceCount;
    private int interfaces[];
    private FieldWriter firstField;
    private FieldWriter lastField;
    private MethodWriter firstMethod;
    private MethodWriter lastMethod;
    private int numberOfInnerClasses;
    private ByteVector innerClasses;
    private int enclosingClassIndex;
    private int enclosingMethodIndex;
    private int signatureIndex;
    private int sourceFileIndex;
    private ByteVector debugExtension;
    private AnnotationWriter lastRuntimeVisibleAnnotation;
    private AnnotationWriter lastRuntimeInvisibleAnnotation;
    private AnnotationWriter lastRuntimeVisibleTypeAnnotation;
    private AnnotationWriter lastRuntimeInvisibleTypeAnnotation;
    private ModuleWriter moduleWriter;
    private int nestHostClassIndex;
    private int numberOfNestMemberClasses;
    private ByteVector nestMemberClasses;
    private int numberOfPermittedSubclasses;
    private ByteVector permittedSubclasses;
    private RecordComponentWriter firstRecordComponent;
    private RecordComponentWriter lastRecordComponent;
    private Attribute firstAttribute;
    private int compute;
}
