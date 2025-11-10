// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Attributes.java

package soot.JastAddJ;

import java.io.*;
import java.util.ArrayList;

// Referenced classes of package soot.JastAddJ:
//            BytecodeParser, ElementConstantValue, VarAccess, TypeDescriptor, 
//            ElementAnnotationValue, List, ElementArrayValue, FieldDescriptor, 
//            ElementValuePair, Annotation, Access, CONSTANT_Utf8_Info, 
//            CONSTANT_Info, ElementValue, ClassDecl, MemberClassDecl, 
//            InterfaceDecl, MemberInterfaceDecl, Flags, CONSTANT_Class_Info, 
//            MemberTypeDecl, TypeDecl, Program, Signatures, 
//            Modifiers

public class Attributes
{
    public static class TypeAttributes extends Attributes
    {

        public boolean isInnerClass()
        {
            return isInnerClass;
        }

        protected void processAttribute(String attribute_name, int attribute_length)
        {
            if(attribute_name.equals("InnerClasses"))
                innerClasses();
            else
            if(attribute_name.equals("Signature"))
            {
                int signature_index = p.u2();
                String s = p.getCONSTANT_Utf8_Info(signature_index).string();
                Signatures.ClassSignature classSignature = new Signatures.ClassSignature(s);
                typeDecl = typeDecl.makeGeneric(classSignature);
            } else
            if(attribute_name.equals("RuntimeVisibleAnnotations"))
            {
                int num_annotations = p.u2();
                for(int j = 0; j < num_annotations; j++)
                {
                    Annotation a = readAnnotation();
                    typeDecl.getModifiers().addModifier(a);
                }

            } else
            if(attribute_name.equals("RuntimeInvisibleAnnotations"))
            {
                int num_annotations = p.u2();
                for(int j = 0; j < num_annotations; j++)
                {
                    Annotation a = readAnnotation();
                    typeDecl.getModifiers().addModifier(a);
                }

            } else
            {
                processAttribute(attribute_name, attribute_length);
            }
        }

        protected void innerClasses()
        {
            int number_of_classes;
            int i;
            number_of_classes = this.p.u2();
            i = 0;
_L3:
            if(i >= number_of_classes) goto _L2; else goto _L1
_L1:
            int inner_class_access_flags;
            String inner_class_name;
            String outer_class_name;
            int inner_class_info_index = this.p.u2();
            int outer_class_info_index = this.p.u2();
            int inner_name_index = this.p.u2();
            inner_class_access_flags = this.p.u2();
            if(inner_class_info_index <= 0)
                continue; /* Loop/switch isn't completed */
            CONSTANT_Class_Info inner_class_info = this.p.getCONSTANT_Class_Info(inner_class_info_index);
            inner_class_name = inner_class_info.name();
            String inner_name = inner_class_name.substring(inner_class_name.lastIndexOf("$") + 1);
            if(outer_class_info_index > 0)
            {
                CONSTANT_Class_Info outer_class_info = this.p.getCONSTANT_Class_Info(outer_class_info_index);
                if(inner_class_info == null || outer_class_info == null)
                    System.out.println("Null");
                outer_class_name = outer_class_info.name();
            } else
            {
                outer_class_name = inner_class_name.substring(0, inner_class_name.lastIndexOf("$"));
            }
            if(inner_class_info.name().equals(this.p.classInfo.name()))
            {
                typeDecl.setID(inner_name);
                typeDecl.setModifiers(BytecodeParser.modifiers(inner_class_access_flags & 0x41f));
                if(this.p.outerClassName != null && this.p.outerClassName.equals(outer_class_name))
                {
                    MemberTypeDecl m = null;
                    if(typeDecl instanceof ClassDecl)
                    {
                        m = new MemberClassDecl((ClassDecl)typeDecl);
                        outerTypeDecl.addBodyDecl(m);
                    } else
                    if(typeDecl instanceof InterfaceDecl)
                    {
                        m = new MemberInterfaceDecl((InterfaceDecl)typeDecl);
                        outerTypeDecl.addBodyDecl(m);
                    }
                } else
                {
                    isInnerClass = true;
                }
            }
            if(!outer_class_name.equals(this.p.classInfo.name()))
                continue; /* Loop/switch isn't completed */
            InputStream is = null;
            is = classPath.getInputStream(inner_class_name);
            if(is != null)
            {
                BytecodeParser p = new BytecodeParser(is, this.p.name);
                p.parse(typeDecl, outer_class_name, classPath, (inner_class_access_flags & 8) == 0);
            } else
            {
                this.p.println((new StringBuilder()).append("Error: ClassFile ").append(inner_class_name).append(" not found").toString());
            }
            if(is != null)
            {
                is.close();
                is = null;
            }
            continue; /* Loop/switch isn't completed */
            Error e;
            e;
            if(!e.getMessage().startsWith("Could not find nested type"))
                throw e;
            if(is != null)
            {
                is.close();
                is = null;
            }
            continue; /* Loop/switch isn't completed */
            Exception exception;
            exception;
            if(is != null)
            {
                is.close();
                is = null;
            }
            throw exception;
            FileNotFoundException e;
            e;
            System.out.println((new StringBuilder()).append("Error: ").append(inner_class_name).append(" not found").toString());
            continue; /* Loop/switch isn't completed */
            e;
            throw new RuntimeException(e);
            i++;
              goto _L3
_L2:
        }

