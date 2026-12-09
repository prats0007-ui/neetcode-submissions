/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    public Node construct(int[][] grid) {
        return dfs (grid,grid.length,0,0);

    }

    //the scenario is that if all the elements are same then return grid as 1 with true or 
    //iterate through each grid because its not same, keep dividing by 2 till it reaches leaf node then
    // check for each individual values if same then return true if not its false 
    // check for other grids the same way
    public Node dfs(int[][] grid,int n,int r,int c){ 
        boolean allSame=true; //keep it as true initially

        //iterate through all the values and then check if its same
        for(int i=0;i<n;i++){ 
            for(int j=0;j<n;j++){ 
                if(grid[r][c]!=grid[r+i][c+j]){ 
                    allSame=false; 
                    break;
                }
            }
        }
        //if all the nodes are same then return true, it means it does not have leaf nodes
        if(allSame){ 
            return new Node(grid[r][c]==1,true);
        }

        //if its not same then it has leaf nodes and keep divide=ing it by 2 and iterate through dfs
        int m=n/2; 

        Node topLeft=dfs(grid,m,r,c);
        Node topRight=dfs(grid,m,r,c+m);
        Node bottomLeft=dfs(grid,m,r+m,c);
        Node bottomRight=dfs(grid,m,r+m,c+m);

        return new Node(false,false,topLeft,topRight,bottomLeft,bottomRight);

    }
}