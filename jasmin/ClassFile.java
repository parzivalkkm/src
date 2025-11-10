// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFile.java

package jasmin;

import jas.*;
import java.io.*;
import java.util.*;

// Referenced classes of package jasmin:
//            Scanner, parser, InsnInfo, ScannerUtils

public class ClassFile
{

    public void addSootCodeAttr(String name, String value)
    {
        class_env.addCPItem(new AsciiCP(name));
        code.addSootCodeAttr(name, value);
    }

    public void addGenericAttrToMethod(String name, byte value[])
    {
        if(currentMethod == null)
        {
            System.err.println("Error: no field in scope to add attribute onto.");
        } else
        {
            class_env.requireJava6();
            class_env.addCPItem(new AsciiCP(name));
            currentMethod.addGenericAttr(new GenericAttr(name, value));
        }
    }

    public void addGenericAttrToField(String name, byte value[])
    {
        if(currentField == null)
        {
            System.err.println("Error: no field in scope to add attribute onto.");
        } else
        {
            class_env.requireJava6();
            class_env.addCPItem(new AsciiCP(name));
            currentField.addGenericAttr(new GenericAttr(name, value));
        }
    }

    public void addDeprecatedToField()
    {
        if(currentField == null)
        {
            System.err.println("Error: no field in scope to add deprecated attribute onto");
        } else
        {
            class_env.requireJava6();
            currentField.addDeprecatedAttr(new DeprecatedAttr());
        }
    }

    public void addGenericAttrToClass(GenericAttr g)
    {
        class_env.requireJava6();
        class_env.addGenericAttr(g);
    }

    void report_error(String msg)
    {
        System.err.print((new StringBuilder()).append(filename).append(":").toString());
        System.err.print(scanner.line_num);
        System.err.println((new StringBuilder()).append(": ").append(msg).append(".").toString());
        if(scanner.char_num >= 0)
        {
            System.err.println(scanner.line.toString());
            for(int i = 0; i < scanner.char_num; i++)
                if(scanner.line.charAt(i) == '\t')
                    System.err.print("\t");
                else
                    System.err.print(" ");

            System.err.println("^");
        }
        errors++;
    }

    void setSource(String name)
    {
        source_name = name;
    }

    void setClass(String name, short acc)
    {
        class_name = name;
        class_env.setClass(new ClassCP(name));
        class_env.setClassAccess(acc);
    }

    void setSuperClass(String name)
    {
        class_env.setSuperClass(new ClassCP(name));
    }

    void setNoSuperClass()
    {
        class_env.setNoSuperClass();
    }

    void addInterface(String name)
    {
        class_env.addInterface(new ClassCP(name));
    }

    void addClassDeprAttr(Object res)
    {
        if(res != null)
        {
            class_env.requireJava5();
            class_env.setClassDepr(new DeprecatedAttr());
        }
    }

    void addClassSigAttr(Object res)
    {
        if(res != null)
        {
            String sig = (String)res;
            class_env.setClassSigAttr(new SignatureAttr(sig));
            if(sig.contains("<"))
                class_env.requireJava5();
        }
    }

    void addClassAnnotAttrVisible(Object res)
    {
        if(res != null)
        {
            class_env.requireJava5();
            class_env.setClassAnnotAttrVis((VisibilityAnnotationAttr)res);
        }
    }

    void addClassAnnotAttrInvisible(Object res)
    {
        if(res != null)
        {
            class_env.requireJava5();
            class_env.setClassAnnotAttrInvis((VisibilityAnnotationAttr)res);
        }
    }

    void addField(short access, String name, String sig, Object value, Object dep_attr, Object sig_attr, Object vis_annot_attr, 
            Object vis_annot_attr2)
    {
        addField(access, name, sig, value, null, dep_attr, sig_attr, vis_annot_attr, vis_annot_attr2);
    }

