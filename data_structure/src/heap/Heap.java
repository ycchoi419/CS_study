[package heap;

public class Heap<E extends Comparable> implements PQInterface<E> {
  private E[] A;
  private int numItems;

  public Heap(int ArraySize) {
    A = (E[]) new Comparable[ArraySize];
    numItems = 0;
  }

  private void percolateUp(int i){
    int parent = (i - 1) / 2;
    if (parent >= 0 && A[i].compareTo(A[parent]) > 0) {
      E tmp = A[parent];
      A[parent] = A[i];
      A[i] = tmp;
      percolateUp(parent);
    }
    /* 
    while (i > 0) {
      if (A[(i - 1) / 2].compareTo(A[i]) < 0) {
        E tmp = A[(i - 1) / 2];
        A[(i - 1) / 2] = A[i];
        A[i] = tmp;
        i = (i - 1) / 2;
      } else {
        break;
      }
    }
    */
  }

  @Override
  public void insert(E newItem) throws Exception {
    if (isFull()){
      throw new Exception("insert overflow");
    } else {
      A[numItems] = newItem;
      percolateUp(numItems);
      numItems++;
    }
  }

  public boolean isFull() {
    return numItems == A.length;
  }

  @Override
  public E deleteMax() throws Exception {
    if (isEmpty()){
      throw new Exception("delete underflow");
    } else {

    }
  }

  private void percolateDown(int i) {
    int child = i * 2 + 1;
    int rightChild = i * 2 + 2;
    if (child < numItems) {
      if (rightChild < numItems && A[child].compareTo(A[rightChild]) < 0) {
        child = rightChild;
      }
      if (A[i].compareTo(A[child]) < 0) {
        E tmp = A[i];
        A[i] = A[child];
        A[child] = tmp;
        percolateDown(child);
      }
    }
  }
  @Override
  public E max() throws Exception {
    if (isEmpty()) {
      throw new Exception("max underflow");
    } else {
      return A[0];
    }
  }

  @Override
  public boolean isEmpty() {
    return numItems == 0;
  }

  @Override
  public void clear() {
    A = (E[]) new Comparable[A.length];
    numItems = 0;
  }
  
}
]