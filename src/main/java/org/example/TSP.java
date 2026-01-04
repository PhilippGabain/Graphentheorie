package org.example;
import java.util.*;

public class TSP {
    private double pathLength(Path p) {
        double sum = 0.0;
        for (int i = 1; i < p.path.size(); i++) {
            sum += p.path.get(i - 1).distance(p.path.get(i));
        }
        return sum;
    }

    public static void main(String[] args) {
        TSP tsp = new TSP(); // needed for inner classes

        // create test nodes (square)
        ArrayList<Knoten> nodes = new ArrayList<>();
//        nodes.add(tsp.new Knoten(0, 0));
//        nodes.add(tsp.new Knoten(1, 0));
//        nodes.add(tsp.new Knoten(1, 1));
//        nodes.add(tsp.new Knoten(0, 1));

//        nodes.add(tsp.new Knoten(0, 0));
//        nodes.add(tsp.new Knoten(2, 1));
//        nodes.add(tsp.new Knoten(3, 4));
//        nodes.add(tsp.new Knoten(5, 2));
//        nodes.add(tsp.new Knoten(6, 6));
//        nodes.add(tsp.new Knoten(8, 3));
//        nodes.add(tsp.new Knoten(7, 0));
        //Two dense clusters
        // cluster A
//        nodes.add(tsp.new Knoten(0, 0));
//        nodes.add(tsp.new Knoten(0.5, 0.2));
//        nodes.add(tsp.new Knoten(0.3, 0.7));
//        nodes.add(tsp.new Knoten(0.8, 0.6));
//        // cluster B
//        nodes.add(tsp.new Knoten(6, 6));
//        nodes.add(tsp.new Knoten(6.3, 6.1));
//        nodes.add(tsp.new Knoten(6.7, 6.4));
//        nodes.add(tsp.new Knoten(6.2, 6.8));
        //Circle
//        int n = 12;
//        double r = 5.0;
//
//        for (int i = 0; i < n; i++) {
//            double angle = 2 * Math.PI * i / n;
//            nodes.add(
//                    tsp.new Knoten(
//                            r * Math.cos(angle),
//                            r * Math.sin(angle)
//                    )
//            );
//        }
//        //Random
//        Random rand = new Random(42);
//
//        for (int i = 0; i < 15; i++) {
//            nodes.add(
//                    tsp.new Knoten(
//                            rand.nextDouble() * 10,
//                            rand.nextDouble() * 10
//                    )
//            );
//        }
//        //Trap
//        // outer rectangle
//        nodes.add(tsp.new Knoten(0, 0));
//        nodes.add(tsp.new Knoten(10, 0));
//        nodes.add(tsp.new Knoten(10, 10));
//        nodes.add(tsp.new Knoten(0, 10));
//        // inner points
//        nodes.add(tsp.new Knoten(4, 4));
//        nodes.add(tsp.new Knoten(6, 4));
//        nodes.add(tsp.new Knoten(6, 6));
//        nodes.add(tsp.new Knoten(4, 6));

        Graph graph = tsp.new Graph(nodes);

        Path result = graph.findShortestPath();

        System.out.println("Resulting path:");
        for (Knoten k : result.path) {
            System.out.println("(" + k.x + ", " + k.y + ")");
        }

        System.out.println("Total length: " + tsp.pathLength(result));
    }


    public class Knoten{
        public double x;
        public double y;
        public Knoten closest;
        public Knoten(double x, double y) {
            this.x = x;
            this.y = y;
        }
        public double distance(Knoten knoten) {
            double dx = x - knoten.x;
            double dy = y - knoten.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
        public double distance(Path path){
            return Math.min(this.distance(path.start), this.distance(path.end));
        }
        public Knoten findClosest(ArrayList<Knoten> graph) {
            Knoten closest = null;
            double closest_distance = Double.MAX_VALUE;
            for (Knoten knoten : graph) {
                if (distance(knoten) < closest_distance) {
                    closest = knoten;
                    closest_distance = distance(knoten);
                }
            }
            return closest;
        }
    }
    public class Path {
        public ArrayList<Knoten> path;
        public Knoten start;
        public Knoten end;
        public Path(ArrayList<Knoten> path) {
            this.path = path;
            this.start = path.getFirst();
            this.end = path.getLast();
        }
        public double distance(Knoten knoten) {
            return Math.min(this.start.distance(knoten), this.end.distance(knoten));
        }
        public double distance(Path path) {
            return Math.min(this.distance(path.start), this.distance(path.end));
        }
        public Path mergeOtherPath(Path pathToMerge) {
            ArrayList<Knoten> merged = new ArrayList<Knoten>(path);
            merged.addAll(pathToMerge.path);
            return new Path(merged);
        }