    void addField(short access, String name, String sig, Object value, String synth, Object dep_attr, Object sig_attr, 
            Object vis_annot_attr, Object vis_annot_attr2)
    {
        if(sig.contains("<") || sig_attr != null && ((String)sig_attr).contains("<"))
            class_env.requireJava5();
        if(value == null)
        {
            if(synth == null)
            {
                currentField = new Var(access, new AsciiCP(name), new AsciiCP(sig), null);
            } else
            {
                currentField = new Var(access, new AsciiCP(name), new AsciiCP(sig), null, new SyntheticAttr());
                class_env.requireJava6();
            }
            if(dep_attr != null)
            {
                class_env.requireJava5();
                currentField.addDeprecatedAttr(new DeprecatedAttr());
            }
            if(sig_attr != null)
                currentField.addSignatureAttr(new SignatureAttr((String)sig_attr));
            if(vis_annot_attr != null)
            {
                class_env.requireJava5();
                VisibilityAnnotationAttr attribute = (VisibilityAnnotationAttr)vis_annot_attr;
                if(attribute.getKind().equals("RuntimeVisible"))
                    currentField.addVisibilityAnnotationAttrVis(attribute);
                else
                    currentField.addVisibilityAnnotationAttrInvis(attribute);
            }
            if(vis_annot_attr2 != null)
            {
                class_env.requireJava5();
                VisibilityAnnotationAttr attribute = (VisibilityAnnotationAttr)vis_annot_attr2;
                if(attribute.getKind().equals("RuntimeVisible"))
                    currentField.addVisibilityAnnotationAttrVis(attribute);
                else
                    currentField.addVisibilityAnnotationAttrInvis(attribute);
            }
            class_env.addField(currentField);
        } else
        {
            CP cp = null;
            if(sig.equals("I") || sig.equals("Z") || sig.equals("C") || sig.equals("B") || sig.equals("S"))
                cp = new IntegerCP(((Number)value).intValue());
            else
            if(sig.equals("F"))
                cp = new FloatCP(((Number)value).floatValue());
            else
            if(sig.equals("D"))
                cp = new DoubleCP(((Number)value).doubleValue());
            else
            if(sig.equals("J"))
                cp = new LongCP(((Number)value).longValue());
            else
            if(sig.equals("Ljava/lang/String;"))
                cp = new StringCP((String)value);
            if(synth == null)
            {
                currentField = new Var(access, new AsciiCP(name), new AsciiCP(sig), cp != null ? new ConstAttr(cp) : null);
            } else
            {
                currentField = new Var(access, new AsciiCP(name), new AsciiCP(sig), cp != null ? new ConstAttr(cp) : null, new SyntheticAttr());
                class_env.requireJava6();
            }
            if(dep_attr != null)
            {
                class_env.requireJava5();
                currentField.addDeprecatedAttr(new DeprecatedAttr());
            }
            if(sig_attr != null)
                currentField.addSignatureAttr(new SignatureAttr((String)sig_attr));
            class_env.addField(currentField);
        }
    }

    void newMethod(String name, String signature, int access)
    {
        labels = new Hashtable();
        method_name = name;
        code = null;
        except_attr = null;
        catch_table = null;
        var_table = null;
        line_table = null;
        line_label_count = 0;
        method_signature = signature;
        method_access = (short)access;
        methSynth = false;
        methDepr = false;
        methSigAttr = null;
        methAnnotAttrVis = null;
        methAnnotAttrInvis = null;
        methParamAnnotAttrVis = null;
        methParamAnnotAttrInvis = null;
        methAnnotDef = null;
    }

    void endMethod()
        throws jasError
    {
        if(code != null)
        {
            plantLabel("endmethod:");
            if(catch_table != null)
                code.setCatchtable(catch_table);
            if(var_table != null)
                code.setLocalVarTable(var_table);
            if(line_table != null)
                code.setLineTable(line_table);
            code.setLabelTable(labels);
        }
        if(!methSynth)
        {
            currentMethod = new Method(method_access, new AsciiCP(method_name), new AsciiCP(method_signature), code, except_attr);
        } else
        {
            currentMethod = new Method(method_access, new AsciiCP(method_name), new AsciiCP(method_signature), code, except_attr, new SyntheticAttr());
            class_env.requireJava6();
        }
        if(methDepr)
        {
            class_env.requireJava5();
            currentMethod.addDeprecatedAttr(new DeprecatedAttr());
        }
        if(methSigAttr != null)
            currentMethod.addSignatureAttr(new SignatureAttr(methSigAttr));
        if(methAnnotAttrVis != null)
        {
            class_env.requireJava5();
            currentMethod.addVisAnnotationAttr(methAnnotAttrVis);
        }
        if(methAnnotAttrInvis != null)
        {
            class_env.requireJava5();
            currentMethod.addInvisAnnotationAttr(methAnnotAttrInvis);
        }
        if(methParamAnnotAttrVis != null)
        {
            class_env.requireJava5();
            currentMethod.addVisParamAnnotationAttr(methParamAnnotAttrVis);
        }
        if(methParamAnnotAttrInvis != null)
        {
            class_env.requireJava5();
            currentMethod.addInvisParamAnnotationAttr(methParamAnnotAttrInvis);
        }
        if(methAnnotDef != null)
        {
            class_env.requireJava5();
            methAnnotDef.setNoName();
            currentMethod.addAnnotationDef(new AnnotationDefaultAttr(methAnnotDef));
        }
        class_env.addMethod(currentMethod);
        code = null;
        labels = null;
        method_name = null;
        code = null;
        except_attr = null;
        catch_table = null;
        line_table = null;
        var_table = null;
        methSynth = false;
        methDepr = false;
        methSigAttr = null;
        methAnnotAttrVis = null;
        methParamAnnotAttrVis = null;
        methAnnotDef = null;
    }

