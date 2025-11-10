// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CFG.java

package soot.coffi;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jbco.Main;
import soot.jimple.*;
import soot.options.Options;
import soot.tagkit.*;
import soot.util.ArraySet;
import soot.util.Chain;

// Referenced classes of package soot.coffi:
//            Instruction_Nop, BasicBlock, Instruction_Athrow, Instruction, 
//            Instruction_Jsr, Instruction_Jsr_w, Instruction_branch, Interface_Astore, 
//            Instruction_Ret, Instruction_Ret_w, Interface_OneIntArg, Instruction_Goto, 
//            Instruction_Lookupswitch, Instruction_Tableswitch, exception_table_entry, LineNumberTable_attribute, 
//            CONSTANT_Class_info, CONSTANT_Utf8_info, TypeStack, Instruction_Ldc1, 
//            Instruction_intindex, Instruction_Newarray, Instruction_Anewarray, Instruction_Multianewarray, 
//            Instruction_Putfield, Instruction_Getfield, Instruction_Putstatic, Instruction_Getstatic, 
//            Instruction_Invokedynamic, CONSTANT_InvokeDynamic_info, Instruction_Invokevirtual, Instruction_Invokenonvirtual, 
//            Instruction_Invokestatic, Instruction_Invokeinterface, Instruction_New, Instruction_Checkcast, 
//            OutFlow, CONSTANT_Fieldref_info, CONSTANT_NameAndType_info, CONSTANT_Methodref_info, 
//            CONSTANT_InterfaceMethodref_info, CONSTANT_Integer_info, CONSTANT_Float_info, CONSTANT_Long_info, 
//            CONSTANT_Double_info, CONSTANT_String_info, BBQ, Instruction_Bipush, 
//            Instruction_Sipush, ByteCode, Instruction_bytevar, Instruction_Iinc, 
//            FutureStmt, CONSTANT_MethodHandle_info, Instruction_Instanceof, method_info, 
//            Code_attribute, attribute_info, BootstrapMethods_attribute, LocalVariableTable_attribute, 
//            LocalVariableTypeTable_attribute, cp_info, ICONSTANT_Methodref_info, line_number_table_entry, 
//            Util, Long2ndHalfType, Double2ndHalfType

public class CFG
{

    public CFG(method_info m)
    {
        jsr2astore = new HashMap();
        astore2ret = new HashMap();
        jsrorder = new LinkedList();
        method = m;
        sentinel = new Instruction_Nop();
        sentinel.next = m.instructions;
        m.instructions.prev = sentinel;
        eliminateJsrRets();
        buildBBCFG();
        m.cfg = this;
        if(cfg != null)
        {
            cfg.beginCode = true;
            firstInstruction = cfg.head;
        } else
        {
            firstInstruction = null;
        }
        if(Main.metrics)
            complexity();
    }

    private void complexity()
    {
        if(!method.jmethod.getDeclaringClass().isApplicationClass())
            return;
        BasicBlock b = cfg;
        HashMap block2exc = new HashMap();
        int nodes = 0;
        int edges = 0;
        int highest = 0;
        for(; b != null; b = b.next)
        {
            int tmp = 0;
            exception_table_entry aexception_table_entry[] = method.code_attr.exception_table;
            int i = aexception_table_entry.length;
            for(int j = 0; j < i; j++)
            {
                exception_table_entry element = aexception_table_entry[j];
                Instruction start = element.start_inst;
                Instruction end = element.start_inst;
                if(start.label >= b.head.label && start.label <= b.tail.label || end.label > b.head.label && (b.tail.next == null || end.label <= b.tail.next.label))
                    tmp++;
            }

            block2exc.put(b, new Integer(tmp));
        }

        for(b = cfg; b != null; b = b.next)
        {
            nodes++;
            int tmp = b.succ.size() + ((Integer)block2exc.get(b)).intValue();
            int deg = b.pred.size() + tmp + (b.beginException ? 1 : 0);
            if(deg > highest)
                highest = deg;
            edges += tmp;
        }

        methodsToVEM.put(method.jmethod, new int[] {
            nodes, edges, highest
        });
    }

    private void buildBBCFG()
    {
        Code_attribute ca = method.locate_code_attribute();
        h2bb = new Hashtable(100, 25F);
        t2bb = new Hashtable(100, 25F);
        Instruction insn = sentinel.next;
        BasicBlock blast = null;
        if(insn != null)
        {
            Instruction tail = buildBasicBlock(insn);
            cfg = new BasicBlock(insn, tail);
            h2bb.put(insn, cfg);
            t2bb.put(tail, cfg);
            insn = tail.next;
            blast = cfg;
        }
        Instruction tail;
        for(; insn != null; insn = tail.next)
        {
            tail = buildBasicBlock(insn);
            BasicBlock block = new BasicBlock(insn, tail);
            blast.next = block;
            blast = block;
            h2bb.put(insn, block);
            t2bb.put(tail, block);
        }

label0:
        for(BasicBlock block = cfg; block != null; block = block.next)
        {
            Instruction insn = block.tail;
            if(insn.branches)
            {
                Object branches[];
                if(insn instanceof Instruction_Athrow)
                {
                    HashSet ethandlers = new HashSet();
                    for(int i = 0; i < ca.exception_table_length; i++)
                    {
                        exception_table_entry etentry = ca.exception_table[i];
                        if(insn.label >= etentry.start_inst.label && (etentry.end_inst == null || insn.label < etentry.end_inst.label))
                            ethandlers.add(etentry.handler_inst);
                    }

                    branches = ethandlers.toArray();
                } else
                {
                    branches = insn.branchpoints(insn.next);
                }
                if(branches == null)
                    continue;
                block.succ.ensureCapacity(block.succ.size() + branches.length);
                Object aobj[] = branches;
                int j = aobj.length;
                int k = 0;
                do
                {
                    if(k >= j)
                        continue label0;
                    Object element = aobj[k];
                    if(element != null)
                    {
                        BasicBlock bb = (BasicBlock)h2bb.get(element);
                        if(bb == null)
                        {
                            logger.warn("target of a branch is null");
                            logger.debug((new StringBuilder()).append("").append(insn).toString());
                        } else
                        {
                            block.succ.addElement(bb);
                            bb.pred.addElement(block);
                        }
                    }
                    k++;
                } while(true);
            }
            if(block.next != null)
            {
                block.succ.addElement(block.next);
                block.next.pred.addElement(block);
            }
        }

        for(int i = 0; i < ca.exception_table_length; i++)
        {
            BasicBlock bb = (BasicBlock)h2bb.get(ca.exception_table[i].handler_inst);
            if(bb == null)
            {
                logger.warn("No basic block found for start of exception handler code.");
            } else
            {
                bb.beginException = true;
                ca.exception_table[i].b = bb;
            }
        }

    }

    private static Instruction buildBasicBlock(Instruction head)
    {
        Instruction insn = head;
        Instruction next = insn.next;
        if(next == null)
            return insn;
        do
        {
            if(insn.branches || next.labelled)
                break;
            insn = next;
            next = insn.next;
        } while(next != null);
        return insn;
    }

    private boolean eliminateJsrRets()
    {
        Instruction insn;
        for(insn = sentinel; insn.next != null; insn = insn.next);
        lastInstruction = insn;
        HashMap todoBlocks = new HashMap();
        todoBlocks.put(sentinel.next, lastInstruction);
        LinkedList todoList = new LinkedList();
        todoList.add(sentinel.next);
        do
        {
            if(todoList.isEmpty())
                break;
            Instruction firstInsn = (Instruction)todoList.removeFirst();
            Instruction lastInsn = (Instruction)todoBlocks.get(firstInsn);
            jsrorder.clear();
            jsr2astore.clear();
            astore2ret.clear();
            if(findOutmostJsrs(firstInsn, lastInsn))
            {
                HashMap newblocks = inliningJsrTargets();
                todoBlocks.putAll(newblocks);
                todoList.addAll(newblocks.keySet());
            }
        } while(true);
        method.instructions = sentinel.next;
        adjustExceptionTable();
        adjustLineNumberTable();
        adjustBranchTargets();
        return true;
    }

    private boolean findOutmostJsrs(Instruction start, Instruction end)
    {
        HashSet innerJsrs = new HashSet();
        boolean unusual = false;
        Instruction insn = start;
        do
        {
            if((insn instanceof Instruction_Jsr) || (insn instanceof Instruction_Jsr_w))
            {
                if(innerJsrs.contains(insn))
                {
                    insn = insn.next;
                    continue;
                }
                Instruction astore = ((Instruction_branch)insn).target;
                if(!(astore instanceof Interface_Astore))
                {
                    unusual = true;
                    break;
                }
                Instruction ret = findMatchingRet(astore, insn, innerJsrs);
                jsrorder.addLast(insn);
                jsr2astore.put(insn, astore);
                astore2ret.put(astore, ret);
            }
            insn = insn.next;
        } while(insn != end.next);
        if(unusual)
        {
            logger.debug("Sorry, I cannot handle this method.");
            return false;
        } else
        {
            return true;
        }
    }

    private Instruction findMatchingRet(Instruction astore, Instruction jsr, HashSet innerJsrs)
    {
        int astorenum = ((Interface_Astore)astore).getLocalNumber();
        for(Instruction insn = astore.next; insn != null; insn = insn.next)
        {
            if((insn instanceof Instruction_Ret) || (insn instanceof Instruction_Ret_w))
            {
                int retnum = ((Interface_OneIntArg)insn).getIntArg();
                if(astorenum == retnum)
                    return insn;
                continue;
            }
            if((insn instanceof Instruction_Jsr) || (insn instanceof Instruction_Jsr_w))
                innerJsrs.add(insn);
        }

        return null;
    }

    private HashMap inliningJsrTargets()
    {
        HashMap newblocks = new HashMap();
        do
        {
            if(jsrorder.isEmpty())
                break;
            Instruction jsr = (Instruction)jsrorder.removeFirst();
            Instruction astore = (Instruction)jsr2astore.get(jsr);
            Instruction ret = (Instruction)astore2ret.get(astore);
            Instruction newhead = makeCopyOf(astore, ret, jsr.next);
            Instruction_Goto togo = new Instruction_Goto();
            togo.target = newhead;
            newhead.labelled = true;
            togo.label = jsr.label;
            togo.labelled = jsr.labelled;
            togo.prev = jsr.prev;
            togo.next = jsr.next;
            togo.prev.next = togo;
            togo.next.prev = togo;
            replacedInsns.put(jsr, togo);
            if(ret != null)
                newblocks.put(newhead, lastInstruction);
        } while(true);
        return newblocks;
    }

