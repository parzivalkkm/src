// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsmMethodSource.java

package soot.asm;

import com.google.common.base.Optional;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Table;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MultiANewArrayInsnNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.ArrayType;
import soot.Body;
import soot.BooleanType;
import soot.ByteType;
import soot.CharType;
import soot.DoubleType;
import soot.FloatType;
import soot.IntType;
import soot.LambdaMetaFactory;
import soot.Local;
import soot.LongType;
import soot.MethodSource;
import soot.Modifier;
import soot.ModuleScene;
import soot.ModuleUtil;
import soot.Pack;
import soot.PackManager;
import soot.PhaseOptions;
import soot.RefType;
import soot.Scene;
import soot.ShortType;
import soot.SootClass;
import soot.SootFieldRef;
import soot.SootMethod;
import soot.SootMethodRef;
import soot.Unit;
import soot.UnitBox;
import soot.UnitPatchingChain;
import soot.UnknownType;
import soot.Value;
import soot.ValueBox;
import soot.VoidType;
import soot.coffi.Util;
import soot.jimple.ArrayRef;
import soot.jimple.AssignStmt;
import soot.jimple.BinopExpr;
import soot.jimple.CastExpr;
import soot.jimple.CaughtExceptionRef;
import soot.jimple.ClassConstant;
import soot.jimple.ConditionExpr;
import soot.jimple.Constant;
import soot.jimple.DefinitionStmt;
import soot.jimple.DoubleConstant;
import soot.jimple.FieldRef;
import soot.jimple.FloatConstant;
import soot.jimple.IdentityStmt;
import soot.jimple.InstanceFieldRef;
import soot.jimple.InstanceInvokeExpr;
import soot.jimple.InstanceOfExpr;
import soot.jimple.IntConstant;
import soot.jimple.InvokeExpr;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.jimple.LongConstant;
import soot.jimple.LookupSwitchStmt;
import soot.jimple.MethodHandle;
import soot.jimple.MethodType;
import soot.jimple.MonitorStmt;
import soot.jimple.NewArrayExpr;
import soot.jimple.NewMultiArrayExpr;
import soot.jimple.NullConstant;
import soot.jimple.ReturnStmt;
import soot.jimple.StringConstant;
import soot.jimple.TableSwitchStmt;
import soot.jimple.ThrowStmt;
import soot.jimple.UnopExpr;
import soot.options.Options;
import soot.tagkit.LineNumberTag;
import soot.tagkit.Tag;
import soot.util.Chain;

// Referenced classes of package soot.asm:
//            CastAndReturnInliner, StackFrame, Operand, UnitContainer, 
//            AsmUtil