    void plant(String name)
        throws jasError
    {
        InsnInfo insn = InsnInfo.get(name);
        autoNumber();
        if(insn.args.equals(""))
        {
            Insn inst = new Insn(insn.opcode);
            _getCode().addInsn(inst);
        } else
        if(!insn.name.equals("wide"))
            throw new jasError((new StringBuilder()).append("Missing arguments for instruction ").append(name).toString());
    }

    void plant(String name, int v1, int v2)
        throws jasError
    {
        autoNumber();
        if(name.equals("iinc"))
        {
            Insn inst = new IincInsn(v1, v2);
            _getCode().addInsn(inst);
        } else
        {
            throw new jasError((new StringBuilder()).append("Bad arguments for instruction ").append(name).toString());
        }
    }

    void plant(String name, int val)
        throws jasError
    {
        InsnInfo insn = InsnInfo.get(name);
        CodeAttr code = _getCode();
        autoNumber();
        Insn inst = null;
        if(insn.args.equals("i"))
            inst = new Insn(insn.opcode, val);
        else
        if(insn.args.equals("constant"))
            inst = new Insn(insn.opcode, new IntegerCP(val));
        else
        if(insn.args.equals("bigconstant"))
            inst = new Insn(insn.opcode, new LongCP(val));
        else
            throw new jasError((new StringBuilder()).append("Bad arguments for instruction ").append(name).toString());
        code.addInsn(inst);
    }

    void plant(String name, Number val)
        throws jasError
    {
        InsnInfo insn = InsnInfo.get(name);
        CodeAttr code = _getCode();
        autoNumber();
        Insn inst = null;
        if(insn.args.equals("i") && (val instanceof Integer))
            inst = new Insn(insn.opcode, val.intValue());
        else
        if(insn.args.equals("constant"))
        {
            if((val instanceof Integer) || (val instanceof Long))
                inst = new Insn(insn.opcode, new IntegerCP(val.intValue()));
            else
            if((val instanceof Float) || (val instanceof Double))
                inst = new Insn(insn.opcode, new FloatCP(val.floatValue()));
        } else
        if(insn.args.equals("bigconstant"))
        {
            if((val instanceof Integer) || (val instanceof Long))
                inst = new Insn(insn.opcode, new LongCP(val.longValue()));
            else
            if((val instanceof Float) || (val instanceof Double))
                inst = new Insn(insn.opcode, new DoubleCP(val.doubleValue()));
        } else
        {
            throw new jasError((new StringBuilder()).append("Bad arguments for instruction ").append(name).toString());
        }
        _getCode().addInsn(inst);
    }

    void plantString(String name, String val)
        throws jasError
    {
        InsnInfo insn = InsnInfo.get(name);
        autoNumber();
        Insn inst = null;
        if(insn.args.equals("constant"))
            inst = new Insn(insn.opcode, new StringCP(val));
        else
            throw new jasError((new StringBuilder()).append("Bad arguments for instruction ").append(name).toString());
        code.addInsn(inst);
    }

