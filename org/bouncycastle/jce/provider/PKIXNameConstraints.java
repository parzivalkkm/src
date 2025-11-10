// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralSubtree;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class PKIXNameConstraints
{

    public PKIXNameConstraints()
    {
        excludedSubtreesDN = new HashSet();
        excludedSubtreesDNS = new HashSet();
        excludedSubtreesEmail = new HashSet();
        excludedSubtreesURI = new HashSet();
        excludedSubtreesIP = new HashSet();
    }

    private static boolean withinDNSubtree(ASN1Sequence asn1sequence, ASN1Sequence asn1sequence1)
    {
        if(asn1sequence1.size() < 1)
            return false;
        if(asn1sequence1.size() > asn1sequence.size())
            return false;
        for(int i = asn1sequence1.size() - 1; i >= 0; i--)
            if(!asn1sequence1.getObjectAt(i).equals(asn1sequence.getObjectAt(i)))
                return false;

        return true;
    }

    public void checkPermittedDN(ASN1Sequence asn1sequence)
        throws CertPathValidatorException
    {
        checkPermittedDN(permittedSubtreesDN, asn1sequence);
    }

    public void checkExcludedDN(ASN1Sequence asn1sequence)
        throws CertPathValidatorException
    {
        checkExcludedDN(excludedSubtreesDN, asn1sequence);
    }

    private void checkPermittedDN(Set set, ASN1Sequence asn1sequence)
        throws CertPathValidatorException
    {
        if(set == null)
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            ASN1Sequence asn1sequence1 = (ASN1Sequence)iterator.next();
            if(withinDNSubtree(asn1sequence, asn1sequence1))
                return;
        }

        throw new CertPathValidatorException("Subject distinguished name is not from a permitted subtree");
    }

    private void checkExcludedDN(Set set, ASN1Sequence asn1sequence)
        throws CertPathValidatorException
    {
        if(set.isEmpty())
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            ASN1Sequence asn1sequence1 = (ASN1Sequence)iterator.next();
            if(withinDNSubtree(asn1sequence, asn1sequence1))
                throw new CertPathValidatorException("Subject distinguished name is from an excluded subtree");
        }

    }

    private Set intersectDN(Set set, ASN1Sequence asn1sequence)
    {
        HashSet hashset = new HashSet();
        if(set == null)
            if(asn1sequence == null)
            {
                return hashset;
            } else
            {
                hashset.add(asn1sequence);
                return hashset;
            }
        Iterator iterator = set.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ASN1Sequence asn1sequence1 = (ASN1Sequence)iterator.next();
            if(withinDNSubtree(asn1sequence, asn1sequence1))
                hashset.add(asn1sequence);
            else
            if(withinDNSubtree(asn1sequence1, asn1sequence))
                hashset.add(asn1sequence1);
        } while(true);
        return hashset;
    }

    private Set unionDN(Set set, ASN1Sequence asn1sequence)
    {
        if(set.isEmpty())
            if(asn1sequence == null)
            {
                return set;
            } else
            {
                set.add(asn1sequence);
                return set;
            }
        HashSet hashset = new HashSet();
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            ASN1Sequence asn1sequence1 = (ASN1Sequence)iterator.next();
            if(withinDNSubtree(asn1sequence, asn1sequence1))
                hashset.add(asn1sequence1);
            else
            if(withinDNSubtree(asn1sequence1, asn1sequence))
            {
                hashset.add(asn1sequence);
            } else
            {
                hashset.add(asn1sequence1);
                hashset.add(asn1sequence);
            }
        }

        return hashset;
    }

    private Set intersectEmail(Set set, String s)
    {
        HashSet hashset = new HashSet();
        if(set == null)
            if(s == null)
            {
                return hashset;
            } else
            {
                hashset.add(s);
                return hashset;
            }
        String s1;
        for(Iterator iterator = set.iterator(); iterator.hasNext(); intersectEmail(s, s1, ((Set) (hashset))))
            s1 = (String)iterator.next();

        return hashset;
    }

    private Set unionEmail(Set set, String s)
    {
        if(set.isEmpty())
            if(s == null)
            {
                return set;
            } else
            {
                set.add(s);
                return set;
            }
        HashSet hashset = new HashSet();
        String s1;
        for(Iterator iterator = set.iterator(); iterator.hasNext(); unionEmail(s1, s, ((Set) (hashset))))
            s1 = (String)iterator.next();

        return hashset;
    }

    private Set intersectIP(Set set, byte abyte0[])
    {
        HashSet hashset = new HashSet();
        if(set == null)
            if(abyte0 == null)
            {
                return hashset;
            } else
            {
                hashset.add(abyte0);
                return hashset;
            }
        byte abyte1[];
        for(Iterator iterator = set.iterator(); iterator.hasNext(); hashset.addAll(intersectIPRange(abyte1, abyte0)))
            abyte1 = (byte[])iterator.next();

        return hashset;
    }

    private Set unionIP(Set set, byte abyte0[])
    {
        if(set.isEmpty())
            if(abyte0 == null)
            {
                return set;
            } else
            {
                set.add(abyte0);
                return set;
            }
        HashSet hashset = new HashSet();
        byte abyte1[];
        for(Iterator iterator = set.iterator(); iterator.hasNext(); hashset.addAll(unionIPRange(abyte1, abyte0)))
            abyte1 = (byte[])iterator.next();

        return hashset;
    }

    private Set unionIPRange(byte abyte0[], byte abyte1[])
    {
        HashSet hashset = new HashSet();
        if(Arrays.areEqual(abyte0, abyte1))
        {
            hashset.add(abyte0);
        } else
        {
            hashset.add(abyte0);
            hashset.add(abyte1);
        }
        return hashset;
    }

    private Set intersectIPRange(byte abyte0[], byte abyte1[])
    {
        if(abyte0.length != abyte1.length)
            return Collections.EMPTY_SET;
        byte abyte2[][] = extractIPsAndSubnetMasks(abyte0, abyte1);
        byte abyte3[] = abyte2[0];
        byte abyte4[] = abyte2[1];
        byte abyte5[] = abyte2[2];
        byte abyte6[] = abyte2[3];
        byte abyte7[][] = minMaxIPs(abyte3, abyte4, abyte5, abyte6);
        byte abyte9[] = min(abyte7[1], abyte7[3]);
        byte abyte8[] = max(abyte7[0], abyte7[2]);
        if(compareTo(abyte8, abyte9) == 1)
        {
            return Collections.EMPTY_SET;
        } else
        {
            byte abyte10[] = or(abyte7[0], abyte7[2]);
            byte abyte11[] = or(abyte4, abyte6);
            return Collections.singleton(ipWithSubnetMask(abyte10, abyte11));
        }
    }

    private byte[] ipWithSubnetMask(byte abyte0[], byte abyte1[])
    {
        int i = abyte0.length;
        byte abyte2[] = new byte[i * 2];
        System.arraycopy(abyte0, 0, abyte2, 0, i);
        System.arraycopy(abyte1, 0, abyte2, i, i);
        return abyte2;
    }

    private byte[][] extractIPsAndSubnetMasks(byte abyte0[], byte abyte1[])
    {
        int i = abyte0.length / 2;
        byte abyte2[] = new byte[i];
        byte abyte3[] = new byte[i];
        System.arraycopy(abyte0, 0, abyte2, 0, i);
        System.arraycopy(abyte0, i, abyte3, 0, i);
        byte abyte4[] = new byte[i];
        byte abyte5[] = new byte[i];
        System.arraycopy(abyte1, 0, abyte4, 0, i);
        System.arraycopy(abyte1, i, abyte5, 0, i);
        return (new byte[][] {
            abyte2, abyte3, abyte4, abyte5
        });
    }

    private byte[][] minMaxIPs(byte abyte0[], byte abyte1[], byte abyte2[], byte abyte3[])
    {
        int i = abyte0.length;
        byte abyte4[] = new byte[i];
        byte abyte5[] = new byte[i];
        byte abyte6[] = new byte[i];
        byte abyte7[] = new byte[i];
        for(int j = 0; j < i; j++)
        {
            abyte4[j] = (byte)(abyte0[j] & abyte1[j]);
            abyte5[j] = (byte)(abyte0[j] & abyte1[j] | ~abyte1[j]);
            abyte6[j] = (byte)(abyte2[j] & abyte3[j]);
            abyte7[j] = (byte)(abyte2[j] & abyte3[j] | ~abyte3[j]);
        }

        return (new byte[][] {
            abyte4, abyte5, abyte6, abyte7
        });
    }

    private void checkPermittedEmail(Set set, String s)
        throws CertPathValidatorException
    {
        if(set == null)
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            String s1 = (String)iterator.next();
            if(emailIsConstrained(s, s1))
                return;
        }

        if(s.length() == 0 && set.size() == 0)
            return;
        else
            throw new CertPathValidatorException("Subject email address is not from a permitted subtree.");
    }

    private void checkExcludedEmail(Set set, String s)
        throws CertPathValidatorException
    {
        if(set.isEmpty())
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            String s1 = (String)iterator.next();
            if(emailIsConstrained(s, s1))
                throw new CertPathValidatorException("Email address is from an excluded subtree.");
        }

    }

    private void checkPermittedIP(Set set, byte abyte0[])
        throws CertPathValidatorException
    {
        if(set == null)
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            byte abyte1[] = (byte[])iterator.next();
            if(isIPConstrained(abyte0, abyte1))
                return;
        }

        if(abyte0.length == 0 && set.size() == 0)
            return;
        else
            throw new CertPathValidatorException("IP is not from a permitted subtree.");
    }

    private void checkExcludedIP(Set set, byte abyte0[])
        throws CertPathValidatorException
    {
        if(set.isEmpty())
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            byte abyte1[] = (byte[])iterator.next();
            if(isIPConstrained(abyte0, abyte1))
                throw new CertPathValidatorException("IP is from an excluded subtree.");
        }

    }

    private boolean isIPConstrained(byte abyte0[], byte abyte1[])
    {
        int i = abyte0.length;
        if(i != abyte1.length / 2)
            return false;
        byte abyte2[] = new byte[i];
        System.arraycopy(abyte1, i, abyte2, 0, i);
        byte abyte3[] = new byte[i];
        byte abyte4[] = new byte[i];
        for(int j = 0; j < i; j++)
        {
            abyte3[j] = (byte)(abyte1[j] & abyte2[j]);
            abyte4[j] = (byte)(abyte0[j] & abyte2[j]);
        }

        return Arrays.areEqual(abyte3, abyte4);
    }

    private boolean emailIsConstrained(String s, String s1)
    {
        String s2 = s.substring(s.indexOf('@') + 1);
        if(s1.indexOf('@') != -1)
        {
            if(s.equalsIgnoreCase(s1))
                return true;
        } else
        if(s1.charAt(0) != '.')
        {
            if(s2.equalsIgnoreCase(s1))
                return true;
        } else
        if(withinDomain(s2, s1))
            return true;
        return false;
    }

    private boolean withinDomain(String s, String s1)
    {
        String s2 = s1;
        if(s2.startsWith("."))
            s2 = s2.substring(1);
        String as[] = Strings.split(s2, '.');
        String as1[] = Strings.split(s, '.');
        if(as1.length <= as.length)
            return false;
        int i = as1.length - as.length;
        for(int j = -1; j < as.length; j++)
        {
            if(j == -1)
            {
                if(as1[j + i].equals(""))
                    return false;
                continue;
            }
            if(!as[j].equalsIgnoreCase(as1[j + i]))
                return false;
        }

        return true;
    }

    private void checkPermittedDNS(Set set, String s)
        throws CertPathValidatorException
    {
        if(set == null)
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            String s1 = (String)iterator.next();
            if(withinDomain(s, s1) || s.equalsIgnoreCase(s1))
                return;
        }

        if(s.length() == 0 && set.size() == 0)
            return;
        else
            throw new CertPathValidatorException("DNS is not from a permitted subtree.");
    }

    private void checkExcludedDNS(Set set, String s)
        throws CertPathValidatorException
    {
        if(set.isEmpty())
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            String s1 = (String)iterator.next();
            if(withinDomain(s, s1) || s.equalsIgnoreCase(s1))
                throw new CertPathValidatorException("DNS is from an excluded subtree.");
        }

    }

    private void unionEmail(String s, String s1, Set set)
    {
        if(s.indexOf('@') != -1)
        {
            String s2 = s.substring(s.indexOf('@') + 1);
            if(s1.indexOf('@') != -1)
            {
                if(s.equalsIgnoreCase(s1))
                {
                    set.add(s);
                } else
                {
                    set.add(s);
                    set.add(s1);
                }
            } else
            if(s1.startsWith("."))
            {
                if(withinDomain(s2, s1))
                {
                    set.add(s1);
                } else
                {
                    set.add(s);
                    set.add(s1);
                }
            } else
            if(s2.equalsIgnoreCase(s1))
            {
                set.add(s1);
            } else
            {
                set.add(s);
                set.add(s1);
            }
        } else
        if(s.startsWith("."))
        {
            if(s1.indexOf('@') != -1)
            {
                String s3 = s1.substring(s.indexOf('@') + 1);
                if(withinDomain(s3, s))
                {
                    set.add(s);
                } else
                {
                    set.add(s);
                    set.add(s1);
                }
            } else
            if(s1.startsWith("."))
            {
                if(withinDomain(s, s1) || s.equalsIgnoreCase(s1))
                    set.add(s1);
                else
                if(withinDomain(s1, s))
                {
                    set.add(s);
                } else
                {
                    set.add(s);
                    set.add(s1);
                }
            } else
            if(withinDomain(s1, s))
            {
                set.add(s);
            } else
            {
                set.add(s);
                set.add(s1);
            }
        } else
        if(s1.indexOf('@') != -1)
        {
            String s4 = s1.substring(s.indexOf('@') + 1);
            if(s4.equalsIgnoreCase(s))
            {
                set.add(s);
            } else
            {
                set.add(s);
                set.add(s1);
            }
        } else
        if(s1.startsWith("."))
        {
            if(withinDomain(s, s1))
            {
                set.add(s1);
            } else
            {
                set.add(s);
                set.add(s1);
            }
        } else
        if(s.equalsIgnoreCase(s1))
        {
            set.add(s);
        } else
        {
            set.add(s);
            set.add(s1);
        }
    }

    private void unionURI(String s, String s1, Set set)
    {
        if(s.indexOf('@') != -1)
        {
            String s2 = s.substring(s.indexOf('@') + 1);
            if(s1.indexOf('@') != -1)
            {
                if(s.equalsIgnoreCase(s1))
                {
                    set.add(s);
                } else
                {
                    set.add(s);
                    set.add(s1);
                }
            } else
            if(s1.startsWith("."))
            {
                if(withinDomain(s2, s1))
                {
                    set.add(s1);
                } else
                {
                    set.add(s);
                    set.add(s1);
                }
            } else
            if(s2.equalsIgnoreCase(s1))
            {
                set.add(s1);
            } else
            {
                set.add(s);
                set.add(s1);
            }
        } else
        if(s.startsWith("."))
        {
            if(s1.indexOf('@') != -1)
            {
                String s3 = s1.substring(s.indexOf('@') + 1);
                if(withinDomain(s3, s))
                {
                    set.add(s);
                } else
                {
                    set.add(s);
                    set.add(s1);
                }
            } else
            if(s1.startsWith("."))
            {
                if(withinDomain(s, s1) || s.equalsIgnoreCase(s1))
                    set.add(s1);
                else
                if(withinDomain(s1, s))
                {
                    set.add(s);
                } else
                {
                    set.add(s);
                    set.add(s1);
                }
            } else
            if(withinDomain(s1, s))
            {
                set.add(s);
            } else
            {
                set.add(s);
                set.add(s1);
            }
        } else
        if(s1.indexOf('@') != -1)
        {
            String s4 = s1.substring(s.indexOf('@') + 1);
            if(s4.equalsIgnoreCase(s))
            {
                set.add(s);
            } else
            {
                set.add(s);
                set.add(s1);
            }
        } else
        if(s1.startsWith("."))
        {
            if(withinDomain(s, s1))
            {
                set.add(s1);
            } else
            {
                set.add(s);
                set.add(s1);
            }
        } else
        if(s.equalsIgnoreCase(s1))
        {
            set.add(s);
        } else
        {
            set.add(s);
            set.add(s1);
        }
    }

    private Set intersectDNS(Set set, String s)
    {
        HashSet hashset = new HashSet();
        if(set == null)
            if(s == null)
            {
                return hashset;
            } else
            {
                hashset.add(s);
                return hashset;
            }
        Iterator iterator = set.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String s1 = (String)iterator.next();
            if(withinDomain(s1, s))
                hashset.add(s1);
            else
            if(withinDomain(s, s1))
                hashset.add(s);
        } while(true);
        return hashset;
    }

    protected Set unionDNS(Set set, String s)
    {
        if(set.isEmpty())
            if(s == null)
            {
                return set;
            } else
            {
                set.add(s);
                return set;
            }
        HashSet hashset = new HashSet();
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            String s1 = (String)iterator.next();
            if(withinDomain(s1, s))
                hashset.add(s);
            else
            if(withinDomain(s, s1))
            {
                hashset.add(s1);
            } else
            {
                hashset.add(s1);
                hashset.add(s);
            }
        }

        return hashset;
    }

    private void intersectEmail(String s, String s1, Set set)
    {
        if(s.indexOf('@') != -1)
        {
            String s2 = s.substring(s.indexOf('@') + 1);
            if(s1.indexOf('@') != -1)
            {
                if(s.equalsIgnoreCase(s1))
                    set.add(s);
            } else
            if(s1.startsWith("."))
            {
                if(withinDomain(s2, s1))
                    set.add(s);
            } else
            if(s2.equalsIgnoreCase(s1))
                set.add(s);
        } else
        if(s.startsWith("."))
        {
            if(s1.indexOf('@') != -1)
            {
                String s3 = s1.substring(s.indexOf('@') + 1);
                if(withinDomain(s3, s))
                    set.add(s1);
            } else
            if(s1.startsWith("."))
            {
                if(withinDomain(s, s1) || s.equalsIgnoreCase(s1))
                    set.add(s);
                else
                if(withinDomain(s1, s))
                    set.add(s1);
            } else
            if(withinDomain(s1, s))
                set.add(s1);
        } else
        if(s1.indexOf('@') != -1)
        {
            String s4 = s1.substring(s1.indexOf('@') + 1);
            if(s4.equalsIgnoreCase(s))
                set.add(s1);
        } else
        if(s1.startsWith("."))
        {
            if(withinDomain(s, s1))
                set.add(s);
        } else
        if(s.equalsIgnoreCase(s1))
            set.add(s);
    }

    private void checkExcludedURI(Set set, String s)
        throws CertPathValidatorException
    {
        if(set.isEmpty())
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            String s1 = (String)iterator.next();
            if(isUriConstrained(s, s1))
                throw new CertPathValidatorException("URI is from an excluded subtree.");
        }

    }

    private Set intersectURI(Set set, String s)
    {
        HashSet hashset = new HashSet();
        if(set == null)
            if(s == null)
            {
                return hashset;
            } else
            {
                hashset.add(s);
                return hashset;
            }
        String s1;
        for(Iterator iterator = set.iterator(); iterator.hasNext(); intersectURI(s1, s, ((Set) (hashset))))
            s1 = (String)iterator.next();

        return hashset;
    }

    private Set unionURI(Set set, String s)
    {
        if(set.isEmpty())
            if(s == null)
            {
                return set;
            } else
            {
                set.add(s);
                return set;
            }
        HashSet hashset = new HashSet();
        String s1;
        for(Iterator iterator = set.iterator(); iterator.hasNext(); unionURI(s1, s, ((Set) (hashset))))
            s1 = (String)iterator.next();

        return hashset;
    }

    private void intersectURI(String s, String s1, Set set)
    {
        if(s.indexOf('@') != -1)
        {
            String s2 = s.substring(s.indexOf('@') + 1);
            if(s1.indexOf('@') != -1)
            {
                if(s.equalsIgnoreCase(s1))
                    set.add(s);
            } else
            if(s1.startsWith("."))
            {
                if(withinDomain(s2, s1))
                    set.add(s);
            } else
            if(s2.equalsIgnoreCase(s1))
                set.add(s);
        } else
        if(s.startsWith("."))
        {
            if(s1.indexOf('@') != -1)
            {
                String s3 = s1.substring(s.indexOf('@') + 1);
                if(withinDomain(s3, s))
                    set.add(s1);
            } else
            if(s1.startsWith("."))
            {
                if(withinDomain(s, s1) || s.equalsIgnoreCase(s1))
                    set.add(s);
                else
                if(withinDomain(s1, s))
                    set.add(s1);
            } else
            if(withinDomain(s1, s))
                set.add(s1);
        } else
        if(s1.indexOf('@') != -1)
        {
            String s4 = s1.substring(s1.indexOf('@') + 1);
            if(s4.equalsIgnoreCase(s))
                set.add(s1);
        } else
        if(s1.startsWith("."))
        {
            if(withinDomain(s, s1))
                set.add(s);
        } else
        if(s.equalsIgnoreCase(s1))
            set.add(s);
    }

    private void checkPermittedURI(Set set, String s)
        throws CertPathValidatorException
    {
        if(set == null)
            return;
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
        {
            String s1 = (String)iterator.next();
            if(isUriConstrained(s, s1))
                return;
        }

        if(s.length() == 0 && set.size() == 0)
            return;
        else
            throw new CertPathValidatorException("URI is not from a permitted subtree.");
    }

    private boolean isUriConstrained(String s, String s1)
    {
        String s2 = extractHostFromURL(s);
        if(!s1.startsWith("."))
        {
            if(s2.equalsIgnoreCase(s1))
                return true;
        } else
        if(withinDomain(s2, s1))
            return true;
        return false;
    }

    private static String extractHostFromURL(String s)
    {
        String s1 = s.substring(s.indexOf(':') + 1);
        if(s1.indexOf("//") != -1)
            s1 = s1.substring(s1.indexOf("//") + 2);
        if(s1.lastIndexOf(':') != -1)
            s1 = s1.substring(0, s1.lastIndexOf(':'));
        s1 = s1.substring(s1.indexOf(':') + 1);
        s1 = s1.substring(s1.indexOf('@') + 1);
        if(s1.indexOf('/') != -1)
            s1 = s1.substring(0, s1.indexOf('/'));
        return s1;
    }

    public void checkPermitted(GeneralName generalname)
        throws CertPathValidatorException
    {
        switch(generalname.getTagNo())
        {
        case 1: // '\001'
            checkPermittedEmail(permittedSubtreesEmail, extractNameAsString(generalname));
            break;

        case 2: // '\002'
            checkPermittedDNS(permittedSubtreesDNS, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 4: // '\004'
            checkPermittedDN(ASN1Sequence.getInstance(generalname.getName().getDERObject()));
            break;

        case 6: // '\006'
            checkPermittedURI(permittedSubtreesURI, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 7: // '\007'
            byte abyte0[] = ASN1OctetString.getInstance(generalname.getName()).getOctets();
            checkPermittedIP(permittedSubtreesIP, abyte0);
            break;
        }
    }

    public void checkExcluded(GeneralName generalname)
        throws CertPathValidatorException
    {
        switch(generalname.getTagNo())
        {
        case 1: // '\001'
            checkExcludedEmail(excludedSubtreesEmail, extractNameAsString(generalname));
            break;

        case 2: // '\002'
            checkExcludedDNS(excludedSubtreesDNS, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 4: // '\004'
            checkExcludedDN(ASN1Sequence.getInstance(generalname.getName().getDERObject()));
            break;

        case 6: // '\006'
            checkExcludedURI(excludedSubtreesURI, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 7: // '\007'
            byte abyte0[] = ASN1OctetString.getInstance(generalname.getName()).getOctets();
            checkExcludedIP(excludedSubtreesIP, abyte0);
            break;
        }
    }

    public void intersectPermittedSubtree(GeneralSubtree generalsubtree)
    {
        GeneralName generalname = generalsubtree.getBase();
        switch(generalname.getTagNo())
        {
        case 1: // '\001'
            permittedSubtreesEmail = intersectEmail(permittedSubtreesEmail, extractNameAsString(generalname));
            break;

        case 2: // '\002'
            permittedSubtreesDNS = intersectDNS(permittedSubtreesDNS, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 4: // '\004'
            permittedSubtreesDN = intersectDN(permittedSubtreesDN, ASN1Sequence.getInstance(generalname.getName().getDERObject()));
            break;

        case 6: // '\006'
            permittedSubtreesURI = intersectURI(permittedSubtreesURI, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 7: // '\007'
            byte abyte0[] = ASN1OctetString.getInstance(generalname.getName()).getOctets();
            permittedSubtreesIP = intersectIP(permittedSubtreesIP, abyte0);
            break;
        }
    }

    private String extractNameAsString(GeneralName generalname)
    {
        return DERIA5String.getInstance(generalname.getName()).getString();
    }

    public void addExcludedSubtree(GeneralSubtree generalsubtree)
    {
        GeneralName generalname = generalsubtree.getBase();
        switch(generalname.getTagNo())
        {
        case 1: // '\001'
            excludedSubtreesEmail = unionEmail(excludedSubtreesEmail, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 2: // '\002'
            excludedSubtreesDNS = unionDNS(excludedSubtreesDNS, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 4: // '\004'
            excludedSubtreesDN = unionDN(excludedSubtreesDN, (ASN1Sequence)generalname.getName().getDERObject());
            break;

        case 6: // '\006'
            excludedSubtreesURI = unionURI(excludedSubtreesURI, DERIA5String.getInstance(generalname.getName()).getString());
            break;

        case 7: // '\007'
            excludedSubtreesIP = unionIP(excludedSubtreesIP, ASN1OctetString.getInstance(generalname.getName()).getOctets());
            break;
        }
    }

    private static byte[] max(byte abyte0[], byte abyte1[])
    {
        for(int i = 0; i < abyte0.length; i++)
            if((abyte0[i] & 0xffff) > (abyte1[i] & 0xffff))
                return abyte0;

        return abyte1;
    }

    private static byte[] min(byte abyte0[], byte abyte1[])
    {
        for(int i = 0; i < abyte0.length; i++)
            if((abyte0[i] & 0xffff) < (abyte1[i] & 0xffff))
                return abyte0;

        return abyte1;
    }

    private static int compareTo(byte abyte0[], byte abyte1[])
    {
        if(Arrays.areEqual(abyte0, abyte1))
            return 0;
        return !Arrays.areEqual(max(abyte0, abyte1), abyte0) ? -1 : 1;
    }

    private static byte[] or(byte abyte0[], byte abyte1[])
    {
        byte abyte2[] = new byte[abyte0.length];
        for(int i = 0; i < abyte0.length; i++)
            abyte2[i] = (byte)(abyte0[i] | abyte1[i]);

        return abyte2;
    }

    public int hashCode()
    {
        return hashCollection(excludedSubtreesDN) + hashCollection(excludedSubtreesDNS) + hashCollection(excludedSubtreesEmail) + hashCollection(excludedSubtreesIP) + hashCollection(excludedSubtreesURI) + hashCollection(permittedSubtreesDN) + hashCollection(permittedSubtreesDNS) + hashCollection(permittedSubtreesEmail) + hashCollection(permittedSubtreesIP) + hashCollection(permittedSubtreesURI);
    }

    private int hashCollection(Collection collection)
    {
        if(collection == null)
            return 0;
        int i = 0;
        for(Iterator iterator = collection.iterator(); iterator.hasNext();)
        {
            Object obj = iterator.next();
            if(obj instanceof byte[])
                i += Arrays.hashCode((byte[])obj);
            else
                i += obj.hashCode();
        }

        return i;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof PKIXNameConstraints))
        {
            return false;
        } else
        {
            PKIXNameConstraints pkixnameconstraints = (PKIXNameConstraints)obj;
            return collectionsAreEqual(pkixnameconstraints.excludedSubtreesDN, excludedSubtreesDN) && collectionsAreEqual(pkixnameconstraints.excludedSubtreesDNS, excludedSubtreesDNS) && collectionsAreEqual(pkixnameconstraints.excludedSubtreesEmail, excludedSubtreesEmail) && collectionsAreEqual(pkixnameconstraints.excludedSubtreesIP, excludedSubtreesIP) && collectionsAreEqual(pkixnameconstraints.excludedSubtreesURI, excludedSubtreesURI) && collectionsAreEqual(pkixnameconstraints.permittedSubtreesDN, permittedSubtreesDN) && collectionsAreEqual(pkixnameconstraints.permittedSubtreesDNS, permittedSubtreesDNS) && collectionsAreEqual(pkixnameconstraints.permittedSubtreesEmail, permittedSubtreesEmail) && collectionsAreEqual(pkixnameconstraints.permittedSubtreesIP, permittedSubtreesIP) && collectionsAreEqual(pkixnameconstraints.permittedSubtreesURI, permittedSubtreesURI);
        }
    }

    private boolean collectionsAreEqual(Collection collection, Collection collection1)
    {
label0:
        {
            if(collection == collection1)
                return true;
            if(collection == null || collection1 == null)
                return false;
            if(collection.size() != collection1.size())
                return false;
            Iterator iterator = collection.iterator();
            boolean flag;
label1:
            do
            {
                if(!iterator.hasNext())
                    break label0;
                Object obj = iterator.next();
                Iterator iterator1 = collection1.iterator();
                flag = false;
                Object obj1;
                do
                {
                    if(!iterator1.hasNext())
                        continue label1;
                    obj1 = iterator1.next();
                } while(!equals(obj, obj1));
                flag = true;
            } while(flag);
            return false;
        }
        return true;
    }

    private boolean equals(Object obj, Object obj1)
    {
        if(obj == obj1)
            return true;
        if(obj == null || obj1 == null)
            return false;
        if((obj instanceof byte[]) && (obj1 instanceof byte[]))
            return Arrays.areEqual((byte[])obj, (byte[])obj1);
        else
            return obj.equals(obj1);
    }

    private String stringifyIP(byte abyte0[])
    {
        String s = "";
        for(int i = 0; i < abyte0.length / 2; i++)
            s = s + Integer.toString(abyte0[i] & 0xff) + ".";

        s = s.substring(0, s.length() - 1);
        s = s + "/";
        for(int j = abyte0.length / 2; j < abyte0.length; j++)
            s = s + Integer.toString(abyte0[j] & 0xff) + ".";

        s = s.substring(0, s.length() - 1);
        return s;
    }

    private String stringifyIPCollection(Set set)
    {
        String s = "";
        s = s + "[";
        for(Iterator iterator = set.iterator(); iterator.hasNext();)
            s = s + stringifyIP((byte[])iterator.next()) + ",";

        if(s.length() > 1)
            s = s.substring(0, s.length() - 1);
        s = s + "]";
        return s;
    }

    public String toString()
    {
        String s = "";
        s = s + "permitted:\n";
        if(permittedSubtreesDN != null)
        {
            s = s + "DN:\n";
            s = s + permittedSubtreesDN.toString() + "\n";
        }
        if(permittedSubtreesDNS != null)
        {
            s = s + "DNS:\n";
            s = s + permittedSubtreesDNS.toString() + "\n";
        }
        if(permittedSubtreesEmail != null)
        {
            s = s + "Email:\n";
            s = s + permittedSubtreesEmail.toString() + "\n";
        }
        if(permittedSubtreesURI != null)
        {
            s = s + "URI:\n";
            s = s + permittedSubtreesURI.toString() + "\n";
        }
        if(permittedSubtreesIP != null)
        {
            s = s + "IP:\n";
            s = s + stringifyIPCollection(permittedSubtreesIP) + "\n";
        }
        s = s + "excluded:\n";
        if(!excludedSubtreesDN.isEmpty())
        {
            s = s + "DN:\n";
            s = s + excludedSubtreesDN.toString() + "\n";
        }
        if(!excludedSubtreesDNS.isEmpty())
        {
            s = s + "DNS:\n";
            s = s + excludedSubtreesDNS.toString() + "\n";
        }
        if(!excludedSubtreesEmail.isEmpty())
        {
            s = s + "Email:\n";
            s = s + excludedSubtreesEmail.toString() + "\n";
        }
        if(!excludedSubtreesURI.isEmpty())
        {
            s = s + "URI:\n";
            s = s + excludedSubtreesURI.toString() + "\n";
        }
        if(!excludedSubtreesIP.isEmpty())
        {
            s = s + "IP:\n";
            s = s + stringifyIPCollection(excludedSubtreesIP) + "\n";
        }
        return s;
    }

    private Set excludedSubtreesDN;
    private Set excludedSubtreesDNS;
    private Set excludedSubtreesEmail;
    private Set excludedSubtreesURI;
    private Set excludedSubtreesIP;
    private Set permittedSubtreesDN;
    private Set permittedSubtreesDNS;
    private Set permittedSubtreesEmail;
    private Set permittedSubtreesURI;
    private Set permittedSubtreesIP;
}
