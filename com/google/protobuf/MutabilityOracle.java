// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutabilityOracle.java

package com.google.protobuf;


interface MutabilityOracle
{

    public abstract void ensureMutable();

    public static final MutabilityOracle IMMUTABLE = new MutabilityOracle() {

        public void ensureMutable()
        {
            throw new UnsupportedOperationException();
        }

    }
;

}
