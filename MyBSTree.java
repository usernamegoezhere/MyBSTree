public class MyBSTree<T extends Comparable <T>> implements ITree<T> {

    @Override
    public void insert(T item) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public boolean containsItem(T item) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public int getSize() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void printInOrder() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
	
    protected class Node{
        public T data;
        public Node left;
        public Node right;

        Node(T data){
            this.data = data;
        }

        public void insert(T data){
            if(data.equals(this.data)){ return; }
            
            Node newNode = new Node(data);
            if(this.data == null){ this =  newNode; }


            if(data.compareTo(this.data) > 0){
                this.right.insert(data);
            }

            if(data.compareTo(this.data) < 0){
                this.left.insert(data);
            }
    }
}