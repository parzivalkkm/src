// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFile.java

package soot.coffi;

import java.io.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Timer;
import soot.Timers;
import soot.options.Options;

// Referenced classes of package soot.coffi:
//            attribute_info, cp_info, CONSTANT_Class_info, CONSTANT_Fieldref_info, 
//            CONSTANT_Methodref_info, CONSTANT_InterfaceMethodref_info, CONSTANT_String_info, CONSTANT_Integer_info, 
//            CONSTANT_Float_info, CONSTANT_Long_info, CONSTANT_Double_info, CONSTANT_NameAndType_info, 
//            CONSTANT_Utf8_info, CONSTANT_MethodHandle_info, CONSTANT_InvokeDynamic_info, SourceFile_attribute, 
//            ConstantValue_attribute, Code_attribute, exception_table_entry, Exception_attribute, 
//            LineNumberTable_attribute, line_number_table_entry, LocalVariableTable_attribute, local_variable_table_entry, 
//            LocalVariableTypeTable_attribute, local_variable_type_table_entry, Synthetic_attribute, Signature_attribute, 
//            Deprecated_attribute, EnclosingMethod_attribute, InnerClasses_attribute, inner_class_entry, 
//            RuntimeVisibleAnnotations_attribute, annotation, RuntimeInvisibleAnnotations_attribute, RuntimeVisibleParameterAnnotations_attribute, 
//            parameter_annotation, RuntimeInvisibleParameterAnnotations_attribute, AnnotationDefault_attribute, BootstrapMethods_attribute, 
//            Generic_attribute, element_value, constant_element_value, enum_constant_element_value, 
//            class_element_value, array_element_value, annotation_element_value, field_info, 
//            method_info, ByteCode, Instruction_Unknown, Instruction, 
//            CONSTANT_Utf8_collector, CFG

public class ClassFile
{

    public ClassFile(String nfn)
    {
        fn = nfn;
    }

    public String toString()
    {
        return constant_pool[this_class].toString(constant_pool);
    }

    public boolean loadClassFile(InputStream is)
    {
        InputStream f = null;
        InputStream classFileStream = is;
        if(Options.v().time())
            Timers.v().readTimer.start();
        try
        {
            DataInputStream classDataStream = new DataInputStream(classFileStream);
            byte data[] = new byte[classDataStream.available()];
            classDataStream.readFully(data);
            f = new ByteArrayInputStream(data);
        }
        catch(IOException e)
        {
            logger.debug(e.getMessage(), e);
        }
        if(Options.v().time())
            Timers.v().readTimer.end();
        DataInputStream d = new DataInputStream(f);
        boolean b = readClass(d);
        try
        {
            classFileStream.close();
            d.close();
            if(f != null)
                f.close();
        }
        catch(IOException e)
        {
            logger.debug((new StringBuilder()).append("IOException with ").append(fn).append(": ").append(e.getMessage()).toString());
            return false;
        }
        return b;
    }

    boolean saveClassFile()
    {
        FileOutputStream f;
        try
        {
            f = new FileOutputStream(fn);
        }
        catch(FileNotFoundException e)
        {
            if(fn.indexOf(".class") >= 0)
            {
                logger.debug((new StringBuilder()).append("Can't find ").append(fn).toString());
                return false;
            }
            fn = (new StringBuilder()).append(fn).append(".class").toString();
            try
            {
                f = new FileOutputStream(fn);
            }
            catch(FileNotFoundException ee)
            {
                logger.debug((new StringBuilder()).append("Can't find ").append(fn).toString());
                return false;
            }
        }
        DataOutputStream d = new DataOutputStream(f);
        boolean b = writeClass(d);
        try
        {
            d.close();
            f.close();
        }
        catch(IOException e)
        {
            logger.debug((new StringBuilder()).append("IOException with ").append(fn).append(": ").append(e.getMessage()).toString());
            return false;
        }
        return b;
    }

    static String access_string(int af, String separator)
    {
        boolean hasone = false;
        String s = "";
        if((af & 1) != 0)
        {
            s = "public";
            hasone = true;
        }
        if((af & 2) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("private").toString();
        }
        if((af & 4) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("protected").toString();
        }
        if((af & 8) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("static").toString();
        }
        if((af & 0x10) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("final").toString();
        }
        if((af & 0x20) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("super").toString();
        }
        if((af & 0x40) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("volatile").toString();
        }
        if((af & 0x80) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("transient").toString();
        }
        if((af & 0x200) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("interface").toString();
        }
        if((af & 0x400) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("abstract").toString();
        }
        if((af & 0x800) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("strict").toString();
        }
        if((af & 0x2000) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("annotation").toString();
        }
        if((af & 0x4000) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("enum").toString();
        }
        if((af & 0x7000) != 0)
        {
            if(hasone)
                s = (new StringBuilder()).append(s).append(separator).toString();
            else
                hasone = true;
            s = (new StringBuilder()).append(s).append("unknown").toString();
        }
        return s;
    }

