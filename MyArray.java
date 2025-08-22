public class MyArray<T> {
    private Object[] elements;
    private int tamanho;

    public MyArray(){
        elements = new Object[10];
        tamanho = 0;
    }

    public void add(T element){
        if(tamanho == elements.length){
            capacityIncrease();
        }
        elements[tamanho++] = element;
    }

    public T get(int index){
        if (index < 0 || index >= tamanho){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        return (T) elements[index];
    }

    public void set(int index, T element){
        if (index < 0 || index >= tamanho){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        elements[index] = element;
    }

    public void remove(int index){
        if (index < 0 || index >= tamanho){
            throw new IndexOutOfBoundsException("Invalid index " + index);
        }
        for (int i = index; i < tamanho - 1; i++){
            elements[i] = elements[i+1];
        }
        elements[--tamanho] = null;
    }

    public int size(){
        return tamanho;
    }


    private void capacityIncrease(){
        int newCapacity = elements.length + elements.length / 2;
        Object[] newArray = new Object[newCapacity];
        for (int i = 0; i < elements.length; i++) {
            newArray[i] = elements[i];
        }
        elements = newArray;
    }
}
