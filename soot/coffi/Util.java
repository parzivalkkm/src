// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package soot.coffi;

import java.io.InputStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.tagkit.*;
import soot.util.Chain;

// Referenced classes of package soot.coffi:
//            ClassFile, CONSTANT_Class_info, CONSTANT_Utf8_info, ConstantValue_attribute, 
//            CONSTANT_Integer_info, CONSTANT_Float_info, CONSTANT_Long_info, CONSTANT_Double_info, 
//            CONSTANT_String_info, Synthetic_attribute, Deprecated_attribute, Signature_attribute, 
//            RuntimeVisibleAnnotations_attribute, RuntimeInvisibleAnnotations_attribute, Generic_attribute, Exception_attribute, 
//            RuntimeVisibleParameterAnnotations_attribute, RuntimeInvisibleParameterAnnotations_attribute, AnnotationDefault_attribute, element_value, 
//            CONSTANT_Fieldref_info, CONSTANT_Methodref_info, CONSTANT_InterfaceMethodref_info, CoffiMethodSource, 
//            SourceFile_attribute, InnerClasses_attribute, EnclosingMethod_attribute, CONSTANT_NameAndType_info, 
//            constant_element_value, enum_constant_element_value, class_element_value, array_element_value, 
//            annotation_element_value, field_info, cp_info, method_info, 
//            inner_class_entry, TypeStack, Double2ndHalfType, Long2ndHalfType, 
//            Instruction, ByteCode, LocalVariableTable_attribute, parameter_annotation, 
//            annotation, LocalVariableTypeTable_attribute, attribute_info

public class Util
{

    public Util(soot.Singletons.Global g)
    {
        activeConstantPool = null;
        useFaithfulNaming = false;
    }

    public static Util v()
    {
        return G.v().soot_coffi_Util();
    }

    public void bodySetup(LocalVariableTable_attribute la, LocalVariableTypeTable_attribute lt, cp_info ca[])
    {
        activeVariableTable = la;
        activeConstantPool = ca;
        nameToIndexToLocal = null;
    }

    public void setFaithfulNaming(boolean v)
    {
        useFaithfulNaming = v;
    }

    public boolean isUsingFaithfulNaming()
    {
        return useFaithfulNaming;
    }

