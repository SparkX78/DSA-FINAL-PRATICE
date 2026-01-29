public class Create {
    static class Graph{
        private  int[][] adjMatrix;
        private  int V;
        public Graph(int V){
            this.V = V;
            adjMatrix = new int[V][V];
        }
        public  void addEdge(int e1, int e2){
            if(e1 < V && e2 < V){
                adjMatrix[e1][e2] = 1;
                adjMatrix[e2][e1] = 1;
            }
            
        }
        public  void removeEdge(int i, int j){
            if(i < V && j < V){
                adjMatrix[i][j] = 0;
                adjMatrix[j][i] = 0;
            }
            
        }
        public  void addVertex(){
            int[][] newMatrix = new int[V+1][V+1];
            for(int i = 0; i < V; i++){
                for(int j = 0; j < V; j++){
                    newMatrix[i][j] = adjMatrix[i][j];
                }
            }
            adjMatrix = newMatrix;
            V++;
        }
        public  void removeVertex(int vertex){
            
            int[][] newMatrix = new int[V - 1][V - 1];
            int ni = 0;
            for (int i = 0; i < V; i++) {
                if (i == vertex) continue;
                int nj = 0;
                for (int j = 0; j < V; j++) {
                    if (j == vertex) continue;
                    newMatrix[ni][nj] = adjMatrix[i][j];
                    nj++;
                }
                ni++;
            }
            adjMatrix = newMatrix;
            V--;
        }
        public  void printGraph(){
            for(int i = 0; i < V; i++ ){
                for(int j = 0; j < V; j++){
                    System.out.print(adjMatrix[i][j] + " ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args){
        Graph G = new Graph(4);
        
        G.addEdge(2,3);
        G.addEdge(1,3);
        G.addEdge(2,3);
        G.addEdge(1,0);
        G.addEdge(2,1);
        G.addEdge(3,0);
        System.out.println("ORIGINAL GRAPH : ");
        G.printGraph();

        G.removeEdge(2,1);
        System.out.println("AFTER REMOVING EDGE : ");
        G.printGraph();

        System.out.println("AFTER ADDING ONE VERTEX");
        G.addVertex();
        G.addEdge(2,4);
        G.printGraph();

        System.out.println("FINAL GRAPH STRUCTURE : ");
        G.removeVertex(3);
        G.printGraph();


    }

    
}
