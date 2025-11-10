// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckSignatureAdapter.java

package org.objectweb.asm.util;

import java.util.EnumSet;
import org.objectweb.asm.signature.SignatureVisitor;

public class CheckSignatureAdapter extends SignatureVisitor
{
    private static final class State extends Enum
    {

        public static State[] values()
        {
            return (State[])$VALUES.clone();
        }

        public static State valueOf(String name)
        {
            return (State)Enum.valueOf(org/objectweb/asm/util/CheckSignatureAdapter$State, name);
        }

        private static State[] $values()
        {
            return (new State[] {
                EMPTY, FORMAL, BOUND, SUPER, PARAM, RETURN, SIMPLE_TYPE, CLASS_TYPE, END
            });
        }

        public static final State EMPTY = new State("EMPTY", 0);
        public static final State FORMAL = new State("FORMAL", 1);
        public static final State BOUND = new State("BOUND", 2);
        public static final State SUPER = new State("SUPER", 3);
        public static final State PARAM = new State("PARAM", 4);
        public static final State RETURN = new State("RETURN", 5);
        public static final State SIMPLE_TYPE = new State("SIMPLE_TYPE", 6);
        public static final State CLASS_TYPE = new State("CLASS_TYPE", 7);
        public static final State END = new State("END", 8);
        private static final State $VALUES[] = $values();


        private State(String s, int i)
        {
            super(s, i);
        }
    }


    public CheckSignatureAdapter(int type, SignatureVisitor signatureVisitor)
    {
        this(0x90000, type, signatureVisitor);
    }

    protected CheckSignatureAdapter(int api, int type, SignatureVisitor signatureVisitor)
    {
        super(api);
        this.type = type;
        state = State.EMPTY;
        this.signatureVisitor = signatureVisitor;
    }

    public void visitFormalTypeParameter(String name)
    {
        if(type == 2 || !VISIT_FORMAL_TYPE_PARAMETER_STATES.contains(state))
            throw new IllegalStateException();
        checkIdentifier(name, "formal type parameter");
        state = State.FORMAL;
        if(signatureVisitor != null)
            signatureVisitor.visitFormalTypeParameter(name);
    }