public class AsmMethodSource
    implements MethodSource
{
    private final class Edge
    {

        final AbstractInsnNode insn;
        final Set prevStacks;
        private int lastLineNumber;
        ArrayList stack;
        final AsmMethodSource this$0;


        Edge(AbstractInsnNode insn, ArrayList stack)
        {
            this$0 = AsmMethodSource.this;
            super();
            lastLineNumber = -1;
            this.insn = insn;
            prevStacks = new HashSet();
            this.stack = stack;
        }

        Edge(AbstractInsnNode insn, int lastLineNumber)
        {
            this(insn, new ArrayList(AsmMethodSource.this.stack));
            this.lastLineNumber = lastLineNumber;
        }
    }

    private static class UnitContainerWorklistElement
    {

        UnitContainer u;
        int position;

        public UnitContainerWorklistElement(UnitContainer u)
        {
            this.u = u;
        }
    }


    public AsmMethodSource(int maxLocals, InsnList insns, List localVars, List tryCatchBlocks, String module)
    {
        lastLineNumber = -1;
        this.maxLocals = maxLocals;
        instructions = insns;
        this.localVars = localVars;
        this.tryCatchBlocks = tryCatchBlocks;
        this.module = module;
    }

    private StackFrame getFrame(AbstractInsnNode insn)
    {
        StackFrame frame = (StackFrame)frames.get(insn);
        if(frame == null)
        {
            frame = new StackFrame(this);
            frames.put(insn, frame);
        }
        return frame;
    }

    private SootClass getClassFromScene(String className)
    {
        SootClass result;
        String msg;
        if(ModuleUtil.module_mode())
            result = ModuleScene.v().getSootClassUnsafe(className, Optional.fromNullable(module));
        else
            result = Scene.v().getSootClassUnsafe(className);
        if(result != null)
            break MISSING_BLOCK_LABEL_126;
        msg = String.format("%s was not found on classpath.", new Object[] {
            className
        });
        if(!Options.v().allow_phantom_refs())
            break MISSING_BLOCK_LABEL_117;
        RefType ref = RefType.v(className);
        RefType reftype = ref;
        JVM INSTR monitorenter ;
        logger.warn(msg);
        result = Scene.v().makeSootClass(className, 1);
        Scene.v().addClass(result);
        result.setPhantomClass();
        return ref.getSootClass();
        Exception exception;
        exception;
        throw exception;
        throw new RuntimeException(msg);
        return result;
    }

    private Local getLocal(int idx)
    {
        if(idx >= maxLocals)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid local index: ").append(idx).toString());
        Integer i = Integer.valueOf(idx);
        Local l = (Local)locals.get(i);
        if(l == null)
        {
            String name = getLocalName(idx);
            l = Jimple.v().newLocal(name, UnknownType.v());
            locals.put(i, l);
        }
        return l;
    }

    protected String getLocalName(int idx)
    {
        String name;
        if(localVars != null)
        {
            name = null;
            Iterator iterator = localVars.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                LocalVariableNode lvn = (LocalVariableNode)iterator.next();
                if(lvn.index != idx || lvn.start == lvn.end)
                    continue;
                name = lvn.name;
                break;
            } while(true);
            if(name == null)
                name = (new StringBuilder()).append("l").append(idx).toString();
        } else
        {
            name = (new StringBuilder()).append("l").append(idx).toString();
        }
        return name;
    }

    private void push(Operand opr)
    {
        stack.add(opr);
    }

    private void pushDual(Operand opr)
    {
        stack.add(DWORD_DUMMY);
        stack.add(opr);
    }

    private Operand peek()
    {
        return (Operand)stack.get(stack.size() - 1);
    }

    private void push(soot.Type t, Operand opr)
    {
        if(AsmUtil.isDWord(t))
            pushDual(opr);
        else
            push(opr);
    }

    private Operand pop()
    {
        if(stack.isEmpty())
            throw new RuntimeException("Stack underrun");
        else
            return (Operand)stack.remove(stack.size() - 1);
    }

    private Operand popDual()
    {
        Operand o = pop();
        Operand o2 = pop();
        if(o2 != DWORD_DUMMY && o2 != o)
            throw new AssertionError((new StringBuilder()).append("Not dummy operand, ").append(o2.value).append(" -- ").append(o.value).toString());
        else
            return o;
    }

    private Operand pop(soot.Type t)
    {
        return AsmUtil.isDWord(t) ? popDual() : pop();
    }

    private Operand popLocal(Operand o)
    {
        Value v = o.value;
        Local l = o.stack;
        if(l == null && !(v instanceof Local))
        {
            l = o.stack = newStackLocal();
            setUnit(o.insn, Jimple.v().newAssignStmt(l, v));
            o.updateBoxes();
        }
        return o;
    }

    private Operand popImmediate(Operand o)
    {
        Value v = o.value;
        Local l = o.stack;
        if(l == null && !(v instanceof Local) && !(v instanceof Constant))
        {
            l = o.stack = newStackLocal();
            setUnit(o.insn, Jimple.v().newAssignStmt(l, v));
            o.updateBoxes();
        }
        return o;
    }

    private Operand popStackConst(Operand o)
    {
        Value v = o.value;
        Local l = o.stack;
        if(l == null && !(v instanceof Constant))
        {
            l = o.stack = newStackLocal();
            setUnit(o.insn, Jimple.v().newAssignStmt(l, v));
            o.updateBoxes();
        }
        return o;
    }

    private Operand popLocal()
    {
        return popLocal(pop());
    }

    private Operand popLocalDual()
    {
        return popLocal(popDual());
    }

    private Operand popLocal(soot.Type t)
    {
        return AsmUtil.isDWord(t) ? popLocalDual() : popLocal();
    }

    private Operand popImmediate()
    {
        return popImmediate(pop());
    }

    private Operand popImmediateDual()
    {
        return popImmediate(popDual());
    }

    private Operand popImmediate(soot.Type t)
    {
        return AsmUtil.isDWord(t) ? popImmediateDual() : popImmediate();
    }

    private Operand popStackConst()
    {
        return popStackConst(pop());
    }

    private Operand popStackConstDual()
    {
        return popStackConst(popDual());
    }

    private Operand popStackConst(soot.Type t)
    {
        return AsmUtil.isDWord(t) ? popStackConstDual() : popStackConst();
    }

    void setUnit(AbstractInsnNode insn, Unit u)
    {
        if(Options.v().keep_line_number() && lastLineNumber >= 0)
        {
            Tag lineTag = u.getTag("LineNumberTag");
            if(lineTag == null)
            {
                lineTag = new LineNumberTag(lastLineNumber);
                u.addTag(lineTag);
            } else
            if(((LineNumberTag)lineTag).getLineNumber() != lastLineNumber)
                throw new RuntimeException("Line tag mismatch");
        }
        Unit o = (Unit)units.put(insn, u);
        if(o != null)
            throw new AssertionError((new StringBuilder()).append(insn.getOpcode()).append(" already has a unit, ").append(o).toString());
        else
            return;
    }

    void mergeUnits(AbstractInsnNode insn, Unit u)
    {
        Unit prev = (Unit)units.put(insn, u);
        if(prev != null)
        {
            Unit merged = new UnitContainer(new Unit[] {
                prev, u
            });
            units.put(insn, merged);
        }
    }

    protected Local newStackLocal()
    {
        Integer idx = Integer.valueOf(nextLocal++);
        Local l = Jimple.v().newLocal((new StringBuilder()).append("$stack").append(idx).toString(), UnknownType.v());
        locals.put(idx, l);
        return l;
    }

    Unit getUnit(AbstractInsnNode insn)
    {
        return (Unit)units.get(insn);
    }

    private void assignReadOps(Local l)
    {
        if(this.stack.isEmpty())
            return;
        Iterator iterator = this.stack.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Operand opr = (Operand)iterator.next();
            if(opr == DWORD_DUMMY || opr.stack != null || l == null && (opr.value instanceof Local))
                continue;
            if(l != null && !opr.value.equivTo(l))
            {
                List uses = opr.value.getUseBoxes();
                boolean noref = true;
                Iterator iterator1 = uses.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    ValueBox use = (ValueBox)iterator1.next();
                    Value val = use.getValue();
                    if(!val.equivTo(l))
                        continue;
                    noref = false;
                    break;
                } while(true);
                if(noref)
                    continue;
            }
            int op = opr.insn.getOpcode();
            if(l != null || op == 180 || op == 178 || op >= 46 || op <= 53)
            {
                Local stack = newStackLocal();
                opr.stack = stack;
                AssignStmt as = Jimple.v().newAssignStmt(stack, opr.value);
                opr.updateBoxes();
                setUnit(opr.insn, as);
            }
        } while(true);
    }

    private void convertGetFieldInsn(FieldInsnNode insn)
    {
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        soot.Type type;
        if(out == null)
        {
            SootClass declClass = getClassFromScene(AsmUtil.toQualifiedName(insn.owner));
            type = AsmUtil.toJimpleType(insn.desc, Optional.fromNullable(body.getMethod().getDeclaringClass().moduleName));
            Value val;
            if(insn.getOpcode() == 178)
            {
                SootFieldRef ref = Scene.v().makeFieldRef(declClass, insn.name, type, true);
                val = Jimple.v().newStaticFieldRef(ref);
            } else
            {
                Operand base = popLocal();
                SootFieldRef ref = Scene.v().makeFieldRef(declClass, insn.name, type, false);
                InstanceFieldRef ifr = Jimple.v().newInstanceFieldRef(base.stackOrValue(), ref);
                val = ifr;
                base.addBox(ifr.getBaseBox());
                frame.in(new Operand[] {
                    base
                });
                frame.boxes(new ValueBox[] {
                    ifr.getBaseBox()
                });
            }
            opr = new Operand(insn, val);
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            type = ((FieldRef)opr.value()).getFieldRef().type();
            if(insn.getOpcode() == 180)
                frame.mergeIn(new Operand[] {
                    pop()
                });
        }
        push(type, opr);
    }

    private void convertPutFieldInsn(FieldInsnNode insn)
    {
        boolean instance = insn.getOpcode() == 181;
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        if(out == null)
        {
            SootClass declClass = getClassFromScene(AsmUtil.toQualifiedName(insn.owner));
            soot.Type type = AsmUtil.toJimpleType(insn.desc, Optional.fromNullable(body.getMethod().getDeclaringClass().moduleName));
            Operand rvalue = popImmediate(type);
            Value val;
            if(!instance)
            {
                SootFieldRef ref = Scene.v().makeFieldRef(declClass, insn.name, type, true);
                val = Jimple.v().newStaticFieldRef(ref);
                frame.in(new Operand[] {
                    rvalue
                });
            } else
            {
                Operand base = popLocal();
                SootFieldRef ref = Scene.v().makeFieldRef(declClass, insn.name, type, false);
                InstanceFieldRef ifr = Jimple.v().newInstanceFieldRef(base.stackOrValue(), ref);
                val = ifr;
                base.addBox(ifr.getBaseBox());
                frame.in(new Operand[] {
                    rvalue, base
                });
            }
            Operand opr = new Operand(insn, val);
            frame.out(new Operand[] {
                opr
            });
            AssignStmt as = Jimple.v().newAssignStmt(val, rvalue.stackOrValue());
            rvalue.addBox(as.getRightOpBox());
            if(!instance)
                frame.boxes(new ValueBox[] {
                    as.getRightOpBox()
                });
            else
                frame.boxes(new ValueBox[] {
                    as.getRightOpBox(), ((InstanceFieldRef)val).getBaseBox()
                });
            setUnit(insn, as);
        } else
        {
            Operand opr = out[0];
            soot.Type type = ((FieldRef)opr.value()).getFieldRef().type();
            Operand rvalue = pop(type);
            if(!instance)
                frame.mergeIn(new Operand[] {
                    rvalue
                });
            else
                frame.mergeIn(new Operand[] {
                    rvalue, pop()
                });
        }
        assignReadOps(null);
    }

    private void convertFieldInsn(FieldInsnNode insn)
    {
        int op = insn.getOpcode();
        if(op == 178 || op == 180)
            convertGetFieldInsn(insn);
        else
            convertPutFieldInsn(insn);
    }

    private void convertIincInsn(IincInsnNode insn)
    {
        Local local = getLocal(insn.var);
        assignReadOps(local);
        if(!units.containsKey(insn))
        {
            soot.jimple.AddExpr add = Jimple.v().newAddExpr(local, IntConstant.v(insn.incr));
            setUnit(insn, Jimple.v().newAssignStmt(local, add));
        }
    }

    private void convertConstInsn(InsnNode insn)
    {
        int op = insn.getOpcode();
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            Value v;
            if(op == 1)
                v = NullConstant.v();
            else
            if(op >= 2 && op <= 8)
                v = IntConstant.v(op - 3);
            else
            if(op == 9 || op == 10)
                v = LongConstant.v(op - 9);
            else
            if(op >= 11 && op <= 13)
                v = FloatConstant.v(op - 11);
            else
            if(op == 14 || op == 15)
                v = DoubleConstant.v(op - 14);
            else
                throw new AssertionError((new StringBuilder()).append("Unknown constant opcode: ").append(op).toString());
            opr = new Operand(insn, v);
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
        }
        if(op == 9 || op == 10 || op == 14 || op == 15)
            pushDual(opr);
        else
            push(opr);
    }

    private void convertArrayLoadInsn(InsnNode insn)
    {
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            Operand indx = popImmediate();
            Operand base = popImmediate();
            if(base.value == NullConstant.v())
            {
                opr = new Operand(insn, NullConstant.v());
                frame.in(new Operand[] {
                    indx, base
                });
                frame.out(new Operand[] {
                    opr
                });
            } else
            {
                ArrayRef ar = Jimple.v().newArrayRef(base.stackOrValue(), indx.stackOrValue());
                indx.addBox(ar.getIndexBox());
                base.addBox(ar.getBaseBox());
                opr = new Operand(insn, ar);
                frame.in(new Operand[] {
                    indx, base
                });
                frame.boxes(new ValueBox[] {
                    ar.getIndexBox(), ar.getBaseBox()
                });
                frame.out(new Operand[] {
                    opr
                });
            }
        } else
        {
            opr = out[0];
            frame.mergeIn(new Operand[] {
                pop(), pop()
            });
        }
        int op = insn.getOpcode();
        if(op == 49 || op == 47)
            pushDual(opr);
        else
            push(opr);
    }

    private void convertArrayStoreInsn(InsnNode insn)
    {
        int op = insn.getOpcode();
        boolean dword = op == 80 || op == 82;
        StackFrame frame = getFrame(insn);
        if(!units.containsKey(insn))
        {
            Operand valu = dword ? popImmediateDual() : popImmediate();
            Operand indx = popImmediate();
            Operand base = popLocal();
            ArrayRef ar = Jimple.v().newArrayRef(base.stackOrValue(), indx.stackOrValue());
            indx.addBox(ar.getIndexBox());
            base.addBox(ar.getBaseBox());
            AssignStmt as = Jimple.v().newAssignStmt(ar, valu.stackOrValue());
            valu.addBox(as.getRightOpBox());
            frame.in(new Operand[] {
                valu, indx, base
            });
            frame.boxes(new ValueBox[] {
                as.getRightOpBox(), ar.getIndexBox(), ar.getBaseBox()
            });
            setUnit(insn, as);
        } else
        {
            frame.mergeIn(new Operand[] {
                dword ? popDual() : pop(), pop(), pop()
            });
        }
    }

    private void convertDupInsn(InsnNode insn)
    {
        int op = insn.getOpcode();
        Operand dupd = popImmediate();
        Operand dupd2 = null;
        boolean dword = op == 92 || op == 93 || op == 94;
        if(dword)
            if(peek() == DWORD_DUMMY)
            {
                pop();
                dupd2 = dupd;
            } else
            {
                dupd2 = popImmediate();
            }
        switch(op)
        {
        case 89: // 'Y'
        {
            push(dupd);
            push(dupd);
            break;
        }

        case 90: // 'Z'
        {
            Operand o2 = popImmediate();
            push(dupd);
            push(o2);
            push(dupd);
            break;
        }

        case 91: // '['
        {
            Operand o2 = popImmediate();
            Operand o3 = peek() != DWORD_DUMMY ? popImmediate() : pop();
            push(dupd);
            push(o3);
            push(o2);
            push(dupd);
            break;
        }

        case 92: // '\\'
        {
            push(dupd2);
            push(dupd);
            push(dupd2);
            push(dupd);
            break;
        }

        case 93: // ']'
        {
            Operand o2 = popImmediate();
            push(dupd2);
            push(dupd);
            push(o2);
            push(dupd2);
            push(dupd);
            break;
        }

        case 94: // '^'
        {
            Operand o2 = popImmediate();
            Operand o2h = peek() != DWORD_DUMMY ? popImmediate() : pop();
            push(dupd2);
            push(dupd);
            push(o2h);
            push(o2);
            push(dupd2);
            push(dupd);
            break;
        }
        }
    }

    private void convertBinopInsn(InsnNode insn)
    {
        int op = insn.getOpcode();
        boolean dword = op == 99 || op == 97 || op == 103 || op == 101 || op == 107 || op == 105 || op == 111 || op == 109 || op == 115 || op == 113 || op == 121 || op == 123 || op == 125 || op == 127 || op == 129 || op == 131 || op == 148 || op == 151 || op == 152;
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            Operand op2 = !dword || op == 121 || op == 123 || op == 125 ? popImmediate() : popImmediateDual();
            Operand op1 = dword ? popImmediateDual() : popImmediate();
            Value v1 = op1.stackOrValue();
            Value v2 = op2.stackOrValue();
            BinopExpr binop;
            if(op >= 96 && op <= 99)
                binop = Jimple.v().newAddExpr(v1, v2);
            else
            if(op >= 100 && op <= 103)
                binop = Jimple.v().newSubExpr(v1, v2);
            else
            if(op >= 104 && op <= 107)
                binop = Jimple.v().newMulExpr(v1, v2);
            else
            if(op >= 108 && op <= 111)
                binop = Jimple.v().newDivExpr(v1, v2);
            else
            if(op >= 112 && op <= 115)
                binop = Jimple.v().newRemExpr(v1, v2);
            else
            if(op >= 120 && op <= 121)
                binop = Jimple.v().newShlExpr(v1, v2);
            else
            if(op >= 122 && op <= 123)
                binop = Jimple.v().newShrExpr(v1, v2);
            else
            if(op >= 124 && op <= 125)
                binop = Jimple.v().newUshrExpr(v1, v2);
            else
            if(op >= 126 && op <= 127)
                binop = Jimple.v().newAndExpr(v1, v2);
            else
            if(op >= 128 && op <= 129)
                binop = Jimple.v().newOrExpr(v1, v2);
            else
            if(op >= 130 && op <= 131)
                binop = Jimple.v().newXorExpr(v1, v2);
            else
            if(op == 148)
                binop = Jimple.v().newCmpExpr(v1, v2);
            else
            if(op == 149 || op == 151)
                binop = Jimple.v().newCmplExpr(v1, v2);
            else
            if(op == 150 || op == 152)
                binop = Jimple.v().newCmpgExpr(v1, v2);
            else
                throw new AssertionError((new StringBuilder()).append("Unknown binop: ").append(op).toString());
            op1.addBox(binop.getOp1Box());
            op2.addBox(binop.getOp2Box());
            opr = new Operand(insn, binop);
            frame.in(new Operand[] {
                op2, op1
            });
            frame.boxes(new ValueBox[] {
                binop.getOp2Box(), binop.getOp1Box()
            });
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            if(dword)
            {
                if(op != 121 && op != 123 && op != 125)
                    frame.mergeIn(new Operand[] {
                        popDual(), popDual()
                    });
                else
                    frame.mergeIn(new Operand[] {
                        pop(), popDual()
                    });
            } else
            {
                frame.mergeIn(new Operand[] {
                    pop(), pop()
                });
            }
        }
        if(dword && (op < 148 || op > 152))
            pushDual(opr);
        else
            push(opr);
    }

    private void convertUnopInsn(InsnNode insn)
    {
        int op = insn.getOpcode();
        boolean dword = op == 117 || op == 119;
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            Operand op1 = dword ? popImmediateDual() : popImmediate();
            Value v1 = op1.stackOrValue();
            UnopExpr unop;
            if(op >= 116 && op <= 119)
                unop = Jimple.v().newNegExpr(v1);
            else
            if(op == 190)
                unop = Jimple.v().newLengthExpr(v1);
            else
                throw new AssertionError((new StringBuilder()).append("Unknown unop: ").append(op).toString());
            op1.addBox(unop.getOpBox());
            opr = new Operand(insn, unop);
            frame.in(new Operand[] {
                op1
            });
            frame.boxes(new ValueBox[] {
                unop.getOpBox()
            });
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            frame.mergeIn(new Operand[] {
                dword ? popDual() : pop()
            });
        }
        if(dword)
            pushDual(opr);
        else
            push(opr);
    }

    private void convertPrimCastInsn(InsnNode insn)
    {
        int op = insn.getOpcode();
        boolean tod = op == 133 || op == 135 || op == 140 || op == 141 || op == 143 || op == 138;
        boolean fromd = op == 143 || op == 138 || op == 142 || op == 136 || op == 144 || op == 137;
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            soot.Type totype;
            switch(op)
            {
            case 133: 
            case 140: 
            case 143: 
                totype = LongType.v();
                break;

            case 136: 
            case 139: 
            case 142: 
                totype = IntType.v();
                break;

            case 134: 
            case 137: 
            case 144: 
                totype = FloatType.v();
                break;

            case 135: 
            case 138: 
            case 141: 
                totype = DoubleType.v();
                break;

            case 145: 
                totype = ByteType.v();
                break;

            case 147: 
                totype = ShortType.v();
                break;

            case 146: 
                totype = CharType.v();
                break;

            default:
                throw new AssertionError((new StringBuilder()).append("Unknonw prim cast op: ").append(op).toString());
            }
            Operand val = fromd ? popImmediateDual() : popImmediate();
            CastExpr cast = Jimple.v().newCastExpr(val.stackOrValue(), totype);
            opr = new Operand(insn, cast);
            val.addBox(cast.getOpBox());
            frame.in(new Operand[] {
                val
            });
            frame.boxes(new ValueBox[] {
                cast.getOpBox()
            });
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            frame.mergeIn(new Operand[] {
                fromd ? popDual() : pop()
            });
        }
        if(tod)
            pushDual(opr);
        else
            push(opr);
    }

    private void convertReturnInsn(InsnNode insn)
    {
        int op = insn.getOpcode();
        boolean dword = op == 173 || op == 175;
        StackFrame frame = getFrame(insn);
        if(!units.containsKey(insn))
        {
            Operand val = dword ? popImmediateDual() : popImmediate();
            ReturnStmt ret = Jimple.v().newReturnStmt(val.stackOrValue());
            val.addBox(ret.getOpBox());
            frame.in(new Operand[] {
                val
            });
            frame.boxes(new ValueBox[] {
                ret.getOpBox()
            });
            setUnit(insn, ret);
        } else
        {
            frame.mergeIn(new Operand[] {
                dword ? popDual() : pop()
            });
        }
    }

    private void convertInsn(InsnNode insn)
    {
        int op = insn.getOpcode();
        if(op == 0)
        {
            if(!units.containsKey(insn))
                units.put(insn, Jimple.v().newNopStmt());
        } else
        if(op >= 1 && op <= 15)
            convertConstInsn(insn);
        else
        if(op >= 46 && op <= 53)
            convertArrayLoadInsn(insn);
        else
        if(op >= 79 && op <= 86)
            convertArrayStoreInsn(insn);
        else
        if(op == 87)
            popImmediate();
        else
        if(op == 88)
        {
            popImmediate();
            if(peek() == DWORD_DUMMY)
                pop();
            else
                popImmediate();
        } else
        if(op >= 89 && op <= 94)
            convertDupInsn(insn);
        else
        if(op == 95)
        {
            Operand o1 = popImmediate();
            Operand o2 = popImmediate();
            push(o1);
            push(o2);
        } else
        if(op >= 96 && op <= 115 || op >= 120 && op <= 131 || op >= 148 && op <= 152)
            convertBinopInsn(insn);
        else
        if(op >= 116 && op <= 119 || op == 190)
            convertUnopInsn(insn);
        else
        if(op >= 133 && op <= 147)
            convertPrimCastInsn(insn);
        else
        if(op >= 172 && op <= 176)
            convertReturnInsn(insn);
        else
        if(op == 177)
        {
            if(!units.containsKey(insn))
                setUnit(insn, Jimple.v().newReturnVoidStmt());
        } else
        if(op == 191)
        {
            StackFrame frame = getFrame(insn);
            Operand opr;
            if(!units.containsKey(insn))
            {
                opr = popImmediate();
                ThrowStmt ts = Jimple.v().newThrowStmt(opr.stackOrValue());
                opr.addBox(ts.getOpBox());
                frame.in(new Operand[] {
                    opr
                });
                frame.out(new Operand[] {
                    opr
                });
                frame.boxes(new ValueBox[] {
                    ts.getOpBox()
                });
                setUnit(insn, ts);
            } else
            {
                opr = pop();
                frame.mergeIn(new Operand[] {
                    opr
                });
            }
            push(opr);
        } else
        if(op == 194 || op == 195)
        {
            StackFrame frame = getFrame(insn);
            if(!units.containsKey(insn))
            {
                Operand opr = popStackConst();
                MonitorStmt ts = ((MonitorStmt) (op != 194 ? ((MonitorStmt) (Jimple.v().newExitMonitorStmt(opr.stackOrValue()))) : ((MonitorStmt) (Jimple.v().newEnterMonitorStmt(opr.stackOrValue())))));
                opr.addBox(ts.getOpBox());
                frame.in(new Operand[] {
                    opr
                });
                frame.boxes(new ValueBox[] {
                    ts.getOpBox()
                });
                setUnit(insn, ts);
            } else
            {
                frame.mergeIn(new Operand[] {
                    pop()
                });
            }
        } else
        {
            throw new AssertionError((new StringBuilder()).append("Unknown insn op: ").append(op).toString());
        }
    }

    private void convertIntInsn(IntInsnNode insn)
    {
        int op = insn.getOpcode();
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            Value v;
            if(op == 16 || op == 17)
            {
                v = IntConstant.v(insn.operand);
            } else
            {
                soot.Type type;
                switch(insn.operand)
                {
                case 4: // '\004'
                    type = BooleanType.v();
                    break;

                case 5: // '\005'
                    type = CharType.v();
                    break;

                case 6: // '\006'
                    type = FloatType.v();
                    break;

                case 7: // '\007'
                    type = DoubleType.v();
                    break;

                case 8: // '\b'
                    type = ByteType.v();
                    break;

                case 9: // '\t'
                    type = ShortType.v();
                    break;

                case 10: // '\n'
                    type = IntType.v();
                    break;

                case 11: // '\013'
                    type = LongType.v();
                    break;

                default:
                    throw new AssertionError("Unknown NEWARRAY type!");
                }
                Operand size = popImmediate();
                NewArrayExpr anew = Jimple.v().newNewArrayExpr(type, size.stackOrValue());
                size.addBox(anew.getSizeBox());
                frame.in(new Operand[] {
                    size
                });
                frame.boxes(new ValueBox[] {
                    anew.getSizeBox()
                });
                v = anew;
            }
            opr = new Operand(insn, v);
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            if(op == 188)
                frame.mergeIn(new Operand[] {
                    pop()
                });
        }
        push(opr);
    }

    private void convertJumpInsn(JumpInsnNode insn)
    {
        int op = insn.getOpcode();
        if(op == 167)
        {
            if(!units.containsKey(insn))
            {
                UnitBox box = Jimple.v().newStmtBox(null);
                labels.put(insn.label, box);
                setUnit(insn, Jimple.v().newGotoStmt(box));
            }
            return;
        }
        StackFrame frame = getFrame(insn);
        if(!units.containsKey(insn))
        {
            Operand val = popImmediate();
            Value v = val.stackOrValue();
            ConditionExpr cond;
            if(op >= 159 && op <= 166)
            {
                Operand val1 = popImmediate();
                Value v1 = val1.stackOrValue();
                switch(op)
                {
                case 159: 
                    cond = Jimple.v().newEqExpr(v1, v);
                    break;

                case 160: 
                    cond = Jimple.v().newNeExpr(v1, v);
                    break;

                case 161: 
                    cond = Jimple.v().newLtExpr(v1, v);
                    break;

                case 162: 
                    cond = Jimple.v().newGeExpr(v1, v);
                    break;

                case 163: 
                    cond = Jimple.v().newGtExpr(v1, v);
                    break;

                case 164: 
                    cond = Jimple.v().newLeExpr(v1, v);
                    break;

                case 165: 
                    cond = Jimple.v().newEqExpr(v1, v);
                    break;

                case 166: 
                    cond = Jimple.v().newNeExpr(v1, v);
                    break;

                default:
                    throw new AssertionError((new StringBuilder()).append("Unknown if op: ").append(op).toString());
                }
                val1.addBox(cond.getOp1Box());
                val.addBox(cond.getOp2Box());
                frame.boxes(new ValueBox[] {
                    cond.getOp2Box(), cond.getOp1Box()
                });
                frame.in(new Operand[] {
                    val, val1
                });
            } else
            {
                switch(op)
                {
                case 153: 
                    cond = Jimple.v().newEqExpr(v, IntConstant.v(0));
                    break;

                case 154: 
                    cond = Jimple.v().newNeExpr(v, IntConstant.v(0));
                    break;

                case 155: 
                    cond = Jimple.v().newLtExpr(v, IntConstant.v(0));
                    break;

                case 156: 
                    cond = Jimple.v().newGeExpr(v, IntConstant.v(0));
                    break;

                case 157: 
                    cond = Jimple.v().newGtExpr(v, IntConstant.v(0));
                    break;

                case 158: 
                    cond = Jimple.v().newLeExpr(v, IntConstant.v(0));
                    break;

                case 198: 
                    cond = Jimple.v().newEqExpr(v, NullConstant.v());
                    break;

                case 199: 
                    cond = Jimple.v().newNeExpr(v, NullConstant.v());
                    break;

                default:
                    throw new AssertionError((new StringBuilder()).append("Unknown if op: ").append(op).toString());
                }
                val.addBox(cond.getOp1Box());
                frame.boxes(new ValueBox[] {
                    cond.getOp1Box()
                });
                frame.in(new Operand[] {
                    val
                });
            }
            UnitBox box = Jimple.v().newStmtBox(null);
            labels.put(insn.label, box);
            setUnit(insn, Jimple.v().newIfStmt(cond, box));
        } else
        if(op >= 159 && op <= 166)
            frame.mergeIn(new Operand[] {
                pop(), pop()
            });
        else
            frame.mergeIn(new Operand[] {
                pop()
            });
    }

    private void convertLdcInsn(LdcInsnNode insn)
    {
        Object val = insn.cst;
        boolean dword = (val instanceof Long) || (val instanceof Double);
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            Value v = toSootValue(val);
            opr = new Operand(insn, v);
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
        }
        if(dword)
            pushDual(opr);
        else
            push(opr);
    }

    private Value toSootValue(Object val)
        throws AssertionError
    {
        Value v;
        if(val instanceof Integer)
            v = IntConstant.v(((Integer)val).intValue());
        else
        if(val instanceof Float)
            v = FloatConstant.v(((Float)val).floatValue());
        else
        if(val instanceof Long)
            v = LongConstant.v(((Long)val).longValue());
        else
        if(val instanceof Double)
            v = DoubleConstant.v(((Double)val).doubleValue());
        else
        if(val instanceof String)
            v = StringConstant.v(val.toString());
        else
        if(val instanceof Type)
        {
            Type t = (Type)val;
            if(t.getSort() == 11)
            {
                List paramTypes = AsmUtil.toJimpleDesc(((Type)val).getDescriptor(), Optional.fromNullable(body.getMethod().getDeclaringClass().moduleName));
                soot.Type returnType = (soot.Type)paramTypes.remove(paramTypes.size() - 1);
                v = MethodType.v(paramTypes, returnType);
            } else
            {
                v = ClassConstant.v(((Type)val).getDescriptor());
            }
        } else
        if(val instanceof Handle)
        {
            Handle h = (Handle)val;
            if(MethodHandle.isMethodRef(h.getTag()))
                v = MethodHandle.v(toSootMethodRef(h), h.getTag());
            else
                v = MethodHandle.v(toSootFieldRef(h), h.getTag());
        } else
        {
            throw new AssertionError((new StringBuilder()).append("Unknown constant type: ").append(val.getClass()).toString());
        }
        return v;
    }

    private void convertLookupSwitchInsn(LookupSwitchInsnNode insn)
    {
        StackFrame frame = getFrame(insn);
        if(units.containsKey(insn))
        {
            frame.mergeIn(new Operand[] {
                pop()
            });
            return;
        }
        Operand key = popImmediate();
        UnitBox dflt = Jimple.v().newStmtBox(null);
        List targets = new ArrayList(insn.labels.size());
        labels.put(insn.dflt, dflt);
        LabelNode ln;
        UnitBox box;
        for(Iterator iterator = insn.labels.iterator(); iterator.hasNext(); labels.put(ln, box))
        {
            ln = (LabelNode)iterator.next();
            box = Jimple.v().newStmtBox(null);
            targets.add(box);
        }

        List keys = new ArrayList(insn.keys.size());
        Integer i;
        for(Iterator iterator1 = insn.keys.iterator(); iterator1.hasNext(); keys.add(IntConstant.v(i.intValue())))
            i = (Integer)iterator1.next();

        LookupSwitchStmt lss = Jimple.v().newLookupSwitchStmt(key.stackOrValue(), keys, targets, dflt);
        key.addBox(lss.getKeyBox());
        frame.in(new Operand[] {
            key
        });
        frame.boxes(new ValueBox[] {
            lss.getKeyBox()
        });
        setUnit(insn, lss);
    }

    private void convertMethodInsn(MethodInsnNode insn)
    {
        int op = insn.getOpcode();
        boolean instance = op != 184;
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        soot.Type returnType;
        if(out == null)
        {
            String clsName = AsmUtil.toQualifiedName(insn.owner);
            if(clsName.charAt(0) == '[')
                clsName = "java.lang.Object";
            List sigTypes = AsmUtil.toJimpleDesc(insn.desc, Optional.fromNullable(body.getMethod().getDeclaringClass().moduleName));
            returnType = (soot.Type)sigTypes.remove(sigTypes.size() - 1);
            SootMethodRef ref = Scene.v().makeMethodRef(getClassFromScene(clsName), insn.name, sigTypes, returnType, !instance);
            int nrArgs = sigTypes.size();
            List argList = Collections.emptyList();
            Operand args[];
            if(!instance)
            {
                args = nrArgs != 0 ? new Operand[nrArgs] : null;
                if(args != null)
                    argList = new ArrayList(nrArgs);
            } else
            {
                args = new Operand[nrArgs + 1];
                if(nrArgs != 0)
                    argList = new ArrayList(nrArgs);
            }
            while(nrArgs-- != 0) 
            {
                args[nrArgs] = popImmediate((soot.Type)sigTypes.get(nrArgs));
                argList.add(args[nrArgs].stackOrValue());
            }
            if(argList.size() > 1)
                Collections.reverse(argList);
            if(instance)
                args[args.length - 1] = popLocal();
            ValueBox boxes[] = args != null ? new ValueBox[args.length] : null;
            InvokeExpr invoke;
            if(!instance)
            {
                invoke = Jimple.v().newStaticInvokeExpr(ref, argList);
            } else
            {
                Local base = (Local)args[args.length - 1].stackOrValue();
                InstanceInvokeExpr iinvoke;
                switch(op)
                {
                case 183: 
                    iinvoke = Jimple.v().newSpecialInvokeExpr(base, ref, argList);
                    break;

                case 182: 
                    iinvoke = Jimple.v().newVirtualInvokeExpr(base, ref, argList);
                    break;

                case 185: 
                    iinvoke = Jimple.v().newInterfaceInvokeExpr(base, ref, argList);
                    break;

                case 184: 
                default:
                    throw new AssertionError((new StringBuilder()).append("Unknown invoke op:").append(op).toString());
                }
                boxes[boxes.length - 1] = iinvoke.getBaseBox();
                args[args.length - 1].addBox(boxes[boxes.length - 1]);
                invoke = iinvoke;
            }
            if(boxes != null)
            {
                for(int i = 0; i != sigTypes.size(); i++)
                {
                    boxes[i] = invoke.getArgBox(i);
                    args[i].addBox(boxes[i]);
                }

                frame.boxes(boxes);
                frame.in(args);
            }
            opr = new Operand(insn, invoke);
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            InvokeExpr expr = (InvokeExpr)opr.value;
            List types = expr.getMethodRef().getParameterTypes();
            int nrArgs = types.size();
            Operand oprs[];
            if(expr.getMethodRef().isStatic())
                oprs = nrArgs != 0 ? new Operand[nrArgs] : null;
            else
                oprs = new Operand[nrArgs + 1];
            if(oprs != null)
            {
                while(nrArgs-- != 0) 
                    oprs[nrArgs] = pop((soot.Type)types.get(nrArgs));
                if(!expr.getMethodRef().isStatic())
                    oprs[oprs.length - 1] = pop();
                frame.mergeIn(oprs);
                nrArgs = types.size();
            }
            returnType = expr.getMethodRef().getReturnType();
        }
        if(AsmUtil.isDWord(returnType))
            pushDual(opr);
        else
        if(!(returnType instanceof VoidType))
            push(opr);
        else
        if(!units.containsKey(insn))
            setUnit(insn, Jimple.v().newInvokeStmt(opr.value));
        assignReadOps(null);
    }

    private void convertInvokeDynamicInsn(InvokeDynamicInsnNode insn)
    {
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        soot.Type returnType;
        if(out == null)
        {
            SootMethodRef bsmMethodRef = toSootMethodRef(insn.bsm);
            List bsmMethodArgs = new ArrayList(insn.bsmArgs.length);
            soot.Type types[] = ((soot.Type []) (insn.bsmArgs));
            int nrArgs = types.length;
            for(int j = 0; j < nrArgs; j++)
            {
                Object bsmArg = types[j];
                bsmMethodArgs.add(toSootValue(bsmArg));
            }

            types = Util.v().jimpleTypesOfFieldOrMethodDescriptor(insn.desc);
            nrArgs = types.length - 1;
            List parameterTypes = new ArrayList(nrArgs);
            List methodArgs = new ArrayList(nrArgs);
            Operand args[] = new Operand[nrArgs];
            ValueBox boxes[] = new ValueBox[nrArgs];
            while(nrArgs-- != 0) 
            {
                parameterTypes.add(types[nrArgs]);
                args[nrArgs] = popImmediate(types[nrArgs]);
                methodArgs.add(args[nrArgs].stackOrValue());
            }
            if(methodArgs.size() > 1)
            {
                Collections.reverse(methodArgs);
                Collections.reverse(parameterTypes);
            }
            returnType = types[types.length - 1];
            SootMethodRef bootstrap_model = null;
            if(PhaseOptions.getBoolean(PhaseOptions.v().getPhaseOptions("jb"), "model-lambdametafactory"))
            {
                String bsmMethodRefStr = bsmMethodRef.toString();
                if(bsmMethodRefStr.equals("<java.lang.invoke.LambdaMetafactory: java.lang.invoke.CallSite metafactory(java.lang.invoke.MethodHandles$Lookup,java.lang.String,java.lang.invoke.MethodType,java.lang.invoke.MethodType,java.lang.invoke.MethodHandle,java.lang.invoke.MethodType)>") || bsmMethodRefStr.equals("<java.lang.invoke.LambdaMetafactory: java.lang.invoke.CallSite altMetafactory(java.lang.invoke.MethodHandles$Lookup,java.lang.String,java.lang.invoke.MethodType,java.lang.Object[])>"))
                {
                    SootClass enclosingClass = body.getMethod().getDeclaringClass();
                    bootstrap_model = LambdaMetaFactory.v().makeLambdaHelper(bsmMethodArgs, insn.bsm.getTag(), insn.name, types, enclosingClass);
                }
            }
            InvokeExpr indy;
            if(bootstrap_model != null)
            {
                indy = Jimple.v().newStaticInvokeExpr(bootstrap_model, methodArgs);
            } else
            {
                SootClass bclass = Scene.v().getSootClass("soot.dummy.InvokeDynamic");
                SootMethodRef methodRef = Scene.v().makeMethodRef(bclass, insn.name, parameterTypes, returnType, true);
                indy = Jimple.v().newDynamicInvokeExpr(bsmMethodRef, bsmMethodArgs, methodRef, insn.bsm.getTag(), methodArgs);
            }
            if(boxes != null)
            {
                for(int i = 0; i < types.length - 1; i++)
                {
                    boxes[i] = indy.getArgBox(i);
                    args[i].addBox(boxes[i]);
                }

                frame.boxes(boxes);
                frame.in(args);
            }
            opr = new Operand(insn, indy);
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            InvokeExpr expr = (InvokeExpr)opr.value;
            List types = expr.getMethodRef().getParameterTypes();
            int nrArgs = types.size();
            Operand oprs[];
            if(expr.getMethodRef().isStatic())
                oprs = nrArgs != 0 ? new Operand[nrArgs] : null;
            else
                oprs = new Operand[nrArgs + 1];
            if(oprs != null)
            {
                while(nrArgs-- != 0) 
                    oprs[nrArgs] = pop((soot.Type)types.get(nrArgs));
                if(!expr.getMethodRef().isStatic())
                    oprs[oprs.length - 1] = pop();
                frame.mergeIn(oprs);
                nrArgs = types.size();
            }
            returnType = expr.getMethodRef().getReturnType();
        }
        if(AsmUtil.isDWord(returnType))
            pushDual(opr);
        else
        if(!(returnType instanceof VoidType))
            push(opr);
        else
        if(!units.containsKey(insn))
            setUnit(insn, Jimple.v().newInvokeStmt(opr.value));
        assignReadOps(null);
    }

    private SootMethodRef toSootMethodRef(Handle methodHandle)
    {
        String bsmClsName = AsmUtil.toQualifiedName(methodHandle.getOwner());
        SootClass bsmCls = getClassFromScene(bsmClsName);
        List bsmSigTypes = AsmUtil.toJimpleDesc(methodHandle.getDesc(), Optional.fromNullable(body.getMethod().getDeclaringClass().moduleName));
        soot.Type returnType = (soot.Type)bsmSigTypes.remove(bsmSigTypes.size() - 1);
        return Scene.v().makeMethodRef(bsmCls, methodHandle.getName(), bsmSigTypes, returnType, methodHandle.getTag() == soot.jimple.MethodHandle.Kind.REF_INVOKE_STATIC.getValue());
    }

    private SootFieldRef toSootFieldRef(Handle methodHandle)
    {
        String bsmClsName = AsmUtil.toQualifiedName(methodHandle.getOwner());
        SootClass bsmCls = Scene.v().getSootClass(bsmClsName);
        soot.Type t = (soot.Type)AsmUtil.toJimpleDesc(methodHandle.getDesc(), Optional.fromNullable(body.getMethod().getDeclaringClass().moduleName)).get(0);
        int kind = methodHandle.getTag();
        return Scene.v().makeFieldRef(bsmCls, methodHandle.getName(), t, kind == soot.jimple.MethodHandle.Kind.REF_GET_FIELD_STATIC.getValue() || kind == soot.jimple.MethodHandle.Kind.REF_PUT_FIELD_STATIC.getValue());
    }

    private void convertMultiANewArrayInsn(MultiANewArrayInsnNode insn)
    {
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            ArrayType t = (ArrayType)AsmUtil.toJimpleType(insn.desc, Optional.fromNullable(body.getMethod().getDeclaringClass().moduleName));
            int dims = insn.dims;
            Operand sizes[] = new Operand[dims];
            Value sizeVals[] = new Value[dims];
            ValueBox boxes[] = new ValueBox[dims];
            while(dims-- != 0) 
            {
                sizes[dims] = popImmediate();
                sizeVals[dims] = sizes[dims].stackOrValue();
            }
            NewMultiArrayExpr nm = Jimple.v().newNewMultiArrayExpr(t, Arrays.asList(sizeVals));
            for(int i = 0; i != boxes.length; i++)
            {
                ValueBox vb = nm.getSizeBox(i);
                sizes[i].addBox(vb);
                boxes[i] = vb;
            }

            frame.boxes(boxes);
            frame.in(sizes);
            opr = new Operand(insn, nm);
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            int dims = insn.dims;
            Operand sizes[] = new Operand[dims];
            while(dims-- != 0) 
                sizes[dims] = pop();
            frame.mergeIn(sizes);
        }
        push(opr);
    }

    private void convertTableSwitchInsn(TableSwitchInsnNode insn)
    {
        StackFrame frame = getFrame(insn);
        if(units.containsKey(insn))
        {
            frame.mergeIn(new Operand[] {
                pop()
            });
            return;
        }
        Operand key = popImmediate();
        UnitBox dflt = Jimple.v().newStmtBox(null);
        List targets = new ArrayList(insn.labels.size());
        labels.put(insn.dflt, dflt);
        LabelNode ln;
        UnitBox box;
        for(Iterator iterator = insn.labels.iterator(); iterator.hasNext(); labels.put(ln, box))
        {
            ln = (LabelNode)iterator.next();
            box = Jimple.v().newStmtBox(null);
            targets.add(box);
        }

        TableSwitchStmt tss = Jimple.v().newTableSwitchStmt(key.stackOrValue(), insn.min, insn.max, targets, dflt);
        key.addBox(tss.getKeyBox());
        frame.in(new Operand[] {
            key
        });
        frame.boxes(new ValueBox[] {
            tss.getKeyBox()
        });
        setUnit(insn, tss);
    }

    private void convertTypeInsn(TypeInsnNode insn)
    {
        int op = insn.getOpcode();
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            Optional module = Optional.fromNullable(body.getMethod().getDeclaringClass().moduleName);
            soot.Type t = AsmUtil.toJimpleRefType(insn.desc, module);
            Value val;
            if(op == 187)
            {
                val = Jimple.v().newNewExpr((RefType)t);
            } else
            {
                Operand op1 = popImmediate();
                Value v1 = op1.stackOrValue();
                ValueBox vb;
                switch(op)
                {
                case 189: 
                {
                    NewArrayExpr expr = Jimple.v().newNewArrayExpr(t, v1);
                    vb = expr.getSizeBox();
                    val = expr;
                    break;
                }

                case 192: 
                {
                    CastExpr expr = Jimple.v().newCastExpr(v1, t);
                    vb = expr.getOpBox();
                    val = expr;
                    break;
                }

                case 193: 
                {
                    InstanceOfExpr expr = Jimple.v().newInstanceOfExpr(v1, t);
                    vb = expr.getOpBox();
                    val = expr;
                    break;
                }

                case 190: 
                case 191: 
                default:
                {
                    throw new AssertionError((new StringBuilder()).append("Unknown type op: ").append(op).toString());
                }
                }
                op1.addBox(vb);
                frame.in(new Operand[] {
                    op1
                });
                frame.boxes(new ValueBox[] {
                    vb
                });
            }
            opr = new Operand(insn, val);
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
            if(op != 187)
                frame.mergeIn(new Operand[] {
                    pop()
                });
        }
        push(opr);
    }

    private void convertVarLoadInsn(VarInsnNode insn)
    {
        int op = insn.getOpcode();
        boolean dword = op == 22 || op == 24;
        StackFrame frame = getFrame(insn);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            opr = new Operand(insn, getLocal(insn.var));
            frame.out(new Operand[] {
                opr
            });
        } else
        {
            opr = out[0];
        }
        if(dword)
            pushDual(opr);
        else
            push(opr);
    }

    private void convertVarStoreInsn(VarInsnNode insn)
    {
        int op = insn.getOpcode();
        boolean dword = op == 55 || op == 57;
        StackFrame frame = getFrame(insn);
        Operand opr = dword ? popDual() : pop();
        Local local = getLocal(insn.var);
        if(!units.containsKey(insn))
        {
            DefinitionStmt as = Jimple.v().newAssignStmt(local, opr.stackOrValue());
            opr.addBox(as.getRightOpBox());
            frame.boxes(new ValueBox[] {
                as.getRightOpBox()
            });
            frame.in(new Operand[] {
                opr
            });
            setUnit(insn, as);
        } else
        {
            frame.mergeIn(new Operand[] {
                opr
            });
        }
        assignReadOps(local);
    }

    private void convertVarInsn(VarInsnNode insn)
    {
        int op = insn.getOpcode();
        if(op >= 21 && op <= 25)
            convertVarLoadInsn(insn);
        else
        if(op >= 54 && op <= 58)
            convertVarStoreInsn(insn);
        else
        if(op == 169)
        {
            if(!units.containsKey(insn))
                setUnit(insn, Jimple.v().newRetStmt(getLocal(insn.var)));
        } else
        {
            throw new AssertionError((new StringBuilder()).append("Unknown var op: ").append(op).toString());
        }
    }

    private void convertLabel(LabelNode ln)
    {
        if(!trapHandlers.containsKey(ln))
            return;
        if(inlineExceptionLabels.contains(ln))
        {
            if(!units.containsKey(ln))
            {
                soot.jimple.NopStmt nop = Jimple.v().newNopStmt();
                setUnit(ln, nop);
            }
            return;
        }
        StackFrame frame = getFrame(ln);
        Operand out[] = frame.out();
        Operand opr;
        if(out == null)
        {
            CaughtExceptionRef ref = Jimple.v().newCaughtExceptionRef();
            Local stack = newStackLocal();
            DefinitionStmt as = Jimple.v().newIdentityStmt(stack, ref);
            opr = new Operand(ln, ref);
            opr.stack = stack;
            frame.out(new Operand[] {
                opr
            });
            setUnit(ln, as);
        } else
        {
            opr = out[0];
        }
        push(opr);
    }

    private void convertLine(LineNumberNode ln)
    {
        lastLineNumber = ln.line;
    }

    private void addEdges(AbstractInsnNode cur, AbstractInsnNode tgt1, List tgts)
    {
        int lastIdx = tgts != null ? tgts.size() - 1 : -1;
        Operand stackss[] = (Operand[])stack.toArray(new Operand[stack.size()]);
        List stackssL = Arrays.asList(stackss);
        AbstractInsnNode tgt = tgt1;
        int i = 0;
        do
        {
            Edge edge = (Edge)edges.get(cur, tgt);
            if(edge == null)
            {
                edge = new Edge(tgt, lastLineNumber);
                edge.prevStacks.add(stackssL);
                edges.put(cur, tgt, edge);
                conversionWorklist.add(edge);
            } else
            if(edge.stack != null)
            {
                ArrayList stackTemp = edge.stack;
                if(stackTemp.size() != stackss.length)
                    throw new AssertionError("Multiple un-equal stacks!");
                for(int j = 0; j != stackss.length; j++)
                {
                    Operand tempOp = (Operand)stackTemp.get(j);
                    Operand stackOp = stackss[j];
                    if(!tempOp.equivTo(stackOp))
                        merge(tempOp, stackOp);
                }

            } else
            if(edge.prevStacks.add(stackssL))
            {
                edge.stack = new ArrayList(stack);
                conversionWorklist.add(edge);
            }
        } while(i <= lastIdx && (tgt = (AbstractInsnNode)tgts.get(i++)) != null);
    }

    private void merge(Operand firstOp, Operand secondOp)
    {
        if(secondOp.stack != null)
        {
            if(firstOp.stack == null)
            {
                Local stack = secondOp.stack;
                firstOp.stack = stack;
                AssignStmt as = Jimple.v().newAssignStmt(stack, firstOp.stackOrValue());
                setUnit(firstOp.insn, as);
            } else
            {
                Local stack = firstOp.stack;
                AssignStmt as = Jimple.v().newAssignStmt(stack, secondOp.stackOrValue());
                mergeUnits(secondOp.insn, as);
                secondOp.addBox(as.getRightOpBox());
                secondOp.stack = stack;
            }
        } else
        if(firstOp.stack != null)
        {
            Local stack = firstOp.stack;
            secondOp.stack = stack;
            AssignStmt as = Jimple.v().newAssignStmt(stack, secondOp.stackOrValue());
            setUnit(secondOp.insn, as);
        } else
        {
            throw new RuntimeException("Cannot merge operands, since neither has a stack local. Bummer.");
        }
    }

    private void convert()
    {
        if(instructions == null || instructions.size() == 0)
            return;
        ArrayDeque worklist = new ArrayDeque();
        for(Iterator iterator = trapHandlers.keySet().iterator(); iterator.hasNext();)
        {
            LabelNode ln = (LabelNode)iterator.next();
            if(checkInlineExceptionHandler(ln))
                handleInlineExceptionHandler(ln, worklist);
            else
                worklist.add(new Edge(ln, new ArrayList()));
        }

        worklist.add(new Edge(instructions.getFirst(), new ArrayList()));
        conversionWorklist = worklist;
        edges = HashBasedTable.create(instructions.size(), 1);
        do
        {
            Edge edge = (Edge)worklist.pollLast();
            AbstractInsnNode insn = edge.insn;
            stack = edge.stack;
            lastLineNumber = edge.lastLineNumber != -1 ? edge.lastLineNumber : lastLineNumber;
            edge.stack = null;
label0:
            do
            {
                int type = insn.getType();
                switch(type)
                {
                case 4: // '\004'
                {
                    convertFieldInsn((FieldInsnNode)insn);
                    continue;
                }

                case 14: // '\016'
                    break;

                case 10: // '\n'
                {
                    convertIincInsn((IincInsnNode)insn);
                    continue;
                }

                case 0: // '\0'
                {
                    convertInsn((InsnNode)insn);
                    int op = insn.getOpcode();
                    if(op >= 172 && op <= 177 || op == 191)
                        break label0;
                    continue;
                }

                case 1: // '\001'
                {
                    convertIntInsn((IntInsnNode)insn);
                    continue;
                }

                case 9: // '\t'
                {
                    convertLdcInsn((LdcInsnNode)insn);
                    continue;
                }

                case 7: // '\007'
                {
                    JumpInsnNode jmp = (JumpInsnNode)insn;
                    convertJumpInsn(jmp);
                    int op = jmp.getOpcode();
                    if(op == 168)
                        throw new UnsupportedOperationException("JSR!");
                    if(op != 167)
                    {
                        AbstractInsnNode next = insn.getNext();
                        addEdges(insn, next, Collections.singletonList(jmp.label));
                    } else
                    {
                        addEdges(insn, jmp.label, null);
                    }
                    break label0;
                }

                case 12: // '\f'
                {
                    LookupSwitchInsnNode swtch = (LookupSwitchInsnNode)insn;
                    convertLookupSwitchInsn(swtch);
                    LabelNode dflt = swtch.dflt;
                    addEdges(insn, dflt, swtch.labels);
                    break label0;
                }

                case 5: // '\005'
                {
                    convertMethodInsn((MethodInsnNode)insn);
                    continue;
                }

                case 6: // '\006'
                {
                    convertInvokeDynamicInsn((InvokeDynamicInsnNode)insn);
                    continue;
                }

                case 13: // '\r'
                {
                    convertMultiANewArrayInsn((MultiANewArrayInsnNode)insn);
                    continue;
                }

                case 11: // '\013'
                {
                    TableSwitchInsnNode tswtch = (TableSwitchInsnNode)insn;
                    convertTableSwitchInsn(tswtch);
                    LabelNode ldflt = tswtch.dflt;
                    addEdges(insn, ldflt, tswtch.labels);
                    break label0;
                }

                case 3: // '\003'
                {
                    convertTypeInsn((TypeInsnNode)insn);
                    break;
                }

                case 2: // '\002'
                {
                    if(insn.getOpcode() == 169)
                        throw new UnsupportedOperationException("RET!");
                    convertVarInsn((VarInsnNode)insn);
                    break;
                }

                case 8: // '\b'
                {
                    convertLabel((LabelNode)insn);
                    break;
                }

                case 15: // '\017'
                {
                    convertLine((LineNumberNode)insn);
                    break;
                }

                default:
                {
                    throw new RuntimeException((new StringBuilder()).append("Unknown instruction type: ").append(type).toString());
                }
                }
            } while((insn = insn.getNext()) != null);
        } while(!worklist.isEmpty());
        conversionWorklist = null;
        edges = null;
    }

    private void handleInlineExceptionHandler(LabelNode ln, ArrayDeque worklist)
    {
        CaughtExceptionRef ref = Jimple.v().newCaughtExceptionRef();
        Local local = newStackLocal();
        DefinitionStmt as = Jimple.v().newIdentityStmt(local, ref);
        Operand opr = new Operand(ln, ref);
        opr.stack = local;
        ArrayList stack = new ArrayList();
        stack.add(opr);
        worklist.add(new Edge(ln, stack));
        inlineExceptionHandlers.put(ln, as);
    }

    private boolean checkInlineExceptionHandler(LabelNode ln)
    {
label0:
        {
            java.util.ListIterator listiterator = instructions.iterator();
            AbstractInsnNode node;
label1:
            do
            {
                do
                {
                    do
                    {
                        if(!listiterator.hasNext())
                            break label0;
                        node = (AbstractInsnNode)listiterator.next();
                        if(!(node instanceof JumpInsnNode))
                            break;
                        if(((JumpInsnNode)node).label == ln)
                        {
                            inlineExceptionLabels.add(ln);
                            return true;
                        }
                    } while(true);
                    if(!(node instanceof LookupSwitchInsnNode))
                        continue label1;
                } while(!((LookupSwitchInsnNode)node).labels.contains(ln));
                inlineExceptionLabels.add(ln);
                return true;
            } while(!(node instanceof TableSwitchInsnNode) || !((TableSwitchInsnNode)node).labels.contains(ln));
            inlineExceptionLabels.add(ln);
            return true;
        }
        return false;
    }

    private void emitLocals()
    {
        JimpleBody jb = body;
        SootMethod m = jb.getMethod();
        Collection jbl = jb.getLocals();
        Collection jbu = jb.getUnits();
        int iloc = 0;
        if(!m.isStatic())
        {
            Local l = getLocal(iloc++);
            jbu.add(Jimple.v().newIdentityStmt(l, Jimple.v().newThisRef(m.getDeclaringClass().getType())));
        }
        int nrp = 0;
        for(Iterator iterator = m.getParameterTypes().iterator(); iterator.hasNext();)
        {
            Object ot = iterator.next();
            soot.Type t = (soot.Type)ot;
            Local l = getLocal(iloc);
            jbu.add(Jimple.v().newIdentityStmt(l, Jimple.v().newParameterRef(t, nrp++)));
            if(AsmUtil.isDWord(t))
                iloc += 2;
            else
                iloc++;
        }

        Local l;
        for(Iterator iterator1 = locals.values().iterator(); iterator1.hasNext(); jbl.add(l))
            l = (Local)iterator1.next();

    }

    private void emitTraps()
    {
        Chain traps = body.getTraps();
        SootClass throwable = Scene.v().getSootClass("java.lang.Throwable");
        Map handlers = new LinkedHashMap(tryCatchBlocks.size());
        TryCatchBlockNode tc;
        UnitBox end;
        for(Iterator iterator = tryCatchBlocks.iterator(); iterator.hasNext(); labels.put(tc.end, end))
        {
            tc = (TryCatchBlockNode)iterator.next();
            UnitBox start = Jimple.v().newStmtBox(null);
            end = Jimple.v().newStmtBox(null);
            Iterator hitr = (Iterator)handlers.get(tc.handler);
            if(hitr == null)
            {
                hitr = trapHandlers.get(tc.handler).iterator();
                handlers.put(tc.handler, hitr);
            }
            UnitBox handler = (UnitBox)hitr.next();
            SootClass cls = tc.type != null ? getClassFromScene(AsmUtil.toQualifiedName(tc.type)) : throwable;
            soot.Trap trap = Jimple.v().newTrap(cls, start, end, handler);
            traps.add(trap);
            labels.put(tc.start, start);
        }

    }

    static void emitUnits(Unit u, UnitPatchingChain chain)
    {
        Stack stack;
        if(!(u instanceof UnitContainer))
            break MISSING_BLOCK_LABEL_151;
        stack = new Stack();
        stack.push(new UnitContainerWorklistElement((UnitContainer)u));
_L2:
        UnitContainerWorklistElement r;
        int i;
        if(stack.isEmpty())
            break MISSING_BLOCK_LABEL_157;
        r = (UnitContainerWorklistElement)stack.peek();
        i = r.position;
_L3:
        Unit e;
label0:
        {
            if(i >= r.u.units.length)
                continue; /* Loop/switch isn't completed */
            r.position = i + 1;
            e = r.u.units[i];
            if(!(e instanceof UnitContainer))
                break label0;
            stack.push(new UnitContainerWorklistElement((UnitContainer)e));
        }
        if(true) goto _L2; else goto _L1
_L1:
        chain.add(e);
        i++;
          goto _L3
        if(stack.pop() == r) goto _L2; else goto _L4
_L4:
        throw new AssertionError("Not expected element");
        chain.add(u);
    }

    private void emitUnits()
    {
        AbstractInsnNode insn = instructions.getFirst();
        ArrayDeque labls = new ArrayDeque();
        while(insn != null) 
        {
            if(insn instanceof LabelNode)
                labls.add((LabelNode)insn);
            Unit u = (Unit)units.get(insn);
            if(u == null)
            {
                insn = insn.getNext();
            } else
            {
                emitUnits(u, body.getUnits());
                IdentityStmt caughtEx = null;
                if(u instanceof IdentityStmt)
                    caughtEx = (IdentityStmt)u;
                else
                if(u instanceof UnitContainer)
                    caughtEx = getIdentityRefFromContrainer((UnitContainer)u);
                if((insn instanceof LabelNode) && caughtEx != null && (caughtEx.getRightOp() instanceof CaughtExceptionRef))
                {
                    Collection traps = trapHandlers.get((LabelNode)insn);
                    UnitBox ub;
                    for(Iterator iterator1 = traps.iterator(); iterator1.hasNext(); ub.setUnit(caughtEx))
                        ub = (UnitBox)iterator1.next();

                }
                do
                {
                    if(labls.isEmpty())
                        break;
                    LabelNode ln = (LabelNode)labls.poll();
                    Collection boxes = labels.get(ln);
                    if(boxes != null)
                    {
                        Iterator iterator2 = boxes.iterator();
                        while(iterator2.hasNext()) 
                        {
                            UnitBox box = (UnitBox)iterator2.next();
                            box.setUnit((u instanceof UnitContainer) ? ((UnitContainer)u).getFirstUnit() : u);
                        }
                    }
                } while(true);
                insn = insn.getNext();
            }
        }
        soot.jimple.GotoStmt gotoImpl;
        for(Iterator iterator = inlineExceptionHandlers.keySet().iterator(); iterator.hasNext(); body.getUnits().add(gotoImpl))
        {
            LabelNode ln = (LabelNode)iterator.next();
            Unit handler = (Unit)inlineExceptionHandlers.get(ln);
            emitUnits(handler, body.getUnits());
            Collection traps = trapHandlers.get(ln);
            UnitBox ub;
            for(Iterator iterator4 = traps.iterator(); iterator4.hasNext(); ub.setUnit(handler))
                ub = (UnitBox)iterator4.next();

            Unit targetUnit = (Unit)units.get(ln);
            gotoImpl = Jimple.v().newGotoStmt(targetUnit);
        }

        if(labls.isEmpty())
            return;
        Unit end = Jimple.v().newNopStmt();
        body.getUnits().add(end);
        do
        {
            if(labls.isEmpty())
                break;
            LabelNode ln = (LabelNode)labls.poll();
            Collection boxes = labels.get(ln);
            if(boxes != null)
            {
                Iterator iterator3 = boxes.iterator();
                while(iterator3.hasNext()) 
                {
                    UnitBox box = (UnitBox)iterator3.next();
                    box.setUnit(end);
                }
            }
        } while(true);
    }

    private IdentityStmt getIdentityRefFromContrainer(UnitContainer u)
    {
        Unit aunit[] = u.units;
        int i = aunit.length;
        for(int j = 0; j < i; j++)
        {
            Unit uu = aunit[j];
            if(uu instanceof IdentityStmt)
                return (IdentityStmt)uu;
            if(uu instanceof UnitContainer)
                return getIdentityRefFromContrainer((UnitContainer)uu);
        }

        return null;
    }

    public Body getBody(SootMethod m, String phaseName)
    {
        if(!m.isConcrete() || instructions == null || instructions.size() == 0)
            return null;
        Jimple jimp = Jimple.v();
        JimpleBody jb = jimp.newBody(m);
        int nrInsn = instructions.size();
        nextLocal = maxLocals;
        locals = new LinkedHashMap(maxLocals + maxLocals / 2);
        labels = LinkedListMultimap.create(4);
        units = new LinkedHashMap(nrInsn);
        frames = new LinkedHashMap(nrInsn);
        trapHandlers = LinkedListMultimap.create(tryCatchBlocks.size());
        body = jb;
        TryCatchBlockNode tc;
        for(Iterator iterator = tryCatchBlocks.iterator(); iterator.hasNext(); trapHandlers.put(tc.handler, jimp.newStmtBox(null)))
            tc = (TryCatchBlockNode)iterator.next();

        try
        {
            convert();
        }
        catch(Throwable t)
        {
            throw new RuntimeException((new StringBuilder()).append("Failed to convert ").append(m).toString(), t);
        }
        emitLocals();
        emitTraps();
        emitUnits();
        if(PhaseOptions.getBoolean(PhaseOptions.v().getPhaseOptions("jb"), "use-original-names"))
            tryCorrectingLocalNames(jimp, jb);
        locals = null;
        labels = null;
        units = null;
        stack = null;
        frames = null;
        body = null;
        castAndReturnInliner.transform(jb);
        try
        {
            PackManager.v().getPack("jb").apply(jb);
        }
        catch(Throwable t)
        {
            throw new RuntimeException((new StringBuilder()).append("Failed to apply jb to ").append(m).toString(), t);
        }
        return jb;
    }

    protected void tryCorrectingLocalNames(Jimple jimp, JimpleBody jb)
    {
        Chain jbLocals;
        int sizeLVT;
        jbLocals = jb.getLocals();
        sizeLVT = localVars.size();
        if(sizeLVT <= 0) goto _L2; else goto _L1
_L1:
        Chain jbUnits;
        Table newLocals;
        Iterator iterator;
        Multimap groups = LinkedListMultimap.create(sizeLVT);
        jbUnits = localVars.iterator();
        do
        {
            if(!jbUnits.hasNext())
                break;
            LocalVariableNode lvn = (LocalVariableNode)jbUnits.next();
            if(lvn.start != lvn.end)
                groups.put(Integer.valueOf(lvn.index), lvn);
        } while(true);
        jbUnits = jb.getUnits();
        newLocals = null;
        iterator = groups.asMap().entrySet().iterator();
_L15:
        Collection lvns;
        Integer localNum;
        Local chosen;
        String chosenName;
        soot.Type chosenType;
        IdentityHashMap boxToNewLoc;
        Iterator iterator1;
        if(!iterator.hasNext())
            break; /* Loop/switch isn't completed */
        java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
        lvns = (Collection)e.getValue();
        if(lvns.size() <= 1)
            continue; /* Loop/switch isn't completed */
        localNum = (Integer)e.getKey();
        chosen = (Local)locals.get(localNum);
        chosenName = chosen.getName();
        chosenType = chosen.getType();
        boxToNewLoc = new IdentityHashMap();
        iterator1 = jbUnits.iterator();
_L4:
        Iterator iterator3;
        if(!iterator1.hasNext())
            break MISSING_BLOCK_LABEL_344;
        Unit u = (Unit)iterator1.next();
        iterator3 = u.getUseAndDefBoxes().iterator();
_L6:
        if(!iterator3.hasNext()) goto _L4; else goto _L3
_L3:
        ValueBox box;
        Value val;
        box = (ValueBox)iterator3.next();
        val = box.getValue();
        if(val != chosen) goto _L6; else goto _L5
_L5:
        Local old = (Local)boxToNewLoc.put(box, null);
        if($assertionsDisabled || old == null) goto _L6; else goto _L7
_L7:
        throw new AssertionError();
        boolean isConsistent;
        Iterator iterator2;
        isConsistent = true;
        iterator2 = lvns.iterator();
_L9:
        Local newLocal;
        Iterator it;
        LocalVariableNode lvn;
        String name;
        do
        {
            if(!iterator2.hasNext())
                break MISSING_BLOCK_LABEL_749;
            lvn = (LocalVariableNode)iterator2.next();
            name = lvn.name;
        } while(chosenName.equals(name));
        Unit uStart;
        for(AbstractInsnNode i = lvn.start.getPrevious(); (uStart = (Unit)units.get(i)) == null && i != null; i = i.getNext());
        if(uStart instanceof UnitContainer)
            uStart = ((UnitContainer)uStart).getFirstUnit();
        Unit uEnd;
        for(AbstractInsnNode i = lvn.end.getPrevious(); (uEnd = (Unit)units.get(i)) == null && i != null; i = i.getPrevious());
        if(uEnd instanceof UnitContainer)
            uEnd = ((UnitContainer)uEnd).getFirstUnit();
        if(newLocals == null)
            newLocals = HashBasedTable.create(maxLocals, 1);
        newLocal = (Local)newLocals.get(localNum, name);
        if(newLocal == null)
        {
            newLocal = jimp.newLocal(name, chosenType);
            Local old = (Local)newLocals.put(localNum, name, newLocal);
            if(!$assertionsDisabled && old != null)
                throw new AssertionError();
        }
        it = jbUnits.iterator(uStart, uEnd);
_L11:
        if(!it.hasNext()) goto _L9; else goto _L8
_L8:
        Iterator iterator5;
        Unit u = (Unit)it.next();
        iterator5 = u.getUseAndDefBoxes().iterator();
_L13:
        if(!iterator5.hasNext()) goto _L11; else goto _L10
_L10:
        ValueBox box;
        Value val;
        box = (ValueBox)iterator5.next();
        val = box.getValue();
        if(val != chosen) goto _L13; else goto _L12
_L12:
        Local conflict;
        if(!$assertionsDisabled && !boxToNewLoc.containsKey(box))
            throw new AssertionError();
        conflict = (Local)boxToNewLoc.put(box, newLocal);
        if(conflict == null) goto _L13; else goto _L14
_L14:
        isConsistent = false;
        HashSet newLocalSet = new HashSet(boxToNewLoc.values());
        if(isConsistent && !newLocalSet.contains(null))
        {
            jbLocals.addAll(newLocalSet);
            Iterator iterator4 = boxToNewLoc.entrySet().iterator();
            while(iterator4.hasNext()) 
            {
                java.util.Map.Entry r = (java.util.Map.Entry)iterator4.next();
                ((ValueBox)r.getKey()).setValue((Value)r.getValue());
            }
        }
        if(true) goto _L15; else goto _L2
_L2:
        ensureUniqueNames(jbLocals);
        return;
    }

    private void ensureUniqueNames(Chain jbLocals)
    {
        Multimap nameToLocal = LinkedListMultimap.create(jbLocals.size());
        Local l;
        for(Iterator iterator = jbLocals.iterator(); iterator.hasNext(); nameToLocal.put(l.getName(), l))
            l = (Local)iterator.next();

        Iterator iterator1 = nameToLocal.asMap().values().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Collection locs = (Collection)iterator1.next();
            if(locs.size() > 1)
            {
                int num = 0;
                Iterator iterator2 = locs.iterator();
                while(iterator2.hasNext()) 
                {
                    Local l = (Local)iterator2.next();
                    l.setName((new StringBuilder()).append(l.getName()).append('_').append(++num).toString());
                }
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/asm/AsmMethodSource);
    private static final Operand DWORD_DUMMY = new Operand(null, null);
    private static final String METAFACTORY_SIGNATURE = "<java.lang.invoke.LambdaMetafactory: java.lang.invoke.CallSite metafactory(java.lang.invoke.MethodHandles$Lookup,java.lang.String,java.lang.invoke.MethodType,java.lang.invoke.MethodType,java.lang.invoke.MethodHandle,java.lang.invoke.MethodType)>";
    private static final String ALT_METAFACTORY_SIGNATURE = "<java.lang.invoke.LambdaMetafactory: java.lang.invoke.CallSite altMetafactory(java.lang.invoke.MethodHandles$Lookup,java.lang.String,java.lang.invoke.MethodType,java.lang.Object[])>";
    private final String module;
    private final int maxLocals;
    private final InsnList instructions;
    private final List localVars;
    private final List tryCatchBlocks;
    private final Set inlineExceptionLabels = new LinkedHashSet();
    private final Map inlineExceptionHandlers = new LinkedHashMap();
    private final CastAndReturnInliner castAndReturnInliner = new CastAndReturnInliner();
    protected int nextLocal;
    protected Map locals;
    private Multimap labels;
    private Map units;
    private ArrayList stack;
    private Map frames;
    private Multimap trapHandlers;
    private JimpleBody body;
    private int lastLineNumber;
    private Table edges;
    private ArrayDeque conversionWorklist;
    static final boolean $assertionsDisabled = !soot/asm/AsmMethodSource.desiredAssertionStatus();


}