        TypeDecl typeDecl;
        TypeDecl outerTypeDecl;
        Program classPath;
        private boolean isInnerClass;

        public TypeAttributes(BytecodeParser p, TypeDecl typeDecl, TypeDecl outerTypeDecl, Program classPath)
        {
            super(p);
            this.typeDecl = typeDecl;
            this.outerTypeDecl = outerTypeDecl;
            this.classPath = classPath;
            attributes();
        }
    }

    public static class MethodAttributes extends Attributes
    {

        protected void processAttribute(String attribute_name, int attribute_length)
        {
            if(attribute_name.equals("Exceptions"))
                parseExceptions();
            else
            if(attribute_name.equals("AnnotationDefault"))
                annotationDefault();
            else
            if(attribute_name.equals("Signature"))
            {
                int signature_index = p.u2();
                String s = p.getCONSTANT_Utf8_Info(signature_index).string();
                methodSignature = new Signatures.MethodSignature(s);
            } else
            if(attribute_name.equals("RuntimeVisibleAnnotations"))
            {
                int num_annotations = p.u2();
                if(annotations == null)
                    annotations = new ArrayList();
                for(int j = 0; j < num_annotations; j++)
                    annotations.add(readAnnotation());

            } else
            if(attribute_name.equals("RuntimeInvisibleAnnotations"))
            {
                int num_annotations = p.u2();
                if(annotations == null)
                    annotations = new ArrayList();
                for(int j = 0; j < num_annotations; j++)
                    annotations.add(readAnnotation());

            } else
            if(attribute_name.equals("RuntimeVisibleParameterAnnotations"))
            {
                int num_parameters = p.u1();
                if(parameterAnnotations == null)
                    parameterAnnotations = new ArrayList[num_parameters];
                for(int i = 0; i < num_parameters; i++)
                {
                    if(parameterAnnotations[i] == null)
                        parameterAnnotations[i] = new ArrayList();
                    int num_annotations = p.u2();
                    for(int j = 0; j < num_annotations; j++)
                        parameterAnnotations[i].add(readAnnotation());

                }

            } else
            if(attribute_name.equals("RuntimeInvisibleParameterAnnotations"))
            {
                int num_parameters = p.u1();
                if(parameterAnnotations == null)
                    parameterAnnotations = new ArrayList[num_parameters];
                for(int i = 0; i < num_parameters; i++)
                {
                    if(parameterAnnotations[i] == null)
                        parameterAnnotations[i] = new ArrayList();
                    int num_annotations = p.u2();
                    for(int j = 0; j < num_annotations; j++)
                        parameterAnnotations[i].add(readAnnotation());

                }

            } else
            {
                processAttribute(attribute_name, attribute_length);
            }
        }

        private void parseExceptions()
        {
            int number_of_exceptions = p.u2();
            exceptionList = new List();
            for(int i = 0; i < number_of_exceptions; i++)
            {
                CONSTANT_Class_Info exception = p.getCONSTANT_Class_Info(p.u2());
                exceptionList.add(exception.access());
            }

        }

        public List exceptionList()
        {
            return exceptionList == null ? new List() : exceptionList;
        }

        public ElementValue elementValue()
        {
            return elementValue;
        }

        private void annotationDefault()
        {
            elementValue = readElementValue();
        }

        protected List exceptionList;
        protected ElementValue elementValue;
        public Signatures.MethodSignature methodSignature;
        public ArrayList annotations;
        public ArrayList parameterAnnotations[];

        public MethodAttributes(BytecodeParser p)
        {
            super(p);
            attributes();
        }
    }

    public static class FieldAttributes extends Attributes
    {