    void plant(String name, String val, int nargs)
        throws jasError
    {
        InsnInfo insn = InsnInfo.get(name);
        CodeAttr code = _getCode();
        autoNumber();
        Insn inst = null;
        if(insn.args.equals("interface"))
        {
            String split[] = ScannerUtils.splitClassMethodSignature(val);
            inst = new InvokeinterfaceInsn(new InterfaceCP(split[0], split[1], split[2]), nargs);
        } else
        if(insn.args.equals("marray"))
            inst = new MultiarrayInsn(new ClassCP(val), nargs);
        else
            throw new jasError((new StringBuilder()).append("Bad arguments for instruction ").append(name).toString());
        code.addInsn(inst);
    }

    void plant(String name, String val)
        throws jasError
    {
        InsnInfo insn = InsnInfo.get(name);
        CodeAttr code = _getCode();
        autoNumber();
        Insn inst = null;
        if(insn.args.equals("method"))
        {
            String split[] = ScannerUtils.splitClassMethodSignature(val);
            inst = new Insn(insn.opcode, new MethodCP(split[0], split[1], split[2]));
        } else
        if(insn.args.equals("constant"))
            inst = new Insn(insn.opcode, new ClassCP(val));
        else
        if(insn.args.equals("atype"))
        {
            int atype = 0;
            if(val.equals("boolean"))
                atype = 4;
            else
            if(val.equals("char"))
                atype = 5;
            else
            if(val.equals("float"))
                atype = 6;
            else
            if(val.equals("double"))
                atype = 7;
            else
            if(val.equals("byte"))
                atype = 8;
            else
            if(val.equals("short"))
                atype = 9;
            else
            if(val.equals("int"))
                atype = 10;
            else
            if(val.equals("long"))
                atype = 11;
            else
                throw new jasError((new StringBuilder()).append("Bad array type: ").append(name).toString());
            inst = new Insn(insn.opcode, atype);
        } else
        if(insn.args.equals("label"))
            inst = new Insn(insn.opcode, getLabel(val));
        else
        if(insn.args.equals("class"))
            inst = new Insn(insn.opcode, new ClassCP(val));
        else
            throw new jasError((new StringBuilder()).append("Bad arguments for instruction ").append(name).toString());
        code.addInsn(inst);
    }

    void plant(String name, String v1, String v2)
        throws jasError
    {
        InsnInfo info = InsnInfo.get(name);
        CodeAttr code = _getCode();
        autoNumber();
        Insn inst = null;
        if(info.args.equals("field"))
        {
            String split[] = ScannerUtils.splitClassField(v1);
            inst = new Insn(info.opcode, new FieldCP(split[0], split[1], v2));
        } else
        {
            throw new jasError((new StringBuilder()).append("Bad arguments for instruction ").append(name).toString());
        }
        code.addInsn(inst);
    }

    void plant(String name, String v1, String v2, String v3)
        throws jasError
    {
        InsnInfo info = InsnInfo.get(name);
        CodeAttr code = _getCode();
        autoNumber();
        Insn inst = null;
        if(name.equals("invokedynamic"))
        {
            class_env.requireJava7();
            String utf8MethodName = v1;
            String methodSig = v2;
            String bsmNameAndSig = v3.substring(0, v3.indexOf("Ljava/lang/invoke/CallSite;(") + "Ljava/lang/invoke/CallSite;".length());
            String bsmName = bsmNameAndSig.substring(0, bsmNameAndSig.indexOf("("));
            String bsmClassName = bsmName.substring(0, bsmName.lastIndexOf("/"));
            String bsmMethodName = bsmName.substring(bsmName.lastIndexOf("/") + 1);
            String bsmSig = bsmNameAndSig.substring(bsmNameAndSig.indexOf("("));
            String bsmArgs = v3.substring(v3.indexOf("Ljava/lang/invoke/CallSite;(") + "Ljava/lang/invoke/CallSite;(".length(), v3.length() - 1);
            String bsmArgsList[] = bsmArgs.split(",");
            CP argCPs[];
            if(!bsmArgs.isEmpty())
            {
                argCPs = new CP[bsmArgsList.length];
                for(int i = 0; i < bsmArgsList.length; i++)
                {
                    String sig = bsmArgsList[i].substring(1, bsmArgsList[i].indexOf(")"));
                    String val = bsmArgsList[i].substring(bsmArgsList[i].indexOf(")") + 1);
                    val = unescape(val);
                    CP cp = null;
                    if(sig.equals("I") || sig.equals("Z") || sig.equals("C") || sig.equals("B") || sig.equals("S"))
                        cp = new IntegerCP(Integer.parseInt(val));
                    else
                    if(sig.equals("F"))
                        cp = new FloatCP(Float.parseFloat(val));
                    else
                    if(sig.equals("D"))
                        cp = new DoubleCP(Double.parseDouble(val));
                    else
                    if(sig.equals("J"))
                        cp = new LongCP(Long.parseLong(val));
                    else
                    if(sig.equals("Ljava/lang/String;"))
                        cp = new StringCP(val);
                    else
                    if(sig.equals("Ljava/lang/Class;"))
                        cp = new ClassCP(val);
                    else
                        throw new UnsupportedOperationException((new StringBuilder()).append("static argument type not currently supported: ").append(sig).toString());
                    argCPs[i] = cp;
                }

            } else
            {
                argCPs = new CP[0];
            }
            int index = class_env.addBootstrapMethod(new MethodHandleCP(6, bsmClassName, bsmMethodName, bsmSig), argCPs);
            inst = new Insn(info.opcode, new InvokeDynamicCP(bsmClassName, bsmMethodName, bsmSig, utf8MethodName, methodSig, index));
        } else
        {
            throw new jasError((new StringBuilder()).append("Bad arguments for instruction ").append(name).toString());
        }
        code.addInsn(inst);
    }

