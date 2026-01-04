package org.example;
import org.apache.commons.math3.linear.RealMatrix;
import java.util.*;


public class Dijkstra {
    private RealMatrix adjezenzmatrix;
    private double[] pfad_distanz;
    private boolean[] unexplored;
    public Dijkstra(RealMatrix adjezenzmatrix) {
        this.adjezenzmatrix = adjezenzmatrix;
        pfad_distanz = new double[adjezenzmatrix.getRowDimension()];
        unexplored = new boolean[adjezenzmatrix.getRowDimension()];
    }
    public RealMatrix getAdjezenzmatrix() {
        return adjezenzmatrix;
    }
    public void setAdjezenzmatrix(RealMatrix adjezenzmatrix) {
        this.adjezenzmatrix = adjezenzmatrix;
    }
    public double[] getPfad_distanz() {
        return pfad_distanz;
    }
    public void setPfad_distanz(double[] pfad_distanz) {
        this.pfad_distanz = pfad_distanz;
    }
    public boolean[] getUnexplored() {
        return unexplored;
    }
    public void setUnexplored(boolean[] unexplored) {
        this.unexplored = unexplored;
    }

    public void print_adjezenzmatrix() {
        for (int i = 0; i < adjezenzmatrix.getRowDimension(); i++) {
            System.out.println(Arrays.toString(adjezenzmatrix.getRow(i)));
        }
    }
    public void compute_paths(int scource){
        int n = adjezenzmatrix.getRowDimension();
        for (int i = 0; i < n; i++) {
            adjezenzmatrix.setEntry(i, i, 0);
            pfad_distanz[i] = Double.MAX_VALUE;
            unexplored[i] = true;
        }
        pfad_distanz[scource] = 0;
        compute_paths_inner(scource);
    }
    public void compute_paths_inner(int scource){
        int n = adjezenzmatrix.getRowDimension();
        for (int i = 0; i < n; i++) {
            if (unexplored[i]) {
                if(i != scource && adjezenzmatrix.getEntry(i, scource) != 0){
                    if (pfad_distanz[i] > adjezenzmatrix.getEntry(i, scource)+pfad_distanz[scource]) {
                        adjezenzmatrix.setEntry(i, i, scource);
                        pfad_distanz[i] = adjezenzmatrix.getEntry(i, scource)+pfad_distanz[scource];
                    }

                }

            }
        }
        unexplored[scource] = false;
        int index_min=0;
        double min=Double.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (unexplored[i]) {
                if(pfad_distanz[i] < min){
                    min = pfad_distanz[i];
                    index_min = i;
                }
            }
        }
        if(min == Double.MAX_VALUE){
            return;
        }
        compute_paths_inner(index_min);
    }
    public ArrayList<Integer> getPath(int scource, int destination){
        compute_paths(scource);
        int i = destination;
        ArrayList<Integer> path = new ArrayList<>();
        path.addFirst(i);
        while (i != scource) {
            i = (int)adjezenzmatrix.getEntry(i, i);
            path.addFirst(i);
        }
        return path;
    }
}
