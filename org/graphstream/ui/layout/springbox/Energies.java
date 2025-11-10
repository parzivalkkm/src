// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Energies.java

package org.graphstream.ui.layout.springbox;


public class Energies
{

    public Energies()
    {
        energiesBuffer = 256;
        energies = new double[energiesBuffer];
        energiesPos = 0;
        energySum = 0.0D;
    }

    public double getEnergy()
    {
        return lastEnergy;
    }

    public int getBufferSize()
    {
        return energiesBuffer;
    }

    public double getStabilization()
    {
        int range = 200;
        double eprev1 = getPreviousEnergyValue(range);
        double eprev2 = getPreviousEnergyValue(range - 10);
        double eprev3 = getPreviousEnergyValue(range - 20);
        double eprev = (eprev1 + eprev2 + eprev3) / 3D;
        double diff = Math.abs(lastEnergy - eprev);
        diff = diff >= 1.0D ? diff : 1.0D;
        return 1.0D / diff;
    }

    public double getAverageEnergy()
    {
        return energySum / (double)energies.length;
    }

    public double getPreviousEnergyValue(int stepsBack)
    {
        if(stepsBack >= energies.length)
            stepsBack = energies.length - 1;
        int pos = (energies.length + (energiesPos - stepsBack)) % energies.length;
        return energies[pos];
    }

    public void accumulateEnergy(double value)
    {
        energy += value;
    }

    public void storeEnergy()
    {
        energiesPos = (energiesPos + 1) % energies.length;
        energySum -= energies[energiesPos];
        energies[energiesPos] = energy;
        energySum += energy;
        lastEnergy = energy;
        energy = 0.0D;
    }

    protected void clearEnergies()
    {
        for(int i = 0; i < energies.length; i++)
            energies[i] = Math.random() * 2000D - 1000D;

    }

    protected double energy;
    protected double lastEnergy;
    protected int energiesBuffer;
    protected double energies[];
    protected int energiesPos;
    protected double energySum;
}