    private String unescape(String val)
    {
        return val.replace("\\comma", ",").replace("\\blank", " ").replace("\\tab", "\t").replace("\\newline", "\n");
    }

    void newLookupswitch()
        throws jasError
    {
        switch_vec = new Vector();
        autoNumber();
    }

    void addLookupswitch(int val, String label)
        throws jasError
    {
        switch_vec.addElement(new Integer(val));
        switch_vec.addElement(getLabel(label));
    }

    void endLookupswitch(String deflabel)
        throws jasError
    {
        int n = switch_vec.size() >> 1;
        int offsets[] = new int[n];
        Label labels[] = new Label[n];
        Enumeration e = switch_vec.elements();
        for(int i = 0; e.hasMoreElements(); i++)
        {
            offsets[i] = ((Integer)e.nextElement()).intValue();
            labels[i] = (Label)e.nextElement();
        }

        _getCode().addInsn(new LookupswitchInsn(getLabel(deflabel), offsets, labels));
    }

    void newTableswitch(int lowval)
        throws jasError
    {
        newTableswitch(lowval, -1);
    }

    void newTableswitch(int lowval, int hival)
        throws jasError
    {
        switch_vec = new Vector();
        low_value = lowval;
        high_value = hival;
        autoNumber();
    }

    void addTableswitch(String label)
        throws jasError
    {
        switch_vec.addElement(getLabel(label));
    }

    void endTableswitch(String deflabel)
        throws jasError
    {
        int n = switch_vec.size();
        Label labels[] = new Label[n];
        Enumeration e = switch_vec.elements();
        for(int i = 0; e.hasMoreElements(); i++)
            labels[i] = (Label)e.nextElement();

        if(high_value != -1 && high_value != (low_value + n) - 1)
            report_error("tableswitch - given incorrect value for <high>");
        _getCode().addInsn(new TableswitchInsn(low_value, (low_value + n) - 1, getLabel(deflabel), labels));
    }

    void setLine(int l)
    {
        line_num = l;
    }

    void autoNumber()
        throws jasError
    {
        if(auto_number)
            addLineInfo(line_num);
    }

    Label getLabel(String name)
        throws jasError
    {
        if(method_name == null)
            throw new jasError("illegal use of label outside of method definition");
        Label lab = (Label)labels.get(name);
        if(lab == null)
        {
            lab = new Label(name);
            labels.put(name, lab);
        }
        return lab;
    }

    void plantLabel(String name)
        throws jasError
    {
        _getCode().addInsn(getLabel(name));
    }

    void addVar(String startLab, String endLab, String name, String sig, int var_num)
        throws jasError
    {
        if(startLab == null)
            startLab = "bgnmethod:";
        if(endLab == null)
            endLab = "endmethod:";
        Label slab = getLabel(startLab);
        Label elab = getLabel(endLab);
        if(var_table == null)
            var_table = new LocalVarTableAttr();
        var_table.addEntry(new LocalVarEntry(slab, elab, name, sig, var_num));
    }

