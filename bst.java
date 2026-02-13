class node{
    int data;
    node left, right;

    public node(int root) {
        data = root;
        left = right = null;
    }
} 
class bst{
    node root;
    public bst(){
        root=null;


    }
    void insert(int data){
        if(root==null){
            root=new node(data);
        }
        root = insertdata(root, data);
    }

    node insertdata(node root, int data) {
        if (root == null) {
            return new node(data);
        }
        

        if(data<root.data){
            root.left=insertdata(root.left,data);
        }else{
            root.right=insertdata(root.right,data);
        }
        return root;
    

    }   
     public static void main(String[] args) {
        bst tree = new bst();
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);
        System.out.println("created");
}
}


 

