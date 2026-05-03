public class Queue<T>
{

    private Node<T> first;
    private Node<T> last;

    public Queue()
    {

        this.first = null;
        this.last = null;
    }

    public boolean isEmpty()
    {
        return this.first == null;
    }

    public T head()
    {
        return this.first.getValue();
    }


    public void insert(T x)
    {
        Node<T> temp = new Node<T>(x);
        if (this.first == null)
            this.first = temp;
        else
            this.last.setNext(temp);
        this.last = temp;
    }

    public T remove()
    {

        T x = this.first.getValue();
        first = first.getNext();
        if (first == null)
            last = null;
        return x;
    }

    public String toString()
    {
        String str = "[";
        Node<T> pos = this.first;
        while (pos != null)
        {
            str += pos.getValue().toString();
            if (pos.getNext() != null)
                str += ",";
            pos = pos.getNext();
        }
        str += "]";
        return str;
    }
}