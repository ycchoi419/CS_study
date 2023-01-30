package sorting;

public class Sorting {
  int A[];
  public Sorting(int B[]) {
    A = B;
  }

  // 선택 정렬
  public void selectionSort() {
    int k; 
    int tmp;
    for (int last = A.length - 1; last > 0; last--) {
      k = theLargest(last);     //A[0...last] 중 가장 큰 수 찾기
      tmp = A[last];
      A[last] = A[k];
      A[k] = tmp;
    }
  }

   private int theLargest(int last) {
    // A[0...last]의 가장 큰 수의 인덱스를 리턴한다
    int largest = 0;
    for (int i = 0; i <= last; i++) {
      if (A[i] > A[largest]) {
        largest = i;
      }
    }
    return largest;
   }

   // 버블정렬
   public void bubbleSort() {
    int tmp;
    boolean swapped;
    for (int last = A.length-1; last >= 2; last--) {
      swapped = false;
      for (int i = 0; i<= last - 1; i++) {
        if (A[i] > A[i+1]) {
          swapped = true;
          tmp = A[i]; A[i] = A[i+1]; A[i+1] = tmp;
        }
      }
      if (swapped == false) {
        break;
      }
    }
  }

  // 삽입정렬
  public void insertionSort() {
    for (int i = 1; i < A.length; i++) {
      int loc = i - 1;
      int newItem = A[i];
      while (loc >= 0 && A[loc] > newItem) {
        A[loc+1] = A[loc];
        loc--;
      }
      A[loc+1] = newItem;
    }
  }

  // 병합 정렬
  public void mergeSort() {
    int[] B = new int[A.length];
    mSort(0, A.length-1, B);
  }

  private void mSort(int p, int r, int[] B) {
    if (p < r) {
      int q = (p+r)/2;
      mSort(p, q, B);
      mSort(q+1, r, B);
      merge(p, q, r, B);
    }
  }

  private void merge(int p, int q, int r, int[] B) {
    int i = p; int j = q+1; int t = 0;
    while (i <= q && j <= r) {
      if (A[i] <= A[j]) {
        B[t++] = A[i++];
      } else {
        B[t++] = A[j++];
      }
      while (i <= q) {
        B[t++] = A[i++];
      }
      while (j <= r) {
        B[t++] = A[j++];
      }
      i = p; t = 0;
      while (i <= r) {
        A[i++] = B[t++];
      }
    }
  }

  // 퀵 정렬
  public void quickSort() {
    qSort(0, A.length-1);
  }

  private void qSort(int p, int r) {
    if (p < r) {
      int q = partition(p, r);
      qSort(p, q-1);
      qSort(q+1, r);
    }
  }

  private int partition(int p, int r) {
    int x = A[r];
    int i = p-1;
    int tmp;
    for (int j = p; i <= r-1; j++) {
      if (A[j] <= x) {
        i++;
        tmp = A[i]; A[i] = A[j]; A[j] = tmp;
      }
    }
    tmp = A[i+1]; A[i+1] = A[r]; A[r] = tmp;
    return i+1;
  }

  // 힙 정렬
  public void heapSort() {
    buildHeap();
    int tmp;
    for (int i = A.length-1; i >= 1; i--) {
      tmp = A[0];
      A[0] = A[i];
      A[i] = tmp;
      percolateDown(0, i-1);
    }
  }

  private void buildHeap() {
    if (A.length >= 2) {
      for (int i = (A.length-2)/2; i>=0; i--) {
        percolateDown(i, A.length-1);
      }
    }
  }

  private void percolateDown(int i, int n) {
    int child = 2*i + 1;
    int rightChild = 2*i + 2;
    if (child <= n) {
      if((rightChild <= n) && (A[child] < A[rightChild])) {
        child = rightChild;
      }
      if (A[i] < A[child]) {
        int tmp = A[i];
        A[i] = A[child];
        A[child] = tmp;
        percolateDown(child, n);
      }
    }
  }

  // 셸 정렬
  public void shellSort() {
    for(int h = A.length/7; h > 5; h = h/5 - 1) {
      for (int k = 0; k <= h-1; k++) {
        stepInsertionSort(k, h);
      }
    }  
    stepInsertionSort(0, 1);  
  }

  void stepInsertionSort(int k, int h) {
    int j, insItem;
    for (int i = k+h; i <= A.length-1; i+= h) {
      insItem = A[i];
      for(j = i-h; j >= 0 && A[j] > insItem; j-= h){
        A[j+h] = A[j];
      }
      A[j+h] = insItem;
    }
  }
}