        private Path find_closest_path(ArrayList<Path> paths) {
            Path closest = null;
            double closest_distance = Double.MAX_VALUE;
            for (Path path : paths) {
                if(path != this){
                    if(this.distance(path) < closest_distance){
                        closest = path;
                        closest_distance = this.distance(path);
                    }
                }
            }
            return closest;
        }
        public Path reverse_order() {
            ArrayList<Knoten> newPath = new ArrayList<>(this.path);
            Collections.reverse(newPath);
            return new Path(newPath);
        }
        public void add(Knoten knoten) {
            this.path.add(knoten);
            this.end = knoten;
        }
        public void _2_opt(){
            boolean improved = true;

            while (improved) {
                improved = false;

                for (int i = 1; i < path.size() - 2; i++) {
                    for (int k = i + 1; k < path.size() - 1; k++) {

                        Knoten a = path.get(i - 1);
                        Knoten b = path.get(i);
                        Knoten c = path.get(k);
                        Knoten d = path.get(k + 1);

                        double oldDist = a.distance(b) + c.distance(d);
                        double newDist = a.distance(c) + b.distance(d);

                        if (newDist < oldDist) {
                            // reverse sub-path [i, k]
                            Collections.reverse(path.subList(i, k + 1));
                            improved = true;
                        }
                    }
                }
            }

        }
    }
    class Graph{
        public ArrayList<Knoten> graph;
        public Path shortestPath;
        public Graph(ArrayList<Knoten> graph) {
            this.graph = graph;
        }
        public Path findShortestPath() {
            ArrayList<Path> paths = new ArrayList<Path>();
            for (Knoten knoten : graph) {
                ArrayList<Knoten> path = new ArrayList<Knoten>();
                path.add(knoten);
                paths.add(new Path( path ));
            }
            Path shortest = this.inner_findShortestPath(paths);
            shortest.add(shortest.start);
            shortest._2_opt();
            return shortest;
        }
        private Path inner_findShortestPath(ArrayList<Path> paths) {
            if (paths.size() == 1) return paths.getFirst();



            ArrayList<Path> newPaths = new ArrayList<>();
            boolean[] used = new boolean[paths.size()];

            for (int i = 0; i < paths.size(); i++) {
                if (used[i]) continue;

                Path path = paths.get(i);

                // if this is the last unused path, carry it over
                int remaining = 0;
                for (boolean u : used) if (!u) remaining++;
                if (remaining == 1) {
                    newPaths.add(path);
                    used[i] = true;
                    continue;
                }

                // find closest path among not-used paths
                Path closest = null;
                int closestIdx = -1;
                double best = Double.MAX_VALUE;

                for (int j = 0; j < paths.size(); j++) {
                    if (i == j || used[j]) continue;
                    Path other = paths.get(j);
                    double d = path.distance(other);
                    if (d < best) {
                        best = d;
                        closest = other;
                        closestIdx = j;
                    }
                }

                if (closest == null) {
                    newPaths.add(path);
                    used[i] = true;
                    continue;
                }

                Path merged;
                double d = path.distance(closest);

                if (path.end.distance(closest.start) == d) {
                    merged = path.mergeOtherPath(closest);
                } else if (path.start.distance(closest.end) == d) {
                    merged = closest.mergeOtherPath(path); // note: correct direction
                } else if (path.start.distance(closest.start) == d) {
                    merged = path.reverse_order().mergeOtherPath(closest);
                } else if (path.end.distance(closest.end) == d) {
                    merged = path.mergeOtherPath(closest.reverse_order());
                } else {
                    // fallback: still merge in a default way
                    merged = path.mergeOtherPath(closest);
                }

                newPaths.add(merged);
                used[i] = true;
                used[closestIdx] = true;
            }

            return inner_findShortestPath(newPaths);
        }

    }
}