    void addLineInfo(int line_num)
        throws jasError
    {
        String l = (new StringBuilder()).append("L:").append(line_label_count++).toString();
        if(line_table == null)
            line_table = new LineTableAttr();
        plantLabel(l);
        line_table.addEntry(getLabel(l), line_num);
    }

    void addLine(int line_num)
        throws jasError
    {
        if(!auto_number)
            addLineInfo(line_num);
    }

    void addThrow(String name)
        throws jasError
    {
        if(method_name == null)
            throw new jasError("illegal use of .throw outside of method definition");
        if(except_attr == null)
            except_attr = new ExceptAttr();
        except_attr.addException(new ClassCP(name));
    }

    void addCatch(String name, String start_lab, String end_lab, String branch_lab)
        throws jasError
    {
        if(method_name == null)
            throw new jasError("illegal use of .catch outside of method definition");
        if(catch_table == null)
            catch_table = new Catchtable();
        ClassCP class_cp;
        if(name.equals("all"))
            class_cp = null;
        else
            class_cp = new ClassCP(name);
        catch_table.addEntry(getLabel(start_lab), getLabel(end_lab), getLabel(branch_lab), class_cp);
    }

    void setStackSize(short v)
        throws jasError
    {
        _getCode().setStackSize(v);
    }

    void setVarSize(short v)
        throws jasError
    {
        _getCode().setVarSize(v);
    }

    CodeAttr _getCode()
        throws jasError
    {
        if(method_name == null)
            throw new jasError("illegal use of instruction outside of method definition");
        if(code == null)
        {
            code = new CodeAttr();
            plantLabel("bgnmethod:");
        }
        return code;
    }

    void addInnerClassAttr()
    {
    }

    void addInnerClassSpec(String inner_class_name, String outer_class_name, String inner_name, short access)
    {
        if(inner_class_attr == null)
            inner_class_attr = new InnerClassAttr();
        inner_class_attr.addInnerClassSpec(new InnerClassSpecAttr(inner_class_name, outer_class_name, inner_name, access));
    }

    void endInnerClassAttr()
    {
        class_env.finishInnerClassAttr(inner_class_attr);
    }

    void addClassSynthAttr()
    {
        class_env.setClassSynth(true);
    }

    void addMethSynthAttr()
    {
        methSynth = true;
    }

    void addMethDeprAttr()
    {
        methDepr = true;
    }

    void addMethSigAttr(String s)
    {
        methSigAttr = s;
        if(s.contains("<"))
            class_env.requireJava5();
    }

    void addEnclMethAttr(String cls, String meth, String sig)
    {
        class_env.addEnclMethAttr(new EnclMethAttr(cls, meth, sig));
    }

    void addMethAnnotAttrVisible(Object attr)
    {
        methAnnotAttrVis = (VisibilityAnnotationAttr)attr;
    }

    void addMethAnnotAttrInvisible(Object attr)
    {
        methAnnotAttrInvis = (VisibilityAnnotationAttr)attr;
    }

    void addMethParamAnnotAttrVisible(Object attr)
    {
        methParamAnnotAttrVis = (ParameterVisibilityAnnotationAttr)attr;
    }

    void addMethParamAnnotAttrInvisible(Object attr)
    {
        methParamAnnotAttrInvis = (ParameterVisibilityAnnotationAttr)attr;
    }

    void addMethAnnotDefault(Object attr)
    {
        methAnnotDef = (ElemValPair)attr;
    }

    VisibilityAnnotationAttr makeVisibilityAnnotation(Object tval, Object list)
    {
        return new VisibilityAnnotationAttr((String)tval, (ArrayList)list);
    }

    ParameterVisibilityAnnotationAttr makeParameterVisibilityAnnotation(Object kind, Object list)
    {
        return new ParameterVisibilityAnnotationAttr((new StringBuilder()).append((String)kind).append("Parameter").toString(), (ArrayList)list);
    }

    void endVisibilityAnnotation()
    {
    }

    ArrayList makeNewAnnotAttrList(Object annot)
    {
        ArrayList list = new ArrayList();
        list.add(annot);
        return list;
    }

    ArrayList mergeNewAnnotAttr(Object list, Object elem)
    {
        ((ArrayList)list).add(elem);
        return (ArrayList)list;
    }

    ArrayList makeNewAnnotationList(Object elem)
    {
        ArrayList list = new ArrayList();
        list.add(elem);
        return list;
    }

