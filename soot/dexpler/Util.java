// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.LocalCreation;
import soot.util.Chain;

public class Util
{

    public Util()
    {
    }

    public static String dottedClassName(String typeDescriptor)
    {
        String t;
        int idx;
        if(!isByteCodeClassName(typeDescriptor))
        {
            t = typeDescriptor;
            for(idx = 0; idx < t.length() && t.charAt(idx) == '['; idx++);
            String c = t.substring(idx);
            if(c.length() == 1 && (c.startsWith("I") || c.startsWith("B") || c.startsWith("C") || c.startsWith("S") || c.startsWith("J") || c.startsWith("D") || c.startsWith("F") || c.startsWith("Z")))
            {
                Type ty = getType(t);
                return ty != null ? getType(t).toString() : "";
            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("typeDescriptor is not a class typedescriptor: '").append(typeDescriptor).append("'").toString());
            }
        }
        t = typeDescriptor;
        for(idx = 0; idx < t.length() && t.charAt(idx) == '['; idx++);
        String className = typeDescriptor.substring(idx);
        className = className.substring(className.indexOf('L') + 1, className.indexOf(';'));
        className = className.replace('/', '.');
        return className;
    }

    public static Type getType(String type)
    {
        int idx = 0;
        int arraySize = 0;
        Type returnType = null;
        boolean notFound = true;
        do
            if(idx < type.length() && notFound)
            {
                switch(type.charAt(idx))
                {
                case 91: // '['
                    while(idx < type.length() && type.charAt(idx) == '[') 
                    {
                        arraySize++;
                        idx++;
                    }
                    continue;

                case 76: // 'L'
                    String objectName = type.replaceAll("^[^L]*L", "").replaceAll(";$", "");
                    returnType = RefType.v(objectName.replace("/", "."));
                    notFound = false;
                    break;

                case 74: // 'J'
                    returnType = LongType.v();
                    notFound = false;
                    break;

                case 83: // 'S'
                    returnType = ShortType.v();
                    notFound = false;
                    break;

                case 68: // 'D'
                    returnType = DoubleType.v();
                    notFound = false;
                    break;

                case 73: // 'I'
                    returnType = IntType.v();
                    notFound = false;
                    break;

                case 70: // 'F'
                    returnType = FloatType.v();
                    notFound = false;
                    break;

                case 66: // 'B'
                    returnType = ByteType.v();
                    notFound = false;
                    break;

                case 67: // 'C'
                    returnType = CharType.v();
                    notFound = false;
                    break;

                case 86: // 'V'
                    returnType = VoidType.v();
                    notFound = false;
                    break;

                case 90: // 'Z'
                    returnType = BooleanType.v();
                    notFound = false;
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
                default:
                    throw new RuntimeException((new StringBuilder()).append("unknown type: '").append(type).append("'").toString());
                }
                idx++;
            } else
            {
                if(returnType != null && arraySize > 0)
                    returnType = ArrayType.v(returnType, arraySize);
                return returnType;
            }
        while(true);
    }

    public static boolean isByteCodeClassName(String className)
    {
        return (className.startsWith("L") || className.startsWith("[")) && className.endsWith(";") && (className.indexOf('/') != -1 || className.indexOf('.') == -1);
    }

    public static Object[] concat(Object first[], Object second[])
    {
        Object result[] = Arrays.copyOf(first, first.length + second.length);
        System.arraycopy(((Object) (second)), 0, ((Object) (result)), first.length, second.length);
        return result;
    }

    public static boolean isFloatLike(Type t)
    {
        return t.equals(FloatType.v()) || t.equals(DoubleType.v()) || t.equals(RefType.v("java.lang.Float")) || t.equals(RefType.v("java.lang.Double"));
    }

    public static void emptyBody(Body jBody)
    {
        List idStmts = new ArrayList();
        List idLocals = new ArrayList();
        LocalGenerator lg = jBody.getUnits().iterator();
        do
        {
            if(!lg.hasNext())
                break;
            Unit u = (Unit)lg.next();
            if(u instanceof IdentityStmt)
            {
                IdentityStmt i = (IdentityStmt)u;
                if((i.getRightOp() instanceof ParameterRef) || (i.getRightOp() instanceof ThisRef))
                {
                    idStmts.add(u);
                    idLocals.add((Local)i.getLeftOp());
                }
            }
        } while(true);
        jBody.getUnits().clear();
        jBody.getLocals().clear();
        jBody.getTraps().clear();
        lg = Scene.v().createLocalGenerator(jBody);
        Unit u;
        for(Iterator iterator = idStmts.iterator(); iterator.hasNext(); jBody.getUnits().add(u))
            u = (Unit)iterator.next();

        Local l;
        for(Iterator iterator1 = idLocals.iterator(); iterator1.hasNext(); jBody.getLocals().add(l))
            l = (Local)iterator1.next();

        Type rType = jBody.getMethod().getReturnType();
        jBody.getUnits().add(Jimple.v().newNopStmt());
        if(rType instanceof VoidType)
        {
            jBody.getUnits().add(Jimple.v().newReturnVoidStmt());
        } else
        {
            Type t = jBody.getMethod().getReturnType();
            Local l = lg.generateLocal(t);
            AssignStmt ass = null;
            if((t instanceof RefType) || (t instanceof ArrayType))
                ass = Jimple.v().newAssignStmt(l, NullConstant.v());
            else
            if(t instanceof LongType)
                ass = Jimple.v().newAssignStmt(l, LongConstant.v(0L));
            else
            if(t instanceof FloatType)
                ass = Jimple.v().newAssignStmt(l, FloatConstant.v(0.0F));
            else
            if(t instanceof IntType)
                ass = Jimple.v().newAssignStmt(l, IntConstant.v(0));
            else
            if(t instanceof DoubleType)
                ass = Jimple.v().newAssignStmt(l, DoubleConstant.v(0.0D));
            else
            if((t instanceof BooleanType) || (t instanceof ByteType) || (t instanceof CharType) || (t instanceof ShortType))
                ass = Jimple.v().newAssignStmt(l, IntConstant.v(0));
            else
                throw new RuntimeException((new StringBuilder()).append("error: return type unknown: ").append(t).append(" class: ").append(t.getClass()).toString());
            jBody.getUnits().add(ass);
            jBody.getUnits().add(Jimple.v().newReturnStmt(l));
        }
    }

    public static void addExceptionAfterUnit(Body b, String exceptionType, Unit u, String m)
    {
        LocalCreation lc = Scene.v().createLocalCreation(b.getLocals());
        Local l = lc.newLocal(RefType.v(exceptionType));
        List newUnits = new ArrayList();
        Unit u1 = Jimple.v().newAssignStmt(l, Jimple.v().newNewExpr(RefType.v(exceptionType)));
        Unit u2 = Jimple.v().newInvokeStmt(Jimple.v().newSpecialInvokeExpr(l, Scene.v().makeMethodRef(Scene.v().getSootClass(exceptionType), "<init>", Collections.singletonList(RefType.v("java.lang.String")), VoidType.v(), false), StringConstant.v(m)));
        Unit u3 = Jimple.v().newThrowStmt(l);
        newUnits.add(u1);
        newUnits.add(u2);
        newUnits.add(u3);
        b.getUnits().insertBefore(newUnits, u);
    }

    public static List splitParameters(String parameters)
    {
        List pList = new ArrayList();
        int idx = 0;
        boolean object = false;
        String curr = "";
        for(; idx < parameters.length(); idx++)
        {
            char c = parameters.charAt(idx);
            curr = (new StringBuilder()).append(curr).append(c).toString();
            switch(c)
            {
            case 91: // '['
                break;

            case 59: // ';'
                object = false;
                pList.add(curr);
                curr = "";
                break;

            case 76: // 'L'
                object = true;
                break;

            default:
                if(!object)
                {
                    pList.add(curr);
                    curr = "";
                }
                break;
            }
        }

        return pList;
    }
}
