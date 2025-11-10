// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractJasminClass.java

package soot;

import java.io.File;
import java.io.PrintWriter;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.baf.DoubleWordType;
import soot.jimple.DoubleConstant;
import soot.jimple.FloatConstant;
import soot.jimple.IdentityStmt;
import soot.options.Options;
import soot.tagkit.AnnotationAnnotationElem;
import soot.tagkit.AnnotationArrayElem;
import soot.tagkit.AnnotationBooleanElem;
import soot.tagkit.AnnotationClassElem;
import soot.tagkit.AnnotationDefaultTag;
import soot.tagkit.AnnotationDoubleElem;
import soot.tagkit.AnnotationElem;
import soot.tagkit.AnnotationEnumElem;
import soot.tagkit.AnnotationFloatElem;
import soot.tagkit.AnnotationIntElem;
import soot.tagkit.AnnotationLongElem;
import soot.tagkit.AnnotationStringElem;
import soot.tagkit.AnnotationTag;
import soot.tagkit.Attribute;
import soot.tagkit.Base64;
import soot.tagkit.DeprecatedTag;
import soot.tagkit.DoubleConstantValueTag;
import soot.tagkit.EnclosingMethodTag;
import soot.tagkit.FloatConstantValueTag;
import soot.tagkit.InnerClassAttribute;
import soot.tagkit.InnerClassTag;
import soot.tagkit.IntegerConstantValueTag;
import soot.tagkit.LongConstantValueTag;
import soot.tagkit.SignatureTag;
import soot.tagkit.SourceFileTag;
import soot.tagkit.StringConstantValueTag;
import soot.tagkit.SyntheticTag;
import soot.tagkit.Tag;
import soot.tagkit.VisibilityAnnotationTag;
import soot.tagkit.VisibilityParameterAnnotationTag;
import soot.util.Chain;
import soot.util.StringTools;

// Referenced classes of package soot:
//            LongType, DoubleType, VoidType, Type, 
//            SootClass, SootField, SootMethod, Local, 
//            Unit, SootMethodRef, TypeSwitch, Timers, 
//            Timer, Modifier, Body, IntType, 
//            UnitPatchingChain, ArrayType, RefType, BooleanType, 
//            ByteType, CharType, FloatType, ShortType

public abstract class AbstractJasminClass
{
    private static class SafeVisibilityAnnotationTags
    {

        static VisibilityAnnotationTag get(int kind)
        {
            VisibilityAnnotationTag safeVat = (VisibilityAnnotationTag)safeVats.get(Integer.valueOf(kind));
            if(safeVat == null)
                safeVats.put(Integer.valueOf(kind), safeVat = new VisibilityAnnotationTag(kind));
            return safeVat;
        }

        private static final Map safeVats = new HashMap();


        private SafeVisibilityAnnotationTags()
        {
        }
    }


    public static String slashify(String s)
    {
        return s.replace('.', '/');
    }

    public static int sizeOfType(Type t)
    {
        if((t instanceof DoubleWordType) || (t instanceof LongType) || (t instanceof DoubleType))
            return 2;
        return !(t instanceof VoidType) ? 1 : 0;
    }

    public static int argCountOf(SootMethodRef m)
    {
        int argCount = 0;
        for(Iterator iterator = m.parameterTypes().iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            argCount += sizeOfType(t);
        }

        return argCount;
    }

    public static String jasminDescriptorOf(Type type)
    {
        TypeSwitch sw = new TypeSwitch() {

            public void caseBooleanType(BooleanType t)
            {
                setResult("Z");
            }

            public void caseByteType(ByteType t)
            {
                setResult("B");
            }

            public void caseCharType(CharType t)
            {
                setResult("C");
            }

            public void caseDoubleType(DoubleType t)
            {
                setResult("D");
            }

            public void caseFloatType(FloatType t)
            {
                setResult("F");
            }

            public void caseIntType(IntType t)
            {
                setResult("I");
            }

            public void caseLongType(LongType t)
            {
                setResult("J");
            }

            public void caseShortType(ShortType t)
            {
                setResult("S");
            }

            public void defaultCase(Type t)
            {
                throw new RuntimeException((new StringBuilder()).append("Invalid type: ").append(t).toString());
            }

            public void caseArrayType(ArrayType t)
            {
                StringBuilder buffer = new StringBuilder();
                for(int i = 0; i < t.numDimensions; i++)
                    buffer.append('[');

                buffer.append(AbstractJasminClass.jasminDescriptorOf(t.baseType));
                setResult(buffer.toString());
            }

            public void caseRefType(RefType t)
            {
                setResult((new StringBuilder()).append("L").append(t.getClassName().replace('.', '/')).append(";").toString());
            }

            public void caseVoidType(VoidType t)
            {
                setResult("V");
            }

        }
;
        type.apply(sw);
        return (String)sw.getResult();
    }