    ArrayList mergeNewAnnotation(Object list, Object elem)
    {
        ((ArrayList)list).add(elem);
        return (ArrayList)list;
    }

    AnnotationAttr makeAnnotation(String type, Object elems)
    {
        return new AnnotationAttr(type, (ArrayList)elems);
    }

    void endAnnotation()
    {
        if(vis_annot_attr == null)
            vis_annot_attr = new VisibilityAnnotationAttr();
        vis_annot_attr.addAnnotation(currAnn);
    }

    ArrayList makeNewElemValPairList(Object elem)
    {
        ArrayList list = new ArrayList();
        list.add(elem);
        return list;
    }

    ArrayList mergeNewElemValPair(Object list, Object elem)
    {
        ((ArrayList)list).add(elem);
        return (ArrayList)list;
    }

    ElemValPair makeConstantElem(String name, char kind, Object val)
    {
        ElemValPair result = null;
        switch(kind)
        {
        case 66: // 'B'
        case 67: // 'C'
        case 73: // 'I'
        case 83: // 'S'
        case 90: // 'Z'
            result = new IntElemValPair(name, kind, ((Integer)val).intValue());
            break;

        case 74: // 'J'
            result = new LongElemValPair(name, kind, ((Number)val).longValue());
            break;

        case 70: // 'F'
            result = new FloatElemValPair(name, kind, ((Number)val).floatValue());
            break;

        case 68: // 'D'
            result = new DoubleElemValPair(name, kind, ((Number)val).doubleValue());
            break;

        case 115: // 's'
            result = new StringElemValPair(name, kind, (String)val);
            break;
        }
        return result;
    }

    ElemValPair makeEnumElem(String name, char kind, String tval, String cval)
    {
        return new EnumElemValPair(name, kind, tval, cval);
    }

    ElemValPair makeClassElem(String name, char kind, String cval)
    {
        return new ClassElemValPair(name, kind, cval);
    }

    ElemValPair makeAnnotElem(String name, char kind, Object attr)
    {
        return new AnnotElemValPair(name, kind, (AnnotationAttr)attr);
    }

    ElemValPair makeArrayElem(String name, char kind, Object list)
    {
        ArrayElemValPair elem = new ArrayElemValPair(name, kind, (ArrayList)list);
        elem.setNoName();
        return elem;
    }

    void endAnnotElem()
    {
    }

    void endArrayElem()
    {
    }

    public ClassFile()
    {
        currAnn = null;
    }

    public void readJasmin(InputStream input, String name, boolean numberLines)
        throws IOException, Exception
    {
        errors = 0;
        filename = name;
        auto_number = numberLines;
        class_env = new ClassEnv();
        scanner = new Scanner(input);
        parser parse_obj = new parser(this, scanner);
        parse_obj.parse();
    }

    public int errorCount()
    {
        return errors;
    }

    public String getClassName()
    {
        return class_name;
    }

    public void write(OutputStream outp)
        throws IOException, jasError
    {
        class_env.setSource(source_name);
        class_env.write(new DataOutputStream(outp));
    }

    String filename;
    ClassEnv class_env;
    String class_name;
    String source_name;
    Scanner scanner;
    String method_name;
    String method_signature;
    short method_access;
    ExceptAttr except_attr;
    Catchtable catch_table;
    LocalVarTableAttr var_table;
    LineTableAttr line_table;
    CodeAttr code;
    InnerClassAttr inner_class_attr;
    Hashtable labels;
    boolean methSynth;
    boolean methDepr;
    String methSigAttr;
    VisibilityAnnotationAttr methAnnotAttrVis;
    VisibilityAnnotationAttr methAnnotAttrInvis;
    ParameterVisibilityAnnotationAttr methParamAnnotAttrVis;
    ParameterVisibilityAnnotationAttr methParamAnnotAttrInvis;
    ElemValPair methAnnotDef;
    int line_label_count;
    int line_num;
    boolean auto_number;
    Vector switch_vec;
    int low_value;
    int high_value;
    int lastInstSize;
    Method currentMethod;
    Var currentField;
    VisibilityAnnotationAttr vis_annot_attr;
    static final String BGN_METHOD = "bgnmethod:";
    static final String END_METHOD = "endmethod:";
    int errors;
    AnnotationAttr currAnn;
}
