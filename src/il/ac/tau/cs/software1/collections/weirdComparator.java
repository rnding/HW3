package il.ac.tau.cs.software1.collections;

import java.util.Comparator;

public class weirdComparator implements Comparator<Integer>
{
    private Integer p;

    public weirdComparator(Integer p)
    {
        this.p = p;
    }

    public int compare(Integer a, Integer b)
    {
        return Double.compare(Math.cos(a%this.p), Math.cos(b%this.p));
    } 
}
