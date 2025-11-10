// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParticleFactory.java

package org.miv.pherd;


// Referenced classes of package org.miv.pherd:
//            Particle

public interface ParticleFactory
{

    public abstract Particle newParticle(Object obj, double d, double d1, double d2);
}