    public void resolveFromClassFile(SootClass aClass, InputStream is, String filePath, Collection references)
    {
        SootClass bclass = aClass;
        String className = bclass.getName();
        ClassFile coffiClass = new ClassFile(className);
        boolean success = coffiClass.loadClassFile(is);
        if(!success)
            if(!Scene.v().allowsPhantomRefs())
            {
                throw new RuntimeException((new StringBuilder()).append("Could not load classfile: ").append(bclass.getName()).toString());
            } else
            {
                logger.warn((new StringBuilder()).append("").append(className).append(" is a phantom class!").toString());
                bclass.setPhantomClass();
                return;
            }
        CONSTANT_Class_info c = (CONSTANT_Class_info)coffiClass.constant_pool[coffiClass.this_class];
        String name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[c.name_index]).convert();
        name = name.replace('/', '.');
        if(!name.equals(bclass.getName()))
            throw new RuntimeException((new StringBuilder()).append("Error: class ").append(name).append(" read in from a classfile in which ").append(bclass.getName()).append(" was expected.").toString());
        bclass.setModifiers(coffiClass.access_flags & 0xffffffdf);
        if(coffiClass.super_class != 0)
        {
            CONSTANT_Class_info c = (CONSTANT_Class_info)coffiClass.constant_pool[coffiClass.super_class];
            String superName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[c.name_index]).convert();
            superName = superName.replace('/', '.');
            references.add(RefType.v(superName));
            bclass.setSuperclass(SootResolver.v().makeClassRef(superName));
        }
        for(int i = 0; i < coffiClass.interfaces_count; i++)
        {
            superName = (CONSTANT_Class_info)coffiClass.constant_pool[coffiClass.interfaces[i]];
            String interfaceName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[((CONSTANT_Class_info) (superName)).name_index]).convert();
            interfaceName = interfaceName.replace('/', '.');
            references.add(RefType.v(interfaceName));
            SootClass interfaceClass = SootResolver.v().makeClassRef(interfaceName);
            interfaceClass.setModifiers(interfaceClass.getModifiers() | 0x200);
            bclass.addInterface(interfaceClass);
        }

        for(int i = 0; i < coffiClass.fields_count; i++)
        {
            field_info fieldInfo = coffiClass.fields[i];
            String fieldName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[fieldInfo.name_index]).convert();
            String fieldDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[fieldInfo.descriptor_index]).convert();
            int modifiers = fieldInfo.access_flags;
            Type fieldType = jimpleTypeOfFieldDescriptor(fieldDescriptor);
            SootField field = Scene.v().makeSootField(fieldName, fieldType, modifiers);
            bclass.addField(field);
            references.add(fieldType);
            for(int j = 0; j < fieldInfo.attributes_count; j++)
            {
                if(fieldInfo.attributes[j] instanceof ConstantValue_attribute)
                {
                    ConstantValue_attribute attr = (ConstantValue_attribute)fieldInfo.attributes[j];
                    cp_info cval = coffiClass.constant_pool[attr.constantvalue_index];
                    ConstantValueTag tag;
                    switch(cval.tag)
                    {
                    case 3: // '\003'
                        tag = new IntegerConstantValueTag((int)((CONSTANT_Integer_info)cval).bytes);
                        break;

                    case 4: // '\004'
                        tag = new FloatConstantValueTag(((CONSTANT_Float_info)cval).convert());
                        break;

                    case 5: // '\005'
                        CONSTANT_Long_info lcval = (CONSTANT_Long_info)cval;
                        tag = new LongConstantValueTag((lcval.high << 32) + lcval.low);
                        break;

                    case 6: // '\006'
                        CONSTANT_Double_info dcval = (CONSTANT_Double_info)cval;
                        tag = new DoubleConstantValueTag(dcval.convert());
                        break;

                    case 8: // '\b'
                        CONSTANT_String_info scval = (CONSTANT_String_info)cval;
                        CONSTANT_Utf8_info ucval = (CONSTANT_Utf8_info)coffiClass.constant_pool[scval.string_index];
                        tag = new StringConstantValueTag(ucval.convert());
                        break;

                    case 7: // '\007'
                    default:
                        throw new RuntimeException((new StringBuilder()).append("unexpected ConstantValue: ").append(cval).toString());
                    }
                    field.addTag(tag);
                    continue;
                }
                if(fieldInfo.attributes[j] instanceof Synthetic_attribute)
                {
                    field.addTag(new SyntheticTag());
                    continue;
                }
                if(fieldInfo.attributes[j] instanceof Deprecated_attribute)
                {
                    field.addTag(new DeprecatedTag());
                    continue;
                }
                if(fieldInfo.attributes[j] instanceof Signature_attribute)
                {
                    int signature_index = ((Signature_attribute)fieldInfo.attributes[j]).signature_index;
                    String generic_sig = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[signature_index]).convert();
                    field.addTag(new SignatureTag(generic_sig));
                    continue;
                }
                if((fieldInfo.attributes[j] instanceof RuntimeVisibleAnnotations_attribute) || (fieldInfo.attributes[j] instanceof RuntimeInvisibleAnnotations_attribute))
                {
                    addAnnotationVisibilityAttribute(field, fieldInfo.attributes[j], coffiClass, references);
                    continue;
                }
                if(fieldInfo.attributes[j] instanceof Generic_attribute)
                {
                    Generic_attribute attr = (Generic_attribute)fieldInfo.attributes[j];
                    String name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[attr.attribute_name]).convert();
                    field.addTag(new GenericAttribute(name, attr.info));
                }
            }

        }

        for(int i = 0; i < coffiClass.methods_count; i++)
        {
            method_info methodInfo = coffiClass.methods[i];
            if(coffiClass.constant_pool[methodInfo.name_index] == null)
            {
                logger.debug((new StringBuilder()).append("method index: ").append(methodInfo.toName(coffiClass.constant_pool)).toString());
                throw new RuntimeException("method has no name");
            }
            String methodName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[methodInfo.name_index]).convert();
            String methodDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[methodInfo.descriptor_index]).convert();
            Type types[] = jimpleTypesOfFieldOrMethodDescriptor(methodDescriptor);
            List parameterTypes = new ArrayList();
            for(int j = 0; j < types.length - 1; j++)
            {
                references.add(types[j]);
                parameterTypes.add(types[j]);
            }

            Type returnType = types[types.length - 1];
            references.add(returnType);
            int modifiers = methodInfo.access_flags;
            SootMethod method = Scene.v().makeSootMethod(methodName, parameterTypes, returnType, modifiers);
            bclass.addMethod(method);
            methodInfo.jmethod = method;
            for(int j = 0; j < methodInfo.attributes_count; j++)
            {
                if(methodInfo.attributes[j] instanceof Exception_attribute)
                {
                    Exception_attribute exceptions = (Exception_attribute)methodInfo.attributes[j];
                    for(int k = 0; k < exceptions.number_of_exceptions; k++)
                    {
                        CONSTANT_Class_info c = (CONSTANT_Class_info)coffiClass.constant_pool[exceptions.exception_index_table[k]];
                        String exceptionName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[c.name_index]).convert();
                        exceptionName = exceptionName.replace('/', '.');
                        references.add(RefType.v(exceptionName));
                        method.addExceptionIfAbsent(SootResolver.v().makeClassRef(exceptionName));
                    }

                    continue;
                }
                if(methodInfo.attributes[j] instanceof Synthetic_attribute)
                {
                    method.addTag(new SyntheticTag());
                    continue;
                }
                if(methodInfo.attributes[j] instanceof Deprecated_attribute)
                {
                    method.addTag(new DeprecatedTag());
                    continue;
                }
                if(methodInfo.attributes[j] instanceof Signature_attribute)
                {
                    int signature_index = ((Signature_attribute)methodInfo.attributes[j]).signature_index;
                    String generic_sig = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[signature_index]).convert();
                    method.addTag(new SignatureTag(generic_sig));
                    continue;
                }
                if((methodInfo.attributes[j] instanceof RuntimeVisibleAnnotations_attribute) || (methodInfo.attributes[j] instanceof RuntimeInvisibleAnnotations_attribute))
                {
                    addAnnotationVisibilityAttribute(method, methodInfo.attributes[j], coffiClass, references);
                    continue;
                }
                if((methodInfo.attributes[j] instanceof RuntimeVisibleParameterAnnotations_attribute) || (methodInfo.attributes[j] instanceof RuntimeInvisibleParameterAnnotations_attribute))
                {
                    addAnnotationVisibilityParameterAttribute(method, methodInfo.attributes[j], coffiClass, references);
                    continue;
                }
                if(methodInfo.attributes[j] instanceof AnnotationDefault_attribute)
                {
                    AnnotationDefault_attribute attr = (AnnotationDefault_attribute)methodInfo.attributes[j];
                    element_value input[] = new element_value[1];
                    input[0] = attr.default_value;
                    ArrayList list = createElementTags(1, coffiClass, input);
                    method.addTag(new AnnotationDefaultTag((AnnotationElem)list.get(0)));
                    continue;
                }
                if(methodInfo.attributes[j] instanceof Generic_attribute)
                {
                    Generic_attribute attr = (Generic_attribute)methodInfo.attributes[j];
                    String name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[attr.attribute_name]).convert();
                    method.addTag(new GenericAttribute(name, attr.info));
                }
            }

            for(int k = 0; k < coffiClass.constant_pool_count; k++)
            {
                if(coffiClass.constant_pool[k] instanceof CONSTANT_Class_info)
                {
                    CONSTANT_Class_info c = (CONSTANT_Class_info)coffiClass.constant_pool[k];
                    String desc = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[c.name_index]).convert();
                    String name = desc.replace('/', '.');
                    if(name.startsWith("["))
                        references.add(jimpleTypeOfFieldDescriptor(desc));
                    else
                        references.add(RefType.v(name));
                }
                if(!(coffiClass.constant_pool[k] instanceof CONSTANT_Fieldref_info) && !(coffiClass.constant_pool[k] instanceof CONSTANT_Methodref_info) && !(coffiClass.constant_pool[k] instanceof CONSTANT_InterfaceMethodref_info))
                    continue;
                Type types[] = jimpleTypesOfFieldOrMethodDescriptor(cp_info.getTypeDescr(coffiClass.constant_pool, k));
                Type atype[] = types;
                int l = atype.length;
                for(int i1 = 0; i1 < l; i1++)
                {
                    Type element = atype[i1];
                    references.add(element);
                }

            }

        }

        for(int i = 0; i < coffiClass.methods_count; i++)
        {
            method_info methodInfo = coffiClass.methods[i];
            methodInfo.jmethod.setSource(new CoffiMethodSource(coffiClass, methodInfo));
        }

