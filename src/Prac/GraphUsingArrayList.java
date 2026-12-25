import java.util.ArrayList;

class Graph{
        int size;
        ArrayList<ArrayList<Integer>> ajlist;
        Graph(int size){
            this.size = size;
            ajlist = new ArrayList<>();
            for(int i = 0; i < size; i++){
                ajlist.add(new ArrayList<>());
            }
        }
        void addEdges(int s, int d){
            ajlist.get(s).add(d);
        }

        void display(){
            for(int i = 0; i < size; i++){
                System.out.print(i+" ");
                for(int j = 0; j < ajlist.get(i).size(); j++ ){
                    System.out.print(ajlist.get(i).get(j)+" ");
                }
                System.out.println();
            }
        }
    }
public class GraphUsingArrayList {
    public static void main(String args[]){
        Graph g = new Graph(10);
        g.addEdges(1,3);
        g.addEdges(0,2);
        g.addEdges(4,4);
        g.addEdges(2,3);
        g.addEdges(3,0);
        g.addEdges(1,0);
        g.addEdges(3,4);
        g.addEdges(9,8);
        g.display();

    }
}