    public SignatureVisitor visitClassBound()
    {
        if(type == 2 || !VISIT_CLASS_BOUND_STATES.contains(state))
        {
            throw new IllegalStateException();
        } else
        {
            state = State.BOUND;
            return new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitClassBound() : null);
        }
    }

    public SignatureVisitor visitInterfaceBound()
    {
        if(type == 2 || !VISIT_INTERFACE_BOUND_STATES.contains(state))
            throw new IllegalStateException();
        else
            return new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitInterfaceBound() : null);
    }

    public SignatureVisitor visitSuperclass()
    {
        if(type != 0 || !VISIT_SUPER_CLASS_STATES.contains(state))
        {
            throw new IllegalStateException();
        } else
        {
            state = State.SUPER;
            return new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitSuperclass() : null);
        }
    }

    public SignatureVisitor visitInterface()
    {
        if(type != 0 || !VISIT_INTERFACE_STATES.contains(state))
            throw new IllegalStateException();
        else
            return new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitInterface() : null);
    }

    public SignatureVisitor visitParameterType()
    {
        if(type != 1 || !VISIT_PARAMETER_TYPE_STATES.contains(state))
        {
            throw new IllegalStateException();
        } else
        {
            state = State.PARAM;
            return new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitParameterType() : null);
        }
    }

    public SignatureVisitor visitReturnType()
    {
        if(type != 1 || !VISIT_RETURN_TYPE_STATES.contains(state))
        {
            throw new IllegalStateException();
        } else
        {
            state = State.RETURN;
            CheckSignatureAdapter checkSignatureAdapter = new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitReturnType() : null);
            checkSignatureAdapter.canBeVoid = true;
            return checkSignatureAdapter;
        }
    }

    public SignatureVisitor visitExceptionType()
    {
        if(type != 1 || !VISIT_EXCEPTION_TYPE_STATES.contains(state))
            throw new IllegalStateException();
        else
            return new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitExceptionType() : null);
    }

    public void visitBaseType(char descriptor)
    {
        if(type != 2 || state != State.EMPTY)
            throw new IllegalStateException();
        if(descriptor == 'V')
        {
            if(!canBeVoid)
                throw new IllegalArgumentException("Base type descriptor can't be V");
        } else
        if("ZCBSIFJD".indexOf(descriptor) == -1)
            throw new IllegalArgumentException("Base type descriptor must be one of ZCBSIFJD");
        state = State.SIMPLE_TYPE;
        if(signatureVisitor != null)
            signatureVisitor.visitBaseType(descriptor);
    }

    public void visitTypeVariable(String name)
    {
        if(type != 2 || state != State.EMPTY)
            throw new IllegalStateException();
        checkIdentifier(name, "type variable");
        state = State.SIMPLE_TYPE;
        if(signatureVisitor != null)
            signatureVisitor.visitTypeVariable(name);
    }

    public SignatureVisitor visitArrayType()
    {
        if(type != 2 || state != State.EMPTY)
        {
            throw new IllegalStateException();
        } else
        {
            state = State.SIMPLE_TYPE;
            return new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitArrayType() : null);
        }
    }

    public void visitClassType(String name)
    {
        if(type != 2 || state != State.EMPTY)
            throw new IllegalStateException();
        checkClassName(name, "class name");
        state = State.CLASS_TYPE;
        if(signatureVisitor != null)
            signatureVisitor.visitClassType(name);
    }

    public void visitInnerClassType(String name)
    {
        if(state != State.CLASS_TYPE)
            throw new IllegalStateException();
        checkIdentifier(name, "inner class name");
        if(signatureVisitor != null)
            signatureVisitor.visitInnerClassType(name);
    }

    public void visitTypeArgument()
    {
        if(state != State.CLASS_TYPE)
            throw new IllegalStateException();
        if(signatureVisitor != null)
            signatureVisitor.visitTypeArgument();
    }

    public SignatureVisitor visitTypeArgument(char wildcard)
    {
        if(state != State.CLASS_TYPE)
            throw new IllegalStateException();
        if("+-=".indexOf(wildcard) == -1)
            throw new IllegalArgumentException("Wildcard must be one of +-=");
        else
            return new CheckSignatureAdapter(2, signatureVisitor != null ? signatureVisitor.visitTypeArgument(wildcard) : null);
    }

    public void visitEnd()
    {
        if(state != State.CLASS_TYPE)
            throw new IllegalStateException();
        state = State.END;
        if(signatureVisitor != null)
            signatureVisitor.visitEnd();
    }

    private void checkClassName(String name, String message)
    {
        if(name == null || name.length() == 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not be null or empty)").toString());
        for(int i = 0; i < name.length(); i++)
            if(".;[<>:".indexOf(name.charAt(i)) != -1)
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not contain . ; [ < > or :): ").append(name).toString());

    }

    private void checkIdentifier(String name, String message)
    {
        if(name == null || name.length() == 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not be null or empty)").toString());
        for(int i = 0; i < name.length(); i++)
            if(".;[/<>:".indexOf(name.charAt(i)) != -1)
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(message).append(" (must not contain . ; [ / < > or :): ").append(name).toString());

    }

    public static final int CLASS_SIGNATURE = 0;
    public static final int METHOD_SIGNATURE = 1;
    public static final int TYPE_SIGNATURE = 2;
    private static final EnumSet VISIT_FORMAL_TYPE_PARAMETER_STATES;
    private static final EnumSet VISIT_CLASS_BOUND_STATES;
    private static final EnumSet VISIT_INTERFACE_BOUND_STATES;
    private static final EnumSet VISIT_SUPER_CLASS_STATES;
    private static final EnumSet VISIT_INTERFACE_STATES;
    private static final EnumSet VISIT_PARAMETER_TYPE_STATES;
    private static final EnumSet VISIT_RETURN_TYPE_STATES;
    private static final EnumSet VISIT_EXCEPTION_TYPE_STATES;
    private static final String INVALID = "Invalid ";
    private final int type;
    private State state;
    private boolean canBeVoid;
    private final SignatureVisitor signatureVisitor;

    static 
    {
        VISIT_FORMAL_TYPE_PARAMETER_STATES = EnumSet.of(State.EMPTY, State.FORMAL, State.BOUND);
        VISIT_CLASS_BOUND_STATES = EnumSet.of(State.FORMAL);
        VISIT_INTERFACE_BOUND_STATES = EnumSet.of(State.FORMAL, State.BOUND);
        VISIT_SUPER_CLASS_STATES = EnumSet.of(State.EMPTY, State.FORMAL, State.BOUND);
        VISIT_INTERFACE_STATES = EnumSet.of(State.SUPER);
        VISIT_PARAMETER_TYPE_STATES = EnumSet.of(State.EMPTY, State.FORMAL, State.BOUND, State.PARAM);
        VISIT_RETURN_TYPE_STATES = EnumSet.of(State.EMPTY, State.FORMAL, State.BOUND, State.PARAM);
        VISIT_EXCEPTION_TYPE_STATES = EnumSet.of(State.RETURN);
    }
}