    public static String jasminDescriptorOf(SootMethodRef m)
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append('(');
        Type t;
        for(Iterator iterator = m.parameterTypes().iterator(); iterator.hasNext(); buffer.append(jasminDescriptorOf(t)))
            t = (Type)iterator.next();

        buffer.append(')');
        buffer.append(jasminDescriptorOf(m.returnType()));
        return buffer.toString();
    }

    protected void emit(String s)
    {
        okayEmit(s);
    }

    protected void okayEmit(String s)
    {
        if(isEmittingMethodCode && !s.endsWith(":"))
            code.add((new StringBuilder()).append("    ").append(s).toString());
        else
            code.add(s);
    }

    private String getVisibilityAnnotationAttr(VisibilityAnnotationTag tag)
    {
        if(tag == null)
            return "";
        StringBuilder sb = new StringBuilder();
        switch(tag.getVisibility())
        {
        case 0: // '\0'
            sb.append(".runtime_visible_annotation\n");
            break;

        case 1: // '\001'
            sb.append(".runtime_invisible_annotation\n");
            break;

        default:
            return "";
        }
        if(tag.hasAnnotations())
        {
            for(Iterator iterator = tag.getAnnotations().iterator(); iterator.hasNext(); sb.append(".end .annotation\n"))
            {
                AnnotationTag annot = (AnnotationTag)iterator.next();
                sb.append(".annotation ");
                sb.append(StringTools.getQuotedStringOf(annot.getType())).append('\n');
                AnnotationElem ae;
                for(Iterator iterator1 = annot.getElems().iterator(); iterator1.hasNext(); sb.append(getElemAttr(ae)))
                    ae = (AnnotationElem)iterator1.next();

            }

        }
        sb.append(".end .annotation_attr\n");
        return sb.toString();
    }

    private String getVisibilityParameterAnnotationAttr(VisibilityParameterAnnotationTag tag)
    {
        StringBuilder sb = new StringBuilder();
        sb.append(".param ");
        if(tag.getKind() == 0)
            sb.append(".runtime_visible_annotation\n");
        else
            sb.append(".runtime_invisible_annotation\n");
        ArrayList vis_list = tag.getVisibilityAnnotations();
        if(vis_list != null)
        {
            VisibilityAnnotationTag safeVat;
            for(Iterator iterator = vis_list.iterator(); iterator.hasNext(); sb.append(getVisibilityAnnotationAttr(safeVat)))
            {
                VisibilityAnnotationTag vat = (VisibilityAnnotationTag)iterator.next();
                safeVat = vat != null ? vat : SafeVisibilityAnnotationTags.get(tag.getKind());
            }

        }
        sb.append(".end .param\n");
        return sb.toString();
    }

    private String getElemAttr(AnnotationElem elem)
    {
        StringBuilder result = new StringBuilder(".elem ");
        switch(elem.getKind())
        {
        case 90: // 'Z'
            result.append(".bool_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            if(elem instanceof AnnotationIntElem)
                result.append(((AnnotationIntElem)elem).getValue());
            else
                result.append(((AnnotationBooleanElem)elem).getValue() ? 1 : 0);
            result.append('\n');
            break;

        case 83: // 'S'
            result.append(".short_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(((AnnotationIntElem)elem).getValue());
            result.append('\n');
            break;

        case 66: // 'B'
            result.append(".byte_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(((AnnotationIntElem)elem).getValue());
            result.append('\n');
            break;

        case 67: // 'C'
            result.append(".char_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(((AnnotationIntElem)elem).getValue());
            result.append('\n');
            break;

        case 73: // 'I'
            result.append(".int_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(((AnnotationIntElem)elem).getValue());
            result.append('\n');
            break;

        case 74: // 'J'
            result.append(".long_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(((AnnotationLongElem)elem).getValue());
            result.append('\n');
            break;

        case 70: // 'F'
            result.append(".float_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(((AnnotationFloatElem)elem).getValue());
            result.append('\n');
            break;

        case 68: // 'D'
            result.append(".doub_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(((AnnotationDoubleElem)elem).getValue());
            result.append('\n');
            break;

        case 115: // 's'
            result.append(".str_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(StringTools.getQuotedStringOf(((AnnotationStringElem)elem).getValue()));
            result.append('\n');
            break;

        case 101: // 'e'
            result.append(".enum_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(StringTools.getQuotedStringOf(((AnnotationEnumElem)elem).getTypeName()));
            result.append(' ');
            result.append(StringTools.getQuotedStringOf(((AnnotationEnumElem)elem).getConstantName()));
            result.append('\n');
            break;

        case 99: // 'c'
            result.append(".cls_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append(StringTools.getQuotedStringOf(((AnnotationClassElem)elem).getDesc()));
            result.append('\n');
            break;

        case 91: // '['
            result.append(".arr_kind ");
            result.append('"').append(elem.getName()).append("\" ");
            result.append('\n');
            AnnotationArrayElem arrayElem = (AnnotationArrayElem)elem;
            for(int i = 0; i < arrayElem.getNumValues(); i++)
                result.append(getElemAttr(arrayElem.getValueAt(i)));

            result.append(".end .arr_elem\n");
            break;

        case 64: // '@'
            result.append(".ann_kind ");
            result.append('"').append(elem.getName()).append("\"\n");
            AnnotationTag annot = ((AnnotationAnnotationElem)elem).getValue();
            result.append(".annotation ");
            result.append(StringTools.getQuotedStringOf(annot.getType())).append('\n');
            AnnotationElem ae;
            for(Iterator iterator = annot.getElems().iterator(); iterator.hasNext(); result.append(getElemAttr(ae)))
                ae = (AnnotationElem)iterator.next();

            result.append(".end .annotation\n");
            result.append(".end .annot_elem\n");
            break;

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
            throw new RuntimeException((new StringBuilder()).append("Unknown Elem Attr Kind: ").append(elem.getKind()).toString());
        }
        return result.toString();
    }

    public AbstractJasminClass(SootClass sootClass)
    {
        currentStackHeight = 0;
        maxStackHeight = 0;
        blockToStackHeight = new HashMap();
        blockToLogicalStackHeight = new HashMap();
        if(Options.v().time())
            Timers.v().buildJasminTimer.start();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(sootClass.getName()).append("] Constructing baf.JasminClass...").toString());
        code = new LinkedList();
        int modifiers = sootClass.getModifiers();
        if(!Options.v().no_output_source_file_attribute())
        {
            SourceFileTag tag = (SourceFileTag)sootClass.getTag("SourceFileTag");
            if(tag != null)
            {
                String srcName = tag.getSourceFile();
                if(File.separatorChar == '\\')
                    srcName = srcName.replace('\\', '/');
                srcName = StringTools.getEscapedStringOf(srcName);
                if(!Options.v().android_jars().isEmpty() && !srcName.isEmpty() && Character.isDigit(srcName.charAt(0)))
                    srcName = (new StringBuilder()).append("n_").append(srcName).toString();
                srcName = srcName.replace(" ", "-");
                srcName = srcName.replace("\"", "");
                if(!srcName.isEmpty())
                    emit((new StringBuilder()).append(".source ").append(srcName).toString());
            }
        }
        if(Modifier.isInterface(modifiers))
        {
            modifiers -= 512;
            emit((new StringBuilder()).append(".interface ").append(Modifier.toString(modifiers)).append(" ").append(slashify(sootClass.getName())).toString());
        } else
        {
            emit((new StringBuilder()).append(".class ").append(Modifier.toString(modifiers)).append(" ").append(slashify(sootClass.getName())).toString());
        }
        if(sootClass.hasSuperclass())
            emit((new StringBuilder()).append(".super ").append(slashify(sootClass.getSuperclass().getName())).toString());
        else
            emit(".no_super");
        emit("");
        SootClass inter;
        for(Iterator iterator = sootClass.getInterfaces().iterator(); iterator.hasNext(); emit((new StringBuilder()).append(".implements ").append(slashify(inter.getName())).toString()))
            inter = (SootClass)iterator.next();

        InnerClassAttribute ica = sootClass.getTags().iterator();
        do
        {
            if(!ica.hasNext())
                break;
            Tag tag = (Tag)ica.next();
            if(tag instanceof Attribute)
                emit((new StringBuilder()).append(".class_attribute ").append(tag.getName()).append(" \"").append(String.valueOf(Base64.encode(((Attribute)tag).getValue()))).append("\"").toString());
        } while(true);
        if(sootClass.hasTag("SyntheticTag") || Modifier.isSynthetic(sootClass.getModifiers()))
            emit(".synthetic\n");
        if(!Options.v().no_output_inner_classes_attribute())
        {
            ica = (InnerClassAttribute)sootClass.getTag("InnerClassAttribute");
            if(ica != null)
            {
                List specs = ica.getSpecs();
                if(!specs.isEmpty())
                {
                    emit(".inner_class_attr ");
                    StringBuilder str;
                    for(Iterator iterator2 = specs.iterator(); iterator2.hasNext(); emit(str.toString()))
                    {
                        InnerClassTag ict = (InnerClassTag)iterator2.next();
                        str = new StringBuilder(".inner_class_spec_attr ");
                        str.append('"').append(ict.getInnerClass()).append("\" ");
                        str.append('"').append(ict.getOuterClass()).append("\" ");
                        str.append('"').append(ict.getShortName()).append("\" ");
                        str.append(Modifier.toString(ict.getAccessFlags()));
                        str.append(" .end .inner_class_spec_attr");
                    }

                    emit(".end .inner_class_attr\n");
                }
            }
        }
        EnclosingMethodTag eMethTag = (EnclosingMethodTag)sootClass.getTag("EnclosingMethodTag");
        if(eMethTag != null)
        {
            StringBuilder encMeth = new StringBuilder(".enclosing_method_attr ");
            encMeth.append('"').append(eMethTag.getEnclosingClass()).append("\" ");
            encMeth.append('"').append(eMethTag.getEnclosingMethod()).append("\" ");
            encMeth.append('"').append(eMethTag.getEnclosingMethodSig()).append("\"\n");
            emit(encMeth.toString());
        }
        if(sootClass.hasTag("DeprecatedTag"))
            emit(".deprecated\n");
        SignatureTag sigTag = (SignatureTag)sootClass.getTag("SignatureTag");
        if(sigTag != null)
            emit((new StringBuilder()).append(".signature_attr \"").append(sigTag.getSignature()).append("\"\n").toString());
        sigTag = sootClass.getTags().iterator();
        do
        {
            if(!sigTag.hasNext())
                break;
            Tag t = (Tag)sigTag.next();
            if("VisibilityAnnotationTag".equals(t.getName()))
                emit(getVisibilityAnnotationAttr((VisibilityAnnotationTag)t));
        } while(true);
        for(Iterator iterator1 = sootClass.getFields().iterator(); iterator1.hasNext();)
        {
            SootField field = (SootField)iterator1.next();
            StringBuilder fieldString = new StringBuilder();
            fieldString.append(".field ").append(Modifier.toString(field.getModifiers()));
            fieldString.append(" \"").append(field.getName()).append("\" ");
            fieldString.append(jasminDescriptorOf(field.getType()));
            SignatureTag sigTag = field.getTags().iterator();
label0:
            do
            {
                if(!sigTag.hasNext())
                    break;
                Tag t = (Tag)sigTag.next();
                String s = t.getName();
                byte byte0 = -1;
                switch(s.hashCode())
                {
                case -1381833090: 
                    if(s.equals("StringConstantValueTag"))
                        byte0 = 0;
                    break;

                case 897661291: 
                    if(s.equals("IntegerConstantValueTag"))
                        byte0 = 1;
                    break;

                case -890200343: 
                    if(s.equals("LongConstantValueTag"))
                        byte0 = 2;
                    break;

                case 1312183945: 
                    if(s.equals("FloatConstantValueTag"))
                        byte0 = 3;
                    break;

                case 2039841342: 
                    if(s.equals("DoubleConstantValueTag"))
                        byte0 = 4;
                    break;
                }
                switch(byte0)
                {
                default:
                    break;

                case 0: // '\0'
                    fieldString.append(" = ");
                    fieldString.append(StringTools.getQuotedStringOf(((StringConstantValueTag)t).getStringValue()));
                    break label0;

                case 1: // '\001'
                    fieldString.append(" = ");
                    fieldString.append(((IntegerConstantValueTag)t).getIntValue());
                    break label0;

                case 2: // '\002'
                    fieldString.append(" = ");
                    fieldString.append(((LongConstantValueTag)t).getLongValue());
                    break label0;

                case 3: // '\003'
                    fieldString.append(" = ");
                    fieldString.append(floatToString(((FloatConstantValueTag)t).getFloatValue()));
                    break label0;

                case 4: // '\004'
                    fieldString.append(" = ");
                    fieldString.append(doubleToString(((DoubleConstantValueTag)t).getDoubleValue()));
                    break label0;
                }
            } while(true);
            if(field.hasTag("SyntheticTag") || Modifier.isSynthetic(field.getModifiers()))
                fieldString.append(" .synthetic");
            fieldString.append('\n');
            if(field.hasTag("DeprecatedTag"))
                fieldString.append(".deprecated\n");
            sigTag = (SignatureTag)field.getTag("SignatureTag");
            if(sigTag != null)
            {
                fieldString.append(".signature_attr ");
                fieldString.append('"').append(sigTag.getSignature()).append("\"\n");
            }
            sigTag = field.getTags().iterator();
            do
            {
                if(!sigTag.hasNext())
                    break;
                Tag t = (Tag)sigTag.next();
                if("VisibilityAnnotationTag".equals(t.getName()))
                    fieldString.append(getVisibilityAnnotationAttr((VisibilityAnnotationTag)t));
            } while(true);
            emit(fieldString.toString());
            sigTag = field.getTags().iterator();
            while(sigTag.hasNext()) 
            {
                Tag tag = (Tag)sigTag.next();
                if(tag instanceof Attribute)
                    emit((new StringBuilder()).append(".field_attribute ").append(tag.getName()).append(" \"").append(String.valueOf(Base64.encode(((Attribute)tag).getValue()))).append("\"").toString());
            }
        }

        if(sootClass.getFieldCount() != 0)
            emit("");
        for(Iterator methodIt = sootClass.methodIterator(); methodIt.hasNext(); emit(""))
        {
            SootMethod next = (SootMethod)methodIt.next();
            emitMethod(next);
        }

        if(Options.v().time())
            Timers.v().buildJasminTimer.end();
    }

    protected void assignColorsToLocals(Body body)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Assigning colors to locals...").toString());
        if(Options.v().time())
            Timers.v().packTimer.start();
        localToGroup = new HashMap(body.getLocalCount() * 2 + 1, 0.7F);
        groupToColorCount = new HashMap(body.getLocalCount() * 2 + 1, 0.7F);
        localToColor = new HashMap(body.getLocalCount() * 2 + 1, 0.7F);
        Object g;
        for(Iterator iterator = body.getLocals().iterator(); iterator.hasNext(); groupToColorCount.putIfAbsent(g, Integer.valueOf(0)))
        {
            Local l = (Local)iterator.next();
            g = sizeOfType(l.getType()) != 1 ? ((Object) (LongType.v())) : ((Object) (IntType.v()));
            localToGroup.put(l, g);
        }

        Iterator iterator1 = body.getUnits().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit s = (Unit)iterator1.next();
            if(s instanceof IdentityStmt)
            {
                Value leftOp = ((IdentityStmt)s).getLeftOp();
                if(leftOp instanceof Local)
                {
                    Local l = (Local)leftOp;
                    Object group = localToGroup.get(l);
                    int count = ((Integer)groupToColorCount.get(group)).intValue();
                    localToColor.put(l, Integer.valueOf(count));
                    groupToColorCount.put(group, Integer.valueOf(count + 1));
                }
            }
        } while(true);
    }

    protected void emitMethod(SootMethod method)
    {
        if(method.isPhantom())
            return;
        emit((new StringBuilder()).append(".method ").append(Modifier.toString(method.getModifiers())).append(" ").append(method.getName()).append(jasminDescriptorOf(method.makeRef())).toString());
        SootClass exceptClass;
        for(Iterator iterator = method.getExceptions().iterator(); iterator.hasNext(); emit((new StringBuilder()).append(".throws ").append(exceptClass.getName()).toString()))
            exceptClass = (SootClass)iterator.next();

        if(method.hasTag("SyntheticTag") || Modifier.isSynthetic(method.getModifiers()))
            emit(".synthetic");
        if(method.hasTag("DeprecatedTag"))
            emit(".deprecated");
        SignatureTag sigTag = (SignatureTag)method.getTag("SignatureTag");
        if(sigTag != null)
            emit((new StringBuilder()).append(".signature_attr \"").append(sigTag.getSignature()).append("\"").toString());
        AnnotationDefaultTag annotDefTag = (AnnotationDefaultTag)method.getTag("AnnotationDefaultTag");
        if(annotDefTag != null)
            emit((new StringBuilder()).append(".annotation_default ").append(getElemAttr(annotDefTag.getDefaultVal())).append(".end .annotation_default").toString());
        annotDefTag = method.getTags().iterator();
        do
        {
            if(!annotDefTag.hasNext())
                break;
            Tag t = (Tag)annotDefTag.next();
            String name = t.getName();
            if("VisibilityAnnotationTag".equals(name))
                emit(getVisibilityAnnotationAttr((VisibilityAnnotationTag)t));
            else
            if("VisibilityParameterAnnotationTag".equals(name))
                emit(getVisibilityParameterAnnotationAttr((VisibilityParameterAnnotationTag)t));
        } while(true);
        if(method.isConcrete())
        {
            if(!method.hasActiveBody())
                throw new RuntimeException((new StringBuilder()).append("method: ").append(method.getName()).append(" has no active body!").toString());
            emitMethodBody(method);
        }
        emit(".end method");
        annotDefTag = method.getTags().iterator();
        do
        {
            if(!annotDefTag.hasNext())
                break;
            Tag tag = (Tag)annotDefTag.next();
            if(tag instanceof Attribute)
                emit((new StringBuilder()).append(".method_attribute ").append(tag.getName()).append(" \"").append(String.valueOf(Base64.encode(tag.getValue()))).append("\"").toString());
        } while(true);
    }

    protected abstract void emitMethodBody(SootMethod sootmethod);

    public void print(PrintWriter out)
    {
        String s;
        for(Iterator iterator = code.iterator(); iterator.hasNext(); out.println(s))
            s = (String)iterator.next();

    }

    protected String doubleToString(DoubleConstant v)
    {
        String s = v.toString();
        String s1 = s;
        byte byte0 = -1;
        switch(s1.hashCode())
        {
        case 1401420651: 
            if(s1.equals("#Infinity"))
                byte0 = 0;
            break;

        case -2076260174: 
            if(s1.equals("#-Infinity"))
                byte0 = 1;
            break;

        case 1120728: 
            if(s1.equals("#NaN"))
                byte0 = 2;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            return "+DoubleInfinity";

        case 1: // '\001'
            return "-DoubleInfinity";

        case 2: // '\002'
            return "+DoubleNaN";
        }
        return s;
    }

    protected String doubleToString(double d)
    {
        String s = Double.toString(d);
        String s1 = s;
        byte byte0 = -1;
        switch(s1.hashCode())
        {
        case 78043: 
            if(s1.equals("NaN"))
                byte0 = 0;
            break;

        case 237817416: 
            if(s1.equals("Infinity"))
                byte0 = 1;
            break;

        case 506745205: 
            if(s1.equals("-Infinity"))
                byte0 = 2;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            return "+DoubleNaN";

        case 1: // '\001'
            return "+DoubleInfinity";

        case 2: // '\002'
            return "-DoubleInfinity";
        }
        return s;
    }

    protected String floatToString(FloatConstant v)
    {
        String s = v.toString();
        String s1 = s;
        byte byte0 = -1;
        switch(s1.hashCode())
        {
        case 494367291: 
            if(s1.equals("#InfinityF"))
                byte0 = 0;
            break;

        case 60444116: 
            if(s1.equals("#-InfinityF"))
                byte0 = 1;
            break;

        case 34742638: 
            if(s1.equals("#NaNF"))
                byte0 = 2;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            return "+FloatInfinity";

        case 1: // '\001'
            return "-FloatInfinity";

        case 2: // '\002'
            return "+FloatNaN";
        }
        return s;
    }

    protected String floatToString(float d)
    {
        String s = Float.toString(d);
        String s1 = s;
        byte byte0 = -1;
        switch(s1.hashCode())
        {
        case 78043: 
            if(s1.equals("NaN"))
                byte0 = 0;
            break;

        case 237817416: 
            if(s1.equals("Infinity"))
                byte0 = 1;
            break;

        case 506745205: 
            if(s1.equals("-Infinity"))
                byte0 = 2;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            return "+FloatNaN";

        case 1: // '\001'
            return "+FloatInfinity";

        case 2: // '\002'
            return "-FloatInfinity";
        }
        return s;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/AbstractJasminClass);
    protected Map unitToLabel;
    protected Map localToSlot;
    protected Map subroutineToReturnAddressSlot;
    protected List code;
    protected boolean isEmittingMethodCode;
    protected int labelCount;
    protected boolean isNextGotoAJsr;
    protected int returnAddressSlot;
    protected int currentStackHeight;
    protected int maxStackHeight;
    protected Map localToGroup;
    protected Map groupToColorCount;
    protected Map localToColor;
    protected Map blockToStackHeight;
    protected Map blockToLogicalStackHeight;

}
