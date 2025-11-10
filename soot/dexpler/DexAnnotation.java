// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexAnnotation.java

package soot.dexpler;

import java.util.*;
import org.jf.dexlib2.AnnotationVisibility;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.iface.value.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.javaToJimple.IInitialResolver;
import soot.tagkit.*;
import soot.toDex.SootToDexUtils;

// Referenced classes of package soot.dexpler:
//            Util, DexType

public class DexAnnotation
{
    class MyAnnotations
    {

        public void add(AnnotationTag a, int visibility)
        {
            annotationList.add(a);
            visibilityList.add(new Integer(visibility));
        }

        public List getAnnotations()
        {
            return annotationList;
        }

        public List getVisibilityList()
        {
            return visibilityList;
        }

        List annotationList;
        List visibilityList;
        final DexAnnotation this$0;

        MyAnnotations()
        {
            this.this$0 = DexAnnotation.this;
            super();
            annotationList = new ArrayList();
            visibilityList = new ArrayList();
        }
    }


    public DexAnnotation(SootClass clazz, soot.javaToJimple.IInitialResolver.Dependencies deps)
    {
        this.clazz = clazz;
        this.deps = deps;
    }

    public void handleClassAnnotation(ClassDef classDef)
    {
        Set aSet = classDef.getAnnotations();
        if(aSet == null || aSet.isEmpty())
            return;
        List tags = handleAnnotation(aSet, classDef.getType());
        if(tags == null)
            return;
        InnerClassAttribute ica = null;
        Iterator iterator = tags.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Tag t = (Tag)iterator.next();
            if(t == null)
                continue;
            if(t instanceof InnerClassTag)
            {
                if(ica == null)
                {
                    ica = (InnerClassAttribute)clazz.getTag("InnerClassAttribute");
                    if(ica == null)
                    {
                        ica = new InnerClassAttribute();
                        clazz.addTag(ica);
                    }
                }
                ica.add((InnerClassTag)t);
                continue;
            }
            if(t instanceof VisibilityAnnotationTag)
            {
                VisibilityAnnotationTag vt = (VisibilityAnnotationTag)t;
                for(Iterator iterator1 = vt.getAnnotations().iterator(); iterator1.hasNext();)
                {
                    AnnotationTag a = (AnnotationTag)iterator1.next();
                    if(a.getType().equals("Ldalvik/annotation/AnnotationDefault;"))
                    {
                        Iterator iterator2 = a.getElems().iterator();
                        while(iterator2.hasNext()) 
                        {
                            AnnotationElem ae = (AnnotationElem)iterator2.next();
                            if(ae instanceof AnnotationAnnotationElem)
                            {
                                AnnotationAnnotationElem aae = (AnnotationAnnotationElem)ae;
                                AnnotationTag at = aae.getValue();
                                Map defaults = new HashMap();
                                AnnotationElem aelem;
                                for(Iterator iterator3 = at.getElems().iterator(); iterator3.hasNext(); defaults.put(aelem.getName(), aelem))
                                    aelem = (AnnotationElem)iterator3.next();

                                Iterator iterator4 = clazz.getMethods().iterator();
                                do
                                {
                                    if(!iterator4.hasNext())
                                        break;
                                    SootMethod sm = (SootMethod)iterator4.next();
                                    String methodName = sm.getName();
                                    if(defaults.containsKey(methodName))
                                    {
                                        AnnotationElem e = (AnnotationElem)defaults.get(methodName);
                                        Type annotationType = getSootType(e);
                                        boolean isCorrectType = false;
                                        if(annotationType == null)
                                            isCorrectType = true;
                                        else
                                        if(annotationType.equals(sm.getReturnType()))
                                            isCorrectType = true;
                                        else
                                        if(annotationType.equals(ARRAY_TYPE) && (sm.getReturnType() instanceof ArrayType))
                                            isCorrectType = true;
                                        if(isCorrectType && sm.getParameterCount() == 0)
                                        {
                                            e.setName("default");
                                            AnnotationDefaultTag d = new AnnotationDefaultTag(e);
                                            sm.addTag(d);
                                            defaults.remove(sm.getName());
                                        }
                                    }
                                } while(true);
                                iterator4 = defaults.entrySet().iterator();
                                while(iterator4.hasNext()) 
                                {
                                    java.util.Map.Entry leftOverEntry = (java.util.Map.Entry)iterator4.next();
                                    SootMethod found = clazz.getMethodByNameUnsafe((String)leftOverEntry.getKey());
                                    AnnotationElem element = (AnnotationElem)leftOverEntry.getValue();
                                    if(found != null)
                                    {
                                        element.setName("default");
                                        AnnotationDefaultTag d = new AnnotationDefaultTag(element);
                                        found.addTag(d);
                                    }
                                }
                            }
                        }
                    }
                }

                if(vt.getVisibility() != 1)
                    clazz.addTag(vt);
                continue;
            }
            clazz.addTag(t);
        } while(true);
    }

    private Type getSootType(AnnotationElem e)
    {
        Type annotationType;
        switch(e.getKind())
        {
        case 91: // '['
            annotationType = ARRAY_TYPE;
            AnnotationArrayElem array = (AnnotationArrayElem)e;
            if(array.getNumValues() <= 0)
                break;
            AnnotationElem firstElement = array.getValueAt(0);
            Type type = getSootType(firstElement);
            if(type == null)
                return null;
            if(type.equals(ARRAY_TYPE))
                return ARRAY_TYPE;
            else
                return ArrayType.v(type, 1);

        case 115: // 's'
            annotationType = RefType.v("java.lang.String");
            break;

        case 99: // 'c'
            annotationType = RefType.v("java.lang.Class");
            break;

        case 101: // 'e'
            AnnotationEnumElem enumElem = (AnnotationEnumElem)e;
            annotationType = Util.getType(enumElem.getTypeName());
            break;

        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 70: // 'F'
        case 73: // 'I'
        case 74: // 'J'
        case 76: // 'L'
        case 83: // 'S'
        case 86: // 'V'
        case 90: // 'Z'
            annotationType = Util.getType(String.valueOf(e.getKind()));
            break;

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
            annotationType = null;
            break;
        }
        return annotationType;
    }

    public void handleFieldAnnotation(Host h, Field f)
    {
        Set aSet = f.getAnnotations();
        if(aSet != null && !aSet.isEmpty())
        {
            List tags = handleAnnotation(aSet, null);
            if(tags != null)
            {
                Iterator iterator = tags.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Tag t = (Tag)iterator.next();
                    if(t != null)
                        h.addTag(t);
                } while(true);
            }
        }
    }

    public void handleMethodAnnotation(Host h, Method method)
    {
        Set aSet = method.getAnnotations();
        if(aSet != null && !aSet.isEmpty())
        {
            List tags = handleAnnotation(aSet, null);
            if(tags != null)
            {
                Iterator iterator = tags.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Tag t = (Tag)iterator.next();
                    if(t != null)
                        h.addTag(t);
                } while(true);
            }
        }
        String parameterNames[] = null;
        int i = 0;
        for(Iterator iterator1 = method.getParameters().iterator(); iterator1.hasNext(); i++)
        {
            MethodParameter p = (MethodParameter)iterator1.next();
            String name = p.getName();
            if(name == null)
                continue;
            if(parameterNames == null)
                parameterNames = new String[method.getParameters().size()];
            parameterNames[i] = name;
        }

        if(parameterNames != null)
            h.addTag(new ParamNamesTag(parameterNames));
        boolean doParam = false;
        List parameters = method.getParameters();
        Iterator iterator2 = parameters.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            MethodParameter p = (MethodParameter)iterator2.next();
            if(p.getAnnotations().size() <= 0)
                continue;
            doParam = true;
            break;
        } while(true);
        if(doParam)
        {
            VisibilityParameterAnnotationTag tag = new VisibilityParameterAnnotationTag(parameters.size(), 0);
            for(Iterator iterator3 = parameters.iterator(); iterator3.hasNext();)
            {
                MethodParameter p = (MethodParameter)iterator3.next();
                List tags = handleAnnotation(p.getAnnotations(), null);
                if(tags == null)
                {
                    tag.addVisibilityAnnotation(null);
                } else
                {
                    VisibilityAnnotationTag paramVat = new VisibilityAnnotationTag(0);
                    tag.addVisibilityAnnotation(paramVat);
                    Iterator iterator4 = tags.iterator();
                    while(iterator4.hasNext()) 
                    {
                        Tag t = (Tag)iterator4.next();
                        if(t != null)
                        {
                            AnnotationTag vat = null;
                            if(!(t instanceof VisibilityAnnotationTag))
                            {
                                if(t instanceof DeprecatedTag)
                                    vat = new AnnotationTag("Ljava/lang/Deprecated;");
                                else
                                if(t instanceof SignatureTag)
                                {
                                    SignatureTag sig = (SignatureTag)t;
                                    ArrayList sigElements = new ArrayList();
                                    String s;
                                    for(Iterator iterator5 = SootToDexUtils.splitSignature(sig.getSignature()).iterator(); iterator5.hasNext(); sigElements.add(new AnnotationStringElem(s, 's', "value")))
                                        s = (String)iterator5.next();

                                    AnnotationElem elem = new AnnotationArrayElem(sigElements, '[', "value");
                                    vat = new AnnotationTag("Ldalvik/annotation/Signature;", Collections.singleton(elem));
                                } else
                                {
                                    throw new RuntimeException((new StringBuilder()).append("error: unhandled tag for parameter annotation in method ").append(h).append(" (").append(t).append(").").toString());
                                }
                            } else
                            {
                                vat = (AnnotationTag)((VisibilityAnnotationTag)t).getAnnotations().get(0);
                            }
                            paramVat.addAnnotation(vat);
                        }
                    }
                }
            }

            if(tag.getVisibilityAnnotations().size() > 0)
                h.addTag(tag);
        }
    }

    private List handleAnnotation(Set annotations, String classType)
    {
        if(annotations == null || annotations.size() == 0)
            return null;
        List tags = new ArrayList();
        VisibilityAnnotationTag vatg[] = new VisibilityAnnotationTag[3];
        Annotation a;
        for(Iterator iterator = annotations.iterator(); iterator.hasNext(); addAnnotation(classType, tags, vatg, a))
            a = (Annotation)iterator.next();

        VisibilityAnnotationTag avisibilityannotationtag[] = vatg;
        int i = avisibilityannotationtag.length;
        for(int j = 0; j < i; j++)
        {
            VisibilityAnnotationTag vat = avisibilityannotationtag[j];
            if(vat != null)
                tags.add(vat);
        }

        return tags;
    }

    protected void addAnnotation(String classType, List tags, VisibilityAnnotationTag vatg[], Annotation a)
    {
        int v = getVisibility(a.getVisibility());
        Tag t = null;
        Type atype = DexType.toSoot(a.getType());
        String atypes = atype.toString();
        int eSize = a.getElements().size();
        String s1 = atypes;
        byte byte0 = -1;
        switch(s1.hashCode())
        {
        case 1260995736: 
            if(s1.equals("dalvik.annotation.AnnotationDefault"))
                byte0 = 0;
            break;

        case 618411558: 
            if(s1.equals("dalvik.annotation.EnclosingClass"))
                byte0 = 1;
            break;

        case -2023695885: 
            if(s1.equals("dalvik.annotation.EnclosingMethod"))
                byte0 = 2;
            break;

        case 1944483580: 
            if(s1.equals("dalvik.annotation.InnerClass"))
                byte0 = 3;
            break;

        case -1757144142: 
            if(s1.equals("dalvik.annotation.MemberClasses"))
                byte0 = 4;
            break;

        case -551984322: 
            if(s1.equals("dalvik.annotation.Signature"))
                byte0 = 5;
            break;

        case 421456263: 
            if(s1.equals("dalvik.annotation.Throws"))
                byte0 = 6;
            break;

        case 1935798791: 
            if(s1.equals("java.lang.Deprecated"))
                byte0 = 7;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
        {
            if(eSize != 1)
                throw new RuntimeException((new StringBuilder()).append("error: expected 1 element for annotation Default. Got ").append(eSize).append(" instead.").toString());
            AnnotationElem anne = (AnnotationElem)getElements(a.getElements()).get(0);
            AnnotationTag adt = new AnnotationTag(a.getType());
            adt.addElem(anne);
            if(vatg[v] == null)
                vatg[v] = new VisibilityAnnotationTag(v);
            vatg[v].addAnnotation(adt);
            break;
        }

        case 1: // '\001'
        {
            if(eSize != 1)
                throw new RuntimeException((new StringBuilder()).append("error: expected 1 element for annotation EnclosingClass. Got ").append(eSize).append(" instead.").toString());
            for(Iterator iterator = a.getElements().iterator(); iterator.hasNext();)
            {
                AnnotationElement elem = (AnnotationElement)iterator.next();
                String outerClass = ((TypeEncodedValue)elem.getValue()).getValue();
                outerClass = Util.dottedClassName(outerClass);
                if(outerClass.equals(clazz.getName()))
                    if(outerClass.contains("$-"))
                        outerClass = outerClass.substring(0, outerClass.indexOf("$-"));
                    else
                    if(outerClass.contains("$"))
                        outerClass = outerClass.substring(0, outerClass.lastIndexOf("$"));
                deps.typesToSignature.add(RefType.v(outerClass));
                clazz.setOuterClass(SootResolver.v().makeClassRef(outerClass));
                if(!$assertionsDisabled && clazz.getOuterClass() == clazz)
                    throw new AssertionError();
            }

            return;
        }

        case 2: // '\002'
        {
            if(eSize == 0)
                return;
            if(eSize != 1)
                throw new RuntimeException((new StringBuilder()).append("error: expected 1 element for annotation EnclosingMethod. Got ").append(eSize).append(" instead.").toString());
            AnnotationStringElem e = (AnnotationStringElem)getElements(a.getElements()).get(0);
            String split1[] = e.getValue().split("\\ \\|");
            if(split1.length < 4)
            {
                logger.debug("Invalid or unsupported dalvik EnclosingMethod annotation value: \"{}\"", e.getValue());
                break;
            }
            String classString = split1[0];
            String methodString = split1[1];
            String parameters = split1[2];
            String returnType = split1[3];
            String methodSigString = (new StringBuilder()).append("(").append(parameters).append(")").append(returnType).toString();
            t = new EnclosingMethodTag(classString, methodString, methodSigString);
            String outerClass = classString.replace("/", ".");
            deps.typesToSignature.add(RefType.v(outerClass));
            clazz.setOuterClass(SootResolver.v().makeClassRef(outerClass));
            if(!$assertionsDisabled && clazz.getOuterClass() == clazz)
                throw new AssertionError();
            break;
        }

        case 3: // '\003'
        {
            int accessFlags = -1;
            String name = null;
            for(Iterator iterator1 = getElements(a.getElements()).iterator(); iterator1.hasNext();)
            {
                AnnotationElem ele = (AnnotationElem)iterator1.next();
                if((ele instanceof AnnotationIntElem) && ele.getName().equals("accessFlags"))
                    accessFlags = ((AnnotationIntElem)ele).getValue();
                else
                if((ele instanceof AnnotationStringElem) && ele.getName().equals("name"))
                    name = ((AnnotationStringElem)ele).getValue();
                else
                    throw new RuntimeException("Unexpected inner class annotation element");
            }

            String outerClass;
            if(clazz.hasOuterClass())
                outerClass = clazz.getOuterClass().getName();
            else
            if(classType.contains("$-"))
            {
                outerClass = classType.substring(0, classType.indexOf("$-"));
                if(Util.isByteCodeClassName(classType))
                    outerClass = (new StringBuilder()).append(outerClass).append(";").toString();
            } else
            if(classType.contains("$"))
            {
                outerClass = (new StringBuilder()).append(classType.substring(0, classType.lastIndexOf("$"))).append(";").toString();
                if(Util.isByteCodeClassName(classType))
                    outerClass = (new StringBuilder()).append(outerClass).append(";").toString();
            } else
            {
                outerClass = null;
            }
            Tag innerTag = new InnerClassTag(DexType.toSootICAT(classType), outerClass != null ? DexType.toSootICAT(outerClass) : null, name, accessFlags);
            tags.add(innerTag);
            if(outerClass != null && !clazz.hasOuterClass())
            {
                String sootOuterClass = Util.dottedClassName(outerClass);
                deps.typesToSignature.add(RefType.v(sootOuterClass));
                clazz.setOuterClass(SootResolver.v().makeClassRef(sootOuterClass));
                if(!$assertionsDisabled && clazz.getOuterClass() == clazz)
                    throw new AssertionError();
            }
            return;
        }

        case 4: // '\004'
        {
            AnnotationArrayElem arre = (AnnotationArrayElem)getElements(a.getElements()).get(0);
            Tag innerTag;
            for(Iterator iterator2 = arre.getValues().iterator(); iterator2.hasNext(); tags.add(innerTag))
            {
                AnnotationElem ae = (AnnotationElem)iterator2.next();
                AnnotationClassElem c = (AnnotationClassElem)ae;
                String innerClass = c.getDesc();
                String outerClass;
                String name;
                if(innerClass.contains("$-"))
                {
                    int i = innerClass.indexOf("$-");
                    outerClass = innerClass.substring(0, i);
                    name = innerClass.substring(i + 2).replaceAll(";$", "");
                } else
                if(innerClass.contains("$"))
                {
                    int i = innerClass.lastIndexOf("$");
                    outerClass = innerClass.substring(0, i);
                    name = innerClass.substring(i + 1).replaceAll(";$", "");
                } else
                {
                    outerClass = null;
                    name = null;
                }
                if(name != null && name.matches("^\\d*$"))
                    name = null;
                int accessFlags = 0;
                innerTag = new InnerClassTag(DexType.toSootICAT(innerClass), outerClass != null ? DexType.toSootICAT(outerClass) : null, name, accessFlags);
            }

            return;
        }

        case 5: // '\005'
        {
            if(eSize != 1)
                throw new RuntimeException((new StringBuilder()).append("error: expected 1 element for annotation Signature. Got ").append(eSize).append(" instead. Class ").append(classType).toString());
            AnnotationArrayElem arre = (AnnotationArrayElem)getElements(a.getElements()).get(0);
            String sig = "";
            for(Iterator iterator3 = arre.getValues().iterator(); iterator3.hasNext();)
            {
                AnnotationElem ae = (AnnotationElem)iterator3.next();
                AnnotationStringElem s = (AnnotationStringElem)ae;
                sig = (new StringBuilder()).append(sig).append(s.getValue()).toString();
            }

            t = new SignatureTag(sig);
            break;
        }

        case 6: // '\006'
        {
            return;
        }

        case 7: // '\007'
        {
            if(eSize > 2)
                throw new RuntimeException((new StringBuilder()).append("error: expected up to 2 attributes for annotation Deprecated. Got ").append(eSize).append(" instead. Class ").append(classType).toString());
            Boolean forRemoval = null;
            String since = null;
            for(Iterator iterator4 = getElements(a.getElements()).iterator(); iterator4.hasNext();)
            {
                AnnotationElem elem = (AnnotationElem)iterator4.next();
                if((elem instanceof AnnotationBooleanElem) && "forRemoval".equals(elem.getName()))
                    forRemoval = Boolean.valueOf(((AnnotationBooleanElem)elem).getValue());
                else
                if((elem instanceof AnnotationStringElem) && "since".equals(elem.getName()))
                    since = ((AnnotationStringElem)elem).getValue();
                else
                    throw new RuntimeException((new StringBuilder()).append("Unsupported attribute in Deprecated annotation found in class ").append(classType).append(" ").append(elem).toString());
            }

            t = new DeprecatedTag(forRemoval, since);
            AnnotationTag deprecated = new AnnotationTag("Ljava/lang/Deprecated;");
            if(vatg[v] == null)
                vatg[v] = new VisibilityAnnotationTag(v);
            vatg[v].addAnnotation(deprecated);
            break;
        }

        default:
        {
            addNormalAnnotation(vatg, a, v);
            break;
        }
        }
        tags.add(t);
    }

    protected void addNormalAnnotation(VisibilityAnnotationTag vatg[], Annotation a, int v)
    {
        if(vatg[v] == null)
            vatg[v] = new VisibilityAnnotationTag(v);
        AnnotationTag tag = new AnnotationTag(a.getType());
        AnnotationElem e;
        for(Iterator iterator = getElements(a.getElements()).iterator(); iterator.hasNext(); tag.addElem(e))
            e = (AnnotationElem)iterator.next();

        vatg[v].addAnnotation(tag);
    }

    private ArrayList getElements(Set set)
    {
        ArrayList aelemList = new ArrayList();
        Iterator iterator = set.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AnnotationElement ae = (AnnotationElement)iterator.next();
            logger.trace("element: {}={} type: {}", new Object[] {
                ae.getName(), ae.getValue(), ae.getClass()
            });
            List eList = handleAnnotationElement(ae, Collections.singletonList(ae.getValue()));
            if(eList != null)
                aelemList.addAll(eList);
        } while(true);
        return aelemList;
    }

    private ArrayList handleAnnotationElement(AnnotationElement ae, List evList)
    {
        ArrayList aelemList = new ArrayList();
        Iterator iterator = evList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            EncodedValue ev = (EncodedValue)iterator.next();
            int type = ev.getValueType();
            AnnotationElem elem = null;
            switch(type)
            {
            case 0: // '\0'
            {
                ByteEncodedValue v = (ByteEncodedValue)ev;
                elem = new AnnotationIntElem(v.getValue(), 'B', ae.getName());
                break;
            }

            case 2: // '\002'
            {
                ShortEncodedValue v = (ShortEncodedValue)ev;
                elem = new AnnotationIntElem(v.getValue(), 'S', ae.getName());
                break;
            }

            case 3: // '\003'
            {
                CharEncodedValue v = (CharEncodedValue)ev;
                elem = new AnnotationIntElem(v.getValue(), 'C', ae.getName());
                break;
            }

            case 4: // '\004'
            {
                IntEncodedValue v = (IntEncodedValue)ev;
                elem = new AnnotationIntElem(v.getValue(), 'I', ae.getName());
                break;
            }

            case 6: // '\006'
            {
                LongEncodedValue v = (LongEncodedValue)ev;
                elem = new AnnotationLongElem(v.getValue(), 'J', ae.getName());
                break;
            }

            case 16: // '\020'
            {
                FloatEncodedValue v = (FloatEncodedValue)ev;
                elem = new AnnotationFloatElem(v.getValue(), 'F', ae.getName());
                break;
            }

            case 17: // '\021'
            {
                DoubleEncodedValue v = (DoubleEncodedValue)ev;
                elem = new AnnotationDoubleElem(v.getValue(), 'D', ae.getName());
                break;
            }

            case 23: // '\027'
            {
                StringEncodedValue v = (StringEncodedValue)ev;
                elem = new AnnotationStringElem(v.getValue(), 's', ae.getName());
                break;
            }

            case 24: // '\030'
            {
                TypeEncodedValue v = (TypeEncodedValue)ev;
                elem = new AnnotationClassElem(v.getValue(), 'c', ae.getName());
                break;
            }

            case 25: // '\031'
            {
                FieldEncodedValue v = (FieldEncodedValue)ev;
                FieldReference fr = v.getValue();
                String fieldSig = "";
                fieldSig = (new StringBuilder()).append(fieldSig).append(DexType.toSootAT(fr.getDefiningClass())).append(": ").toString();
                fieldSig = (new StringBuilder()).append(fieldSig).append(DexType.toSootAT(fr.getType())).append(" ").toString();
                fieldSig = (new StringBuilder()).append(fieldSig).append(fr.getName()).toString();
                elem = new AnnotationStringElem(fieldSig, 'f', ae.getName());
                break;
            }

            case 26: // '\032'
            {
                MethodEncodedValue v = (MethodEncodedValue)ev;
                MethodReference mr = v.getValue();
                String className = DexType.toSootICAT(mr.getDefiningClass());
                String returnType = DexType.toSootAT(mr.getReturnType());
                String methodName = mr.getName();
                String parameters = "";
                for(Iterator iterator2 = mr.getParameterTypes().iterator(); iterator2.hasNext();)
                {
                    CharSequence p = (CharSequence)iterator2.next();
                    parameters = (new StringBuilder()).append(parameters).append(DexType.toSootAT(p.toString())).toString();
                }

                String mSig = (new StringBuilder()).append(className).append(" |").append(methodName).append(" |").append(parameters).append(" |").append(returnType).toString();
                elem = new AnnotationStringElem(mSig, 'M', ae.getName());
                break;
            }

            case 27: // '\033'
            {
                EnumEncodedValue v = (EnumEncodedValue)ev;
                FieldReference fr = v.getValue();
                elem = new AnnotationEnumElem(DexType.toSootAT(fr.getType()).toString(), fr.getName(), 'e', ae.getName());
                break;
            }

            case 28: // '\034'
            {
                ArrayEncodedValue v = (ArrayEncodedValue)ev;
                ArrayList l = handleAnnotationElement(ae, v.getValue());
                if(l != null)
                    elem = new AnnotationArrayElem(l, '[', ae.getName());
                break;
            }

            case 29: // '\035'
            {
                AnnotationEncodedValue v = (AnnotationEncodedValue)ev;
                AnnotationTag t = new AnnotationTag(DexType.toSootAT(v.getType()).toString());
                Iterator iterator1 = v.getElements().iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    AnnotationElement newElem = (AnnotationElement)iterator1.next();
                    List l = new ArrayList();
                    l.add(newElem.getValue());
                    List aList = handleAnnotationElement(newElem, l);
                    if(aList != null)
                    {
                        Iterator iterator3 = aList.iterator();
                        while(iterator3.hasNext()) 
                        {
                            AnnotationElem e = (AnnotationElem)iterator3.next();
                            t.addElem(e);
                        }
                    }
                } while(true);
                elem = new AnnotationAnnotationElem(t, '@', ae.getName());
                break;
            }

            case 30: // '\036'
            {
                elem = new AnnotationStringElem(null, 'N', ae.getName());
                break;
            }

            case 31: // '\037'
            {
                BooleanEncodedValue v = (BooleanEncodedValue)ev;
                elem = new AnnotationBooleanElem(v.getValue(), 'Z', ae.getName());
                break;
            }

            case 1: // '\001'
            case 5: // '\005'
            case 7: // '\007'
            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 14: // '\016'
            case 15: // '\017'
            case 18: // '\022'
            case 19: // '\023'
            case 20: // '\024'
            case 21: // '\025'
            case 22: // '\026'
            default:
            {
                throw new RuntimeException((new StringBuilder()).append("Unknown annotation element 0x").append(Integer.toHexString(type)).toString());
            }
            }
            if(elem != null)
                aelemList.add(elem);
        } while(true);
        return aelemList;
    }

    protected static int getVisibility(int visibility)
    {
        String s = AnnotationVisibility.getVisibility(visibility);
        byte byte0 = -1;
        switch(s.hashCode())
        {
        case 1550962648: 
            if(s.equals("runtime"))
                byte0 = 0;
            break;

        case -887328209: 
            if(s.equals("system"))
                byte0 = 1;
            break;

        case 94094958: 
            if(s.equals("build"))
                byte0 = 2;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            return 0;

        case 1: // '\001'
            return 1;

        case 2: // '\002'
            return 2;
        }
        throw new RuntimeException(String.format("error: unknown annotation visibility: '%d'", new Object[] {
            Integer.valueOf(visibility)
        }));
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dexpler/DexAnnotation);
    public static final String JAVA_DEPRECATED = "java.lang.Deprecated";
    public static final String DALVIK_ANNOTATION_THROWS = "dalvik.annotation.Throws";
    public static final String DALVIK_ANNOTATION_SIGNATURE = "dalvik.annotation.Signature";
    public static final String DALVIK_ANNOTATION_MEMBERCLASSES = "dalvik.annotation.MemberClasses";
    public static final String DALVIK_ANNOTATION_INNERCLASS = "dalvik.annotation.InnerClass";
    public static final String DALVIK_ANNOTATION_ENCLOSINGMETHOD = "dalvik.annotation.EnclosingMethod";
    public static final String DALVIK_ANNOTATION_ENCLOSINGCLASS = "dalvik.annotation.EnclosingClass";
    public static final String DALVIK_ANNOTATION_DEFAULT = "dalvik.annotation.AnnotationDefault";
    private final Type ARRAY_TYPE = RefType.v("Array");
    private final SootClass clazz;
    private final soot.javaToJimple.IInitialResolver.Dependencies deps;
    static final boolean $assertionsDisabled = !soot/dexpler/DexAnnotation.desiredAssertionStatus();

}
