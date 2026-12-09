package e_generics;

import java.util.NoSuchElementException;

public class MyOptional<T> {

    private Object elem;
    private boolean isEmpty = true;

    public T get() {
        if(!isEmpty)
            return (T)elem;
        else
            throw new NoSuchElementException();
    }
    public boolean isEmpty() {
        return isEmpty;
    }
    public boolean isPresent() {
        return !isEmpty;
    }
    static <T> MyOptional<T> empty() {
        MyOptional<T> tmp = new MyOptional<>();
        tmp.elem = null;
        tmp.isEmpty = true;
        return tmp;
    }

    static <T> MyOptional<T> of(T value) {
        MyOptional<T> tmp = new MyOptional<>();
        tmp.elem = value;
        tmp.isEmpty = false;
        return tmp;
    }

}