    private Instruction makeCopyOf(Instruction astore, Instruction ret, Instruction target)
    {
        if(ret == null)
            return astore.next;
        Instruction last = lastInstruction;
        Instruction headbefore = last;
        int curlabel = lastInstruction.label;
        HashMap insnmap = new HashMap();
        for(Instruction insn = astore.next; insn != ret && insn != null; insn = insn.next)
            try
            {
                Instruction newone = (Instruction)insn.clone();
                newone.label = ++curlabel;
                newone.prev = last;
                last.next = newone;
                last = newone;
                insnmap.put(insn, newone);
            }
            catch(CloneNotSupportedException e)
            {
                logger.debug("Error !");
            }

        Instruction_Goto togo = new Instruction_Goto();
        togo.target = target;
        target.labelled = true;
        togo.label = ++curlabel;
        last.next = togo;
        togo.prev = last;
        last = togo;
        lastInstruction = last;
        insnmap.put(astore, headbefore.next);
        insnmap.put(ret, togo);
label0:
        for(Instruction insn = headbefore.next; insn != last; insn = insn.next)
        {
            if(insn instanceof Instruction_branch)
            {
                Instruction oldtgt = ((Instruction_branch)insn).target;
                Instruction newtgt = (Instruction)insnmap.get(oldtgt);
                if(newtgt != null)
                {
                    ((Instruction_branch)insn).target = newtgt;
                    newtgt.labelled = true;
                }
                continue;
            }
            Instruction_Tableswitch switchinsn;
            Instruction newdefault;
            if(insn instanceof Instruction_Lookupswitch)
            {
                switchinsn = (Instruction_Lookupswitch)insn;
                newdefault = (Instruction)insnmap.get(((Instruction_Lookupswitch) (switchinsn)).default_inst);
                if(newdefault != null)
                {
                    switchinsn.default_inst = newdefault;
                    newdefault.labelled = true;
                }
                int i = 0;
                do
                {
                    if(i >= ((Instruction_Lookupswitch) (switchinsn)).match_insts.length)
                        continue label0;
                    Instruction newtgt = (Instruction)insnmap.get(((Instruction_Lookupswitch) (switchinsn)).match_insts[i]);
                    if(newtgt != null)
                    {
                        ((Instruction_Lookupswitch) (switchinsn)).match_insts[i] = newtgt;
                        newtgt.labelled = true;
                    }
                    i++;
                } while(true);
            }
            if(!(insn instanceof Instruction_Tableswitch))
                continue;
            switchinsn = (Instruction_Tableswitch)insn;
            newdefault = (Instruction)insnmap.get(switchinsn.default_inst);
            if(newdefault != null)
            {
                switchinsn.default_inst = newdefault;
                newdefault.labelled = true;
            }
            for(int i = 0; i < switchinsn.jump_insts.length; i++)
            {
                Instruction newtgt = (Instruction)insnmap.get(switchinsn.jump_insts[i]);
                if(newtgt != null)
                {
                    switchinsn.jump_insts[i] = newtgt;
                    newtgt.labelled = true;
                }
            }

        }

        Code_attribute ca = method.locate_code_attribute();
        LinkedList newentries = new LinkedList();
        int orig_start_of_subr = astore.next.originalIndex;
        int orig_end_of_subr = ret.originalIndex;
        for(int i = 0; i < ca.exception_table_length; i++)
        {
            exception_table_entry etentry = ca.exception_table[i];
            int orig_start_of_trap = etentry.start_pc;
            int orig_end_of_trap = etentry.end_pc;
            if(orig_start_of_trap < orig_end_of_subr && orig_end_of_trap > orig_start_of_subr)
            {
                exception_table_entry newone = new exception_table_entry();
                if(orig_start_of_trap <= orig_start_of_subr)
                {
                    newone.start_inst = headbefore.next;
                } else
                {
                    Instruction ins = (Instruction)insnmap.get(etentry.start_inst);
                    if(ins != null)
                        newone.start_inst = (Instruction)insnmap.get(etentry.start_inst);
                    else
                        newone.start_inst = etentry.start_inst;
                }
                if(orig_end_of_trap > orig_end_of_subr)
                    newone.end_inst = null;
                else
                    newone.end_inst = (Instruction)insnmap.get(etentry.end_inst);
                newone.handler_inst = (Instruction)insnmap.get(etentry.handler_inst);
                if(newone.handler_inst == null)
                    newone.handler_inst = etentry.handler_inst;
                newentries.add(newone);
            }
            if(etentry.end_inst == null)
                etentry.end_inst = headbefore.next;
        }

        if(newentries.size() > 0)
        {
            ca.exception_table_length += newentries.size();
            exception_table_entry newtable[] = new exception_table_entry[ca.exception_table_length];
            System.arraycopy(ca.exception_table, 0, newtable, 0, ca.exception_table.length);
            int i = 0;
            for(int j = ca.exception_table.length; i < newentries.size(); j++)
            {
                newtable[j] = (exception_table_entry)newentries.get(i);
                i++;
            }

            ca.exception_table = newtable;
        }
        return headbefore.next;
    }

    private void adjustBranchTargets()
    {
label0:
        for(Instruction insn = sentinel.next; insn != null; insn = insn.next)
        {
            if(insn instanceof Instruction_branch)
            {
                Instruction_branch binsn = (Instruction_branch)insn;
                Instruction newtgt = (Instruction)replacedInsns.get(binsn.target);
                if(newtgt != null)
                {
                    binsn.target = newtgt;
                    newtgt.labelled = true;
                }
                continue;
            }
            Instruction_Tableswitch switchinsn;
            Instruction newdefault;
            if(insn instanceof Instruction_Lookupswitch)
            {
                switchinsn = (Instruction_Lookupswitch)insn;
                newdefault = (Instruction)replacedInsns.get(((Instruction_Lookupswitch) (switchinsn)).default_inst);
                if(newdefault != null)
                {
                    switchinsn.default_inst = newdefault;
                    newdefault.labelled = true;
                }
                int i = 0;
                do
                {
                    if(i >= ((Instruction_Lookupswitch) (switchinsn)).npairs)
                        continue label0;
                    Instruction newtgt = (Instruction)replacedInsns.get(((Instruction_Lookupswitch) (switchinsn)).match_insts[i]);
                    if(newtgt != null)
                    {
                        ((Instruction_Lookupswitch) (switchinsn)).match_insts[i] = newtgt;
                        newtgt.labelled = true;
                    }
                    i++;
                } while(true);
            }
            if(!(insn instanceof Instruction_Tableswitch))
                continue;
            switchinsn = (Instruction_Tableswitch)insn;
            newdefault = (Instruction)replacedInsns.get(switchinsn.default_inst);
            if(newdefault != null)
            {
                switchinsn.default_inst = newdefault;
                newdefault.labelled = true;
            }
            for(int i = 0; i <= switchinsn.high - switchinsn.low; i++)
            {
                Instruction newtgt = (Instruction)replacedInsns.get(switchinsn.jump_insts[i]);
                if(newtgt != null)
                {
                    switchinsn.jump_insts[i] = newtgt;
                    newtgt.labelled = true;
                }
            }

        }

    }

    private void adjustExceptionTable()
    {
        Code_attribute codeAttribute = method.locate_code_attribute();
        for(int i = 0; i < codeAttribute.exception_table_length; i++)
        {
            exception_table_entry entry = codeAttribute.exception_table[i];
            Instruction oldinsn = entry.start_inst;
            Instruction newinsn = (Instruction)replacedInsns.get(oldinsn);
            if(newinsn != null)
                entry.start_inst = newinsn;
            oldinsn = entry.end_inst;
            if(entry.end_inst != null)
            {
                newinsn = (Instruction)replacedInsns.get(oldinsn);
                if(newinsn != null)
                    entry.end_inst = newinsn;
            }
            oldinsn = entry.handler_inst;
            newinsn = (Instruction)replacedInsns.get(oldinsn);
            if(newinsn != null)
                entry.handler_inst = newinsn;
        }

    }

    private void adjustLineNumberTable()
    {
        if(!Options.v().keep_line_number() || method.code_attr == null)
            return;
        attribute_info attributes[] = method.code_attr.attributes;
        attribute_info aattribute_info[] = attributes;
        int i = aattribute_info.length;
        for(int j = 0; j < i; j++)
        {
            attribute_info element = aattribute_info[j];
            if(!(element instanceof LineNumberTable_attribute))
                continue;
            LineNumberTable_attribute lntattr = (LineNumberTable_attribute)element;
            line_number_table_entry aline_number_table_entry[] = lntattr.line_number_table;
            int k = aline_number_table_entry.length;
            for(int l = 0; l < k; l++)
            {
                line_number_table_entry element0 = aline_number_table_entry[l];
                Instruction oldinst = element0.start_inst;
                Instruction newinst = (Instruction)replacedInsns.get(oldinst);
                if(newinst != null)
                    element0.start_inst = newinst;
            }

        }

    }

    public Instruction reconstructInstructions()
    {
        if(cfg != null)
            return cfg.head;
        else
            return null;
    }

    public boolean jimplify(cp_info constant_pool[], int this_class, BootstrapMethods_attribute bootstrap_methods_attribute, JimpleBody listBody)
    {
        this.bootstrap_methods_attribute = bootstrap_methods_attribute;
        Chain units = listBody.getUnits();
        this.listBody = listBody;
        this.units = units;
        instructionToFirstStmt = new HashMap();
        instructionToLastStmt = new HashMap();
        jmethod = listBody.getMethod();
        cm = Scene.v();
        Set initialLocals = new ArraySet();
        List parameterTypes = jmethod.getParameterTypes();
        Code_attribute ca = method.locate_code_attribute();
        LocalVariableTable_attribute la = ca.findLocalVariableTable();
        LocalVariableTypeTable_attribute lt = ca.findLocalVariableTypeTable();
        Util.v().bodySetup(la, lt, constant_pool);
        boolean isStatic = Modifier.isStatic(jmethod.getModifiers());
        int currentLocalIndex = 0;
        if(!isStatic)
        {
            Local local = Util.v().getLocalForParameter(listBody, currentLocalIndex);
            currentLocalIndex++;
            units.add(Jimple.v().newIdentityStmt(local, Jimple.v().newThisRef(jmethod.getDeclaringClass().getType())));
        }
        Iterator typeIt = parameterTypes.iterator();
        for(int argCount = 0; typeIt.hasNext(); argCount++)
        {
            Local local = Util.v().getLocalForParameter(listBody, currentLocalIndex);
            Type type = (Type)typeIt.next();
            initialLocals.add(local);
            units.add(Jimple.v().newIdentityStmt(local, Jimple.v().newParameterRef(type, argCount)));
            if(type.equals(DoubleType.v()) || type.equals(LongType.v()))
                currentLocalIndex += 2;
            else
                currentLocalIndex++;
        }

        Util.v().resetEasyNames();
        jimplify(constant_pool, this_class);
        return true;
    }

    private void buildInsnCFGfromBBCFG()
    {
        for(BasicBlock block = cfg; block != null; block = block.next)
        {
            Instruction insn;
            for(insn = block.head; insn != block.tail; insn = insn.next)
            {
                Instruction succs[] = new Instruction[1];
                succs[0] = insn.next;
                insn.succs = succs;
            }

            Vector bsucc = block.succ;
            int size = bsucc.size();
            Instruction succs[] = new Instruction[size];
            for(int i = 0; i < size; i++)
                succs[i] = ((BasicBlock)bsucc.elementAt(i)).head;

            insn.succs = succs;
        }

    }