        protected void processAttribute(String attribute_name, int attribute_length)
        {
            if(attribute_name.equals("ConstantValue") && attribute_length == 2)
            {
                int constantvalue_index = p.u2();
                constantValue = p.getCONSTANT_Info(constantvalue_index);
            } else
            if(attribute_name.equals("RuntimeVisibleAnnotations"))
            {
                int num_annotations = p.u2();
                if(annotations == null)
                    annotations = new ArrayList();
                for(int j = 0; j < num_annotations; j++)
                    annotations.add(readAnnotation());

            } else
            if(attribute_name.equals("RuntimeInvisibleAnnotations"))
            {
                int num_annotations = p.u2();
                if(annotations == null)
                    annotations = new ArrayList();
                for(int j = 0; j < num_annotations; j++)
                    annotations.add(readAnnotation());

            } else
            if(attribute_name.equals("Signature"))
            {
                int signature_index = p.u2();
                String s = p.getCONSTANT_Utf8_Info(signature_index).string();
                fieldSignature = new Signatures.FieldSignature(s);
            } else
            {
                processAttribute(attribute_name, attribute_length);
            }
        }

        public CONSTANT_Info constantValue()
        {
            return constantValue;
        }

        protected CONSTANT_Info constantValue;
        public ArrayList annotations;
        public Signatures.FieldSignature fieldSignature;

        public FieldAttributes(BytecodeParser p)
        {
            super(p);
            attributes();
        }
    }


    protected Attributes(BytecodeParser parser)
    {
        p = parser;
        isSynthetic = false;
    }

    protected void processAttribute(String attribute_name, int attribute_length)
    {
        if(attribute_name.equals("Synthetic"))
            isSynthetic = true;
        else
            p.skip(attribute_length);
    }

    protected void attributes()
    {
        int attributes_count = p.u2();
        for(int j = 0; j < attributes_count; j++)
        {
            int attribute_name_index = p.u2();
            int attribute_length = p.u4();
            String attribute_name = p.getCONSTANT_Utf8_Info(attribute_name_index).string();
            processAttribute(attribute_name, attribute_length);
        }

    }

    public boolean isSynthetic()
    {
        return isSynthetic;
    }

    protected ElementValue readElementValue()
    {
        char c = (char)p.u1();
        switch(c)
        {
        case 101: // 'e'
        {
            int type_name_index = p.u2();
            String type_name = p.getCONSTANT_Utf8_Info(type_name_index).string();
            Access typeAccess = p.fromClassName(type_name.substring(1, type_name.length() - 1));
            int const_name_index = p.u2();
            String const_name = p.getCONSTANT_Utf8_Info(const_name_index).string();
            return new ElementConstantValue(typeAccess.qualifiesAccess(new VarAccess(const_name)));
        }

        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 70: // 'F'
        case 73: // 'I'
        case 74: // 'J'
        case 83: // 'S'
        case 90: // 'Z'
        case 115: // 's'
        {
            int const_value_index = p.u2();
            Expr e = p.getCONSTANT_Info(const_value_index).expr();
            return new ElementConstantValue(e);
        }

        case 99: // 'c'
        {
            int class_info_index = p.u2();
            String descriptor = p.getCONSTANT_Utf8_Info(class_info_index).string();
            Expr e = (new TypeDescriptor(p, descriptor)).type();
            return new ElementConstantValue(e);
        }

        case 64: // '@'
        {
            return new ElementAnnotationValue(readAnnotation());
        }

        case 91: // '['
        {
            int index = p.u2();
            List list = new List();
            for(int i = 0; i < index; i++)
                list.add(readElementValue());

            return new ElementArrayValue(list);
        }

        case 65: // 'A'
        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 76: // 'L'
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
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 100: // 'd'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 110: // 'n'
        case 111: // 'o'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        default:
        {
            throw new Error((new StringBuilder()).append("AnnotationDefault tag ").append(c).append(" not supported").toString());
        }
        }
    }

    protected Annotation readAnnotation()
    {
        Access typeAccess = (new FieldDescriptor(p, "")).type();
        int num_element_value_pairs = p.u2();
        List list = new List();
        for(int i = 0; i < num_element_value_pairs; i++)
        {
            int element_name_index = p.u2();
            String element_name = p.getCONSTANT_Utf8_Info(element_name_index).string();
            ElementValue element_value = readElementValue();
            list.add(new ElementValuePair(element_name, element_value));
        }

        return new Annotation("Annotation", typeAccess, list);
    }

    protected BytecodeParser p;
    protected boolean isSynthetic;
}