label0:
        for(int i = 0; i < coffiClass.attributes_count; i++)
        {
            if(coffiClass.attributes[i] instanceof SourceFile_attribute)
            {
                SourceFile_attribute attr = (SourceFile_attribute)coffiClass.attributes[i];
                String sourceFile = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[attr.sourcefile_index]).convert();
                if(sourceFile.indexOf(' ') >= 0)
                    logger.debug((new StringBuilder()).append("Warning: Class ").append(className).append(" has invalid SourceFile attribute (will be ignored).").toString());
                else
                    bclass.addTag(new SourceFileTag(sourceFile, filePath));
                continue;
            }
            if(coffiClass.attributes[i] instanceof InnerClasses_attribute)
            {
                InnerClasses_attribute attr = (InnerClasses_attribute)coffiClass.attributes[i];
                int j = 0;
                do
                {
                    if(j >= attr.inner_classes_length)
                        continue label0;
                    inner_class_entry e = attr.inner_classes[j];
                    String inner = null;
                    String outer = null;
                    String name = null;
                    if(e.inner_class_index != 0)
                    {
                        int name_index = ((CONSTANT_Class_info)coffiClass.constant_pool[e.inner_class_index]).name_index;
                        inner = ((CONSTANT_Utf8_info)coffiClass.constant_pool[name_index]).convert();
                    }
                    if(e.outer_class_index != 0)
                    {
                        int name_index = ((CONSTANT_Class_info)coffiClass.constant_pool[e.outer_class_index]).name_index;
                        outer = ((CONSTANT_Utf8_info)coffiClass.constant_pool[name_index]).convert();
                    }
                    if(e.name_index != 0)
                        name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[e.name_index]).convert();
                    bclass.addTag(new InnerClassTag(inner, outer, name, e.access_flags));
                    j++;
                } while(true);
            }
            if(coffiClass.attributes[i] instanceof Synthetic_attribute)
            {
                bclass.addTag(new SyntheticTag());
                continue;
            }
            if(coffiClass.attributes[i] instanceof Deprecated_attribute)
            {
                bclass.addTag(new DeprecatedTag());
                continue;
            }
            if(coffiClass.attributes[i] instanceof Signature_attribute)
            {
                int signature_index = ((Signature_attribute)coffiClass.attributes[i]).signature_index;
                String generic_sig = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[signature_index]).convert();
                bclass.addTag(new SignatureTag(generic_sig));
                continue;
            }
            if(coffiClass.attributes[i] instanceof EnclosingMethod_attribute)
            {
                EnclosingMethod_attribute attr = (EnclosingMethod_attribute)coffiClass.attributes[i];
                int name_index = ((CONSTANT_Class_info)coffiClass.constant_pool[attr.class_index]).name_index;
                String class_name = ((CONSTANT_Utf8_info)coffiClass.constant_pool[name_index]).convert();
                CONSTANT_NameAndType_info info = (CONSTANT_NameAndType_info)coffiClass.constant_pool[attr.method_index];
                String method_name = "";
                String method_sig = "";
                if(info != null)
                {
                    method_name = ((CONSTANT_Utf8_info)coffiClass.constant_pool[info.name_index]).convert();
                    method_sig = ((CONSTANT_Utf8_info)coffiClass.constant_pool[info.descriptor_index]).convert();
                }
                bclass.addTag(new EnclosingMethodTag(class_name, method_name, method_sig));
                continue;
            }
            if((coffiClass.attributes[i] instanceof RuntimeVisibleAnnotations_attribute) || (coffiClass.attributes[i] instanceof RuntimeInvisibleAnnotations_attribute))
            {
                addAnnotationVisibilityAttribute(bclass, coffiClass.attributes[i], coffiClass, references);
                continue;
            }
            if(coffiClass.attributes[i] instanceof Generic_attribute)
            {
                Generic_attribute attr = (Generic_attribute)coffiClass.attributes[i];
                name_index = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)coffiClass.constant_pool[attr.attribute_name]).convert();
                bclass.addTag(new GenericAttribute(name_index, attr.info));
            }
        }

    }

    Type jimpleReturnTypeOfMethodDescriptor(String descriptor)
    {
        Type types[] = jimpleTypesOfFieldOrMethodDescriptor(descriptor);
        return types[types.length - 1];
    }

    public Type[] jimpleTypesOfFieldOrMethodDescriptor(String descriptor)
    {
        Type ret[] = null;
        synchronized(cache)
        {
            ret = (Type[])cache.get(descriptor);
        }
        if(ret != null)
            return ret;
        char d[] = descriptor.toCharArray();
        int p = 0;
        List conversionTypes = new ArrayList();
label0:
        do
        {
            if(p >= d.length)
                break;
            boolean isArray = false;
            int numDimensions = 0;
            Type baseType = null;
label1:
            do
            {
                if(p >= d.length)
                    break;
                switch(d[p])
                {
                case 40: // '('
                case 41: // ')'
                    p++;
                    continue label0;

                case 91: // '['
                    isArray = true;
                    numDimensions++;
                    p++;
                    break;

                case 66: // 'B'
                    baseType = ByteType.v();
                    p++;
                    break label1;

                case 67: // 'C'
                    baseType = CharType.v();
                    p++;
                    break label1;

                case 68: // 'D'
                    baseType = DoubleType.v();
                    p++;
                    break label1;

                case 70: // 'F'
                    baseType = FloatType.v();
                    p++;
                    break label1;

                case 73: // 'I'
                    baseType = IntType.v();
                    p++;
                    break label1;

                case 74: // 'J'
                    baseType = LongType.v();
                    p++;
                    break label1;

                case 76: // 'L'
                    int index;
                    for(index = p + 1; index < d.length && d[index] != ';'; index++)
                        if(d[index] == '/')
                            d[index] = '.';

                    if(index >= d.length)
                        throw new RuntimeException("Class reference has no ending ;");
                    String className = new String(d, p + 1, index - p - 1);
                    baseType = RefType.v(className);
                    p = index + 1;
                    break label1;

                case 83: // 'S'
                    baseType = ShortType.v();
                    p++;
                    break label1;

                case 90: // 'Z'
                    baseType = BooleanType.v();
                    p++;
                    break label1;

                case 86: // 'V'
                    baseType = VoidType.v();
                    p++;
                    break label1;

                case 42: // '*'
                case 43: // '+'
                case 44: // ','
                case 45: // '-'
                case 46: // '.'
                case 47: // '/'
                case 48: // '0'
                case 49: // '1'
                case 50: // '2'
                case 51: // '3'
                case 52: // '4'
                case 53: // '5'
                case 54: // '6'
                case 55: // '7'
                case 56: // '8'
                case 57: // '9'
                case 58: // ':'
                case 59: // ';'
                case 60: // '<'
                case 61: // '='
                case 62: // '>'
                case 63: // '?'
                case 64: // '@'
                case 65: // 'A'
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
                case 87: // 'W'
                case 88: // 'X'
                case 89: // 'Y'
                default:
                    throw new RuntimeException("Unknown field type!");
                }
            } while(true);
            if(baseType != null)
            {
                Type t;
                if(isArray)
                    t = ArrayType.v(baseType, numDimensions);
                else
                    t = baseType;
                conversionTypes.add(t);
            }
        } while(true);
        ret = (Type[])conversionTypes.toArray(new Type[0]);
        synchronized(cache)
        {
            cache.put(descriptor, ret);
        }
        return ret;
    }

    public Type jimpleTypeOfFieldDescriptor(String descriptor)
    {
        int numDimensions = 0;
        for(; descriptor.startsWith("["); descriptor = descriptor.substring(1))
            numDimensions++;

        Type baseType;
        if(descriptor.equals("B"))
            baseType = ByteType.v();
        else
        if(descriptor.equals("C"))
            baseType = CharType.v();
        else
        if(descriptor.equals("D"))
            baseType = DoubleType.v();
        else
        if(descriptor.equals("F"))
            baseType = FloatType.v();
        else
        if(descriptor.equals("I"))
            baseType = IntType.v();
        else
        if(descriptor.equals("J"))
            baseType = LongType.v();
        else
        if(descriptor.equals("V"))
            baseType = VoidType.v();
        else
        if(descriptor.startsWith("L"))
        {
            if(!descriptor.endsWith(";"))
                throw new RuntimeException("Class reference does not end with ;");
            String className = descriptor.substring(1, descriptor.length() - 1);
            baseType = RefType.v(className.replace('/', '.'));
        } else
        if(descriptor.equals("S"))
            baseType = ShortType.v();
        else
        if(descriptor.equals("Z"))
            baseType = BooleanType.v();
        else
            throw new RuntimeException((new StringBuilder()).append("Unknown field type: ").append(descriptor).toString());
        return ((Type) (numDimensions <= 0 ? baseType : ArrayType.v(baseType, numDimensions)));
    }

    void resetEasyNames()
    {
        nextEasyNameIndex = 0;
    }

    String getNextEasyName()
    {
        String easyNames[] = {
            "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", 
            "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", 
            "u", "v", "w", "x", "y", "z"
        };
        int justifiedIndex = nextEasyNameIndex++;
        if(justifiedIndex >= easyNames.length)
            return (new StringBuilder()).append("local").append(justifiedIndex - easyNames.length).toString();
        else
            return easyNames[justifiedIndex];
    }

    Local getLocalForStackOp(JimpleBody listBody, TypeStack typeStack, int index)
    {
        if(typeStack.get(index).equals(Double2ndHalfType.v()) || typeStack.get(index).equals(Long2ndHalfType.v()))
            index--;
        return getLocalCreatingIfNecessary(listBody, (new StringBuilder()).append("$stack").append(index).toString(), UnknownType.v());
    }

    String getAbbreviationOfClassName(String className)
    {
        StringBuffer buffer = new StringBuffer((new Character(className.charAt(0))).toString());
        int periodIndex = 0;
        do
        {
            periodIndex = className.indexOf('.', periodIndex + 1);
            if(periodIndex != -1)
                buffer.append(Character.toLowerCase(className.charAt(periodIndex + 1)));
            else
                return buffer.toString();
        } while(true);
    }

    String getNormalizedClassName(String className)
    {
        className = className.replace('/', '.');
        if(className.endsWith(";"))
            className = className.substring(0, className.length() - 1);
        int numDimensions = 0;
        for(; className.startsWith("["); className = (new StringBuilder()).append(className).append("[]").toString())
        {
            numDimensions++;
            className = className.substring(1, className.length());
        }

        if(numDimensions != 0)
        {
            if(!className.startsWith("L"))
                throw new RuntimeException("For some reason an array reference does not start with L");
            className = className.substring(1, className.length());
        }
        return className;
    }

    private Local getLocalUnsafe(Body b, String name)
    {
        for(Iterator iterator = b.getLocals().iterator(); iterator.hasNext();)
        {
            Local local = (Local)iterator.next();
            if(local.getName().equals(name))
                return local;
        }

        return null;
    }

    Local getLocalCreatingIfNecessary(JimpleBody listBody, String name, Type type)
    {
        Local l = getLocalUnsafe(listBody, name);
        if(l != null)
        {
            if(!l.getType().equals(type))
                throw new RuntimeException("The body already declares this local name with a different type.");
        } else
        {
            l = Jimple.v().newLocal(name, type);
            listBody.getLocals().add(l);
        }
        return l;
    }

    Local getLocalForParameter(JimpleBody listBody, int index)
    {
        return getLocalForIndex(listBody, index, 0, 0, false);
    }

    Local getLocalForIndex(JimpleBody listBody, int index, Instruction context)
    {
        return getLocalForIndex(listBody, index, context.originalIndex, context.nextOffset(context.originalIndex), ByteCode.isLocalStore(context.code));
    }

    private Local getLocalForIndex(JimpleBody listBody, int index, int bcIndex, int nextBcIndex, boolean isLocalStore)
    {
        String name = null;
        if(useFaithfulNaming && activeVariableTable != null && bcIndex != -1)
        {
            int lookupBcIndex = bcIndex;
            if(isLocalStore)
                lookupBcIndex = nextBcIndex;
            name = activeVariableTable.getLocalVariableName(activeConstantPool, index, lookupBcIndex);
        }
        if(name == null)
            name = (new StringBuilder()).append("l").append(index).toString();
        if(nameToIndexToLocal == null)
            nameToIndexToLocal = new HashMap();
        Map indexToLocal;
        if(!nameToIndexToLocal.containsKey(name))
        {
            indexToLocal = new HashMap();
            nameToIndexToLocal.put(name, indexToLocal);
        } else
        {
            indexToLocal = (Map)nameToIndexToLocal.get(name);
        }
        Local local;
        if(indexToLocal.containsKey(Integer.valueOf(index)))
        {
            local = (Local)indexToLocal.get(Integer.valueOf(index));
        } else
        {
            local = Jimple.v().newLocal(name, UnknownType.v());
            listBody.getLocals().add(local);
            indexToLocal.put(Integer.valueOf(index), local);
        }
        return local;
    }

    boolean isValidJimpleName(String prospectiveName)
    {
        if(prospectiveName == null)
            return false;
        for(int i = 0; i < prospectiveName.length(); i++)
        {
            char c = prospectiveName.charAt(i);
            if(i == 0 && c >= '0' && c <= '9' || (c < '0' || c > '9') && (c < 'a' || c > 'z') && (c < 'A' || c > 'Z') && c != '_' && c != '$')
                return false;
        }

        return true;
    }

    private void addAnnotationVisibilityAttribute(Host host, attribute_info attribute, ClassFile coffiClass, Collection references)
    {
        VisibilityAnnotationTag tag;
        if(attribute instanceof RuntimeVisibleAnnotations_attribute)
        {
            tag = new VisibilityAnnotationTag(0);
            RuntimeVisibleAnnotations_attribute attr = (RuntimeVisibleAnnotations_attribute)attribute;
            addAnnotations(attr.number_of_annotations, attr.annotations, coffiClass, tag, references);
        } else
        {
            tag = new VisibilityAnnotationTag(1);
            RuntimeInvisibleAnnotations_attribute attr = (RuntimeInvisibleAnnotations_attribute)attribute;
            addAnnotations(attr.number_of_annotations, attr.annotations, coffiClass, tag, references);
        }
        host.addTag(tag);
    }

    private void addAnnotationVisibilityParameterAttribute(Host host, attribute_info attribute, ClassFile coffiClass, Collection references)
    {
        VisibilityParameterAnnotationTag tag;
        if(attribute instanceof RuntimeVisibleParameterAnnotations_attribute)
        {
            RuntimeVisibleParameterAnnotations_attribute attr = (RuntimeVisibleParameterAnnotations_attribute)attribute;
            tag = new VisibilityParameterAnnotationTag(attr.num_parameters, 0);
            for(int i = 0; i < attr.num_parameters; i++)
            {
                parameter_annotation pAnnot = attr.parameter_annotations[i];
                VisibilityAnnotationTag vTag = new VisibilityAnnotationTag(0);
                addAnnotations(pAnnot.num_annotations, pAnnot.annotations, coffiClass, vTag, references);
                tag.addVisibilityAnnotation(vTag);
            }

        } else
        {
            RuntimeInvisibleParameterAnnotations_attribute attr = (RuntimeInvisibleParameterAnnotations_attribute)attribute;
            tag = new VisibilityParameterAnnotationTag(attr.num_parameters, 1);
            for(int i = 0; i < attr.num_parameters; i++)
            {
                parameter_annotation pAnnot = attr.parameter_annotations[i];
                VisibilityAnnotationTag vTag = new VisibilityAnnotationTag(1);
                addAnnotations(pAnnot.num_annotations, pAnnot.annotations, coffiClass, vTag, references);
                tag.addVisibilityAnnotation(vTag);
            }

        }
        host.addTag(tag);
    }

    private void addAnnotations(int numAnnots, annotation annotations[], ClassFile coffiClass, VisibilityAnnotationTag tag, Collection references)
    {
        for(int i = 0; i < numAnnots; i++)
        {
            annotation annot = annotations[i];
            String annotType = ((CONSTANT_Utf8_info)coffiClass.constant_pool[annot.type_index]).convert();
            String ref = annotType.substring(1, annotType.length() - 1);
            ref = ref.replace('/', '.');
            references.add(RefType.v(ref));
            AnnotationTag annotTag = new AnnotationTag(annotType, createElementTags(annot.num_element_value_pairs, coffiClass, annot.element_value_pairs));
            tag.addAnnotation(annotTag);
        }

    }

    private ArrayList createElementTags(int count, ClassFile coffiClass, element_value elems[])
    {
        ArrayList list = new ArrayList();
        for(int j = 0; j < count; j++)
        {
            element_value ev = elems[j];
            char kind = ev.tag;
            String elemName = "default";
            if(ev.name_index != 0)
                elemName = ((CONSTANT_Utf8_info)coffiClass.constant_pool[ev.name_index]).convert();
            if(kind == 'B' || kind == 'C' || kind == 'I' || kind == 'S' || kind == 'Z' || kind == 'D' || kind == 'F' || kind == 'J' || kind == 's')
            {
                constant_element_value cev = (constant_element_value)ev;
                if(kind == 'B' || kind == 'C' || kind == 'I' || kind == 'S' || kind == 'Z')
                {
                    cp_info cval = coffiClass.constant_pool[cev.constant_value_index];
                    int constant_val = (int)((CONSTANT_Integer_info)cval).bytes;
                    AnnotationIntElem elem = new AnnotationIntElem(constant_val, kind, elemName);
                    list.add(elem);
                    continue;
                }
                if(kind == 'D')
                {
                    cp_info cval = coffiClass.constant_pool[cev.constant_value_index];
                    double constant_val = ((CONSTANT_Double_info)cval).convert();
                    AnnotationDoubleElem elem = new AnnotationDoubleElem(constant_val, kind, elemName);
                    list.add(elem);
                    continue;
                }
                if(kind == 'F')
                {
                    cp_info cval = coffiClass.constant_pool[cev.constant_value_index];
                    float constant_val = ((CONSTANT_Float_info)cval).convert();
                    AnnotationFloatElem elem = new AnnotationFloatElem(constant_val, kind, elemName);
                    list.add(elem);
                    continue;
                }
                if(kind == 'J')
                {
                    cp_info cval = coffiClass.constant_pool[cev.constant_value_index];
                    CONSTANT_Long_info lcval = (CONSTANT_Long_info)cval;
                    long constant_val = (lcval.high << 32) + lcval.low;
                    AnnotationLongElem elem = new AnnotationLongElem(constant_val, kind, elemName);
                    list.add(elem);
                    continue;
                }
                if(kind == 's')
                {
                    cp_info cval = coffiClass.constant_pool[cev.constant_value_index];
                    String constant_val = ((CONSTANT_Utf8_info)cval).convert();
                    AnnotationStringElem elem = new AnnotationStringElem(constant_val, kind, elemName);
                    list.add(elem);
                }
                continue;
            }
            if(kind == 'e')
            {
                enum_constant_element_value ecev = (enum_constant_element_value)ev;
                cp_info type_val = coffiClass.constant_pool[ecev.type_name_index];
                String type_name = ((CONSTANT_Utf8_info)type_val).convert();
                cp_info name_val = coffiClass.constant_pool[ecev.constant_name_index];
                String constant_name = ((CONSTANT_Utf8_info)name_val).convert();
                AnnotationEnumElem elem = new AnnotationEnumElem(type_name, constant_name, kind, elemName);
                list.add(elem);
                continue;
            }
            if(kind == 'c')
            {
                class_element_value cev = (class_element_value)ev;
                cp_info cval = coffiClass.constant_pool[cev.class_info_index];
                CONSTANT_Utf8_info sval = (CONSTANT_Utf8_info)cval;
                String desc = sval.convert();
                AnnotationClassElem elem = new AnnotationClassElem(desc, kind, elemName);
                list.add(elem);
                continue;
            }
            if(kind == '[')
            {
                array_element_value aev = (array_element_value)ev;
                int num_vals = aev.num_values;
                ArrayList elemVals = createElementTags(num_vals, coffiClass, aev.values);
                AnnotationArrayElem elem = new AnnotationArrayElem(elemVals, kind, elemName);
                list.add(elem);
                continue;
            }
            if(kind == '@')
            {
                annotation_element_value aev = (annotation_element_value)ev;
                annotation annot = aev.annotation_value;
                String annotType = ((CONSTANT_Utf8_info)coffiClass.constant_pool[annot.type_index]).convert();
                AnnotationTag annotTag = new AnnotationTag(annotType, createElementTags(annot.num_element_value_pairs, coffiClass, annot.element_value_pairs));
                AnnotationAnnotationElem elem = new AnnotationAnnotationElem(annotTag, kind, elemName);
                list.add(elem);
            }
        }

        return list;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/Util);
    private cp_info activeConstantPool[];
    private LocalVariableTable_attribute activeVariableTable;
    private Map nameToIndexToLocal;
    private boolean useFaithfulNaming;
    private final ArrayList conversionTypes = new ArrayList();
    private final Map cache = new HashMap();
    int nextEasyNameIndex;

}