    void jimplify(cp_info constant_pool[], int this_class)
    {
label0:
        {
            Code_attribute codeAttribute = method.locate_code_attribute();
            Set handlerInstructions = new ArraySet();
            Map handlerInstructionToException = new HashMap();
            buildInsnCFGfromBBCFG();
            for(int i = 0; i < codeAttribute.exception_table_length; i++)
            {
                Instruction startIns = codeAttribute.exception_table[i].start_inst;
                Instruction endIns = codeAttribute.exception_table[i].end_inst;
                Instruction handlerIns = codeAttribute.exception_table[i].handler_inst;
                handlerInstructions.add(handlerIns);
                int catchType = codeAttribute.exception_table[i].catch_type;
                SootClass exception;
                if(catchType != 0)
                {
                    CONSTANT_Class_info classinfo = (CONSTANT_Class_info)constant_pool[catchType];
                    String name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[classinfo.name_index]).convert();
                    name = name.replace('/', '.');
                    exception = cm.getSootClass(name);
                } else
                {
                    exception = cm.getSootClass("java.lang.Throwable");
                }
                handlerInstructionToException.put(handlerIns, exception);
                if(startIns == endIns)
                    throw new RuntimeException("Empty catch range for exception handler");
                Instruction ins = startIns;
                do
                {
                    Instruction succs[] = ins.succs;
                    Instruction newsuccs[] = new Instruction[succs.length + 1];
                    System.arraycopy(succs, 0, newsuccs, 0, succs.length);
                    newsuccs[succs.length] = handlerIns;
                    ins.succs = newsuccs;
                    ins = ins.next;
                } while(ins != endIns && ins != null);
            }

            Set reachableInstructions = new HashSet();
            LinkedList instructionsToVisit = new LinkedList();
            reachableInstructions.add(firstInstruction);
            instructionsToVisit.addLast(firstInstruction);
            while(!instructionsToVisit.isEmpty()) 
            {
                Instruction ins = (Instruction)instructionsToVisit.removeFirst();
                Instruction succs[] = ins.succs;
                Instruction ainstruction[] = succs;
                int j = ainstruction.length;
                int l = 0;
                while(l < j) 
                {
                    Instruction succ = ainstruction[l];
                    if(!reachableInstructions.contains(succ))
                    {
                        reachableInstructions.add(succ);
                        instructionsToVisit.addLast(succ);
                    }
                    l++;
                }
            }
            Map instructionToTypeStack = new HashMap();
            Map instructionToPostTypeStack = new HashMap();
            Set visitedInstructions = new HashSet();
            List changedInstructions = new ArrayList();
            TypeStack initialTypeStack = TypeStack.v();
            instructionToTypeStack.put(firstInstruction, initialTypeStack);
            visitedInstructions.add(firstInstruction);
            changedInstructions.add(firstInstruction);
            while(!changedInstructions.isEmpty()) 
            {
                Instruction ins = (Instruction)changedInstructions.get(0);
                changedInstructions.remove(0);
                OutFlow ret = processFlow(ins, (TypeStack)instructionToTypeStack.get(ins), constant_pool);
                instructionToPostTypeStack.put(ins, ret.typeStack);
                Instruction successors[] = ins.succs;
                Instruction ainstruction1[] = successors;
                int j1 = ainstruction1.length;
                int k1 = 0;
                while(k1 < j1) 
                {
                    Instruction s = ainstruction1[k1];
                    if(!visitedInstructions.contains(s))
                    {
                        if(handlerInstructions.contains(s))
                        {
                            TypeStack exceptionTypeStack = TypeStack.v().push(RefType.v(((SootClass)handlerInstructionToException.get(s)).getName()));
                            instructionToTypeStack.put(s, exceptionTypeStack);
                        } else
                        {
                            instructionToTypeStack.put(s, ret.typeStack);
                        }
                        visitedInstructions.add(s);
                        changedInstructions.add(s);
                    } else
                    {
                        TypeStack oldTypeStack = (TypeStack)instructionToTypeStack.get(s);
                        TypeStack newTypeStack;
                        if(handlerInstructions.contains(s))
                        {
                            TypeStack exceptionTypeStack = TypeStack.v().push(RefType.v(((SootClass)handlerInstructionToException.get(s)).getName()));
                            newTypeStack = exceptionTypeStack;
                        } else
                        {
                            try
                            {
                                newTypeStack = ret.typeStack.merge(oldTypeStack);
                            }
                            catch(RuntimeException re)
                            {
                                logger.debug((new StringBuilder()).append("Considering ").append(s).toString());
                                throw re;
                            }
                        }
                        if(!newTypeStack.equals(oldTypeStack))
                            changedInstructions.add(s);
                        instructionToTypeStack.put(s, newTypeStack);
                    }
                    k1++;
                }
            }
label1:
            for(BasicBlock b = cfg; b != null; b = b.next)
            {
                Instruction ins = b.head;
                b.statements = new ArrayList();
                List blockStatements = b.statements;
                do
                {
                    List statementsForIns = new ArrayList();
                    if(reachableInstructions.contains(ins))
                        generateJimple(ins, (TypeStack)instructionToTypeStack.get(ins), (TypeStack)instructionToPostTypeStack.get(ins), constant_pool, statementsForIns, b);
                    else
                        statementsForIns.add(Jimple.v().newNopStmt());
                    if(!statementsForIns.isEmpty())
                    {
                        for(int i = 0; i < statementsForIns.size(); i++)
                        {
                            units.add(statementsForIns.get(i));
                            blockStatements.add(statementsForIns.get(i));
                        }

                        instructionToFirstStmt.put(ins, statementsForIns.get(0));
                        instructionToLastStmt.put(ins, statementsForIns.get(statementsForIns.size() - 1));
                    }
                    if(ins == b.tail)
                        continue label1;
                    ins = ins.next;
                } while(true);
            }

            jimpleTargetFixup();
            Map targetToHandler = new HashMap();
            for(int i = 0; i < codeAttribute.exception_table_length; i++)
            {
                Instruction startIns = codeAttribute.exception_table[i].start_inst;
                Instruction endIns = codeAttribute.exception_table[i].end_inst;
                Instruction targetIns = codeAttribute.exception_table[i].handler_inst;
                if(!instructionToFirstStmt.containsKey(startIns) || endIns != null && !instructionToLastStmt.containsKey(endIns))
                    throw new RuntimeException("Exception range does not coincide with jimple instructions");
                if(!instructionToFirstStmt.containsKey(targetIns))
                    throw new RuntimeException("Exception handler does not coincide with jimple instruction");
                int catchType = codeAttribute.exception_table[i].catch_type;
                SootClass exception;
                if(catchType != 0)
                {
                    CONSTANT_Class_info classinfo = (CONSTANT_Class_info)constant_pool[catchType];
                    String name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[classinfo.name_index]).convert();
                    name = name.replace('/', '.');
                    exception = cm.getSootClass(name);
                } else
                {
                    exception = cm.getSootClass("java.lang.Throwable");
                }
                Stmt firstTargetStmt = (Stmt)instructionToFirstStmt.get(targetIns);
                Stmt newTarget;
                if(targetToHandler.containsKey(firstTargetStmt))
                {
                    newTarget = (Stmt)targetToHandler.get(firstTargetStmt);
                } else
                {
                    Local local = Util.v().getLocalCreatingIfNecessary(listBody, "$stack0", UnknownType.v());
                    newTarget = Jimple.v().newIdentityStmt(local, Jimple.v().newCaughtExceptionRef());
                    ((PatchingChain)units).insertBeforeNoRedirect(newTarget, firstTargetStmt);
                    targetToHandler.put(firstTargetStmt, newTarget);
                    if(units.getFirst() != newTarget)
                    {
                        Unit prev = (Unit)units.getPredOf(newTarget);
                        if(prev != null && prev.fallsThrough())
                            units.insertAfter(Jimple.v().newGotoStmt(firstTargetStmt), prev);
                    }
                }
                Stmt firstStmt = (Stmt)instructionToFirstStmt.get(startIns);
                Stmt afterEndStmt;
                if(endIns == null)
                {
                    afterEndStmt = (Stmt)units.getLast();
                } else
                {
                    afterEndStmt = (Stmt)instructionToLastStmt.get(endIns);
                    IdentityStmt catchStart = (IdentityStmt)targetToHandler.get(afterEndStmt);
                    if(catchStart != null)
                    {
                        if(catchStart != units.getPredOf(afterEndStmt))
                            throw new IllegalStateException("Assertion failure: catchStart != pred of afterEndStmt");
                        afterEndStmt = catchStart;
                    }
                }
                soot.Trap trap = Jimple.v().newTrap(exception, firstStmt, afterEndStmt, newTarget);
                listBody.getTraps().add(trap);
            }

            if(!Options.v().keep_line_number())
                break label0;
            HashMap stmtstags = new HashMap();
            LinkedList startstmts = new LinkedList();
            attribute_info attrs[] = codeAttribute.attributes;
            attribute_info aattribute_info[] = attrs;
            int k = aattribute_info.length;
            for(int i1 = 0; i1 < k; i1++)
            {
                attribute_info element = aattribute_info[i1];
                if(!(element instanceof LineNumberTable_attribute))
                    continue;
                LineNumberTable_attribute lntattr = (LineNumberTable_attribute)element;
                line_number_table_entry aline_number_table_entry[] = lntattr.line_number_table;
                int l1 = aline_number_table_entry.length;
                for(int i2 = 0; i2 < l1; i2++)
                {
                    line_number_table_entry element0 = aline_number_table_entry[i2];
                    Stmt start_stmt = (Stmt)instructionToFirstStmt.get(element0.start_inst);
                    if(start_stmt != null)
                    {
                        LineNumberTag lntag = new LineNumberTag(element0.line_number);
                        stmtstags.put(start_stmt, lntag);
                        startstmts.add(start_stmt);
                    }
                }

            }