    public boolean readClass(DataInputStream d)
    {
        try
        {
            magic = (long)d.readInt() & 0xffffffffL;
            if(magic != 0xcafebabeL)
            {
                logger.debug((new StringBuilder()).append("Wrong magic number in ").append(fn).append(": ").append(magic).toString());
                return false;
            }
        }
        catch(IOException e)
        {
            throw new RuntimeException((new StringBuilder()).append("IOException with ").append(fn).append(": ").append(e.getMessage()).toString(), e);
        }
        minor_version = d.readUnsignedShort();
        major_version = d.readUnsignedShort();
        constant_pool_count = d.readUnsignedShort();
        if(!readConstantPool(d))
            return false;
        access_flags = d.readUnsignedShort();
        this_class = d.readUnsignedShort();
        super_class = d.readUnsignedShort();
        interfaces_count = d.readUnsignedShort();
        if(interfaces_count > 0)
        {
            interfaces = new int[interfaces_count];
            for(int j = 0; j < interfaces_count; j++)
                interfaces[j] = d.readUnsignedShort();

        }
        if(Options.v().time())
            Timers.v().fieldTimer.start();
        fields_count = d.readUnsignedShort();
        readFields(d);
        if(Options.v().time())
            Timers.v().fieldTimer.end();
        if(Options.v().time())
            Timers.v().methodTimer.start();
        methods_count = d.readUnsignedShort();
        readMethods(d);
        if(Options.v().time())
            Timers.v().methodTimer.end();
        if(Options.v().time())
            Timers.v().attributeTimer.start();
        attributes_count = d.readUnsignedShort();
        if(attributes_count > 0)
        {
            attributes = new attribute_info[attributes_count];
            readAttributes(d, attributes_count, attributes);
        }
        if(Options.v().time())
            Timers.v().attributeTimer.end();
        return true;
    }

    protected boolean readConstantPool(DataInputStream d)
        throws IOException
    {
        constant_pool = new cp_info[constant_pool_count];
        boolean skipone = false;
        for(int i = 1; i < constant_pool_count; i++)
        {
            if(skipone)
            {
                skipone = false;
                continue;
            }
            byte tag = (byte)d.readUnsignedByte();
            cp_info cp;
            switch(tag)
            {
            case 7: // '\007'
                cp = new CONSTANT_Class_info();
                ((CONSTANT_Class_info)cp).name_index = d.readUnsignedShort();
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Class").toString());
                break;

            case 9: // '\t'
                cp = new CONSTANT_Fieldref_info();
                ((CONSTANT_Fieldref_info)cp).class_index = d.readUnsignedShort();
                ((CONSTANT_Fieldref_info)cp).name_and_type_index = d.readUnsignedShort();
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Fieldref").toString());
                break;

            case 10: // '\n'
                cp = new CONSTANT_Methodref_info();
                ((CONSTANT_Methodref_info)cp).class_index = d.readUnsignedShort();
                ((CONSTANT_Methodref_info)cp).name_and_type_index = d.readUnsignedShort();
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Methodref").toString());
                break;

            case 11: // '\013'
                cp = new CONSTANT_InterfaceMethodref_info();
                ((CONSTANT_InterfaceMethodref_info)cp).class_index = d.readUnsignedShort();
                ((CONSTANT_InterfaceMethodref_info)cp).name_and_type_index = d.readUnsignedShort();
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: MethodHandle").toString());
                break;

            case 8: // '\b'
                cp = new CONSTANT_String_info();
                ((CONSTANT_String_info)cp).string_index = d.readUnsignedShort();
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: String").toString());
                break;

            case 3: // '\003'
                cp = new CONSTANT_Integer_info();
                ((CONSTANT_Integer_info)cp).bytes = d.readInt();
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Integer = ").append(((CONSTANT_Integer_info)cp).bytes).toString());
                break;

            case 4: // '\004'
                cp = new CONSTANT_Float_info();
                ((CONSTANT_Float_info)cp).bytes = d.readInt();
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Float = ").append(((CONSTANT_Float_info)cp).convert()).toString());
                break;

            case 5: // '\005'
                cp = new CONSTANT_Long_info();
                ((CONSTANT_Long_info)cp).high = (long)d.readInt() & 0xffffffffL;
                ((CONSTANT_Long_info)cp).low = (long)d.readInt() & 0xffffffffL;
                if(debug)
                {
                    String temp = cp.toString(constant_pool);
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Long = ").append(temp).toString());
                }
                skipone = true;
                break;

            case 6: // '\006'
                cp = new CONSTANT_Double_info();
                ((CONSTANT_Double_info)cp).high = (long)d.readInt() & 0xffffffffL;
                ((CONSTANT_Double_info)cp).low = (long)d.readInt() & 0xffffffffL;
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Double = ").append(((CONSTANT_Double_info)cp).convert()).toString());
                skipone = true;
                break;

            case 12: // '\f'
                cp = new CONSTANT_NameAndType_info();
                ((CONSTANT_NameAndType_info)cp).name_index = d.readUnsignedShort();
                ((CONSTANT_NameAndType_info)cp).descriptor_index = d.readUnsignedShort();
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Name and Type").toString());
                break;

            case 1: // '\001'
                CONSTANT_Utf8_info cputf8 = new CONSTANT_Utf8_info(d);
                cp = CONSTANT_Utf8_collector.v().add(cputf8);
                if(debug)
                    logger.debug((new StringBuilder()).append("Constant pool[").append(i).append("]: Utf8 = \"").append(cputf8.convert()).append("\"").toString());
                break;

            case 15: // '\017'
                cp = new CONSTANT_MethodHandle_info();
                ((CONSTANT_MethodHandle_info)cp).kind = d.readByte();
                ((CONSTANT_MethodHandle_info)cp).target_index = d.readUnsignedShort();
                break;

            case 18: // '\022'
                cp = new CONSTANT_InvokeDynamic_info();
                ((CONSTANT_InvokeDynamic_info)cp).bootstrap_method_index = d.readUnsignedShort();
                ((CONSTANT_InvokeDynamic_info)cp).name_and_type_index = d.readUnsignedShort();
                break;

            case 2: // '\002'
            case 13: // '\r'
            case 14: // '\016'
            case 16: // '\020'
            case 17: // '\021'
            default:
                logger.debug((new StringBuilder()).append("Unknown tag in constant pool: ").append(tag).append(" at entry ").append(i).toString());
                return false;
            }
            cp.tag = tag;
            constant_pool[i] = cp;
        }

        return true;
    }

