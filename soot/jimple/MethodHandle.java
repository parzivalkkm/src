// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodHandle.java

package soot.jimple;

import java.util.Objects;
import org.objectweb.asm.Opcodes;
import soot.*;
import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Constant, ConstantSwitch

public class MethodHandle extends Constant
{
    public static final class Kind extends Enum
    {

        public static Kind[] values()
        {
            return (Kind[])$VALUES.clone();
        }

        public static Kind valueOf(String name)
        {
            return (Kind)Enum.valueOf(soot/jimple/MethodHandle$Kind, name);
        }

        public String toString()
        {
            return valStr;
        }

        public int getValue()
        {
            return val;
        }

        public static Kind getKind(int kind)
        {
            Kind akind[] = values();
            int i = akind.length;
            for(int j = 0; j < i; j++)
            {
                Kind k = akind[j];
                if(k.getValue() == kind)
                    return k;
            }

            throw new RuntimeException((new StringBuilder()).append("Error: No method handle kind for value '").append(kind).append("'.").toString());
        }

        public static Kind getKind(String kind)
        {
            Kind akind[] = values();
            int i = akind.length;
            for(int j = 0; j < i; j++)
            {
                Kind k = akind[j];
                if(k.toString().equals(kind))
                    return k;
            }

            throw new RuntimeException((new StringBuilder()).append("Error: No method handle kind for value '").append(kind).append("'.").toString());
        }

        public static final Kind REF_GET_FIELD;
        public static final Kind REF_GET_FIELD_STATIC;
        public static final Kind REF_PUT_FIELD;
        public static final Kind REF_PUT_FIELD_STATIC;
        public static final Kind REF_INVOKE_VIRTUAL;
        public static final Kind REF_INVOKE_STATIC;
        public static final Kind REF_INVOKE_SPECIAL;
        public static final Kind REF_INVOKE_CONSTRUCTOR;
        public static final Kind REF_INVOKE_INTERFACE;
        private final int val;
        private final String valStr;
        private static final Kind $VALUES[];

        static 
        {
            REF_GET_FIELD = new Kind("REF_GET_FIELD", 0, 1, "REF_GET_FIELD");
            REF_GET_FIELD_STATIC = new Kind("REF_GET_FIELD_STATIC", 1, 2, "REF_GET_FIELD_STATIC");
            REF_PUT_FIELD = new Kind("REF_PUT_FIELD", 2, 3, "REF_PUT_FIELD");
            REF_PUT_FIELD_STATIC = new Kind("REF_PUT_FIELD_STATIC", 3, 4, "REF_PUT_FIELD_STATIC");
            REF_INVOKE_VIRTUAL = new Kind("REF_INVOKE_VIRTUAL", 4, 5, "REF_INVOKE_VIRTUAL");
            REF_INVOKE_STATIC = new Kind("REF_INVOKE_STATIC", 5, 6, "REF_INVOKE_STATIC");
            REF_INVOKE_SPECIAL = new Kind("REF_INVOKE_SPECIAL", 6, 7, "REF_INVOKE_SPECIAL");
            REF_INVOKE_CONSTRUCTOR = new Kind("REF_INVOKE_CONSTRUCTOR", 7, 8, "REF_INVOKE_CONSTRUCTOR");
            REF_INVOKE_INTERFACE = new Kind("REF_INVOKE_INTERFACE", 8, 9, "REF_INVOKE_INTERFACE");
            $VALUES = (new Kind[] {
                REF_GET_FIELD, REF_GET_FIELD_STATIC, REF_PUT_FIELD, REF_PUT_FIELD_STATIC, REF_INVOKE_VIRTUAL, REF_INVOKE_STATIC, REF_INVOKE_SPECIAL, REF_INVOKE_CONSTRUCTOR, REF_INVOKE_INTERFACE
            });
        }

        private Kind(String s, int i, int val, String valStr)
        {
            super(s, i);
            this.val = val;
            this.valStr = valStr;
        }
    }


    private MethodHandle(SootMethodRef ref, int kind)
    {
        methodRef = ref;
        this.kind = kind;
        fieldRef = null;
    }

    private MethodHandle(SootFieldRef ref, int kind)
    {
        fieldRef = ref;
        this.kind = kind;
        methodRef = null;
    }

    public static MethodHandle v(SootMethodRef ref, int kind)
    {
        return new MethodHandle(ref, kind);
    }

    public static MethodHandle v(SootFieldRef ref, int kind)
    {
        return new MethodHandle(ref, kind);
    }

    public String toString()
    {
        return (new StringBuilder()).append("methodhandle: \"").append(getKindString()).append("\" ").append(methodRef != null ? Objects.toString(methodRef) : Objects.toString(fieldRef)).toString();
    }

    public Type getType()
    {
        if(Options.v().src_prec() == 7)
            return isMethodRef() ? RefType.v("System.RuntimeMethodHandle") : RefType.v("System.RuntimeFieldHandle");
        else
            return RefType.v("java.lang.invoke.MethodHandle");
    }

    public SootMethodRef getMethodRef()
    {
        return methodRef;
    }

    public SootFieldRef getFieldRef()
    {
        return fieldRef;
    }

    public int getKind()
    {
        return kind;
    }

    public String getKindString()
    {
        return Kind.getKind(kind).toString();
    }

    public boolean isFieldRef()
    {
        return isFieldRef(kind);
    }

    public static boolean isFieldRef(int kind)
    {
        return kind == Kind.REF_GET_FIELD.getValue() || kind == Kind.REF_GET_FIELD_STATIC.getValue() || kind == Kind.REF_PUT_FIELD.getValue() || kind == Kind.REF_PUT_FIELD_STATIC.getValue();
    }

    public boolean isMethodRef()
    {
        return isMethodRef(kind);
    }

    public static boolean isMethodRef(int kind)
    {
        return kind == Kind.REF_INVOKE_VIRTUAL.getValue() || kind == Kind.REF_INVOKE_STATIC.getValue() || kind == Kind.REF_INVOKE_SPECIAL.getValue() || kind == Kind.REF_INVOKE_CONSTRUCTOR.getValue() || kind == Kind.REF_INVOKE_INTERFACE.getValue();
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseMethodHandle(this);
    }

    public int hashCode()
    {
        int prime = 17;
        int result = 31;
        result = 17 * result + Objects.hashCode(methodRef);
        result = 17 * result + Objects.hashCode(fieldRef);
        result = 17 * result + kind;
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
        {
            return false;
        } else
        {
            MethodHandle other = (MethodHandle)obj;
            return Objects.equals(methodRef, other.methodRef) && Objects.equals(fieldRef, other.fieldRef);
        }
    }

    private static final long serialVersionUID = 0x91b1ff34b29507d9L;
    protected final SootFieldRef fieldRef;
    protected final SootMethodRef methodRef;
    protected final int kind;
}