            Iterator stmtIt = (new ArrayList(stmtstags.keySet())).iterator();
            do
            {
                if(!stmtIt.hasNext())
                    break;
                Stmt stmt = (Stmt)stmtIt.next();
                Stmt pred = stmt;
                Tag tag = (Tag)stmtstags.get(stmt);
                do
                {
                    pred = (Stmt)units.getPredOf(pred);
                    if(pred == null || !(pred instanceof IdentityStmt))
                        break;
                    stmtstags.put(pred, tag);
                    pred.addTag(tag);
                } while(true);
            } while(true);
            for(int i = 0; i < startstmts.size(); i++)
            {
                Stmt stmt = (Stmt)startstmts.get(i);
                Tag tag = (Tag)stmtstags.get(stmt);
                stmt.addTag(tag);
                for(stmt = (Stmt)units.getSuccOf(stmt); stmt != null && !stmtstags.containsKey(stmt); stmt = (Stmt)units.getSuccOf(stmt))
                    stmt.addTag(tag);

            }

        }
    }

    private Type byteCodeTypeOf(Type type)
    {
        if(type.equals(ShortType.v()) || type.equals(CharType.v()) || type.equals(ByteType.v()) || type.equals(BooleanType.v()))
            return IntType.v();
        else
            return type;
    }

    OutFlow processFlow(Instruction ins, TypeStack typeStack, cp_info constant_pool[])
    {
        int x = ins.code & 0xff;
        switch(x)
        {
        case 0: // '\0'
        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        case 132: 
        case 145: 
        case 146: 
        case 147: 
        case 167: 
        case 169: 
        case 177: 
        case 191: 
        case 200: 
        case 202: 
        case 209: 
            break;

        case 16: // '\020'
        {
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 17: // '\021'
        {
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 18: // '\022'
        {
            return processCPEntry(constant_pool, ((Instruction_Ldc1)ins).arg_b, typeStack, jmethod);
        }

        case 19: // '\023'
        case 20: // '\024'
        {
            return processCPEntry(constant_pool, ((Instruction_intindex)ins).arg_i, typeStack, jmethod);
        }

        case 1: // '\001'
        {
            typeStack = typeStack.push(RefType.v("java.lang.Object"));
            break;
        }

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        {
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 9: // '\t'
        case 10: // '\n'
        {
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        {
            typeStack = typeStack.push(FloatType.v());
            break;
        }

        case 14: // '\016'
        case 15: // '\017'
        {
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
            break;
        }

        case 21: // '\025'
        {
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 23: // '\027'
        {
            typeStack = typeStack.push(FloatType.v());
            break;
        }

        case 25: // '\031'
        {
            typeStack = typeStack.push(RefType.v("java.lang.Object"));
            break;
        }

        case 24: // '\030'
        {
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
            break;
        }

        case 22: // '\026'
        {
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        {
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
        {
            typeStack = typeStack.push(FloatType.v());
            break;
        }

        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
        {
            typeStack = typeStack.push(RefType.v("java.lang.Object"));
            break;
        }

        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        {
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 38: // '&'
        case 39: // '\''
        case 40: // '('
        case 41: // ')'
        {
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
            break;
        }

        case 54: // '6'
        {
            typeStack = popSafe(typeStack, IntType.v());
            break;
        }

        case 56: // '8'
        {
            typeStack = popSafe(typeStack, FloatType.v());
            break;
        }

        case 58: // ':'
        {
            typeStack = typeStack.pop();
            break;
        }

        case 55: // '7'
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            break;
        }

        case 57: // '9'
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            break;
        }

        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        {
            typeStack = popSafe(typeStack, IntType.v());
            break;
        }

        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        {
            typeStack = popSafe(typeStack, FloatType.v());
            break;
        }

        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        {
            if(!(typeStack.top() instanceof StmtAddressType) && !(typeStack.top() instanceof RefType) && !(typeStack.top() instanceof ArrayType))
                throw new RuntimeException((new StringBuilder()).append("Astore failed, invalid stack type: ").append(typeStack.top()).toString());
            typeStack = typeStack.pop();
            break;
        }

        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            break;
        }

        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            break;
        }

        case 196: 
        {
            throw new RuntimeException("Wide instruction should not be encountered");
        }

        case 188: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            Type baseType = jimpleTypeOfAtype(((Instruction_Newarray)ins).atype);
            typeStack = typeStack.push(ArrayType.v(baseType, 1));
            break;
        }

        case 189: 
        {
            CONSTANT_Class_info c = (CONSTANT_Class_info)constant_pool[((Instruction_Anewarray)ins).arg_i];
            String name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[c.name_index]).convert();
            name = name.replace('/', '.');
            Type baseType;
            if(name.startsWith("["))
            {
                String baseName = getClassName(constant_pool, ((Instruction_Anewarray)ins).arg_i);
                baseType = Util.v().jimpleTypeOfFieldDescriptor(baseName);
            } else
            {
                baseType = RefType.v(name);
            }
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = typeStack.push(baseType.makeArrayType());
            break;
        }

        case 197: 
        {
            int bdims = ((Instruction_Multianewarray)ins).dims;
            CONSTANT_Class_info c = (CONSTANT_Class_info)constant_pool[((Instruction_Multianewarray)ins).arg_i];
            String arrayDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[c.name_index]).convert();
            ArrayType arrayType = (ArrayType)Util.v().jimpleTypeOfFieldDescriptor(arrayDescriptor);
            for(int j = 0; j < bdims; j++)
                typeStack = popSafe(typeStack, IntType.v());

            typeStack = typeStack.push(arrayType);
            break;
        }

        case 190: 
        {
            typeStack = popSafeRefType(typeStack);
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 46: // '.'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafeRefType(typeStack);
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 48: // '0'
        {
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = popSafeRefType(typeStack);
            typeStack = typeStack.push(FloatType.v());
            break;
        }

        case 50: // '2'
        {
            typeStack = popSafe(typeStack, IntType.v());
            if(typeStack.top() instanceof ArrayType)
            {
                ArrayType arrayType = (ArrayType)typeStack.top();
                typeStack = popSafeRefType(typeStack);
                if(arrayType.numDimensions == 1)
                    typeStack = typeStack.push(arrayType.baseType);
                else
                    typeStack = typeStack.push(ArrayType.v(arrayType.baseType, arrayType.numDimensions - 1));
            } else
            {
                typeStack = popSafeRefType(typeStack);
                typeStack = typeStack.push(RefType.v("java.lang.Object"));
            }
            break;
        }

        case 47: // '/'
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafeRefType(typeStack);
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 49: // '1'
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafeRefType(typeStack);
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
            break;
        }

        case 79: // 'O'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 83: // 'S'
        {
            typeStack = popSafeRefType(typeStack);
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 81: // 'Q'
        {
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 80: // 'P'
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 82: // 'R'
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 87: // 'W'
        {
            typeStack = typeStack.pop();
            break;
        }

        case 88: // 'X'
        {
            typeStack = typeStack.pop();
            typeStack = typeStack.pop();
            break;
        }

        case 89: // 'Y'
        {
            typeStack = typeStack.push(typeStack.top());
            break;
        }

        case 92: // '\\'
        {
            Type topType = typeStack.get(typeStack.topIndex());
            Type secondType = typeStack.get(typeStack.topIndex() - 1);
            typeStack = typeStack.push(secondType).push(topType);
            break;
        }

        case 90: // 'Z'
        {
            Type topType = typeStack.get(typeStack.topIndex());
            Type secondType = typeStack.get(typeStack.topIndex() - 1);
            typeStack = typeStack.pop().pop();
            typeStack = typeStack.push(topType).push(secondType).push(topType);
            break;
        }

        case 91: // '['
        {
            Type topType = typeStack.get(typeStack.topIndex());
            Type secondType = typeStack.get(typeStack.topIndex() - 1);
            Type thirdType = typeStack.get(typeStack.topIndex() - 2);
            typeStack = typeStack.pop().pop().pop();
            typeStack = typeStack.push(topType).push(thirdType).push(secondType).push(topType);
            break;
        }

        case 93: // ']'
        {
            Type topType = typeStack.get(typeStack.topIndex());
            Type secondType = typeStack.get(typeStack.topIndex() - 1);
            Type thirdType = typeStack.get(typeStack.topIndex() - 2);
            typeStack = typeStack.pop().pop().pop();
            typeStack = typeStack.push(secondType).push(topType).push(thirdType).push(secondType).push(topType);
            break;
        }

        case 94: // '^'
        {
            Type topType = typeStack.get(typeStack.topIndex());
            Type secondType = typeStack.get(typeStack.topIndex() - 1);
            Type thirdType = typeStack.get(typeStack.topIndex() - 2);
            Type fourthType = typeStack.get(typeStack.topIndex() - 3);
            typeStack = typeStack.pop().pop().pop().pop();
            typeStack = typeStack.push(secondType).push(topType).push(fourthType).push(thirdType).push(secondType).push(topType);
            break;
        }

        case 95: // '_'
        {
            Type topType = typeStack.top();
            typeStack = typeStack.pop();
            Type secondType = typeStack.top();
            typeStack = typeStack.pop();
            typeStack = typeStack.push(topType);
            typeStack = typeStack.push(secondType);
            break;
        }

        case 96: // '`'
        case 100: // 'd'
        case 104: // 'h'
        case 108: // 'l'
        case 112: // 'p'
        case 120: // 'x'
        case 122: // 'z'
        case 124: // '|'
        case 126: // '~'
        case 128: 
        case 130: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 121: // 'y'
        case 123: // '{'
        case 125: // '}'
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 97: // 'a'
        case 101: // 'e'
        case 105: // 'i'
        case 109: // 'm'
        case 113: // 'q'
        case 127: // '\177'
        case 129: 
        case 131: 
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 98: // 'b'
        case 102: // 'f'
        case 106: // 'j'
        case 110: // 'n'
        case 114: // 'r'
        {
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = typeStack.push(FloatType.v());
            break;
        }

        case 99: // 'c'
        case 103: // 'g'
        case 107: // 'k'
        case 111: // 'o'
        case 115: // 's'
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
            break;
        }

        case 133: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 134: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = typeStack.push(FloatType.v());
            break;
        }

        case 135: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
            break;
        }

        case 136: 
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 137: 
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = typeStack.push(FloatType.v());
            break;
        }

        case 138: 
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
            break;
        }

        case 139: 
        {
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 140: 
        {
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 141: 
        {
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
            break;
        }

        case 142: 
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 143: 
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
            break;
        }

        case 144: 
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            typeStack = typeStack.push(FloatType.v());
            break;
        }

        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            break;
        }

        case 198: 
        case 199: 
        {
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 159: 
        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            typeStack = popSafe(typeStack, IntType.v());
            break;
        }

        case 148: 
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 149: 
        case 150: 
        {
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = popSafe(typeStack, FloatType.v());
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 151: 
        case 152: 
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 165: 
        case 166: 
        {
            typeStack = popSafeRefType(typeStack);
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 168: 
        case 201: 
        {
            typeStack = typeStack.push(StmtAddressType.v());
            break;
        }

        case 172: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            break;
        }

        case 174: 
        {
            typeStack = popSafe(typeStack, FloatType.v());
            break;
        }

        case 176: 
        {
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 175: 
        {
            typeStack = popSafe(typeStack, Double2ndHalfType.v());
            typeStack = popSafe(typeStack, DoubleType.v());
            break;
        }

        case 173: 
        {
            typeStack = popSafe(typeStack, Long2ndHalfType.v());
            typeStack = popSafe(typeStack, LongType.v());
            break;
        }

        case 170: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            break;
        }

        case 171: 
        {
            typeStack = popSafe(typeStack, IntType.v());
            break;
        }

        case 181: 
        {
            Type type = byteCodeTypeOf(jimpleTypeOfFieldInFieldRef(cm, constant_pool, ((Instruction_Putfield)ins).arg_i));
            if(type.equals(DoubleType.v()))
            {
                typeStack = popSafe(typeStack, Double2ndHalfType.v());
                typeStack = popSafe(typeStack, DoubleType.v());
            } else
            if(type.equals(LongType.v()))
            {
                typeStack = popSafe(typeStack, Long2ndHalfType.v());
                typeStack = popSafe(typeStack, LongType.v());
            } else
            if(type instanceof RefType)
                typeStack = popSafeRefType(typeStack);
            else
                typeStack = popSafe(typeStack, type);
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 180: 
        {
            Type type = byteCodeTypeOf(jimpleTypeOfFieldInFieldRef(cm, constant_pool, ((Instruction_Getfield)ins).arg_i));
            typeStack = popSafeRefType(typeStack);
            if(type.equals(DoubleType.v()))
            {
                typeStack = typeStack.push(DoubleType.v());
                typeStack = typeStack.push(Double2ndHalfType.v());
                break;
            }
            if(type.equals(LongType.v()))
            {
                typeStack = typeStack.push(LongType.v());
                typeStack = typeStack.push(Long2ndHalfType.v());
            } else
            {
                typeStack = typeStack.push(type);
            }
            break;
        }

        case 179: 
        {
            Type type = byteCodeTypeOf(jimpleTypeOfFieldInFieldRef(cm, constant_pool, ((Instruction_Putstatic)ins).arg_i));
            if(type.equals(DoubleType.v()))
            {
                typeStack = popSafe(typeStack, Double2ndHalfType.v());
                typeStack = popSafe(typeStack, DoubleType.v());
                break;
            }
            if(type.equals(LongType.v()))
            {
                typeStack = popSafe(typeStack, Long2ndHalfType.v());
                typeStack = popSafe(typeStack, LongType.v());
                break;
            }
            if(type instanceof RefType)
                typeStack = popSafeRefType(typeStack);
            else
                typeStack = popSafe(typeStack, type);
            break;
        }

        case 178: 
        {
            Type type = byteCodeTypeOf(jimpleTypeOfFieldInFieldRef(cm, constant_pool, ((Instruction_Getstatic)ins).arg_i));
            if(type.equals(DoubleType.v()))
            {
                typeStack = typeStack.push(DoubleType.v());
                typeStack = typeStack.push(Double2ndHalfType.v());
                break;
            }
            if(type.equals(LongType.v()))
            {
                typeStack = typeStack.push(LongType.v());
                typeStack = typeStack.push(Long2ndHalfType.v());
            } else
            {
                typeStack = typeStack.push(type);
            }
            break;
        }

        case 186: 
        {
            Instruction_Invokedynamic iv = (Instruction_Invokedynamic)ins;
            CONSTANT_InvokeDynamic_info iv_info = (CONSTANT_InvokeDynamic_info)constant_pool[iv.invoke_dynamic_index];
            int args = cp_info.countParams(constant_pool, iv_info.name_and_type_index);
            Type returnType = byteCodeTypeOf(jimpleReturnTypeOfNameAndType(cm, constant_pool, iv_info.name_and_type_index));
            for(int j = args - 1; j >= 0; j--)
            {
                if(typeStack.top().equals(Long2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Long2ndHalfType.v());
                    typeStack = popSafe(typeStack, LongType.v());
                    continue;
                }
                if(typeStack.top().equals(Double2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Double2ndHalfType.v());
                    typeStack = popSafe(typeStack, DoubleType.v());
                } else
                {
                    typeStack = popSafe(typeStack, typeStack.top());
                }
            }

            if(!returnType.equals(VoidType.v()))
                typeStack = smartPush(typeStack, returnType);
            break;
        }

        case 182: 
        {
            Instruction_Invokevirtual iv = (Instruction_Invokevirtual)ins;
            int args = cp_info.countParams(constant_pool, iv.arg_i);
            Type returnType = byteCodeTypeOf(jimpleReturnTypeOfMethodRef(cm, constant_pool, iv.arg_i));
            for(int j = args - 1; j >= 0; j--)
            {
                if(typeStack.top().equals(Long2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Long2ndHalfType.v());
                    typeStack = popSafe(typeStack, LongType.v());
                    continue;
                }
                if(typeStack.top().equals(Double2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Double2ndHalfType.v());
                    typeStack = popSafe(typeStack, DoubleType.v());
                } else
                {
                    typeStack = popSafe(typeStack, typeStack.top());
                }
            }

            typeStack = popSafeRefType(typeStack);
            if(!returnType.equals(VoidType.v()))
                typeStack = smartPush(typeStack, returnType);
            break;
        }

        case 183: 
        {
            Instruction_Invokenonvirtual iv = (Instruction_Invokenonvirtual)ins;
            int args = cp_info.countParams(constant_pool, iv.arg_i);
            Type returnType = byteCodeTypeOf(jimpleReturnTypeOfMethodRef(cm, constant_pool, iv.arg_i));
            for(int j = args - 1; j >= 0; j--)
            {
                if(typeStack.top().equals(Long2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Long2ndHalfType.v());
                    typeStack = popSafe(typeStack, LongType.v());
                    continue;
                }
                if(typeStack.top().equals(Double2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Double2ndHalfType.v());
                    typeStack = popSafe(typeStack, DoubleType.v());
                } else
                {
                    typeStack = popSafe(typeStack, typeStack.top());
                }
            }

            typeStack = popSafeRefType(typeStack);
            if(!returnType.equals(VoidType.v()))
                typeStack = smartPush(typeStack, returnType);
            break;
        }

        case 184: 
        {
            Instruction_Invokestatic iv = (Instruction_Invokestatic)ins;
            int args = cp_info.countParams(constant_pool, iv.arg_i);
            Type returnType = byteCodeTypeOf(jimpleReturnTypeOfMethodRef(cm, constant_pool, iv.arg_i));
            for(int j = args - 1; j >= 0; j--)
            {
                if(typeStack.top().equals(Long2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Long2ndHalfType.v());
                    typeStack = popSafe(typeStack, LongType.v());
                    continue;
                }
                if(typeStack.top().equals(Double2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Double2ndHalfType.v());
                    typeStack = popSafe(typeStack, DoubleType.v());
                } else
                {
                    typeStack = popSafe(typeStack, typeStack.top());
                }
            }

            if(!returnType.equals(VoidType.v()))
                typeStack = smartPush(typeStack, returnType);
            break;
        }

        case 185: 
        {
            Instruction_Invokeinterface iv = (Instruction_Invokeinterface)ins;
            int args = cp_info.countParams(constant_pool, iv.arg_i);
            Type returnType = byteCodeTypeOf(jimpleReturnTypeOfInterfaceMethodRef(cm, constant_pool, iv.arg_i));
            for(int j = args - 1; j >= 0; j--)
            {
                if(typeStack.top().equals(Long2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Long2ndHalfType.v());
                    typeStack = popSafe(typeStack, LongType.v());
                    continue;
                }
                if(typeStack.top().equals(Double2ndHalfType.v()))
                {
                    typeStack = popSafe(typeStack, Double2ndHalfType.v());
                    typeStack = popSafe(typeStack, DoubleType.v());
                } else
                {
                    typeStack = popSafe(typeStack, typeStack.top());
                }
            }

            typeStack = popSafeRefType(typeStack);
            if(!returnType.equals(VoidType.v()))
                typeStack = smartPush(typeStack, returnType);
            break;
        }

        case 187: 
        {
            Type type = RefType.v(getClassName(constant_pool, ((Instruction_New)ins).arg_i));
            typeStack = typeStack.push(type);
            break;
        }

        case 192: 
        {
            String className = getClassName(constant_pool, ((Instruction_Checkcast)ins).arg_i);
            Type castType;
            if(className.startsWith("["))
                castType = Util.v().jimpleTypeOfFieldDescriptor(getClassName(constant_pool, ((Instruction_Checkcast)ins).arg_i));
            else
                castType = RefType.v(className);
            typeStack = popSafeRefType(typeStack);
            typeStack = typeStack.push(castType);
            break;
        }

        case 193: 
        {
            typeStack = popSafeRefType(typeStack);
            typeStack = typeStack.push(IntType.v());
            break;
        }

        case 194: 
        {
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 195: 
        {
            typeStack = popSafeRefType(typeStack);
            break;
        }

        case 203: 
        case 204: 
        case 205: 
        case 206: 
        case 207: 
        case 208: 
        default:
        {
            throw new RuntimeException((new StringBuilder()).append("processFlow failed: Unknown bytecode instruction: ").append(x).toString());
        }
        }
        return new OutFlow(typeStack);
    }

    private Type jimpleTypeOfFieldInFieldRef(Scene cm, cp_info constant_pool[], int index)
    {
        CONSTANT_Fieldref_info fr = (CONSTANT_Fieldref_info)(CONSTANT_Fieldref_info)constant_pool[index];
        CONSTANT_NameAndType_info nat = (CONSTANT_NameAndType_info)(CONSTANT_NameAndType_info)constant_pool[fr.name_and_type_index];
        String fieldDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[nat.descriptor_index]).convert();
        return Util.v().jimpleTypeOfFieldDescriptor(fieldDescriptor);
    }

    private Type jimpleReturnTypeOfNameAndType(Scene cm, cp_info constant_pool[], int index)
    {
        CONSTANT_NameAndType_info nat = (CONSTANT_NameAndType_info)(CONSTANT_NameAndType_info)constant_pool[index];
        String methodDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[nat.descriptor_index]).convert();
        return Util.v().jimpleReturnTypeOfMethodDescriptor(methodDescriptor);
    }

    private Type jimpleReturnTypeOfMethodRef(Scene cm, cp_info constant_pool[], int index)
    {
        CONSTANT_Methodref_info mr = (CONSTANT_Methodref_info)(CONSTANT_Methodref_info)constant_pool[index];
        CONSTANT_NameAndType_info nat = (CONSTANT_NameAndType_info)(CONSTANT_NameAndType_info)constant_pool[mr.name_and_type_index];
        String methodDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[nat.descriptor_index]).convert();
        return Util.v().jimpleReturnTypeOfMethodDescriptor(methodDescriptor);
    }

    private Type jimpleReturnTypeOfInterfaceMethodRef(Scene cm, cp_info constant_pool[], int index)
    {
        CONSTANT_InterfaceMethodref_info mr = (CONSTANT_InterfaceMethodref_info)(CONSTANT_InterfaceMethodref_info)constant_pool[index];
        CONSTANT_NameAndType_info nat = (CONSTANT_NameAndType_info)(CONSTANT_NameAndType_info)constant_pool[mr.name_and_type_index];
        String methodDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[nat.descriptor_index]).convert();
        return Util.v().jimpleReturnTypeOfMethodDescriptor(methodDescriptor);
    }

    private OutFlow processCPEntry(cp_info constant_pool[], int i, TypeStack typeStack, SootMethod jmethod)
    {
        cp_info c = constant_pool[i];
        if(c instanceof CONSTANT_Integer_info)
            typeStack = typeStack.push(IntType.v());
        else
        if(c instanceof CONSTANT_Float_info)
            typeStack = typeStack.push(FloatType.v());
        else
        if(c instanceof CONSTANT_Long_info)
        {
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
        } else
        if(c instanceof CONSTANT_Double_info)
        {
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
        } else
        if(c instanceof CONSTANT_String_info)
            typeStack = typeStack.push(RefType.v("java.lang.String"));
        else
        if(c instanceof CONSTANT_Utf8_info)
            typeStack = typeStack.push(RefType.v("java.lang.String"));
        else
        if(c instanceof CONSTANT_Class_info)
        {
            CONSTANT_Class_info info = (CONSTANT_Class_info)c;
            String name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[info.name_index]).convert();
            name = name.replace('/', '.');
            if(name.charAt(0) == '[')
            {
                int dim;
                for(dim = 0; name.charAt(dim) == '['; dim++);
                Type baseType = null;
                char typeIndicator = name.charAt(dim);
                switch(typeIndicator)
                {
                case 73: // 'I'
                    baseType = IntType.v();
                    break;

                case 67: // 'C'
                    baseType = CharType.v();
                    break;

                case 70: // 'F'
                    baseType = FloatType.v();
                    break;

                case 68: // 'D'
                    baseType = DoubleType.v();
                    break;

                case 66: // 'B'
                    baseType = ByteType.v();
                    break;

                case 83: // 'S'
                    baseType = ShortType.v();
                    break;

                case 90: // 'Z'
                    baseType = BooleanType.v();
                    break;

                case 74: // 'J'
                    baseType = LongType.v();
                    break;

                case 76: // 'L'
                    baseType = RefType.v(name.substring(dim + 1, name.length() - 1));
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
                case 86: // 'V'
                case 87: // 'W'
                case 88: // 'X'
                case 89: // 'Y'
                default:
                    throw new RuntimeException("Unknown Array Base Type in Class Constant");
                }
                typeStack = typeStack.push(ArrayType.v(baseType, dim));
            } else
            {
                typeStack = typeStack.push(RefType.v(name));
            }
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Attempting to push a non-constant cp entry").append(c.getClass()).toString());
        }
        return new OutFlow(typeStack);
    }

    TypeStack smartPush(TypeStack typeStack, Type type)
    {
        if(type.equals(LongType.v()))
        {
            typeStack = typeStack.push(LongType.v());
            typeStack = typeStack.push(Long2ndHalfType.v());
        } else
        if(type.equals(DoubleType.v()))
        {
            typeStack = typeStack.push(DoubleType.v());
            typeStack = typeStack.push(Double2ndHalfType.v());
        } else
        {
            typeStack = typeStack.push(type);
        }
        return typeStack;
    }

    TypeStack popSafeRefType(TypeStack typeStack)
    {
        return typeStack.pop();
    }

    TypeStack popSafeArrayType(TypeStack typeStack)
    {
        return typeStack.pop();
    }

    TypeStack popSafe(TypeStack typeStack, Type requiredType)
    {
        return typeStack.pop();
    }

    void confirmType(Type type, Type type1)
    {
    }

    String getClassName(cp_info constant_pool[], int index)
    {
        CONSTANT_Class_info c = (CONSTANT_Class_info)constant_pool[index];
        String name = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[c.name_index]).convert();
        return name.replace('/', '.');
    }

    void confirmRefType(Type type)
    {
    }

    private void processTargetFixup(BBQ bbq)
    {
        do
        {
            if(bbq.isEmpty())
                break;
            BasicBlock b;
            try
            {
                b = bbq.pull();
            }
            catch(NoSuchElementException e)
            {
                break;
            }
            Stmt s = b.getTailJStmt();
            if(s instanceof GotoStmt)
            {
                if(b.succ.size() == 1)
                {
                    ((GotoStmt)s).setTarget(((BasicBlock)b.succ.firstElement()).getHeadJStmt());
                } else
                {
                    logger.debug("Error :");
                    for(int i = 0; i < b.statements.size(); i++)
                        logger.debug((new StringBuilder()).append("").append(b.statements.get(i)).toString());

                    throw new RuntimeException((new StringBuilder()).append(b).append(" has ").append(b.succ.size()).append(" successors.").toString());
                }
            } else
            if(s instanceof IfStmt)
            {
                if(b.succ.size() != 2)
                    logger.debug("How can an if not have 2 successors?");
                if(b.succ.firstElement() == b.next)
                    ((IfStmt)s).setTarget(((BasicBlock)b.succ.elementAt(1)).getHeadJStmt());
                else
                    ((IfStmt)s).setTarget(((BasicBlock)b.succ.firstElement()).getHeadJStmt());
            } else
            if(s instanceof TableSwitchStmt)
            {
                int count = 0;
                TableSwitchStmt sts = (TableSwitchStmt)s;
                for(Iterator iterator1 = b.succ.iterator(); iterator1.hasNext();)
                {
                    BasicBlock basicBlock = (BasicBlock)iterator1.next();
                    BasicBlock p = basicBlock;
                    if(count == 0)
                        sts.setDefaultTarget(p.getHeadJStmt());
                    else
                        sts.setTarget(count - 1, p.getHeadJStmt());
                    count++;
                }

            } else
            if(s instanceof LookupSwitchStmt)
            {
                int count = 0;
                LookupSwitchStmt sls = (LookupSwitchStmt)s;
                for(Iterator iterator2 = b.succ.iterator(); iterator2.hasNext();)
                {
                    BasicBlock basicBlock = (BasicBlock)iterator2.next();
                    BasicBlock p = basicBlock;
                    if(count == 0)
                        sls.setDefaultTarget(p.getHeadJStmt());
                    else
                        sls.setTarget(count - 1, p.getHeadJStmt());
                    count++;
                }

            }
            b.done = false;
            Iterator iterator = b.succ.iterator();
            while(iterator.hasNext()) 
            {
                BasicBlock basicBlock = (BasicBlock)iterator.next();
                BasicBlock p = basicBlock;
                if(p.done)
                    bbq.push(p);
            }
        } while(true);
    }

    void jimpleTargetFixup()
    {
        BBQ bbq = new BBQ();
        Code_attribute c = method.locate_code_attribute();
        if(c == null)
            return;
        for(BasicBlock bb = cfg; bb != null; bb = bb.next)
            bb.done = true;

        bbq.push(cfg);
        processTargetFixup(bbq);
        if(bbq.isEmpty())
        {
            for(int i = 0; i < c.exception_table_length; i++)
            {
                BasicBlock b = c.exception_table[i].b;
                if(b == null || !b.done)
                    continue;
                bbq.push(b);
                processTargetFixup(bbq);
                if(bbq.isEmpty())
                    continue;
                logger.debug("Error 2nd processing exception block.");
                break;
            }

        }
    }

    private void generateJimpleForCPEntry(cp_info constant_pool[], int i, TypeStack typeStack, TypeStack postTypeStack, SootMethod jmethod, List statements)
    {
        cp_info c = constant_pool[i];
        Stmt stmt;
        if(c instanceof CONSTANT_Integer_info)
        {
            CONSTANT_Integer_info ci = (CONSTANT_Integer_info)c;
            Value rvalue = IntConstant.v((int)ci.bytes);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
        } else
        if(c instanceof CONSTANT_Float_info)
        {
            CONSTANT_Float_info cf = (CONSTANT_Float_info)c;
            Value rvalue = FloatConstant.v(cf.convert());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
        } else
        if(c instanceof CONSTANT_Long_info)
        {
            CONSTANT_Long_info cl = (CONSTANT_Long_info)c;
            Value rvalue = LongConstant.v(cl.convert());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
        } else
        if(c instanceof CONSTANT_Double_info)
        {
            CONSTANT_Double_info cd = (CONSTANT_Double_info)c;
            Value rvalue = DoubleConstant.v(cd.convert());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
        } else
        if(c instanceof CONSTANT_String_info)
        {
            CONSTANT_String_info cs = (CONSTANT_String_info)c;
            String constant = cs.toString(constant_pool);
            if(constant.startsWith("\"") && constant.endsWith("\""))
                constant = constant.substring(1, constant.length() - 1);
            Value rvalue = StringConstant.v(constant);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
        } else
        if(c instanceof CONSTANT_Utf8_info)
        {
            CONSTANT_Utf8_info cu = (CONSTANT_Utf8_info)c;
            String constant = cu.convert();
            if(constant.startsWith("\"") && constant.endsWith("\""))
                constant = constant.substring(1, constant.length() - 1);
            Value rvalue = StringConstant.v(constant);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
        } else
        if(c instanceof CONSTANT_Class_info)
        {
            String className = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[((CONSTANT_Class_info)c).name_index]).convert();
            Value rvalue = ClassConstant.v(className);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Attempting to push a non-constant cp entry").append(c).toString());
        }
        statements.add(stmt);
    }

    void generateJimple(Instruction ins, TypeStack typeStack, TypeStack postTypeStack, cp_info constant_pool[], List statements, BasicBlock basicBlock)
    {
        Local l1 = null;
        Local l2 = null;
        Local l3 = null;
        Local l4 = null;
        Expr rhs = null;
        ConditionExpr co = null;
        ArrayRef a = null;
        Stmt stmt = null;
        int x = ins.code & 0xff;
        switch(x)
        {
        case 16: // '\020'
        {
            Value rvalue = IntConstant.v(((Instruction_Bipush)ins).arg_b);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            break;
        }

        case 17: // '\021'
        {
            Value rvalue = IntConstant.v(((Instruction_Sipush)ins).arg_i);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            break;
        }

        case 18: // '\022'
        {
            generateJimpleForCPEntry(constant_pool, ((Instruction_Ldc1)ins).arg_b, typeStack, postTypeStack, jmethod, statements);
            break;
        }

        case 19: // '\023'
        case 20: // '\024'
        {
            generateJimpleForCPEntry(constant_pool, ((Instruction_intindex)ins).arg_i, typeStack, postTypeStack, jmethod, statements);
            break;
        }

        case 1: // '\001'
        {
            Value rvalue = NullConstant.v();
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            break;
        }

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        {
            Value rvalue = IntConstant.v(x - 3);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            break;
        }

        case 9: // '\t'
        case 10: // '\n'
        {
            Value rvalue = LongConstant.v(x - 9);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            break;
        }

        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        {
            Value rvalue = FloatConstant.v(x - 11);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            break;
        }

        case 14: // '\016'
        case 15: // '\017'
        {
            Value rvalue = DoubleConstant.v(x - 14);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            break;
        }

        case 21: // '\025'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 23: // '\027'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 25: // '\031'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 24: // '\030'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 22: // '\026'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 26, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 34, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 42, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 30, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 38: // '&'
        case 39: // '\''
        case 40: // '('
        case 41: // ')'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 38, ins);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), local);
            break;
        }

        case 54: // '6'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 56: // '8'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 58: // ':'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 55: // '7'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 57: // '9'
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_bytevar)ins).arg_b, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 59, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 67, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 75, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 63, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        {
            Local local = Util.v().getLocalForIndex(listBody, x - 71, ins);
            stmt = Jimple.v().newAssignStmt(local, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 132: 
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_Iinc)ins).arg_b, ins);
            int amt = ((Instruction_Iinc)ins).arg_c;
            rhs = Jimple.v().newAddExpr(local, IntConstant.v(amt));
            stmt = Jimple.v().newAssignStmt(local, rhs);
            break;
        }

        case 196: 
        {
            throw new RuntimeException("WIDE instruction should not be encountered anymore");
        }

        case 188: 
        {
            Type baseType = jimpleTypeOfAtype(((Instruction_Newarray)ins).atype);
            rhs = Jimple.v().newNewArrayExpr(baseType, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 189: 
        {
            String baseName = getClassName(constant_pool, ((Instruction_Anewarray)ins).arg_i);
            Type baseType;
            if(baseName.startsWith("["))
                baseType = Util.v().jimpleTypeOfFieldDescriptor(getClassName(constant_pool, ((Instruction_Anewarray)ins).arg_i));
            else
                baseType = RefType.v(baseName);
            rhs = Jimple.v().newNewArrayExpr(baseType, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 197: 
        {
            int bdims = ((Instruction_Multianewarray)ins).dims;
            List dims = new ArrayList();
            for(int j = 0; j < bdims; j++)
                dims.add(Util.v().getLocalForStackOp(listBody, typeStack, (typeStack.topIndex() - bdims) + j + 1));

            String mstype = constant_pool[((Instruction_Multianewarray)ins).arg_i].toString(constant_pool);
            ArrayType jimpleType = (ArrayType)Util.v().jimpleTypeOfFieldDescriptor(mstype);
            rhs = Jimple.v().newNewMultiArrayExpr(jimpleType, dims);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 190: 
        {
            rhs = Jimple.v().newLengthExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        {
            a = Jimple.v().newArrayRef(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), a);
            break;
        }

        case 79: // 'O'
        case 81: // 'Q'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        {
            a = Jimple.v().newArrayRef(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(a, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 80: // 'P'
        case 82: // 'R'
        {
            a = Jimple.v().newArrayRef(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2));
            stmt = Jimple.v().newAssignStmt(a, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 0: // '\0'
        {
            stmt = Jimple.v().newNopStmt();
            break;
        }

        case 87: // 'W'
        case 88: // 'X'
        {
            stmt = Jimple.v().newNopStmt();
            break;
        }

        case 89: // 'Y'
        {
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 92: // '\\'
        {
            if(typeSize(typeStack.top()) == 2)
            {
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            } else
            {
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
                statements.add(stmt);
                stmt = null;
            }
            break;
        }

        case 90: // 'Z'
        {
            l1 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
            l2 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), l1);
            statements.add(stmt);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1), l2);
            statements.add(stmt);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 2), Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()));
            statements.add(stmt);
            stmt = null;
            break;
        }

        case 91: // '['
        {
            if(typeSize(typeStack.get(typeStack.topIndex() - 2)) == 2)
            {
                l3 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2);
                l1 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 2), l3);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 3), l1);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), l1);
                statements.add(stmt);
                stmt = null;
            } else
            {
                l3 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2);
                l2 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1);
                l1 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), l1);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1), l2);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 2), l3);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()));
                statements.add(stmt);
                stmt = null;
            }
            break;
        }

        case 93: // ']'
        {
            if(typeSize(typeStack.get(typeStack.topIndex() - 1)) == 2)
            {
                l2 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1);
                l3 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1), l2);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 2), l3);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 4), Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1));
                statements.add(stmt);
                stmt = null;
            } else
            {
                l3 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2);
                l2 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1);
                l1 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), l1);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1), l2);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 2), l3);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()));
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 4), Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1));
                statements.add(stmt);
                stmt = null;
            }
            break;
        }

        case 94: // '^'
        {
            if(typeSize(typeStack.get(typeStack.topIndex() - 1)) == 2)
            {
                l2 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1), l2);
                statements.add(stmt);
            } else
            {
                l1 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                l2 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1), l2);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), l1);
                statements.add(stmt);
            }
            if(typeSize(typeStack.get(typeStack.topIndex() - 3)) == 2)
            {
                l4 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 3), l4);
                statements.add(stmt);
            } else
            {
                l4 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3);
                l3 = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 3), l4);
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 2), l3);
                statements.add(stmt);
            }
            if(typeSize(typeStack.get(typeStack.topIndex() - 1)) == 2)
            {
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 5), Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1));
                statements.add(stmt);
            } else
            {
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 5), Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1));
                statements.add(stmt);
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 4), Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()));
                statements.add(stmt);
            }
            stmt = null;
            break;
        }

        case 95: // '_'
        {
            typeStack = typeStack.push(typeStack.top());
            Local first = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
            typeStack = typeStack.pop();
            Local second = Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex());
            Local third = Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex() - 1);
            stmt = Jimple.v().newAssignStmt(first, second);
            statements.add(stmt);
            stmt = Jimple.v().newAssignStmt(second, third);
            statements.add(stmt);
            stmt = Jimple.v().newAssignStmt(third, first);
            statements.add(stmt);
            stmt = null;
            break;
        }

        case 96: // '`'
        case 98: // 'b'
        {
            rhs = Jimple.v().newAddExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 97: // 'a'
        case 99: // 'c'
        {
            rhs = Jimple.v().newAddExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 100: // 'd'
        case 102: // 'f'
        {
            rhs = Jimple.v().newSubExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 101: // 'e'
        case 103: // 'g'
        {
            rhs = Jimple.v().newSubExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 104: // 'h'
        case 106: // 'j'
        {
            rhs = Jimple.v().newMulExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 105: // 'i'
        case 107: // 'k'
        {
            rhs = Jimple.v().newMulExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 108: // 'l'
        case 110: // 'n'
        {
            rhs = Jimple.v().newDivExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 109: // 'm'
        case 111: // 'o'
        {
            rhs = Jimple.v().newDivExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 112: // 'p'
        case 114: // 'r'
        {
            rhs = Jimple.v().newRemExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 113: // 'q'
        case 115: // 's'
        {
            rhs = Jimple.v().newRemExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        {
            rhs = Jimple.v().newNegExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 120: // 'x'
        {
            rhs = Jimple.v().newShlExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 122: // 'z'
        {
            rhs = Jimple.v().newShrExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 124: // '|'
        {
            rhs = Jimple.v().newUshrExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 121: // 'y'
        {
            rhs = Jimple.v().newShlExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 123: // '{'
        {
            rhs = Jimple.v().newShrExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 125: // '}'
        {
            rhs = Jimple.v().newUshrExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 2), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 126: // '~'
        {
            rhs = Jimple.v().newAndExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 127: // '\177'
        {
            rhs = Jimple.v().newAndExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 128: 
        {
            rhs = Jimple.v().newOrExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 129: 
        {
            rhs = Jimple.v().newOrExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 130: 
        {
            rhs = Jimple.v().newXorExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 131: 
        {
            rhs = Jimple.v().newXorExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 133: 
        case 140: 
        case 143: 
        {
            rhs = Jimple.v().newCastExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), LongType.v());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 134: 
        case 137: 
        case 144: 
        {
            rhs = Jimple.v().newCastExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), FloatType.v());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 135: 
        case 138: 
        case 141: 
        {
            rhs = Jimple.v().newCastExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), DoubleType.v());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 136: 
        case 139: 
        case 142: 
        {
            rhs = Jimple.v().newCastExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), IntType.v());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 145: 
        {
            rhs = Jimple.v().newCastExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), ByteType.v());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 146: 
        {
            rhs = Jimple.v().newCastExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), CharType.v());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 147: 
        {
            rhs = Jimple.v().newCastExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), ShortType.v());
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 153: 
        {
            co = Jimple.v().newEqExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), IntConstant.v(0));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 198: 
        {
            co = Jimple.v().newEqExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), NullConstant.v());
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 155: 
        {
            co = Jimple.v().newLtExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), IntConstant.v(0));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 158: 
        {
            co = Jimple.v().newLeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), IntConstant.v(0));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 154: 
        {
            co = Jimple.v().newNeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), IntConstant.v(0));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 199: 
        {
            co = Jimple.v().newNeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), NullConstant.v());
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 157: 
        {
            co = Jimple.v().newGtExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), IntConstant.v(0));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 156: 
        {
            co = Jimple.v().newGeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), IntConstant.v(0));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 159: 
        {
            co = Jimple.v().newEqExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 161: 
        {
            co = Jimple.v().newLtExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 164: 
        {
            co = Jimple.v().newLeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 160: 
        {
            co = Jimple.v().newNeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 163: 
        {
            co = Jimple.v().newGtExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 162: 
        {
            co = Jimple.v().newGeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 148: 
        {
            rhs = Jimple.v().newCmpExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 149: 
        {
            rhs = Jimple.v().newCmplExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 150: 
        {
            rhs = Jimple.v().newCmpgExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 151: 
        {
            rhs = Jimple.v().newCmplExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 152: 
        {
            rhs = Jimple.v().newCmpgExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 3), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 165: 
        {
            co = Jimple.v().newEqExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 166: 
        {
            co = Jimple.v().newNeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - 1), Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            stmt = Jimple.v().newIfStmt(co, new FutureStmt());
            break;
        }

        case 167: 
        {
            stmt = Jimple.v().newGotoStmt(new FutureStmt());
            break;
        }

        case 200: 
        {
            stmt = Jimple.v().newGotoStmt(new FutureStmt());
            break;
        }

        case 169: 
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_Ret)ins).arg_b, ins);
            stmt = Jimple.v().newRetStmt(local);
            break;
        }

        case 209: 
        {
            Local local = Util.v().getLocalForIndex(listBody, ((Instruction_Ret_w)ins).arg_i, ins);
            stmt = Jimple.v().newRetStmt(local);
            break;
        }

        case 177: 
        {
            stmt = Jimple.v().newReturnVoidStmt();
            break;
        }

        case 172: 
        case 173: 
        case 174: 
        case 175: 
        case 176: 
        {
            stmt = Jimple.v().newReturnStmt(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 202: 
        {
            stmt = Jimple.v().newBreakpointStmt();
            break;
        }

        case 170: 
        {
            int lowIndex = ((Instruction_Tableswitch)ins).low;
            int highIndex = ((Instruction_Tableswitch)ins).high;
            int npairs = (highIndex - lowIndex) + 1;
            stmt = Jimple.v().newTableSwitchStmt(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), lowIndex, highIndex, Arrays.asList(new FutureStmt[npairs]), new FutureStmt());
            break;
        }

        case 171: 
        {
            List matches = new ArrayList();
            int npairs = ((Instruction_Lookupswitch)ins).npairs;
            for(int j = 0; j < npairs; j++)
                matches.add(IntConstant.v(((Instruction_Lookupswitch)ins).match_offsets[j * 2]));

            stmt = Jimple.v().newLookupSwitchStmt(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), matches, Arrays.asList(new FutureStmt[npairs]), new FutureStmt());
            break;
        }

        case 181: 
        {
            CONSTANT_Fieldref_info fieldInfo = (CONSTANT_Fieldref_info)constant_pool[((Instruction_Putfield)ins).arg_i];
            CONSTANT_Class_info c = (CONSTANT_Class_info)constant_pool[fieldInfo.class_index];
            String className = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[c.name_index]).convert();
            className = className.replace('/', '.');
            CONSTANT_NameAndType_info i = (CONSTANT_NameAndType_info)constant_pool[fieldInfo.name_and_type_index];
            String fieldName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.name_index]).convert();
            String fieldDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.descriptor_index]).convert();
            Type fieldType = Util.v().jimpleTypeOfFieldDescriptor(fieldDescriptor);
            SootClass bclass = cm.getSootClass(className);
            soot.SootFieldRef fieldRef = Scene.v().makeFieldRef(bclass, fieldName, fieldType, false);
            InstanceFieldRef fr = Jimple.v().newInstanceFieldRef(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex() - typeSize(typeStack.top())), fieldRef);
            Value rvalue = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
            stmt = Jimple.v().newAssignStmt(fr, rvalue);
            break;
        }

        case 180: 
        {
            InstanceFieldRef fr = null;
            CONSTANT_Fieldref_info fieldInfo = (CONSTANT_Fieldref_info)constant_pool[((Instruction_Getfield)ins).arg_i];
            CONSTANT_Class_info c = (CONSTANT_Class_info)constant_pool[fieldInfo.class_index];
            String className = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[c.name_index]).convert();
            className = className.replace('/', '.');
            CONSTANT_NameAndType_info i = (CONSTANT_NameAndType_info)constant_pool[fieldInfo.name_and_type_index];
            String fieldName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.name_index]).convert();
            String fieldDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.descriptor_index]).convert();
            if(className.charAt(0) == '[')
                className = "java.lang.Object";
            SootClass bclass = cm.getSootClass(className);
            Type fieldType = Util.v().jimpleTypeOfFieldDescriptor(fieldDescriptor);
            soot.SootFieldRef fieldRef = Scene.v().makeFieldRef(bclass, fieldName, fieldType, false);
            fr = Jimple.v().newInstanceFieldRef(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), fieldRef);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), fr);
            break;
        }

        case 179: 
        {
            soot.jimple.StaticFieldRef fr = null;
            CONSTANT_Fieldref_info fieldInfo = (CONSTANT_Fieldref_info)constant_pool[((Instruction_Putstatic)ins).arg_i];
            CONSTANT_Class_info c = (CONSTANT_Class_info)constant_pool[fieldInfo.class_index];
            String className = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[c.name_index]).convert();
            className = className.replace('/', '.');
            CONSTANT_NameAndType_info i = (CONSTANT_NameAndType_info)constant_pool[fieldInfo.name_and_type_index];
            String fieldName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.name_index]).convert();
            String fieldDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.descriptor_index]).convert();
            Type fieldType = Util.v().jimpleTypeOfFieldDescriptor(fieldDescriptor);
            SootClass bclass = cm.getSootClass(className);
            soot.SootFieldRef fieldRef = Scene.v().makeFieldRef(bclass, fieldName, fieldType, true);
            fr = Jimple.v().newStaticFieldRef(fieldRef);
            stmt = Jimple.v().newAssignStmt(fr, Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 178: 
        {
            soot.jimple.StaticFieldRef fr = null;
            CONSTANT_Fieldref_info fieldInfo = (CONSTANT_Fieldref_info)constant_pool[((Instruction_Getstatic)ins).arg_i];
            CONSTANT_Class_info c = (CONSTANT_Class_info)constant_pool[fieldInfo.class_index];
            String className = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[c.name_index]).convert();
            className = className.replace('/', '.');
            CONSTANT_NameAndType_info i = (CONSTANT_NameAndType_info)constant_pool[fieldInfo.name_and_type_index];
            String fieldName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.name_index]).convert();
            String fieldDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.descriptor_index]).convert();
            Type fieldType = Util.v().jimpleTypeOfFieldDescriptor(fieldDescriptor);
            SootClass bclass = cm.getSootClass(className);
            soot.SootFieldRef fieldRef = Scene.v().makeFieldRef(bclass, fieldName, fieldType, true);
            fr = Jimple.v().newStaticFieldRef(fieldRef);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), fr);
            break;
        }

        case 186: 
        {
            Instruction_Invokedynamic iv = (Instruction_Invokedynamic)ins;
            CONSTANT_InvokeDynamic_info iv_info = (CONSTANT_InvokeDynamic_info)constant_pool[iv.invoke_dynamic_index];
            int args = cp_info.countParams(constant_pool, iv_info.name_and_type_index);
            List bootstrapArgs = new LinkedList();
            short bootstrapMethodTable[] = bootstrap_methods_attribute.method_handles;
            short methodSigIndex = bootstrapMethodTable[iv_info.bootstrap_method_index];
            CONSTANT_MethodHandle_info mhInfo = (CONSTANT_MethodHandle_info)constant_pool[methodSigIndex];
            CONSTANT_Methodref_info bsmInfo = (CONSTANT_Methodref_info)constant_pool[mhInfo.target_index];
            SootMethodRef bootstrapMethodRef = createMethodRef(constant_pool, bsmInfo, false);
            int kind = mhInfo.kind;
            short bsmArgIndices[] = bootstrap_methods_attribute.arg_indices[iv_info.bootstrap_method_index];
            if(bsmArgIndices.length > 0)
            {
                short aword0[] = bsmArgIndices;
                int l = aword0.length;
                for(int i1 = 0; i1 < l; i1++)
                {
                    short bsmArgIndex = aword0[i1];
                    cp_info cpEntry = constant_pool[bsmArgIndex];
                    Value val = cpEntry.createJimpleConstantValue(constant_pool);
                    bootstrapArgs.add(val);
                }

            }
            SootMethodRef methodRef = null;
            CONSTANT_NameAndType_info nameAndTypeInfo = (CONSTANT_NameAndType_info)constant_pool[iv_info.name_and_type_index];
            String methodName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[nameAndTypeInfo.name_index]).convert();
            String methodDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[nameAndTypeInfo.descriptor_index]).convert();
            SootClass bclass = cm.getSootClass("soot.dummy.InvokeDynamic");
            Type types[] = Util.v().jimpleTypesOfFieldOrMethodDescriptor(methodDescriptor);
            List parameterTypes = new ArrayList();
            for(int k = 0; k < types.length - 1; k++)
                parameterTypes.add(types[k]);

            Type returnType = types[types.length - 1];
            methodRef = Scene.v().makeMethodRef(bclass, methodName, parameterTypes, returnType, true);
            Value params[] = new Value[args];
            for(int j = args - 1; j >= 0; j--)
            {
                params[j] = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                if(typeSize(typeStack.top()) == 2)
                {
                    typeStack = typeStack.pop();
                    typeStack = typeStack.pop();
                } else
                {
                    typeStack = typeStack.pop();
                }
            }

            Value rvalue = Jimple.v().newDynamicInvokeExpr(bootstrapMethodRef, bootstrapArgs, methodRef, kind, Arrays.asList(params));
            if(!returnType.equals(VoidType.v()))
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            else
                stmt = Jimple.v().newInvokeStmt(rvalue);
            break;
        }

        case 182: 
        {
            Instruction_Invokevirtual iv = (Instruction_Invokevirtual)ins;
            int args = cp_info.countParams(constant_pool, iv.arg_i);
            CONSTANT_Methodref_info methodInfo = (CONSTANT_Methodref_info)constant_pool[iv.arg_i];
            SootMethodRef methodRef = createMethodRef(constant_pool, methodInfo, false);
            Type returnType = methodRef.returnType();
            Value params[] = new Value[args];
            for(int j = args - 1; j >= 0; j--)
            {
                params[j] = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                if(typeSize(typeStack.top()) == 2)
                {
                    typeStack = typeStack.pop();
                    typeStack = typeStack.pop();
                } else
                {
                    typeStack = typeStack.pop();
                }
            }

            Value rvalue = Jimple.v().newVirtualInvokeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), methodRef, Arrays.asList(params));
            if(!returnType.equals(VoidType.v()))
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            else
                stmt = Jimple.v().newInvokeStmt(rvalue);
            break;
        }

        case 183: 
        {
            Instruction_Invokenonvirtual iv = (Instruction_Invokenonvirtual)ins;
            int args = cp_info.countParams(constant_pool, iv.arg_i);
            CONSTANT_Methodref_info methodInfo = (CONSTANT_Methodref_info)constant_pool[iv.arg_i];
            SootMethodRef methodRef = createMethodRef(constant_pool, methodInfo, false);
            Type returnType = methodRef.returnType();
            Value params[] = new Value[args];
            for(int j = args - 1; j >= 0; j--)
            {
                params[j] = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                if(typeSize(typeStack.top()) == 2)
                {
                    typeStack = typeStack.pop();
                    typeStack = typeStack.pop();
                } else
                {
                    typeStack = typeStack.pop();
                }
            }

            Value rvalue = Jimple.v().newSpecialInvokeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), methodRef, Arrays.asList(params));
            if(!returnType.equals(VoidType.v()))
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            else
                stmt = Jimple.v().newInvokeStmt(rvalue);
            break;
        }

        case 184: 
        {
            Instruction_Invokestatic is = (Instruction_Invokestatic)ins;
            int args = cp_info.countParams(constant_pool, is.arg_i);
            CONSTANT_Methodref_info methodInfo = (CONSTANT_Methodref_info)constant_pool[is.arg_i];
            SootMethodRef methodRef = createMethodRef(constant_pool, methodInfo, true);
            Type returnType = methodRef.returnType();
            Value params[] = new Value[args];
            for(int j = args - 1; j >= 0; j--)
            {
                params[j] = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                if(typeSize(typeStack.top()) == 2)
                {
                    typeStack = typeStack.pop();
                    typeStack = typeStack.pop();
                } else
                {
                    typeStack = typeStack.pop();
                }
            }

            Value rvalue = Jimple.v().newStaticInvokeExpr(methodRef, Arrays.asList(params));
            if(!returnType.equals(VoidType.v()))
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            else
                stmt = Jimple.v().newInvokeStmt(rvalue);
            break;
        }

        case 185: 
        {
            Instruction_Invokeinterface ii = (Instruction_Invokeinterface)ins;
            int args = cp_info.countParams(constant_pool, ii.arg_i);
            CONSTANT_InterfaceMethodref_info methodInfo = (CONSTANT_InterfaceMethodref_info)constant_pool[ii.arg_i];
            SootMethodRef methodRef = createMethodRef(constant_pool, methodInfo, false);
            Type returnType = methodRef.returnType();
            Value params[] = new Value[args];
            for(int j = args - 1; j >= 0; j--)
            {
                params[j] = Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex());
                if(typeSize(typeStack.top()) == 2)
                {
                    typeStack = typeStack.pop();
                    typeStack = typeStack.pop();
                } else
                {
                    typeStack = typeStack.pop();
                }
            }

            Value rvalue = Jimple.v().newInterfaceInvokeExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), methodRef, Arrays.asList(params));
            if(!returnType.equals(VoidType.v()))
                stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rvalue);
            else
                stmt = Jimple.v().newInvokeStmt(rvalue);
            break;
        }

        case 191: 
        {
            stmt = Jimple.v().newThrowStmt(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 187: 
        {
            SootClass bclass = cm.getSootClass(getClassName(constant_pool, ((Instruction_New)ins).arg_i));
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), Jimple.v().newNewExpr(RefType.v(bclass.getName())));
            break;
        }

        case 192: 
        {
            String className = getClassName(constant_pool, ((Instruction_Checkcast)ins).arg_i);
            Type castType;
            if(className.startsWith("["))
                castType = Util.v().jimpleTypeOfFieldDescriptor(getClassName(constant_pool, ((Instruction_Checkcast)ins).arg_i));
            else
                castType = RefType.v(className);
            rhs = Jimple.v().newCastExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), castType);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 193: 
        {
            String className = getClassName(constant_pool, ((Instruction_Instanceof)ins).arg_i);
            Type checkType;
            if(className.startsWith("["))
                checkType = Util.v().jimpleTypeOfFieldDescriptor(getClassName(constant_pool, ((Instruction_Instanceof)ins).arg_i));
            else
                checkType = RefType.v(className);
            rhs = Jimple.v().newInstanceOfExpr(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()), checkType);
            stmt = Jimple.v().newAssignStmt(Util.v().getLocalForStackOp(listBody, postTypeStack, postTypeStack.topIndex()), rhs);
            break;
        }

        case 194: 
        {
            stmt = Jimple.v().newEnterMonitorStmt(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 195: 
        {
            stmt = Jimple.v().newExitMonitorStmt(Util.v().getLocalForStackOp(listBody, typeStack, typeStack.topIndex()));
            break;
        }

        case 168: 
        case 201: 
        case 203: 
        case 204: 
        case 205: 
        case 206: 
        case 207: 
        case 208: 
        default:
        {
            throw new RuntimeException((new StringBuilder()).append("Unrecognized bytecode instruction: ").append(x).toString());
        }
        }
        if(stmt != null)
        {
            if(Options.v().keep_offset())
                stmt.addTag(new BytecodeOffsetTag(ins.label));
            statements.add(stmt);
        }
    }

    private SootMethodRef createMethodRef(cp_info constant_pool[], ICONSTANT_Methodref_info methodInfo, boolean isStatic)
    {
        CONSTANT_Class_info c = (CONSTANT_Class_info)constant_pool[methodInfo.getClassIndex()];
        String className = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[c.name_index]).convert();
        className = className.replace('/', '.');
        CONSTANT_NameAndType_info i = (CONSTANT_NameAndType_info)constant_pool[methodInfo.getNameAndTypeIndex()];
        String methodName = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.name_index]).convert();
        String methodDescriptor = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[i.descriptor_index]).convert();
        if(className.charAt(0) == '[')
            className = "java.lang.Object";
        SootClass bclass = cm.getSootClass(className);
        Type types[] = Util.v().jimpleTypesOfFieldOrMethodDescriptor(methodDescriptor);
        List parameterTypes = new ArrayList();
        for(int k = 0; k < types.length - 1; k++)
            parameterTypes.add(types[k]);

        Type returnType = types[types.length - 1];
        SootMethodRef methodRef = Scene.v().makeMethodRef(bclass, methodName, parameterTypes, returnType, isStatic);
        return methodRef;
    }

    Type jimpleTypeOfAtype(int atype)
    {
        switch(atype)
        {
        case 4: // '\004'
            return BooleanType.v();

        case 5: // '\005'
            return CharType.v();

        case 6: // '\006'
            return FloatType.v();

        case 7: // '\007'
            return DoubleType.v();

        case 8: // '\b'
            return ByteType.v();

        case 9: // '\t'
            return ShortType.v();

        case 10: // '\n'
            return IntType.v();

        case 11: // '\013'
            return LongType.v();
        }
        throw new RuntimeException("Undefined 'atype' in NEWARRAY byte instruction");
    }

    int typeSize(Type type)
    {
        return !type.equals(LongType.v()) && !type.equals(DoubleType.v()) && !type.equals(Long2ndHalfType.v()) && !type.equals(Double2ndHalfType.v()) ? 1 : 2;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/CFG);
    private method_info method;
    BasicBlock cfg;
    Chain units;
    JimpleBody listBody;
    Map instructionToFirstStmt;
    Map instructionToLastStmt;
    SootMethod jmethod;
    Scene cm;
    Instruction firstInstruction;
    Instruction lastInstruction;
    private Instruction sentinel;
    private Hashtable h2bb;
    private Hashtable t2bb;
    public static HashMap methodsToVEM = new HashMap();
    Map jsr2astore;
    Map astore2ret;
    LinkedList jsrorder;
    private final Hashtable replacedInsns = new Hashtable();
    private BootstrapMethods_attribute bootstrap_methods_attribute;

}