    private void readAllBytes(byte dest[], DataInputStream d)
        throws IOException
    {
        int total_len = dest.length;
        int curr_read;
        for(int read_len = 0; read_len < total_len; read_len += curr_read)
        {
            int to_read = total_len - read_len;
            curr_read = d.read(dest, read_len, to_read);
        }

    }

    protected boolean readAttributes(DataInputStream d, int attributes_count, attribute_info ai[])
        throws IOException
    {
        attribute_info a = null;
        for(int i = 0; i < attributes_count; i++)
        {
            int j = d.readUnsignedShort();
            long len = (long)d.readInt() & 0xffffffffL;
            String s = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[j]).convert();
            if(s.compareTo("SourceFile") == 0)
            {
                SourceFile_attribute sa = new SourceFile_attribute();
                sa.sourcefile_index = d.readUnsignedShort();
                a = sa;
            } else
            if(s.compareTo("ConstantValue") == 0)
            {
                ConstantValue_attribute ca = new ConstantValue_attribute();
                ca.constantvalue_index = d.readUnsignedShort();
                a = ca;
            } else
            if(s.compareTo("Code") == 0)
            {
                Code_attribute ca = new Code_attribute();
                ca.max_stack = d.readUnsignedShort();
                ca.max_locals = d.readUnsignedShort();
                ca.code_length = (long)d.readInt() & 0xffffffffL;
                ca.code = new byte[(int)ca.code_length];
                readAllBytes(ca.code, d);
                ca.exception_table_length = d.readUnsignedShort();
                ca.exception_table = new exception_table_entry[ca.exception_table_length];
                for(int k = 0; k < ca.exception_table_length; k++)
                {
                    exception_table_entry e = new exception_table_entry();
                    e.start_pc = d.readUnsignedShort();
                    e.end_pc = d.readUnsignedShort();
                    e.handler_pc = d.readUnsignedShort();
                    e.catch_type = d.readUnsignedShort();
                    ca.exception_table[k] = e;
                }

                ca.attributes_count = d.readUnsignedShort();
                ca.attributes = new attribute_info[ca.attributes_count];
                readAttributes(d, ca.attributes_count, ca.attributes);
                a = ca;
            } else
            if(s.compareTo("Exceptions") == 0)
            {
                Exception_attribute ea = new Exception_attribute();
                ea.number_of_exceptions = d.readUnsignedShort();
                if(ea.number_of_exceptions > 0)
                {
                    ea.exception_index_table = new int[ea.number_of_exceptions];
                    for(int k = 0; k < ea.number_of_exceptions; k++)
                        ea.exception_index_table[k] = d.readUnsignedShort();

                }
                a = ea;
            } else
            if(s.compareTo("LineNumberTable") == 0)
            {
                LineNumberTable_attribute la = new LineNumberTable_attribute();
                la.line_number_table_length = d.readUnsignedShort();
                la.line_number_table = new line_number_table_entry[la.line_number_table_length];
                for(int k = 0; k < la.line_number_table_length; k++)
                {
                    line_number_table_entry e = new line_number_table_entry();
                    e.start_pc = d.readUnsignedShort();
                    e.line_number = d.readUnsignedShort();
                    la.line_number_table[k] = e;
                }

                a = la;
            } else
            if(s.compareTo("LocalVariableTable") == 0)
            {
                LocalVariableTable_attribute la = new LocalVariableTable_attribute();
                la.local_variable_table_length = d.readUnsignedShort();
                la.local_variable_table = new local_variable_table_entry[la.local_variable_table_length];
                for(int k = 0; k < la.local_variable_table_length; k++)
                {
                    local_variable_table_entry e = new local_variable_table_entry();
                    e.start_pc = d.readUnsignedShort();
                    e.length = d.readUnsignedShort();
                    e.name_index = d.readUnsignedShort();
                    e.descriptor_index = d.readUnsignedShort();
                    e.index = d.readUnsignedShort();
                    la.local_variable_table[k] = e;
                }

                a = la;
            } else
            if(s.compareTo("LocalVariableTypeTable") == 0)
            {
                LocalVariableTypeTable_attribute la = new LocalVariableTypeTable_attribute();
                la.local_variable_type_table_length = d.readUnsignedShort();
                la.local_variable_type_table = new local_variable_type_table_entry[la.local_variable_type_table_length];
                for(int k = 0; k < la.local_variable_type_table_length; k++)
                {
                    local_variable_type_table_entry e = new local_variable_type_table_entry();
                    e.start_pc = d.readUnsignedShort();
                    e.length = d.readUnsignedShort();
                    e.name_index = d.readUnsignedShort();
                    e.signature_index = d.readUnsignedShort();
                    e.index = d.readUnsignedShort();
                    la.local_variable_type_table[k] = e;
                }

                a = la;
            } else
            if(s.compareTo("Synthetic") == 0)
            {
                Synthetic_attribute ia = new Synthetic_attribute();
                a = ia;
            } else
            if(s.compareTo("Signature") == 0)
            {
                Signature_attribute ia = new Signature_attribute();
                ia.signature_index = d.readUnsignedShort();
                a = ia;
            } else
            if(s.compareTo("Deprecated") == 0)
            {
                Deprecated_attribute da = new Deprecated_attribute();
                a = da;
            } else
            if(s.compareTo("EnclosingMethod") == 0)
            {
                EnclosingMethod_attribute ea = new EnclosingMethod_attribute();
                ea.class_index = d.readUnsignedShort();
                ea.method_index = d.readUnsignedShort();
                a = ea;
            } else
            if(s.compareTo("InnerClasses") == 0)
            {
                InnerClasses_attribute ia = new InnerClasses_attribute();
                ia.inner_classes_length = d.readUnsignedShort();
                ia.inner_classes = new inner_class_entry[ia.inner_classes_length];
                for(int k = 0; k < ia.inner_classes_length; k++)
                {
                    inner_class_entry e = new inner_class_entry();
                    e.inner_class_index = d.readUnsignedShort();
                    e.outer_class_index = d.readUnsignedShort();
                    e.name_index = d.readUnsignedShort();
                    e.access_flags = d.readUnsignedShort();
                    ia.inner_classes[k] = e;
                }

                a = ia;
            } else
            if(s.compareTo("RuntimeVisibleAnnotations") == 0)
            {
                RuntimeVisibleAnnotations_attribute ra = new RuntimeVisibleAnnotations_attribute();
                ra.number_of_annotations = d.readUnsignedShort();
                ra.annotations = new annotation[ra.number_of_annotations];
                for(int k = 0; k < ra.number_of_annotations; k++)
                {
                    annotation annot = new annotation();
                    annot.type_index = d.readUnsignedShort();
                    annot.num_element_value_pairs = d.readUnsignedShort();
                    annot.element_value_pairs = readElementValues(annot.num_element_value_pairs, d, true, 0);
                    ra.annotations[k] = annot;
                }

                a = ra;
            } else
            if(s.compareTo("RuntimeInvisibleAnnotations") == 0)
            {
                RuntimeInvisibleAnnotations_attribute ra = new RuntimeInvisibleAnnotations_attribute();
                ra.number_of_annotations = d.readUnsignedShort();
                ra.annotations = new annotation[ra.number_of_annotations];
                for(int k = 0; k < ra.number_of_annotations; k++)
                {
                    annotation annot = new annotation();
                    annot.type_index = d.readUnsignedShort();
                    annot.num_element_value_pairs = d.readUnsignedShort();
                    annot.element_value_pairs = readElementValues(annot.num_element_value_pairs, d, true, 0);
                    ra.annotations[k] = annot;
                }

                a = ra;
            } else
            if(s.compareTo("RuntimeVisibleParameterAnnotations") == 0)
            {
                RuntimeVisibleParameterAnnotations_attribute ra = new RuntimeVisibleParameterAnnotations_attribute();
                ra.num_parameters = d.readUnsignedByte();
                ra.parameter_annotations = new parameter_annotation[ra.num_parameters];
                for(int x = 0; x < ra.num_parameters; x++)
                {
                    parameter_annotation pAnnot = new parameter_annotation();
                    pAnnot.num_annotations = d.readUnsignedShort();
                    pAnnot.annotations = new annotation[pAnnot.num_annotations];
                    for(int k = 0; k < pAnnot.num_annotations; k++)
                    {
                        annotation annot = new annotation();
                        annot.type_index = d.readUnsignedShort();
                        annot.num_element_value_pairs = d.readUnsignedShort();
                        annot.element_value_pairs = readElementValues(annot.num_element_value_pairs, d, true, 0);
                        pAnnot.annotations[k] = annot;
                    }

                    ra.parameter_annotations[x] = pAnnot;
                }

                a = ra;
            } else
            if(s.compareTo("RuntimeInvisibleParameterAnnotations") == 0)
            {
                RuntimeInvisibleParameterAnnotations_attribute ra = new RuntimeInvisibleParameterAnnotations_attribute();
                ra.num_parameters = d.readUnsignedByte();
                ra.parameter_annotations = new parameter_annotation[ra.num_parameters];
                for(int x = 0; x < ra.num_parameters; x++)
                {
                    parameter_annotation pAnnot = new parameter_annotation();
                    pAnnot.num_annotations = d.readUnsignedShort();
                    pAnnot.annotations = new annotation[pAnnot.num_annotations];
                    for(int k = 0; k < pAnnot.num_annotations; k++)
                    {
                        annotation annot = new annotation();
                        annot.type_index = d.readUnsignedShort();
                        annot.num_element_value_pairs = d.readUnsignedShort();
                        annot.element_value_pairs = readElementValues(annot.num_element_value_pairs, d, true, 0);
                        pAnnot.annotations[k] = annot;
                    }

                    ra.parameter_annotations[x] = pAnnot;
                }

                a = ra;
            } else
            if(s.compareTo("AnnotationDefault") == 0)
            {
                AnnotationDefault_attribute da = new AnnotationDefault_attribute();
                element_value result[] = readElementValues(1, d, false, 0);
                da.default_value = result[0];
                a = da;
            } else
            if(s.equals("BootstrapMethods"))
            {
                BootstrapMethods_attribute bsma = new BootstrapMethods_attribute();
                int count = d.readUnsignedShort();
                bsma.method_handles = new short[count];
                bsma.arg_indices = new short[count][];
                for(int num = 0; num < count; num++)
                {
                    short index = (short)d.readUnsignedShort();
                    bsma.method_handles[num] = index;
                    int argCount = d.readUnsignedShort();
                    bsma.arg_indices[num] = new short[argCount];
                    for(int numArg = 0; numArg < argCount; numArg++)
                    {
                        short indexArg = (short)d.readUnsignedShort();
                        bsma.arg_indices[num][numArg] = indexArg;
                    }

                }

                if(!$assertionsDisabled && bootstrap_methods_attribute != null)
                    throw new AssertionError("More than one bootstrap methods attribute!");
                a = bootstrap_methods_attribute = bsma;
            } else
            {
                Generic_attribute ga = new Generic_attribute();
                if(len > 0L)
                {
                    ga.info = new byte[(int)len];
                    readAllBytes(ga.info, d);
                }
                a = ga;
            }
            a.attribute_name = j;
            a.attribute_length = len;
            ai[i] = a;
        }

