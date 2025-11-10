// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckTypesValidator.java

package soot.validation;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.dotnet.types.DotnetBasicTypes;
import soot.jimple.*;
import soot.options.Options;

// Referenced classes of package soot.validation:
//            ValidationException, BodyValidator

public final class CheckTypesValidator extends Enum
    implements BodyValidator
{

    public static CheckTypesValidator[] values()
    {
        return (CheckTypesValidator[])$VALUES.clone();
    }

    public static CheckTypesValidator valueOf(String name)
    {
        return (CheckTypesValidator)Enum.valueOf(soot/validation/CheckTypesValidator, name);
    }

    private CheckTypesValidator(String s, int i)
    {
        super(s, i);
    }

    public static CheckTypesValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exception)
    {
        String methodSuffix = (new StringBuilder()).append(" in ").append(body.getMethod()).toString();
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            String errorSuffix = (new StringBuilder()).append(" at ").append(u).append(methodSuffix).toString();
            if(u instanceof DefinitionStmt)
            {
                DefinitionStmt astmt = (DefinitionStmt)u;
                if(!(astmt.getRightOp() instanceof CaughtExceptionRef))
                {
                    Type leftType = Type.toMachineType(astmt.getLeftOp().getType());
                    Type rightType = Type.toMachineType(astmt.getRightOp().getType());
                    checkCopy(astmt, exception, leftType, rightType, errorSuffix);
                }
            }
            if(u instanceof Stmt)
            {
                Stmt stmt = (Stmt)u;
                if(stmt.containsInvokeExpr())
                {
                    InvokeExpr iexpr = stmt.getInvokeExpr();
                    SootMethodRef called = iexpr.getMethodRef();
                    if(iexpr instanceof InstanceInvokeExpr)
                    {
                        InstanceInvokeExpr iiexpr = (InstanceInvokeExpr)iexpr;
                        checkCopy(stmt, exception, called.getDeclaringClass().getType(), iiexpr.getBase().getType(), (new StringBuilder()).append(" in receiver of call").append(errorSuffix).toString());
                    }
                    int argCount = iexpr.getArgCount();
                    if(called.getParameterTypes().size() != argCount)
                    {
                        exception.add(new ValidationException(stmt, "Argument count does not match the signature of the called function", (new StringBuilder()).append("Warning: Argument count doesn't match up with signature in call").append(errorSuffix).toString()));
                    } else
                    {
                        int i = 0;
                        while(i < argCount) 
                        {
                            checkCopy(stmt, exception, Type.toMachineType(called.getParameterType(i)), Type.toMachineType(iexpr.getArg(i).getType()), (new StringBuilder()).append(" in argument ").append(i).append(" of call").append(errorSuffix).append(" (Note: Parameters are zero-indexed)").toString());
                            i++;
                        }
                    }
                }
            }
        } while(true);
    }

    private void checkCopy(Unit stmt, List exception, Type leftType, Type rightType, String errorSuffix)
    {
        if((leftType instanceof PrimType) || (rightType instanceof PrimType))
        {
            if((leftType instanceof IntType) && (rightType instanceof IntType) || (leftType instanceof LongType) && (rightType instanceof LongType))
                return;
            if((leftType instanceof FloatType) && (rightType instanceof FloatType))
                return;
            if((leftType instanceof DoubleType) && (rightType instanceof DoubleType))
                return;
            if(Options.v().src_prec() == 7)
            {
                if((leftType instanceof RefType) && ((RefType)leftType).getClassName().equals("System.IntPtr") || (rightType instanceof RefType) && ((RefType)rightType).getClassName().equals("System.IntPtr"))
                    return;
                if(leftType instanceof RefType)
                {
                    FastHierarchy fastHierarchy = Scene.v().getFastHierarchy();
                    if(fastHierarchy.canStoreClass(((RefType)leftType).getSootClass(), Scene.v().getSootClass("System.ValueType")))
                        return;
                    if(((RefType)leftType).getSootClass().getName().equals("System.Object"))
                        return;
                    if(leftType.equals(RefType.v("System.IComparable")) || leftType.equals(RefType.v("System.IComparable`1")) || leftType.equals(RefType.v("System.IConvertible")) || leftType.equals(RefType.v("System.IEquatable`1")) || leftType.equals(RefType.v("System.IFormattable")))
                        return;
                }
                if(rightType instanceof RefType)
                {
                    FastHierarchy fastHierarchy = Scene.v().getFastHierarchy();
                    if(fastHierarchy.canStoreClass(((RefType)rightType).getSootClass(), Scene.v().getSootClass("System.ValueType")))
                        return;
                }
            }
            exception.add(new ValidationException(stmt, (new StringBuilder()).append("Warning: Bad use of primitive type").append(errorSuffix).append(" - LeftType is ").append(leftType.getClass().getName()).append(" and RightType is ").append(rightType.getClass().getName()).toString()));
            return;
        }
        if((rightType instanceof NullType) || (leftType instanceof RefType) && Scene.v().getObjectType().toString().equals(((RefType)leftType).getClassName()))
            return;
        if((leftType instanceof ArrayType) || (rightType instanceof ArrayType))
        {
            if((leftType instanceof ArrayType) && (rightType instanceof ArrayType))
                return;
            if((rightType instanceof ArrayType) && (leftType.equals(RefType.v("java.io.Serializable")) || leftType.equals(RefType.v("java.lang.Cloneable")) || leftType.equals(Scene.v().getObjectType()) || leftType.equals(RefType.v("System.Array"))))
            {
                return;
            } else
            {
                exception.add(new ValidationException(stmt, (new StringBuilder()).append("Warning: Bad use of array type").append(errorSuffix).toString()));
                return;
            }
        }
        if((leftType instanceof RefType) && (rightType instanceof RefType))
        {
            SootClass leftClass = ((RefType)leftType).getSootClass();
            SootClass rightClass = ((RefType)rightType).getSootClass();
            if(leftClass.isPhantom() || rightClass.isPhantom())
                return;
            if(leftClass.isInterface())
            {
                if(rightClass.isInterface() && !leftClass.getName().equals(rightClass.getName()) && !Scene.v().getActiveHierarchy().isInterfaceSubinterfaceOf(rightClass, leftClass))
                    exception.add(new ValidationException(stmt, (new StringBuilder()).append("Warning: Bad use of interface type").append(errorSuffix).toString()));
            } else
            if(rightClass.isInterface())
                exception.add(new ValidationException(stmt, (new StringBuilder()).append("Warning: trying to use interface type where non-Object class expected").append(errorSuffix).toString()));
            else
            if(Options.v().src_prec() == 7)
            {
                FastHierarchy fastHierarchy = Scene.v().getFastHierarchy();
                boolean lTypeIsChild = fastHierarchy.canStoreClass(((RefType)leftType).getSootClass(), Scene.v().getSootClass("System.ValueType"));
                boolean rTypeIsChild = fastHierarchy.canStoreClass(((RefType)rightType).getSootClass(), Scene.v().getSootClass("System.ValueType"));
                if(lTypeIsChild && rTypeIsChild)
                    return;
            } else
            if(!Scene.v().getActiveHierarchy().isClassSubclassOfIncluding(rightClass, leftClass))
                exception.add(new ValidationException(stmt, (new StringBuilder()).append("Warning: Bad use of class type").append(errorSuffix).toString()));
            return;
        } else
        {
            exception.add(new ValidationException(stmt, (new StringBuilder()).append("Warning: Bad types").append(errorSuffix).toString()));
            return;
        }
    }

    public boolean isBasicValidator()
    {
        return false;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final CheckTypesValidator INSTANCE;
    private static final CheckTypesValidator $VALUES[];

    static 
    {
        INSTANCE = new CheckTypesValidator("INSTANCE", 0);
        $VALUES = (new CheckTypesValidator[] {
            INSTANCE
        });
    }
}