        return true;
    }

    private element_value[] readElementValues(int count, DataInputStream d, boolean needName, int name_index)
        throws IOException
    {
        element_value list[] = new element_value[count];
        for(int x = 0; x < count; x++)
        {
            if(needName)
                name_index = d.readUnsignedShort();
            int tag = d.readUnsignedByte();
            char kind = (char)tag;
            if(kind == 'B' || kind == 'C' || kind == 'D' || kind == 'F' || kind == 'I' || kind == 'J' || kind == 'S' || kind == 'Z' || kind == 's')
            {
                constant_element_value elem = new constant_element_value();
                elem.name_index = name_index;
                elem.tag = kind;
                elem.constant_value_index = d.readUnsignedShort();
                list[x] = elem;
                continue;
            }
            if(kind == 'e')
            {
                enum_constant_element_value elem = new enum_constant_element_value();
                elem.name_index = name_index;
                elem.tag = kind;
                elem.type_name_index = d.readUnsignedShort();
                elem.constant_name_index = d.readUnsignedShort();
                list[x] = elem;
                continue;
            }
            if(kind == 'c')
            {
                class_element_value elem = new class_element_value();
                elem.name_index = name_index;
                elem.tag = kind;
                elem.class_info_index = d.readUnsignedShort();
                list[x] = elem;
                continue;
            }
            if(kind == '[')
            {
                array_element_value elem = new array_element_value();
                elem.name_index = name_index;
                elem.tag = kind;
                elem.num_values = d.readUnsignedShort();
                elem.values = readElementValues(elem.num_values, d, false, name_index);
                list[x] = elem;
                continue;
            }
            if(kind == '@')
            {
                annotation_element_value elem = new annotation_element_value();
                elem.name_index = name_index;
                elem.tag = kind;
                annotation annot = new annotation();
                annot.type_index = d.readUnsignedShort();
                annot.num_element_value_pairs = d.readUnsignedShort();
                annot.element_value_pairs = readElementValues(annot.num_element_value_pairs, d, true, 0);
                elem.annotation_value = annot;
                list[x] = elem;
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unknown element value pair kind: ").append(kind).toString());
            }
        }

        return list;
    }

    protected boolean readFields(DataInputStream d)
        throws IOException
    {
        fields = new field_info[fields_count];
        for(int i = 0; i < fields_count; i++)
        {
            field_info fi = new field_info();
            fi.access_flags = d.readUnsignedShort();
            fi.name_index = d.readUnsignedShort();
            fi.descriptor_index = d.readUnsignedShort();
            fi.attributes_count = d.readUnsignedShort();
            if(fi.attributes_count > 0)
            {
                fi.attributes = new attribute_info[fi.attributes_count];
                readAttributes(d, fi.attributes_count, fi.attributes);
            }
            fields[i] = fi;
        }

        return true;
    }

    protected boolean readMethods(DataInputStream d)
        throws IOException
    {
        methods = new method_info[methods_count];
        for(int i = 0; i < methods_count; i++)
        {
            method_info mi = new method_info();
            mi.access_flags = d.readUnsignedShort();
            mi.name_index = d.readUnsignedShort();
            mi.descriptor_index = d.readUnsignedShort();
            mi.attributes_count = d.readUnsignedShort();
            if(mi.attributes_count > 0)
            {
                mi.attributes = new attribute_info[mi.attributes_count];
                readAttributes(d, mi.attributes_count, mi.attributes);
                int j = 0;
                do
                {
                    if(j >= mi.attributes_count)
                        break;
                    if(mi.attributes[j] instanceof Code_attribute)
                    {
                        mi.code_attr = (Code_attribute)mi.attributes[j];
                        break;
                    }
                    j++;
                } while(true);
            }
            methods[i] = mi;
        }

        return true;
    }

    protected boolean writeConstantPool(DataOutputStream dd)
        throws IOException
    {
        boolean skipone = false;
        for(int i = 1; i < constant_pool_count; i++)
        {
            if(skipone)
            {
                skipone = false;
                continue;
            }
            cp_info cp = constant_pool[i];
            dd.writeByte(cp.tag);
            switch(cp.tag)
            {
            case 7: // '\007'
                dd.writeShort(((CONSTANT_Class_info)cp).name_index);
                break;

            case 9: // '\t'
                dd.writeShort(((CONSTANT_Fieldref_info)cp).class_index);
                dd.writeShort(((CONSTANT_Fieldref_info)cp).name_and_type_index);
                break;

            case 10: // '\n'
                dd.writeShort(((CONSTANT_Methodref_info)cp).class_index);
                dd.writeShort(((CONSTANT_Methodref_info)cp).name_and_type_index);
                break;

            case 11: // '\013'
                dd.writeShort(((CONSTANT_InterfaceMethodref_info)cp).class_index);
                dd.writeShort(((CONSTANT_InterfaceMethodref_info)cp).name_and_type_index);
                break;

            case 8: // '\b'
                dd.writeShort(((CONSTANT_String_info)cp).string_index);
                break;

            case 3: // '\003'
                dd.writeInt((int)((CONSTANT_Integer_info)cp).bytes);
                break;

            case 4: // '\004'
                dd.writeInt((int)((CONSTANT_Float_info)cp).bytes);
                break;

            case 5: // '\005'
                dd.writeInt((int)((CONSTANT_Long_info)cp).high);
                dd.writeInt((int)((CONSTANT_Long_info)cp).low);
                skipone = true;
                break;

            case 6: // '\006'
                dd.writeInt((int)((CONSTANT_Double_info)cp).high);
                dd.writeInt((int)((CONSTANT_Double_info)cp).low);
                skipone = true;
                break;

            case 12: // '\f'
                dd.writeShort(((CONSTANT_NameAndType_info)cp).name_index);
                dd.writeShort(((CONSTANT_NameAndType_info)cp).descriptor_index);
                break;

            case 1: // '\001'
                ((CONSTANT_Utf8_info)cp).writeBytes(dd);
                break;

            case 2: // '\002'
            default:
                logger.debug((new StringBuilder()).append("Unknown tag in constant pool: ").append(cp.tag).toString());
                return false;
            }
        }

        return true;
    }

    protected boolean writeAttributes(DataOutputStream dd, int attributes_count, attribute_info ai[])
        throws IOException
    {
        attribute_info a = null;
        for(int i = 0; i < attributes_count; i++)
        {
            a = ai[i];
            dd.writeShort(a.attribute_name);
            dd.writeInt((int)a.attribute_length);
            if(a instanceof SourceFile_attribute)
            {
                SourceFile_attribute sa = (SourceFile_attribute)a;
                dd.writeShort(sa.sourcefile_index);
                continue;
            }
            if(a instanceof ConstantValue_attribute)
            {
                ConstantValue_attribute ca = (ConstantValue_attribute)a;
                dd.writeShort(ca.constantvalue_index);
                continue;
            }
            if(a instanceof Code_attribute)
            {
                Code_attribute ca = (Code_attribute)a;
                dd.writeShort(ca.max_stack);
                dd.writeShort(ca.max_locals);
                dd.writeInt((int)ca.code_length);
                dd.write(ca.code, 0, (int)ca.code_length);
                dd.writeShort(ca.exception_table_length);
                for(int k = 0; k < ca.exception_table_length; k++)
                {
                    exception_table_entry e = ca.exception_table[k];
                    dd.writeShort(e.start_pc);
                    dd.writeShort(e.end_pc);
                    dd.writeShort(e.handler_pc);
                    dd.writeShort(e.catch_type);
                }

                dd.writeShort(ca.attributes_count);
                if(ca.attributes_count > 0)
                    writeAttributes(dd, ca.attributes_count, ca.attributes);
                continue;
            }
            if(a instanceof Exception_attribute)
            {
                Exception_attribute ea = (Exception_attribute)a;
                dd.writeShort(ea.number_of_exceptions);
                if(ea.number_of_exceptions <= 0)
                    continue;
                for(int k = 0; k < ea.number_of_exceptions; k++)
                    dd.writeShort(ea.exception_index_table[k]);

                continue;
            }
            if(a instanceof LineNumberTable_attribute)
            {
                LineNumberTable_attribute la = (LineNumberTable_attribute)a;
                dd.writeShort(la.line_number_table_length);
                for(int k = 0; k < la.line_number_table_length; k++)
                {
                    line_number_table_entry e = la.line_number_table[k];
                    dd.writeShort(e.start_pc);
                    dd.writeShort(e.line_number);
                }

                continue;
            }
            if(a instanceof LocalVariableTable_attribute)
            {
                LocalVariableTable_attribute la = (LocalVariableTable_attribute)a;
                dd.writeShort(la.local_variable_table_length);
                for(int k = 0; k < la.local_variable_table_length; k++)
                {
                    local_variable_table_entry e = la.local_variable_table[k];
                    dd.writeShort(e.start_pc);
                    dd.writeShort(e.length);
                    dd.writeShort(e.name_index);
                    dd.writeShort(e.descriptor_index);
                    dd.writeShort(e.index);
                }

                continue;
            }
            logger.debug("Generic/Unknown Attribute in output");
            Generic_attribute ga = (Generic_attribute)a;
            if(ga.attribute_length > 0L)
                dd.write(ga.info, 0, (int)ga.attribute_length);
        }

        return true;
    }

    protected boolean writeFields(DataOutputStream dd)
        throws IOException
    {
        for(int i = 0; i < fields_count; i++)
        {
            field_info fi = fields[i];
            dd.writeShort(fi.access_flags);
            dd.writeShort(fi.name_index);
            dd.writeShort(fi.descriptor_index);
            dd.writeShort(fi.attributes_count);
            if(fi.attributes_count > 0)
                writeAttributes(dd, fi.attributes_count, fi.attributes);
        }

        return true;
    }

    protected boolean writeMethods(DataOutputStream dd)
        throws IOException
    {
        for(int i = 0; i < methods_count; i++)
        {
            method_info mi = methods[i];
            dd.writeShort(mi.access_flags);
            dd.writeShort(mi.name_index);
            dd.writeShort(mi.descriptor_index);
            dd.writeShort(mi.attributes_count);
            if(mi.attributes_count > 0)
                writeAttributes(dd, mi.attributes_count, mi.attributes);
        }

        return true;
    }

    boolean writeClass(DataOutputStream dd)
    {
        try
        {
            dd.writeInt((int)magic);
            dd.writeShort(minor_version);
            dd.writeShort(major_version);
            dd.writeShort(constant_pool_count);
            if(!writeConstantPool(dd))
                return false;
        }
        catch(IOException e)
        {
            logger.debug((new StringBuilder()).append("IOException with ").append(fn).append(": ").append(e.getMessage()).toString());
            return false;
        }
        dd.writeShort(access_flags);
        dd.writeShort(this_class);
        dd.writeShort(super_class);
        dd.writeShort(interfaces_count);
        if(interfaces_count > 0)
        {
            for(int j = 0; j < interfaces_count; j++)
                dd.writeShort(interfaces[j]);

        }
        dd.writeShort(fields_count);
        writeFields(dd);
        dd.writeShort(methods_count);
        writeMethods(dd);
        dd.writeShort(attributes_count);
        if(attributes_count > 0)
            writeAttributes(dd, attributes_count, attributes);
        return true;
    }

    public Instruction parseMethod(method_info m)
    {
        Instruction head = null;
        Instruction tail = null;
        ByteCode bc = new ByteCode();
        Code_attribute ca = m.locate_code_attribute();
        if(ca == null)
            return null;
        for(int j = 0; (long)j < ca.code_length;)
        {
            Instruction inst = bc.disassemble_bytecode(ca.code, j);
            inst.originalIndex = j;
            if(inst instanceof Instruction_Unknown)
            {
                logger.debug((new StringBuilder()).append("Unknown instruction in \"").append(m.toName(constant_pool)).append("\" at offset ").append(j).toString());
                logger.debug((new StringBuilder()).append(" bytecode = ").append(inst.code & 0xff).toString());
            }
            j = inst.nextOffset(j);
            if(head == null)
            {
                head = inst;
            } else
            {
                tail.next = inst;
                inst.prev = tail;
            }
            tail = inst;
        }

        bc.build(head);
        for(int j = 0; j < ca.exception_table_length; j++)
        {
            exception_table_entry e = ca.exception_table[j];
            e.start_inst = bc.locateInst(e.start_pc);
            if((long)e.end_pc == ca.code_length)
                e.end_inst = null;
            else
                e.end_inst = bc.locateInst(e.end_pc);
            e.handler_inst = bc.locateInst(e.handler_pc);
            if(e.handler_inst != null)
                e.handler_inst.labelled = true;
        }

        m.instructions = head;
        attribute_info aattribute_info[] = ca.attributes;
        int i = aattribute_info.length;
        for(int k = 0; k < i; k++)
        {
            attribute_info element = aattribute_info[k];
            if(!(element instanceof LineNumberTable_attribute))
                continue;
            LineNumberTable_attribute lntattr = (LineNumberTable_attribute)element;
            line_number_table_entry aline_number_table_entry[] = lntattr.line_number_table;
            int l = aline_number_table_entry.length;
            for(int i1 = 0; i1 < l; i1++)
            {
                line_number_table_entry element0 = aline_number_table_entry[i1];
                element0.start_inst = bc.locateInst(element0.start_pc);
            }

        }

        return head;
    }

    public void parse()
    {
        for(int i = 0; i < methods_count; i++)
        {
            method_info mi = methods[i];
            mi.instructions = parseMethod(mi);
        }

    }

    int relabel(Instruction i)
    {
        int index = 0;
        for(; i != null; i = i.next)
        {
            i.label = index;
            index = i.nextOffset(index);
        }

        return index;
    }

    byte[] unparseMethod(method_info m)
    {
        m.cfg.reconstructInstructions();
        int codesize = relabel(m.instructions);
        byte bc[] = new byte[codesize];
        Instruction i = m.instructions;
        codesize = 0;
        for(; i != null; i = i.next)
            codesize = i.compile(bc, codesize);

        if(codesize != bc.length)
            logger.warn("code size doesn't match array length!");
        return bc;
    }

    void unparse()
    {
label0:
        for(int i = 0; i < methods_count; i++)
        {
            method_info mi = methods[i];
            Code_attribute ca = mi.locate_code_attribute();
            if(ca == null)
                continue;
            byte bc[] = unparseMethod(mi);
            if(bc == null)
            {
                logger.debug((new StringBuilder()).append("Recompile of ").append(mi.toName(constant_pool)).append(" failed!").toString());
                continue;
            }
            ca.code_length = bc.length;
            ca.code = bc;
            int j = 0;
            do
            {
                if(j >= ca.exception_table_length)
                    continue label0;
                exception_table_entry e = ca.exception_table[j];
                e.start_pc = e.start_inst.label;
                if(e.end_inst != null)
                    e.end_pc = e.end_inst.label;
                else
                    e.end_pc = (int)ca.code_length;
                e.handler_pc = e.handler_inst.label;
                j++;
            } while(true);
        }

    }

    static String parseMethodDesc_return(String s)
    {
        int j = s.lastIndexOf(')');
        if(j >= 0)
            return parseDesc(s.substring(j + 1), ",");
        else
            return parseDesc(s, ",");
    }

    static String parseMethodDesc_params(String s)
    {
        int i = s.indexOf('(');
        if(i >= 0)
        {
            int j = s.indexOf(')', i + 1);
            if(j >= 0)
                return parseDesc(s.substring(i + 1, j), ",");
        }
        return "<parse error>";
    }

    static String parseDesc(String desc, String sep)
    {
        String params = "";
        int arraylevel = 0;
        boolean didone = false;
        int len = desc.length();
        for(int i = 0; i < len; i++)
        {
            char c = desc.charAt(i);
            String param;
            if(c == "B".charAt(0))
                param = "byte";
            else
            if(c == "C".charAt(0))
                param = "char";
            else
            if(c == "D".charAt(0))
                param = "double";
            else
            if(c == "F".charAt(0))
                param = "float";
            else
            if(c == "I".charAt(0))
                param = "int";
            else
            if(c == "J".charAt(0))
                param = "long";
            else
            if(c == "S".charAt(0))
                param = "short";
            else
            if(c == "Z".charAt(0))
                param = "boolean";
            else
            if(c == "V".charAt(0))
            {
                param = "void";
            } else
            {
                if(c == "[".charAt(0))
                {
                    arraylevel++;
                    continue;
                }
                if(c == "L".charAt(0))
                {
                    int j = desc.indexOf(';', i + 1);
                    if(j < 0)
                    {
                        logger.warn((new StringBuilder()).append("Parse error -- can't find a ; in ").append(desc.substring(i + 1)).toString());
                        param = "<error>";
                    } else
                    {
                        if(j - i > 10 && desc.substring(i + 1, i + 11).compareTo("java/lang/") == 0)
                            i += 10;
                        param = desc.substring(i + 1, j);
                        param = param.replace('/', '.');
                        i = j;
                    }
                } else
                {
                    param = "???";
                }
            }
            if(didone)
                params = (new StringBuilder()).append(params).append(sep).toString();
            params = (new StringBuilder()).append(params).append(param).toString();
            for(; arraylevel > 0; arraylevel--)
                params = (new StringBuilder()).append(params).append("[]").toString();

            didone = true;
        }

        return params;
    }

    method_info findMethod(String s)
    {
        for(int i = 0; i < methods_count; i++)
        {
            method_info m = methods[i];
            if(s.equals(m.toName(constant_pool)))
                return m;
        }

        return null;
    }

    void listMethods()
    {
        for(int i = 0; i < methods_count; i++)
            logger.debug((new StringBuilder()).append("").append(methods[i].prototype(constant_pool)).toString());

    }

    void listConstantPool()
    {
        for(int i = 1; i < constant_pool_count; i++)
        {
            cp_info c = constant_pool[i];
            logger.debug((new StringBuilder()).append("[").append(i).append("] ").append(c.typeName()).append("=").append(c.toString(constant_pool)).toString());
            if(constant_pool[i].tag == 5 || constant_pool[i].tag == 6)
                i++;
        }

    }

    void listFields()
    {
        for(int i = 0; i < fields_count; i++)
        {
            field_info fi = fields[i];
            logger.debug((new StringBuilder()).append("").append(fi.prototype(constant_pool)).toString());
            int j = 0;
            do
            {
                if(j >= fi.attributes_count)
                    break;
                CONSTANT_Utf8_info cm = (CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[fi.attributes[j].attribute_name];
                if(cm.convert().compareTo("ConstantValue") == 0)
                {
                    ConstantValue_attribute cva = (ConstantValue_attribute)(ConstantValue_attribute)fi.attributes[j];
                    logger.debug((new StringBuilder()).append(" = ").append(constant_pool[cva.constantvalue_index].toString(constant_pool)).toString());
                    break;
                }
                j++;
            } while(true);
            logger.debug(";");
        }

    }

    void moveMethod(String m, int pos)
    {
        logger.debug((new StringBuilder()).append("Moving ").append(m).append(" to position ").append(pos).append(" of ").append(methods_count).toString());
        for(int i = 0; i < methods_count; i++)
            if(m.compareTo(methods[i].toName(constant_pool)) == 0)
            {
                method_info mthd = methods[i];
                if(i > pos)
                {
                    for(int j = i; j > pos && j > 0; j--)
                        methods[j] = methods[j - 1];

                    methods[pos] = mthd;
                } else
                if(i < pos)
                {
                    for(int j = i; j < pos && j < methods_count - 1; j++)
                        methods[j] = methods[j + 1];

                    methods[pos] = mthd;
                }
                return;
            }

    }

    boolean descendsFrom(ClassFile cf)
    {
        return descendsFrom(cf.toString());
    }

    boolean descendsFrom(String cname)
    {
        cp_info cf = constant_pool[super_class];
        if(cf.toString(constant_pool).compareTo(cname) == 0)
            return true;
        for(int i = 0; i < interfaces_count; i++)
        {
            cf = constant_pool[interfaces[i]];
            if(cf.toString(constant_pool).compareTo(cname) == 0)
                return true;
        }

        return false;
    }

    boolean isSterile()
    {
        return (access_flags & 1) == 0 || (access_flags & 0x10) != 0;
    }

    boolean sameClass(String cfn)
    {
        String s = cfn;
        int i = s.lastIndexOf(".class");
        if(i > 0)
            s = s.substring(0, i);
        return s.compareTo(toString()) == 0;
    }

    String fieldName(int i)
    {
        return fields[i].toName(constant_pool);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/ClassFile);
    static final long MAGIC = 0xcafebabeL;
    static final short ACC_PUBLIC = 1;
    static final short ACC_PRIVATE = 2;
    static final short ACC_PROTECTED = 4;
    static final short ACC_STATIC = 8;
    static final short ACC_FINAL = 16;
    static final short ACC_SUPER = 32;
    static final short ACC_VOLATILE = 64;
    static final short ACC_TRANSIENT = 128;
    static final short ACC_INTERFACE = 512;
    static final short ACC_ABSTRACT = 1024;
    static final short ACC_STRICT = 2048;
    static final short ACC_ANNOTATION = 8192;
    static final short ACC_ENUM = 16384;
    static final short ACC_UNKNOWN = 28672;
    static final String DESC_BYTE = "B";
    static final String DESC_CHAR = "C";
    static final String DESC_DOUBLE = "D";
    static final String DESC_FLOAT = "F";
    static final String DESC_INT = "I";
    static final String DESC_LONG = "J";
    static final String DESC_OBJECT = "L";
    static final String DESC_SHORT = "S";
    static final String DESC_BOOLEAN = "Z";
    static final String DESC_VOID = "V";
    static final String DESC_ARRAY = "[";
    boolean debug;
    String fn;
    long magic;
    int minor_version;
    int major_version;
    public int constant_pool_count;
    public cp_info constant_pool[];
    public int access_flags;
    public int this_class;
    public int super_class;
    public int interfaces_count;
    public int interfaces[];
    public int fields_count;
    public field_info fields[];
    public int methods_count;
    public method_info methods[];
    public int attributes_count;
    public attribute_info attributes[];
    public BootstrapMethods_attribute bootstrap_methods_attribute;
    static final boolean $assertionsDisabled = !soot/coffi/ClassFile.desiredAssertionStatus();

}
